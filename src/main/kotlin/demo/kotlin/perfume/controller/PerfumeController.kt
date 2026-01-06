package demo.kotlin.perfume.controller

import demo.kotlin.perfume.dto.PerfumeResponse
import demo.kotlin.perfume.service.PerfumeService
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RequestParam
import org.springframework.web.bind.annotation.RestController

@RestController
@RequestMapping("/api/perfume")
class PerfumeController(
    private val perfumeService: PerfumeService
) {

    // 사용법: GET /api/perfume/analyze?brand=Le Labo&product=Santal 33
    @GetMapping("/analyze")
    fun analyze(
        @RequestParam brand: String,
        @RequestParam product: String
    ): PerfumeResponse {
        return perfumeService.analyzePerfume(brand, product)
    }
}