package com.example.spaceappsjosepcases.ui.rockets

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ExitToApp
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import coil.compose.AsyncImage
import com.example.spaceappsjosepcases.data.local.AppDatabase
import com.example.spaceappsjosepcases.data.remote.RetrofitInstance
import com.example.spaceappsjosepcases.data.repository.RocketRepository
import androidx.navigation.NavController
import com.example.spaceappsjosepcases.navigation.Routes

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun RocketListScreen(navController: NavController) {

    val context = LocalContext.current

    val viewModel: RocketListViewModel = viewModel(
        factory = object : androidx.lifecycle.ViewModelProvider.Factory {
            override fun <T : androidx.lifecycle.ViewModel> create(modelClass: Class<T>): T {
                val db = AppDatabase.getDatabase(context)
                val repository = RocketRepository(
                    api = RetrofitInstance.api,
                    dao = db.rocketDao()
                )
                @Suppress("UNCHECKED_CAST")
                return RocketListViewModel(repository) as T
            }
        }
    )

    val uiState by viewModel.uiState
    var searchQuery by remember { mutableStateOf("") }
    var showOnlyActive by remember { mutableStateOf(false) }

    val filteredRockets = uiState.rockets.filter { rocket ->
        rocket.name.contains(searchQuery, ignoreCase = true) &&
                (!showOnlyActive || rocket.active)
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("SpaceApps") },
                actions = {
                    IconButton(onClick = {
                        navController.navigate(Routes.LOGIN) {
                            popUpTo(Routes.ROCKET_LIST) { inclusive = true }
                        }
                    }) {
                        Icon(
                            imageVector = Icons.Default.ExitToApp,
                            contentDescription = "Cerrar sesión"
                        )
                    }
                }
            )
        }
    ) { padding ->

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
        ) {

            OutlinedTextField(
                value = searchQuery,
                onValueChange = { searchQuery = it },
                label = { Text("Buscar cohete") },
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp)
            )

            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "Mostrar solo activos",
                    modifier = Modifier.weight(1f)
                )
                Switch(
                    checked = showOnlyActive,
                    onCheckedChange = { showOnlyActive = it },
                    modifier = Modifier.testTag("activeFilterSwitch")
                )
            }

            Box(
                modifier = Modifier.fillMaxSize()
            ) {

                when {

                    uiState.isLoading -> {
                        Column(
                            modifier = Modifier.align(Alignment.Center),
                            horizontalAlignment = Alignment.CenterHorizontally
                        ) {
                            CircularProgressIndicator()
                            Spacer(modifier = Modifier.height(12.dp))
                            Text("Cargando cohetes...")
                        }
                    }

                    uiState.error != null -> {
                        Column(
                            modifier = Modifier.align(Alignment.Center),
                            horizontalAlignment = Alignment.CenterHorizontally
                        ) {
                            Text(
                                text = "Error al cargar los datos. Verifica tu conexión",
                                style = MaterialTheme.typography.bodyMedium
                            )
                            Spacer(modifier = Modifier.height(16.dp))
                            Button(onClick = { viewModel.loadRockets() }) {
                                Text("Reintentar")
                            }
                            Spacer(modifier = Modifier.height(8.dp))
                            TextButton(onClick = {
                                navController.navigate(Routes.LOGIN) {
                                    popUpTo(Routes.ROCKET_LIST) { inclusive = true }
                                }
                            }) {
                                Text("Cerrar sesión")
                            }
                        }
                    }

                    filteredRockets.isEmpty() -> {
                        Column(
                            modifier = Modifier.align(Alignment.Center),
                            horizontalAlignment = Alignment.CenterHorizontally
                        ) {
                            Text(
                                text = "Sin resultados",
                                style = MaterialTheme.typography.titleMedium
                            )
                            Spacer(modifier = Modifier.height(8.dp))
                            Text(
                                text = "Prueba con otro nombre de cohete",
                                style = MaterialTheme.typography.bodyMedium
                            )
                            Spacer(modifier = Modifier.height(16.dp))
                            Button(onClick = { searchQuery = "" }) {
                                Text("Limpiar búsqueda")
                            }
                        }
                    }

                    else -> {
                        LazyColumn(
                            modifier = Modifier.fillMaxSize()
                        ) {
                            items(filteredRockets) { rocket ->
                                RocketItem(
                                    rocket = rocket,
                                    onClick = {
                                        navController.navigate(
                                            "${Routes.ROCKET_DETAIL}/${rocket.id}"
                                        )
                                    }
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun RocketItem(
    rocket: com.example.spaceappsjosepcases.data.local.RocketEntity,
    onClick: () -> Unit
) {
    Card(
        modifier = Modifier
            .padding(horizontal = 16.dp, vertical = 8.dp)
            .fillMaxWidth()
            .clickable { onClick() }
    ) {
        Row(
            modifier = Modifier.padding(16.dp)
        ) {
            AsyncImage(
                model = rocket.imageUrl,
                contentDescription = "Imagen del cohete ${rocket.name}",
                modifier = Modifier
                    .size(64.dp)
                    .semantics {
                        contentDescription = "Imagen del cohete ${rocket.name}"
                    },
                contentScale = ContentScale.Crop
            )

            Spacer(modifier = Modifier.width(16.dp))

            Column {
                Text(
                    text = rocket.name,
                    style = MaterialTheme.typography.titleMedium
                )
                Text(
                    text = rocket.company,
                    style = MaterialTheme.typography.bodyMedium,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
            }
        }
    }
}
