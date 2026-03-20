package ru.bsuir.qrcontrolacces.ui

import android.graphics.Bitmap

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.asImageBitmap
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import com.google.zxing.BarcodeFormat
import com.google.zxing.qrcode.QRCodeWriter
import ru.bsuir.qrcontrolacces.Recipe
import ru.bsuir.qrcontrolacces.ImageUtils
import java.nio.file.WatchEvent

@Composable
fun RecipeGenerationScreen() {
    val context = LocalContext.current
    var medicine by rememberSaveable() { mutableStateOf("") }
    var dosage by rememberSaveable() { mutableStateOf("") }
    var doctor by rememberSaveable() { mutableStateOf("") }
    var date by rememberSaveable() { mutableStateOf("") }
    var qrBitmap by rememberSaveable() { mutableStateOf<Bitmap?>(null) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
            .verticalScroll(rememberScrollState()),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text("Генерация рецепта", style = MaterialTheme.typography.headlineSmall)

        OutlinedTextField(value = medicine, onValueChange = { medicine = it }, label = { Text("Лекарство") }, modifier = Modifier.fillMaxWidth())
        OutlinedTextField(value = dosage, onValueChange = { dosage = it }, label = { Text("Дозировка") }, modifier = Modifier.fillMaxWidth())
        OutlinedTextField(value = doctor, onValueChange = { doctor = it }, label = { Text("Врач") }, modifier = Modifier.fillMaxWidth())
        OutlinedTextField(value = date, onValueChange = { date = it }, label = { Text("Дата") }, modifier = Modifier.fillMaxWidth())

        Button(
            onClick = {
                if (medicine.isNotEmpty()) {
                    val recipe = Recipe(medicine, dosage, doctor, date)
                    qrBitmap = generateQrCode(recipe.toQrString())
                }
            },
            modifier = Modifier.padding(top = 16.dp)
        ) {
            Text("Создать QR-код")
        }

        qrBitmap?.let { bitmap ->
            Spacer(modifier = Modifier.height(16.dp))
            Image(bitmap = bitmap.asImageBitmap(), contentDescription = null, modifier = Modifier.size(200.dp))

            Button(
                onClick = { ImageUtils.saveToGallery(context, bitmap) },
                modifier = Modifier.padding(top = 8.dp)
            ) {
                Text("Сохранить в галерею")
            }
        }
    }
}

private fun generateQrCode(content: String): Bitmap {
    val size = 512
    val hints = HashMap<com.google.zxing.EncodeHintType, Any>()
    hints[com.google.zxing.EncodeHintType.CHARACTER_SET] = "UTF-8"

    val bitMatrix = QRCodeWriter().encode(content, BarcodeFormat.QR_CODE, size, size, hints)
    val bitmap = Bitmap.createBitmap(size, size, Bitmap.Config.RGB_565)
    for (x in 0 until size) {
        for (y in 0 until size) {
            bitmap.setPixel(x, y, if (bitMatrix[x, y]) android.graphics.Color.BLACK else android.graphics.Color.WHITE)
        }
    }
    return bitmap
}