package com.example.ucp2pam.viewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import com.example.ucp2pam.modeldata.DataHewan
import com.example.ucp2pam.modeldata.DataStatus
import com.example.ucp2pam.repositori.RepositoryDataHewan

class EntryViewModel(private val repositoryDataHewan: RepositoryDataHewan) : ViewModel() {

    var uiStateHewan by mutableStateOf(UIStateHewan())
        private set

    // Semua field wajib diisi dan harga harus lebih dari 0
    private fun validasiInput(uiState: DetailHewan = uiStateHewan.detailHewan): Boolean {
        return with(uiState) {
            nama.isNotBlank() && jenis.isNotBlank() && tanggalLahir.isNotBlank() &&
                    (harga.toIntOrNull() ?: 0) > 0 && status.isNotBlank()
        }
    }

    fun updateUiState(detailHewan: DetailHewan) {
        uiStateHewan =
            UIStateHewan(detailHewan = detailHewan, isEntryValid = validasiInput(detailHewan))
    }

    // Menyimpan hewan baru ke API
    suspend fun addHewan() {
        if (validasiInput()) {
            try {
                repositoryDataHewan.postDataHewan(uiStateHewan.detailHewan.toDataHewan())
            } catch (e: Exception) {
                e.printStackTrace()
            }
        }
    }
}

data class UIStateHewan(
    val detailHewan: DetailHewan = DetailHewan(),
    val isEntryValid: Boolean = false
)

// Isi form, harga berupa String karena berasal dari TextField
data class DetailHewan(
    val id: Int = 0,
    val nama: String = "",
    val jenis: String = "",
    val tanggalLahir: String = "",
    val harga: String = "",
    val status: String = DataStatus.TERSEDIA
)

// Konversi isi form menjadi data API
fun DetailHewan.toDataHewan(): DataHewan = DataHewan(
    id = id,
    nama = nama.trim(),
    jenis = jenis.trim(),
    tanggalLahir = tanggalLahir.ifBlank { null },
    harga = harga.toIntOrNull() ?: 0,
    status = status
)

// Konversi data API menjadi UI state
fun DataHewan.toUiStateHewan(isEntryValid: Boolean = false): UIStateHewan = UIStateHewan(
    detailHewan = this.toDetailHewan(),
    isEntryValid = isEntryValid
)

// Konversi data API menjadi isi form
fun DataHewan.toDetailHewan(): DetailHewan = DetailHewan(
    id = id,
    nama = nama,
    jenis = jenis,
    tanggalLahir = tanggalLahir ?: "",
    harga = harga.toString(),
    status = status
)