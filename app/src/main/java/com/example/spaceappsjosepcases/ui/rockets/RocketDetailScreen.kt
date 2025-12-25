package com.example.spaceappsjosepcases.ui.rockets

import android.content.Intent
import android.net.Uri
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import coil.compose.AsyncImage
import com.example.spaceappsjosepcases.data.local.AppDatabase
import com.example.spaceappsjosepcases.data.local.RocketEntity

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun RocketDetailScreen(
    navController: NavController,
    rocketId: String
) {
    val context = LocalContext.current
    val db = AppDatabase.getDatabase(context)

    var rocket by remember { mutableStateOf<RocketEntity?>(null) }

    LaunchedEffect(Unit) {
        rocket = db.rocketDao()
            .getAllRockets()
            .find { it.id == rocketId }
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Detalle del cohete") },
                navigationIcon = {
                    IconButton(onClick = { navController.popBackStack() }) {
                        Icon(
                            imageVector = Icons.Default.ArrowBack,
                            contentDescription = "Volver"
                        )
                    }
                }
            )
        }
    ) { padding ->

        rocket?.let { r ->
            Column(
                modifier = Modifier
                    .padding(padding)
                    .verticalScroll(rememberScrollState())
                    .padding(16.dp)
            ) {

                AsyncImage(
                    model = r.imageUrl,
                    contentDescription = "Imagen del cohete ${r.name}",
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(220.dp),
                    contentScale = ContentScale.Crop
                )

                Spacer(modifier = Modifier.height(16.dp))

                Text(
                    text = r.name,
                    style = MaterialTheme.typography.headlineMedium
                )

                Spacer(modifier = Modifier.height(12.dp))

                Text("Compañía: ${r.company}")
                Text("País: ${r.country}")
                Text("Primer vuelo: ${r.firstFlight}")
                Text("Tasa de éxito: ${r.successRatePct}%")
                Text("Coste por lanzamiento: ${r.costPerLaunch} $")

                Spacer(modifier = Modifier.height(16.dp))

                Text(
                    text = r.description,
                    style = MaterialTheme.typography.bodyMedium
                )

                Spacer(modifier = Modifier.height(24.dp))

                r.wikipedia?.let { url ->
                    Button(
                        onClick = {
                            val intent = Intent(
                                Intent.ACTION_VIEW,
                                Uri.parse(url)
                            )
                            context.startActivity(intent)
                        },
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Text("Más info (Wikipedia)")
                    }
                }
            }
        }
    }
}
