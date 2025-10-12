package sc.artificial.chat.application

import org.springframework.boot.autoconfigure.SpringBootApplication
import org.springframework.boot.runApplication

@SpringBootApplication(
    scanBasePackages = [
        "sc.artificial.chat.application"
    ]
)
class ChatApplication

fun main(args: Array<String>) {
    runApplication<ChatApplication>(*args)
}