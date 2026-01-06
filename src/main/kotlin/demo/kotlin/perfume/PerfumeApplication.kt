package demo.kotlin.perfume

import org.springframework.boot.autoconfigure.SpringBootApplication
import org.springframework.boot.runApplication

@SpringBootApplication
class PerfumeApplication

fun main(args: Array<String>) {
    runApplication<PerfumeApplication>(*args)
}
