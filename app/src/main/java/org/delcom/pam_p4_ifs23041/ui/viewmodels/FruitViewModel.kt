package org.delcom.pam_p4_ifs23041.ui.viewmodels

import androidx.annotation.Keep
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import okhttp3.MultipartBody
import okhttp3.RequestBody
import org.delcom.pam_p4_ifs23041.network.fruits.data.ResponseFruitData
import org.delcom.pam_p4_ifs23041.network.fruits.data.ResponseProfile
import org.delcom.pam_p4_ifs23041.network.fruits.service.IFruitRepository
import javax.inject.Inject

sealed interface ProfileUIState {
    data class Success(val data: ResponseProfile) : ProfileUIState
    data class Error(val message: String) : ProfileUIState
    object Loading : ProfileUIState
}

sealed interface FruitsUIState {
    data class Success(val data: List<ResponseFruitData>) : FruitsUIState
    data class Error(val message: String) : FruitsUIState
    object Loading : FruitsUIState
}

sealed interface FruitUIState {
    data class Success(val data: ResponseFruitData) : FruitUIState
    data class Error(val message: String) : FruitUIState
    object Loading : FruitUIState
}

sealed interface FruitActionUIState {
    data class Success(val message: String) : FruitActionUIState
    data class Error(val message: String) : FruitActionUIState
    object Loading : FruitActionUIState
}

data class UIStateFruit(
    val profile: ProfileUIState = ProfileUIState.Loading,
    val Fruits: FruitsUIState = FruitsUIState.Loading,
    var fruit: FruitUIState = FruitUIState.Loading,
    var fruitAction: FruitActionUIState = FruitActionUIState.Loading
)

@HiltViewModel
@Keep
class FruitViewModel @Inject constructor(
    private val repository: IFruitRepository,
) : ViewModel() {
    private val _uiState = MutableStateFlow(UIStateFruit())
    val uiState = _uiState.asStateFlow()

    fun getProfile() {
        viewModelScope.launch {
            _uiState.update {
                it.copy(
                    profile = ProfileUIState.Loading
                )
            }
            _uiState.update { it ->
                val tmpState = runCatching {
                    repository.getProfile()
                }.fold(
                    onSuccess = {
                        if (it.status == "success") {
                            ProfileUIState.Success(it.data!!)
                        } else {
                            ProfileUIState.Error(it.message)
                        }
                    },
                    onFailure = {
                        ProfileUIState.Error(it.message ?: "Unknown error")
                    }
                )

                it.copy(
                    profile = tmpState
                )
            }
        }
    }

    fun getAllFruits(search: String? = null) {
        viewModelScope.launch {
            _uiState.update {
                it.copy(
                    Fruits = FruitsUIState.Loading
                )
            }
            _uiState.update { it ->
                val tmpState = runCatching {
                    repository.getAllFruits(search)
                }.fold(
                    onSuccess = {
                        if (it.status == "success") {
                            FruitsUIState.Success(it.data!!.fruits)
                        } else {
                            FruitsUIState.Error(it.message)
                        }
                    },
                    onFailure = {
                        FruitsUIState.Error(it.message ?: "Unknown error")
                    }
                )

                it.copy(
                    Fruits = tmpState
                )
            }
        }
    }

    fun postFruit(
        nama: RequestBody,
        nama_latin: RequestBody,
        deskripsi: RequestBody,
        warna: RequestBody,
        musim_panen: RequestBody,
        file: MultipartBody.Part
    ) {
        viewModelScope.launch {
            _uiState.update {
                it.copy(
                    fruitAction = FruitActionUIState.Loading
                )
            }
            _uiState.update { it ->
                val tmpState = runCatching {
                    repository.postFruit(
                        nama = nama,
                        nama_latin = nama_latin,
                        deskripsi = deskripsi,
                        warna = warna,
                        musim_panen = musim_panen,
                        file = file
                    )
                }.fold(
                    onSuccess = {
                        if (it.status == "success") {
                            FruitActionUIState.Success(it.data!!.fruitId)
                        } else {
                            FruitActionUIState.Error(it.message)
                        }
                    },
                    onFailure = {
                        FruitActionUIState.Error(it.message ?: "Unknown error")
                    }
                )

                it.copy(
                    fruitAction = tmpState
                )
            }
        }
    }

    fun getFruitById(fruitId: String) {
        viewModelScope.launch {
            _uiState.update {
                it.copy(
                    fruit = FruitUIState.Loading
                )
            }
            _uiState.update { it ->
                val tmpState = runCatching {
                    repository.getFruitById(fruitId)
                }.fold(
                    onSuccess = {
                        if (it.status == "success") {
                            FruitUIState.Success(it.data!!.fruit)
                        } else {
                            FruitUIState.Error(it.message)
                        }
                    },
                    onFailure = {
                        FruitUIState.Error(it.message ?: "Unknown error")
                    }
                )

                it.copy(
                    fruit = tmpState
                )
            }
        }
    }

    fun putFruit(
        fruitId: String,
        nama: RequestBody,
        nama_latin: RequestBody,
        deskripsi: RequestBody,
        warna: RequestBody,
        musim_panen: RequestBody,
        file: MultipartBody.Part?
    ) {
        viewModelScope.launch {
            _uiState.update {
                it.copy(
                    fruitAction = FruitActionUIState.Loading
                )
            }
            _uiState.update { it ->
                val tmpState = runCatching {
                    repository.putFruit(
                        fruitId = fruitId,
                        nama = nama,
                        nama_latin = nama_latin,
                        deskripsi = deskripsi,
                        warna = warna,
                        musim_panen = musim_panen,
                        file = file
                    )
                }.fold(
                    onSuccess = {
                        if (it.status == "success") {
                            FruitActionUIState.Success(it.message)
                        } else {
                            FruitActionUIState.Error(it.message)
                        }
                    },
                    onFailure = {
                        FruitActionUIState.Error(it.message ?: "Unknown error")
                    }
                )

                it.copy(
                    fruitAction = tmpState
                )
            }
        }
    }

    fun deleteFruit(fruitId: String) {
        viewModelScope.launch {
            _uiState.update {
                it.copy(
                    fruitAction = FruitActionUIState.Loading
                )
            }
            _uiState.update { it ->
                val tmpState = runCatching {
                    repository.deleteFruit(
                        fruitId = fruitId
                    )
                }.fold(
                    onSuccess = {
                        if (it.status == "success") {
                            FruitActionUIState.Success(it.message)
                        } else {
                            FruitActionUIState.Error(it.message)
                        }
                    },
                    onFailure = {
                        FruitActionUIState.Error(it.message ?: "Unknown error")
                    }
                )

                it.copy(
                    fruitAction = tmpState
                )
            }
        }
    }
}