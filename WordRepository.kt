package com.lexigate.app

data class Word(
    val english: String,
    val persian: String,
    val example: String,
    val options: List<String>,
    val correctIndex: Int
)

object WordRepository {
    const val BOOK_TOTAL = 504

    private fun w(en: String, fa: String, ex: String, index: Int, vararg wrong: String): Word {
        val options = wrong.toMutableList().apply { add(index, fa) }
        return Word(en, fa, ex, options, index)
    }

    // Lesson 1. Add later lessons to this list.
    val words = listOf(
        w("abandon", "ترک کردن", "They had to abandon the car.", 1, "پذیرفتن", "ساختن", "پیدا کردن"),
        w("keen", "تیز، مشتاق", "Owls have keen eyesight.", 0, "کند، بی‌حال", "آرام", "سنگین"),
        w("jealous", "حسود", "He was jealous of his friend.", 2, "سخاوتمند", "خجالتی", "شجاع"),
        w("tact", "درایت، نزاکت", "She handled it with tact.", 3, "خشم", "تنبلی", "ثروت"),
        w("oath", "سوگند", "The witness took an oath.", 1, "شکایت", "هدیه", "سفر"),
        w("vacant", "خالی", "The house is vacant.", 0, "شلوغ", "گران", "قدیمی"),
        w("hardship", "سختی، مشقت", "They faced great hardship.", 2, "آسایش", "جشن", "شانس"),
        w("gallant", "دلیر، جوانمرد", "A gallant man saved the child.", 3, "ترسو", "خسیس", "بی‌ادب"),
        w("data", "داده‌ها، اطلاعات", "The data supports the plan.", 0, "حدس‌ها", "ابزارها", "قوانین"),
        w("unaccustomed", "ناآشنا، عادت‌نکرده", "I am unaccustomed to cold weather.", 1, "ماهر", "علاقه‌مند", "وابسته"),
        w("bachelor", "مرد مجرد", "My uncle is still a bachelor.", 2, "داماد", "پدربزرگ", "همسایه"),
        w("qualify", "واجد شرایط شدن", "She will qualify for the job.", 3, "استعفا دادن", "رد کردن", "شکایت کردن")
    )
}
