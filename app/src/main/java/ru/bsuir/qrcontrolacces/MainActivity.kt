package ru.bsuir.qrcontrolacces

import android.Manifest
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.compose.setContent
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.navigation.compose.*
import ru.bsuir.qrcontrolacces.ui.*
import ru.bsuir.qrcontrolacces.utils.GenericScannerResultScreen // Не забудьте создать этот файл (код ниже)
import ru.bsuir.qrcontrolacces.utils.RecipeScannerResultScreen

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            val navController = rememberNavController()
            val permissionLauncher = rememberLauncherForActivityResult(
                ActivityResultContracts.RequestPermission()
            ) { }

            LaunchedEffect(Unit) {
                permissionLauncher.launch(Manifest.permission.CAMERA)
            }

            Scaffold(
                bottomBar = {
                    NavigationBar {
                        NavigationBarItem(
                            icon = { Text("📝") },
                            label = { Text("Создать") },
                            selected = false,
                            onClick = { navController.navigate("gen") }
                        )
                        NavigationBarItem(
                            icon = { Text("📷") },
                            label = { Text("Сканер") },
                            selected = false,
                            onClick = { navController.navigate("scan") }
                        )
                    }
                }
            ) { padding ->
                NavHost(navController, "gen", Modifier.padding(padding)) {
                    composable("gen") { RecipeGenerationScreen() }
                    composable("scan") {
                        var scannedText by remember { mutableStateOf<String?>(null) }

                        Box {
                            RecipeScannerScreen(onTextScanned = { text ->
                                scannedText = text
                            })

                            scannedText?.let { rawData ->
                                val recipe = Recipe.fromQrString(rawData)

                                if (recipe != null) {
                                    RecipeScannerResultScreen(
                                        recipe = recipe,
                                        onReset = { scannedText = null }
                                    )
                                } else {
                                    GenericScannerResultScreen(
                                        text = rawData,
                                        onReset = { scannedText = null }
                                    )
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}