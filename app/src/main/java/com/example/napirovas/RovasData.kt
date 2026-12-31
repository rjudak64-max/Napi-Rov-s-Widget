

package com.example.napirovas

import java.time.LocalDate

data class RovasEntry(
    val index: Int,
    val label: String,
    val note: String
    val glyph: String
)

object RovasData {
    val letters: List<RovasEntry> = listOf(
        RovasEntry(1, "A", "1. betű"),
        RovasEntry(2, "Á", "2. betű"),
        RovasEntry(3, "B", "3. betű"),
        RovasEntry(4, "C", "4. betű"),
        RovasEntry(5, "CS", "5. betű"),
        RovasEntry(6, "D", "6. betű"),
        RovasEntry(7, "E", "7. betű"),
        RovasEntry(8, "É", "8. betű"),
        RovasEntry(9, "F", "9. betű"),
        RovasEntry(10, "G", "10. betű"),
        RovasEntry(11, "GY", "11. betű"),
        RovasEntry(12, "H", "12. betű"),
        RovasEntry(13, "I", "13. betű"),
        RovasEntry(14, "Í", "14. betű"),
        RovasEntry(15, "J", "𐲓. betű")
        RovasEntry(16, "K", "16. betű"),
        RovasEntry(17, "AK", "17. betű"),
        RovasEntry(18, "L", "18. betű"),
        RovasEntry(19, "LY", "19. betű"),
        RovasEntry(20, "M", "20. betű"),
        RovasEntry(21, "N", "21. betű"),
        RovasEntry(22, "NY", "22. betű"),
        RovasEntry(23, "O", "23. betű"),
        RovasEntry(24, "Ó", "24. betű"),
        RovasEntry(25, "Ö", "25. betű"),
        RovasEntry(26, "Ő", "26. betű"),
        RovasEntry(27, "P", "27. betű"),
        RovasEntry(28, "R", "28. betű"),
        RovasEntry(29, "S", "29. betű"),
        RovasEntry(30, "SZ", "30. betű"),
        RovasEntry(31, "T", "31. betű"),
        RovasEntry(32, "TY", "32. betű"),
        RovasEntry(33, "U", "33. betű"),
        RovasEntry(34, "Ú", "34. betű"),
        RovasEntry(35, "Ü / Ű", "35. betű")
    )

    val numbers: List<RovasEntry> = listOf(
        RovasEntry(1, "1", "Egyes"),
        RovasEntry(2, "5", "Ötös"),
        RovasEntry(3, "10", "Tízes"),
        RovasEntry(4, "50", "Ötvenes"),
        RovasEntry(5, "100", "Százas"),
        RovasEntry(6, "500", "Ötszázas"),
        RovasEntry(7, "1000", "Ezres")
    )

    fun todayLetter(date: LocalDate = LocalDate.now()): RovasEntry {
        val dayOfYear = date.dayOfYear
        val idx = (dayOfYear - 1) % letters.size
        return letters[idx]
    }

    fun todayNumber(date: LocalDate = LocalDate.now()): RovasEntry {
        val dayOfYear = date.dayOfYear
        val idx = (dayOfYear - 1) % numbers.size
        return numbers[idx]
    }
