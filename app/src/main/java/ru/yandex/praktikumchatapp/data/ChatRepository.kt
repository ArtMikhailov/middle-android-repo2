package ru.yandex.praktikumchatapp.data

import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.retryWhen

class ChatRepository(
    private val api: ChatApi = ChatApi()
) {

    companion object {
        private const val INITIAL_RETRY_DELAY = 250L
        private const val DELAY_FACTOR = 2
        private const val MAX_RETRY_ATTEMPTS = 3
    }

    fun getReplyMessage(): Flow<String> {
        var currentDelay = INITIAL_RETRY_DELAY
        return api.getReply()
            .retryWhen { cause, attempt ->
                if (attempt < MAX_RETRY_ATTEMPTS) {
                    delay(currentDelay)
                    currentDelay *= DELAY_FACTOR
                    true
                } else {
                    false
                }
            }
    }
}