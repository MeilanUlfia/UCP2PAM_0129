package com.example.ucp2pam.viewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.ucp2pam.repositori.RepositoryDataHewan
import com.example.ucp2pam.uicontroller.route.DestinasiEdit
import kotlinx.coroutines.launch

class EditViewModel(
    savedStateHandle: SavedStateHandle,
    private val repositoryDataHewan: RepositoryDataHewan
) : ViewModel() {

    var uiStateHewan by mutableStateOf(UIStateHewan())
        private set

    // Id hewan yang dikirim lewat route
    private val idHewan: Int = checkNotNull(savedStateHandle[DestinasiEdit.itemIdArg])

    // Mengisi form dengan data lama
    init {
        viewModelScope.launch {
            try {
                uiStateHewan = repositoryDataHewan.getSatuHewan(idHewan)
                    .toUiStateHewan(isEntryValid = true)
            } catch (e: Exception) {
                e.printStackTrace()
            }
        }
    }

    fun updateUiState(detailHewan: DetailHewan) {
        uiStateHewan =
            UIStateHewan(detailHewan = detailHewan, isEntryValid = validasiInput(detailHewan))
    }

    private fun validasiInput(uiState: DetailHewan = uiStateHewan.detailHewan): Boolean {
        return with(uiState) {
            nama.isNotBlank() && jenis.isNotBlank() && tanggalLahir.isNotBlank() &&
                    (harga.toIntOrNull() ?: 0) > 0 && status.isNotBlank()
        }
    }

    // Menyimpan perubahan ke API
    suspend fun editSatuHewan() {
        if (validasiInput(uiStateHewan.detailHewan)) {
            try {
                repositoryDataHewan.editSatuHewan(
                    idHewan,
                    uiStateHewan.detailHewan.toDataHewan()
                )
            } catch (e: Exception) {
                e.printStackTrace()
            }
        }
    }
}