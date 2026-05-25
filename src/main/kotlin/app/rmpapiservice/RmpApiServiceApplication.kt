package app.rmpapiservice

import org.springframework.boot.autoconfigure.SpringBootApplication
import org.springframework.boot.runApplication

@SpringBootApplication
class RmpApiServiceApplication

fun main(args: Array<String>) {
    runApplication<RmpApiServiceApplication>(*args)
}
