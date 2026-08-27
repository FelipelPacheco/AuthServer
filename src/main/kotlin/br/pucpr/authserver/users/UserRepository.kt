package br.pucpr.authserver.users

import org.springframework.stereotype.Component

@Component
class UserRepository {
    private val users = mutableMapOf<Long, User>()

    fun save(user: User): User {
        if (user.id == null) {
            user.id = (users.keys.maxOrNull() ?: 0) + 1
        }

        users[user.id!!] = user
        return user
    }

    fun findAll(sortDir: String = "ASC"): List<User> {
        val users = this.users.values.sortedBy { it.name }

        return if (sortDir.equals("DESC", ignoreCase = true)) {
            users.reversed()
        } else {
            users
        }
    }

    fun findByIdOrNull(id: Long) = users[id]

    fun deleteById(id: Long): Boolean {
        return users.remove(id) != null
    }
}