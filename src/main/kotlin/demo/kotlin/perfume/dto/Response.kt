package demo.kotlin.perfume.dto

data class PerfumeResponse(
    val brand: String,
    val product: String,
    val priceRange: String, // 예: "300,000원 ~ 400,000원"
    val mainAccords: List<String>, // 예: ["Woody", "Powdery", "Leather"]
    val description: String // 짧은 한 줄 설명
)