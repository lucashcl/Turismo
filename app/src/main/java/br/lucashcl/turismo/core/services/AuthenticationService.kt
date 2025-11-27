package br.lucashcl.turismo.core.services

class AuthenticationService {
    private var _isLoggedIn = false
    private val users = mutableMapOf<String, String>(
        "teste@mail.com" to "password"
    )

    fun register(email: String, password: String) {
        if (users.containsKey(email)) {
            throw Exception("Usuário já existe")
        }

        if (password.length < 6) {
            throw Exception("Senha deve ter pelo menos 6 caracteres")
        }

        users[email] = password
    }

    fun login(email: String, password: String): Boolean {
        val storedPassword = users[email]
        if (storedPassword != null && storedPassword == password) {
            _isLoggedIn = true
            return true
        }
        return false
    }

    val isLoggedIn: Boolean
        get() = _isLoggedIn
}