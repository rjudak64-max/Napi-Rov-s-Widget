

package com.example.napirovas

import java.time.LocalDate

data class RovasEntry(
    val index: Int,
    val label: String,
    val note: String,
    val glyph: String = ""
)

object RovasData {
    val letters: List<RovasEntry> = listOf(
        RovasEntry(1, "A", "1. betű", "𐲀"),
        RovasEntry(2, "Á", "2. betű", "𐲁"),
        RovasEntry(3, "B", "3. betű", "𐲂"),
        RovasEntry(4, "C", "4. betű", "𐲄"),
        RovasEntry(5, "CS", "5. betű", "𐲅"),
        RovasEntry(6, "D", "6. betű", "𐲆"),
        RovasEntry(7, "E", "7. betű", "𐲈"),
        RovasEntry(8, "É", "8. betű", "𐲉"),
        RovasEntry(9, "F", "9. betű", "𐲋"),
        RovasEntry(10, "G", "10. betű", "𐲌"),
        RovasEntry(11, "GY", "11. betű", "𐲍"),
        RovasEntry(12, "H", "12. betű", "𐲎"),
        RovasEntry(13, "I", "13. betű", "𐲏"),
        RovasEntry(14, "Í", "14. betű", "𐲐"),
        RovasEntry(15, "J", "15. betű", "𐲓"),
        RovasEntry(16, "K", "16. betű", "𐲒"),
        RovasEntry(17, "AK", "17. betű", "𐲔"),
        RovasEntry(18, "L", "18. betű", "𐲖"),
        RovasEntry(19, "LY", "19. betű", "𐲗"),
        RovasEntry(20, "M", "20. betű", "𐲘"),
        RovasEntry(21, "N", "21. betű", "𐲙"),
        RovasEntry(22, "NY", "22. betű", "𐲚"),
        RovasEntry(23, "O", "23. betű", "𐲛"),
        RovasEntry(24, "Ó", "24. betű", "𐲜"),
        RovasEntry(25, "Ö", "25. betű", "𐲝"),
        RovasEntry(26, "Ő", "26. betű", "𐲞"),
        RovasEntry(27, "P", "27. betű", "𐲟"),
        RovasEntry(28, "R", "28. betű", "𐲢"),
        RovasEntry(29, "S", "29. betű", "𐲤"),
        RovasEntry(30, "SZ", "30. betű", "𐲥"),
        RovasEntry(31, "T", "31. betű", "𐲦"),
        RovasEntry(32, "TY", "32. betű", "𐲧"),
        RovasEntry(33, "U", "33. betű", "𐲨"),
        RovasEntry(34, "Ú", "34. betű", "𐲩"),
        RovasEntry(35, "Ü / Ű", "35. betű", "𐲪")
    )

    val numbers: List<RovasEntry> = listOf(
        RovasEntry(1, "1", "Egyes", "𐲫"),
        RovasEntry(2, "5", "Ötös", "𐲬"),
        RovasEntry(3, "10", "Tízes", "𐲭"),
        RovasEntry(4, "50", "Ötvenes", "𐲮"),
        RovasEntry(5, "100", "Százas", "𐲯"),
        RovasEntry(6, "500", "Ötszázas", "𐲰"),
        RovasEntry(7, "1000", "Ezres", "𐲱")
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
}
