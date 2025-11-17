package com.example.app_moviles

import retrofit2.http.GET


interface DeviceService {
    @GET(Const.OBJECT_PATH)
    suspend fun getAllDevices(): List<Device>
}