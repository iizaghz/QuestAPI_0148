package com.example.mydatasiswa.uicontroller.viewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.mydatasiswa.modeldata.DataSiswa
import com.example.mydatasiswa.repositori.RepositoryDataSiswa
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.launch

sealed interface StatusUiSiswa {
    data class Success(val siswa: List<DataSiswa>) : StatusUiSiswa
    data class Error(val message: String = "Gagal memuat data siswa") : StatusUiSiswa
    object Loading : StatusUiSiswa
}

class HomeViewModel(
    private val repositoryDataSiswa: RepositoryDataSiswa
) : ViewModel() {

    var listSiswa: StatusUiSiswa by mutableStateOf(StatusUiSiswa.Loading)
        private set

    init {
        loadSiswa()
    }

    fun loadSiswa() {
        viewModelScope.launch {
            listSiswa = StatusUiSiswa.Loading

            listSiswa = try {
                StatusUiSiswa.Success(repositoryDataSiswa.getDataSiswa())
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                StatusUiSiswa.Error(e.localizedMessage ?: "Gagal memuat data siswa")
            }
        }
    }

    fun deleteSiswa(id: Int) {
        viewModelScope.launch {
            try {
                val response = repositoryDataSiswa.hapusSatuSiswa(id)

                if (response.isSuccessful) {
                    loadSiswa()
                } else {
                    println("Gagal menghapus data siswa: HTTP ${response.code()}")
                }
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                println("Gagal menghapus data siswa: ${e.localizedMessage}")
            }
        }
    }
}