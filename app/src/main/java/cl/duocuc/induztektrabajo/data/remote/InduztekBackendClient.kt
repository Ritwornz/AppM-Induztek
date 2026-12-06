package cl.duocuc.induztektrabajo.data.remote

import okhttp3.MultipartBody
import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import retrofit2.Response
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.Multipart
import retrofit2.http.POST
import retrofit2.http.Part
import retrofit2.http.Path
import java.util.concurrent.TimeUnit

data class SolicitarRecuperacionRequest(
    val email: String
)

data class ConfirmarRecuperacionRequest(
    val email: String,
    val codigo: String,
    val nuevaPassword: String
)

interface InduztekBackendApiService {

    @GET("api/protocolos")
    suspend fun obtenerProtocolos(): Response<List<ProtocoloRemotoDto>>

    @GET("api/mediciones/protocolo/{numero}")
    suspend fun obtenerMedicionesPorProtocolo(
        @Path("numero") numero: String
    ): Response<List<MedicionRemotaDto>>

    @GET("api/usuarios")
    suspend fun obtenerUsuarios(): Response<List<UsuarioRemotoDto>>

    @POST("api/usuarios")
    suspend fun crearUsuario(
        @Body request: CrearUsuarioRemotoRequest
    ): Response<UsuarioRemotoDto>

    @POST("api/protocolos")
    suspend fun crearProtocolo(
        @Body protocolo: ProtocoloRemotoDto
    ): Response<ProtocoloRemotoDto>

    @POST("api/mediciones")
    suspend fun crearMedicion(
        @Body medicion: MedicionRemotaDto
    ): Response<MedicionRemotaDto>

    @POST("api/usuarios/recuperar-clave/solicitar")
    suspend fun solicitarRecuperacion(
        @Body request: SolicitarRecuperacionRequest
    ): Response<Unit>

    @POST("api/usuarios/recuperar-clave/confirmar")
    suspend fun confirmarRecuperacion(
        @Body request: ConfirmarRecuperacionRequest
    ): Response<Unit>

    @Multipart
    @POST("api/usuarios/{id}/foto")
    suspend fun subirFotoPerfil(
        @Path("id") id: Long,
        @Part foto: MultipartBody.Part
    ): Response<UsuarioRemotoDto>
}

object InduztekBackendClient {
    private const val BASE_URL = "http://10.210.60.153:8081/"

    private val logging = HttpLoggingInterceptor().apply {
        level = HttpLoggingInterceptor.Level.BODY
    }

    private val okHttpClient = OkHttpClient.Builder()
        .addInterceptor(logging)
        .connectTimeout(5, TimeUnit.SECONDS)
        .readTimeout(10, TimeUnit.SECONDS)
        .build()

    val servicio: InduztekBackendApiService by lazy {
        Retrofit.Builder()
            .baseUrl(BASE_URL)
            .client(okHttpClient)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
            .create(InduztekBackendApiService::class.java)
    }
}
