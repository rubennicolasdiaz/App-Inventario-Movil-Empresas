package com.rubennicolas.inventariomovil.api

import com.rubennicolas.inventariomovil.api.responses.DownloadFileResponseArticulo
import com.rubennicolas.inventariomovil.api.responses.DownloadFileResponseCBarras
import com.rubennicolas.inventariomovil.api.responses.DownloadFileResponsePartidasNSerie
import com.rubennicolas.inventariomovil.api.responses.LoginResponse
import okhttp3.MultipartBody
import okhttp3.ResponseBody
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.Multipart
import retrofit2.http.POST
import retrofit2.http.Part
import retrofit2.http.Query

interface ApiService {

    //LOGIN EN API PARA RECIBIR TOKEN JWT
    @POST("/login")
    suspend fun loginApi(@Body loginApi: LoginApi): Response<LoginResponse>

    //SUBIR UN SÓLO FICHERO:
    @Multipart
    @POST("/upload")
    suspend fun uploadFile(@Part file: MultipartBody.Part): Response<ResponseBody>

    //DESCARGAR FICHERO ARTICULOS
    @POST("/download")
    suspend fun downloadFileArticulos(@Query("nombreFichero") nombreFichero: String): Response<DownloadFileResponseArticulo>

    //DESCARGAR FICHERO CBARRAS
    @POST("/download")
    suspend fun downloadFileCBarras(@Query("nombreFichero") nombreFichero: String): Response<DownloadFileResponseCBarras>

    //DESCARGAR FICHERO PARTIDAS Y NÚMEROS SERIE
    @POST("/download")
    suspend fun downloadFilePartidas(@Query("nombreFichero") nombreFichero: String): Response<DownloadFileResponsePartidasNSerie>
}