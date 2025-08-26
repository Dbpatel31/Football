package com.example.football.presentation.home

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.football.data.mapper.toEntity
import com.example.football.data.model.Data
import com.example.football.domain.usecase.PlayerGetUseCase
import com.example.football.domain.usecase.PlayerInsertUseCase
import com.example.football.domain.usecase.PlayerUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.stateIn
import javax.inject.Inject

@HiltViewModel
class HomeViewModel @Inject constructor(
 private val playerusecase: PlayerUseCase,
 private val playerInsertUseCase: PlayerInsertUseCase,
 private val playerGetUseCase: PlayerGetUseCase
):ViewModel() {

    private val _datas=MutableLiveData<List<Data>>()
    val data : LiveData<List<Data>>get() = _datas


    val playersFromDB = playerGetUseCase().stateIn(
        viewModelScope,
        SharingStarted.Lazily,
        emptyList()
    )

    suspend fun fecthPlayers(){
        try{
         val result= playerusecase()
            _datas.postValue(result)

            val entities = result.map { it.toEntity() }
            playerInsertUseCase(entities)
        }
        catch (e:Exception){
            e.printStackTrace()
            _datas.postValue(emptyList())
        }
    }



}