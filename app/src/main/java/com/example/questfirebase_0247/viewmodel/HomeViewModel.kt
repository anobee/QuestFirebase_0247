package com.example.questfirebase_0247.viewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.questfirebase_0247.modeldata.Siswa
import com.example.questfirebase_0247.repositori.RepositorySiswa
import kotlinx.coroutines.launch
import java.io.IOException

sealed interface StatusUIHome {
    data class Success(val siswa: List<Siswa>) : StatusUIHome
    object Error : StatusUIHome
    object Loading : StatusUIHome
}

class HomeViewModel(private val repositorySiswa: RepositorySiswa) : ViewModel() {
    var statusUIHome: StatusUIHome by mutableStateOf(StatusUIHome.Loading)
        private set

    init {
        getSiswa()
    }

    fun getSiswa() {
        viewModelScope.launch {
            statusUIHome = StatusUIHome.Loading
            statusUIHome = try {
                StatusUIHome.Success(repositorySiswa.getDataSiswa())
            } catch (e: IOException) {
                StatusUIHome.Error
            } catch (e: Exception) {
                StatusUIHome.Error
            }
        }
    }
}
