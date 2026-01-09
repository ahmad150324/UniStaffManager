package com.fuuastisb.unistaffmanager.data.remote

//import androidx.camera.camera2.pipe.core.Log
import com.fuuastisb.unistaffmanager.data.remote.EmployeeApi
import okhttp3.MediaType.Companion.toMediaType
import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import android.util.Log
import okhttp3.MediaType.Companion.toMediaType



object RetrofitClient {

    private const val BASE_URL = "http://192.168.10.2:8080/"

//    val logging = HttpLoggingInterceptor().apply {
//        level = HttpLoggingInterceptor.Level.BODY
//    }

    val logging = HttpLoggingInterceptor { message ->
        Log.d("API_POST_DEBUG", message)
    }.apply {
        level = HttpLoggingInterceptor.Level.BODY
    }

    val client = OkHttpClient.Builder()
        .addInterceptor(logging)
        .build()

    val retrofit = Retrofit.Builder()
        .baseUrl(BASE_URL)
        .client(client)
        .addConverterFactory(GsonConverterFactory.create())
        .build()

    private val okHttpClient = OkHttpClient.Builder()
        .addInterceptor(logging)
        .build()



//    private val retrofit by lazy {
//        Retrofit.Builder()
//            .baseUrl(BASE_URL)
//            .client(okHttpClient)
//            .addConverterFactory(GsonConverterFactory.create())
//            .build()
//    }

    val authApi: AuthApi by lazy {
        retrofit.create(AuthApi::class.java)
    }

    val departmentApi: DepartmentApi by lazy {
        retrofit.create(DepartmentApi::class.java)
    }

    val designationApi: DesignationApi by lazy {
        retrofit.create(DesignationApi::class.java)
    }

    val employeeApi: EmployeeApi by lazy {
        retrofit.create(EmployeeApi::class.java)
    }
}

