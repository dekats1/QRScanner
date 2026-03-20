package ru.bsuir.qrcontrolacces

data class Recipe(
    val medicine: String,
    val dosage: String,
    val doctor: String,
    val date: String
) {
    fun toQrString() = "$medicine|$dosage|$doctor|$date"

    companion object {
        fun fromQrString(qrString: String): Recipe? {
            val parts = qrString.split("|")
            return if (parts.size == 4) {
                Recipe(parts[0], parts[1], parts[2], parts[3])
            } else null
        }
    }
}