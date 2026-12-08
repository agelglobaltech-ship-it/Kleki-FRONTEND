package com.example.klexifrontend.network

import io.ktor.client.call.*
import io.ktor.client.request.*
import io.ktor.http.*
import kotlinx.serialization.Serializable
import kotlinx.coroutines.CancellationException

@Serializable
data class RegistroMenorRequest(
    val nombreMenor: String,
    val userMenor: String,
    val rangoId: Int,
    val nombreTutor: String,
    val userTutor: String,
    val correoTutor: String,
    val contrasena: String,
    val contrasenaTutor: String = ""
)

@Serializable
data class RegistroAdultoRequest(
    val nombreCompleto: String,
    val nombreUsuario: String,
    val correoElectronico: String,
    val rangoId: Int,
    val contrasena: String
)

@Serializable
data class LoginRequest(
    val nombreUsuario: String,
    val contrasena: String
)

@Serializable
data class AuthResponse(
    val exito: Boolean,
    val mensaje: String,
    val usuarioId: Int? = null,
    val rolId: Int? = null,
    val nombreCompleto: String? = null,
    val token: String? = null
)

object KlexiAuthService {

    private var tokenSesion: String? = null

    // INICIO DE SESION

    suspend fun login(
        usuario: String,
        contrasena: String
    ): AuthResponse {

        tokenSesion = null

        return try {

            val respuesta: AuthResponse =
                klexiHttpClient.post(
                    "${getBaseUrl()}/api/auth/login"
                ) {
                    contentType(ContentType.Application.Json)

                    setBody(
                        LoginRequest(
                            nombreUsuario = usuario,
                            contrasena = contrasena
                        )
                    )
                }.body()

            if (
                respuesta.exito &&
                !respuesta.token.isNullOrBlank()
            ) {
                tokenSesion = respuesta.token
                respuesta

            } else if (respuesta.exito) {

                AuthResponse(
                    false,
                    "No se recibió un token de sesión válido"
                )

            } else {
                respuesta
            }

        } catch (e: CancellationException) {
            throw e

        } catch (e: Exception) {

            AuthResponse(
                exito = false,
                mensaje = "No se pudo iniciar sesión"
            )
        }
    }

    // REGISTRO DE MENORES Y TUTORES
    // Deshabilitado temporalmente

    suspend fun registrarMenorConTutor(
        datos: RegistroMenorRequest
    ): AuthResponse {

        return AuthResponse(
            exito = false,
            mensaje = "Registro de menores no disponible temporalmente"
        )
    }

    // REGISTRO DE ADULTOS

    suspend fun registrarAdulto(
        datos: RegistroAdultoRequest
    ): AuthResponse {

        return try {

            klexiHttpClient.post(
                "${getBaseUrl()}/api/auth/registro-adulto"
            ) {
                contentType(ContentType.Application.Json)
                setBody(datos)
            }.body()

        } catch (e: CancellationException) {
            throw e

        } catch (e: Exception) {
            e.printStackTrace()
            AuthResponse(
                exito = false,
                mensaje = "Error real: ${e::class.simpleName} - ${e.message}"
            )
        }
    }

    // VALIDAR SESION JWT

    suspend fun verificarSesion(): AuthResponse {

        val token = tokenSesion ?: return AuthResponse(
            false,
            "No existe una sesión activa"
        )

        return try {

            val respuesta = klexiHttpClient.get(
                "${getBaseUrl()}/api/auth/me"
            ) {
                header(
                    HttpHeaders.Authorization,
                    "Bearer $token"
                )
            }

            if (respuesta.status == HttpStatusCode.Unauthorized) {

                if (tokenSesion == token) {
                    tokenSesion = null
                }

                AuthResponse(
                    false,
                    "Sesión expirada o no autorizada"
                )

            } else {

                respuesta.body<AuthResponse>()
            }

        } catch (e: CancellationException) {
            throw e

        } catch (e: Exception) {

            AuthResponse(
                false,
                "No se pudo verificar la sesión"
            )
        }
    }

    fun setToken(token: String?) {
        tokenSesion = token
    }

    // CONSULTAR TOKEN ACTUAL

    fun obtenerToken(): String? {
        return tokenSesion
    }

    // COMPROBAR SI EXISTE UN TOKEN

    fun tieneSesion(): Boolean {
        return !tokenSesion.isNullOrBlank()
    }

    // CERRAR SESION LOCAL

    fun logout() {
        tokenSesion = null
    }

    // REVOCAR TOKEN EN EL SERVIDOR

    suspend fun cerrarSesionRemota(
        token: String
    ): AuthResponse {

        return try {

            val respuesta = klexiHttpClient.post(
                "${getBaseUrl()}/api/auth/logout"
            ) {
                header(
                    HttpHeaders.Authorization,
                    "Bearer $token"
                )
            }

            when (respuesta.status) {

                HttpStatusCode.OK -> {

                    respuesta.body<AuthResponse>()

                }

                HttpStatusCode.Unauthorized -> {

                    AuthResponse(
                        exito = false,
                        mensaje = "El servidor rechazó la sesión"
                    )
                }

                else -> {

                    AuthResponse(
                        exito = false,
                        mensaje = "No se pudo confirmar la revocación del token"
                    )
                }
            }

        } catch (e: CancellationException) {
            throw e

        } catch (e: Exception) {

            AuthResponse(
                exito = false,
                mensaje = "Sesión local cerrada. No se pudo confirmar la revocación en el servidor"
            )
        }
    }
}
