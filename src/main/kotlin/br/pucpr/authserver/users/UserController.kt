package br.pucpr.authserver.users

import org.springframework.http.HttpStatus
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.DeleteMapping
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.PathVariable
import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.RequestBody
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RequestParam
import org.springframework.web.bind.annotation.RestController

@RestController
@RequestMapping("/users")
class UserController(val service: UserService) {

    @GetMapping
    fun list(
        @RequestParam(
            required = false,
            defaultValue = "ASC"
        )
        sortDir: String
    ): ResponseEntity<Any> {

        val valid = sortDir.equals("ASC", ignoreCase = true) ||
                sortDir.equals("DESC", ignoreCase = true)

        if (!valid) {
            return ResponseEntity
                .status(HttpStatus.BAD_REQUEST)
                .body("sortDir deve ser ASC ou DESC")
        }

        return ResponseEntity.ok(
            service.findAll(sortDir)
        )
    }

    @PostMapping
    fun insert(
        @RequestBody user: User
    ): ResponseEntity<User> {
        val created = service.insert(user)

        return ResponseEntity
            .status(HttpStatus.CREATED)
            .body(created)
    }

    @GetMapping("/{id}")
    fun getById(@PathVariable id: Long) =
        service.findByIdOrNull(id)
            ?.let { ResponseEntity.ok(it) }
            ?: ResponseEntity.notFound().build()

    @DeleteMapping("/{id}")
    fun delete(@PathVariable id: Long): ResponseEntity<Void> {
        return if (service.deleteById(id)) {
            ResponseEntity.ok().build()
        } else {
            ResponseEntity.notFound().build()
        }
    }
}