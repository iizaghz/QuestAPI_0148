package com.example.mydatasiswa.repositori

import com.example.mydatasiswa.apiservice.ServiceApiSiswa
import com.example.mydatasiswa.modeldata.DataSiswa
import java.io.IOException
import retrofit2.Response

interface RepositoryDataSiswa {
    suspend fun getDataSiswa(): List<DataSiswa>
    suspend fun postDataSiswa(dataSiswa: DataSiswa): Response<Void>
    suspend fun getSatuSiswa(id: Int): DataSiswa
    suspend fun editSatuSiswa(id: Int, dataSiswa: DataSiswa): Response<Void>
    suspend fun hapusSatuSiswa(id: Int): Response<Void>
}

class JaringanRepositoryDataSiswa(
    private val serviceApiSiswa: ServiceApiSiswa
) : RepositoryDataSiswa {

    override suspend fun getDataSiswa(): List<DataSiswa> =
        serviceApiSiswa.getSiswa()

    override suspend fun postDataSiswa(dataSiswa: DataSiswa): Response<Void> =
        serviceApiSiswa.postSiswa(dataSiswa)

    override suspend fun getSatuSiswa(id: Int): DataSiswa =
        getDataSiswa().firstOrNull { siswa -> siswa.id == id }
            ?: throw IOException("Siswa dengan ID $id tidak ditemukan")

    override suspend fun editSatuSiswa(
        id: Int,
        dataSiswa: DataSiswa
    ): Response<Void> =
        serviceApiSiswa.editSatuSiswa(id, dataSiswa)

    override suspend fun hapusSatuSiswa(id: Int): Response<Void> =
        serviceApiSiswa.hapusSatuSiswa(id)
}