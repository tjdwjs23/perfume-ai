package demo.kotlin.perfume.service


import com.google.genai.Client
import com.google.genai.types.Content
import com.google.genai.types.GenerateContentResponse
import com.google.genai.types.Part
import demo.kotlin.perfume.dto.PerfumeResponse
import org.springframework.beans.factory.annotation.Value
import org.springframework.stereotype.Service
import tools.jackson.module.kotlin.jacksonObjectMapper

@Service
class PerfumeService(
    @Value("\${gemini.api.key}") private val apiKey: String,
    @Value("\${gemini.model}") private val modelName: String
) {
    private val objectMapper = jacksonObjectMapper()

    // 1. Client 초기화
    private val client by lazy {
        Client.builder().apiKey(apiKey).build()
    }

    fun analyzePerfume(brand: String, product: String): PerfumeResponse {
        val promptText = """
            당신은 전문 향수 큐레이터입니다.
            브랜드 "$brand"의 제품 "$product"를 분석해주세요.
            
            다음 JSON 구조에 맞춰서 **반드시 유효한 JSON 문자열만** 반환하세요.
            마크다운(```json)이나 부가적인 설명은 절대 포함하지 마세요.
            
            응답 포맷 및 조건:
            {
              "brand": "$brand",
              "product": "$product",
              "priceRange": "한국 원화(KRW) 기준의 대략적인 가격대 (예: '200,000원 ~ 250,000원')",
              "mainAccords": ["메인 향조1(한글)", "메인 향조2(한글)", "메인 향조3(한글)"],
              "description": "이 향수의 향과 분위기를 매력적으로 묘사한 한국어 한 줄 설명 (반말 말고 존댓말 '해요'체 사용)"
            }
        """.trimIndent()

        val content = Content.builder()
            .role("user")
            .parts(listOf(Part.builder().text(promptText).build()))
            .build()

        val response: GenerateContentResponse = client.models.generateContent(
            modelName,
            content,
            null
        )

        // 4. 응답 텍스트 추출
        val responseText = response.text() ?: throw RuntimeException("No response from Gemini")

        return parseResponse(responseText)
    }

    private fun parseResponse(text: String): PerfumeResponse {
        val cleanJson = text.replace("```json", "").replace("```", "").trim()

        return try {
            objectMapper.readValue(cleanJson, PerfumeResponse::class.java)
        } catch (e: Exception) {
            // 디버깅을 위해 콘솔에 실패한 텍스트 출력
            println("JSON Parsing Error. Raw Text: $cleanJson")
            throw RuntimeException("Failed to parse Gemini response", e)
        }
    }
}