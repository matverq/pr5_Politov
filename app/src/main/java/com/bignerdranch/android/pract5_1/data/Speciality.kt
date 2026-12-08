package com.bignerdranch.android.pract5_1.data

data class Specialty(
    val id: Int,
    val title: String,
    val description: String,
    val code: String,
    val duration: String,
    val qualification: String
)

object SpecialtyRepository {
    val specialtiesList = listOf(
        Specialty(
            id = 1,
            title = "Информационные системы и программирование",
            description = "Специалист по разработке, модификации и сопровождению информационных систем.",
            code = "09.02.07",
            duration = "3 года 10 месяцев",
            qualification = "Программист"
        ),
        Specialty(
            id = 2,
            title = "Сетевое и системное администрирование",
            description = "Специалист по настройке, обслуживанию сетей и обеспечению безопасности данных.",
            code = "09.02.06",
            duration = "3 года 10 месяцев",
            qualification = "Системный администратор"
        ),
        Specialty(
            id = 3,
            title = "Веб-разработка",
            description = "Создание и поддержка веб-сайтов, веб-приложений и интерфейсов.",
            code = "09.02.08",
            duration = "3 года 10 месяцев",
            qualification = "Веб-разработчик"
        )
    )

    fun getSpecialtyById(id: Int): Specialty? {
        return specialtiesList.find { it.id == id }
    }
}