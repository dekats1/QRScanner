package ru.bsuir.qrcontrolacces.utils

import android.content.Intent
import android.net.Uri
import android.util.Patterns
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import ru.bsuir.qrcontrolacces.Recipe


@Composable
fun RecipeScannerResultScreen(recipe: Recipe, onReset: () -> Unit) {
    Card(
        modifier = Modifier.fillMaxWidth().padding(16.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        elevation = CardDefaults.cardElevation(8.dp)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text("Данные рецепта", style = MaterialTheme.typography.titleLarge)
            HorizontalDivider(modifier = Modifier.padding(vertical = 8.dp))
            Text("Лекарство: ${recipe.medicine}")
            Text("Дозировка: ${recipe.dosage}")
            Text("Врач: ${recipe.doctor}")
            Text("Дата: ${recipe.date}")

            Button(onClick = onReset, modifier = Modifier.padding(top = 16.dp).align(Alignment.End)) {
                Text("Сканировать новый")
            }
        }
    }
}

@Composable
fun GenericScannerResultScreen(text: String, onReset: () -> Unit) {
    val context = LocalContext.current

    val isUrl = Patterns.WEB_URL.matcher(text).matches()

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.secondaryContainer),
        elevation = CardDefaults.cardElevation(8.dp)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text("QR-код распознан", style = MaterialTheme.typography.titleLarge)
            HorizontalDivider(modifier = Modifier.padding(vertical = 8.dp))

            Text("Содержимое:", style = MaterialTheme.typography.labelSmall)
            Text(
                text = text,
                style = MaterialTheme.typography.bodyLarge,
                modifier = Modifier.padding(vertical = 8.dp)
            )

            Row(
                modifier = Modifier.fillMaxWidth().padding(top = 16.dp),
                horizontalArrangement = Arrangement.End
            ) {

                if (isUrl) {
                    Button(
                        onClick = {
                            val intent = Intent(Intent.ACTION_VIEW, Uri.parse(if (text.startsWith("http")) text else "https://$text"))
                            context.startActivity(intent)
                        },
                        modifier = Modifier.padding(end = 8.dp),
                        colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.primary)
                    ) {
                        Text("🌐 Перейти")
                    }
                }

                OutlinedButton(onClick = onReset) {
                    Text("Закрыть")
                }
            }
        }
    }
}