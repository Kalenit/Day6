package com.example.flowersmarket.viewmodel

import androidx.annotation.OpenForTesting
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.example.flowersmarket.model.FlowersResponseItem
import com.example.flowersmarket.repository.FlowerRepository
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.launch

class FlowersViewModel : ViewModel() {

    // 1 Access Repository object and extend viewmodel class
    // 2 Use livedata
    // 3 coroutines

    // TODO: HILT DI
    private val repository = FlowerRepository()

    // 3 states -> loading , success, error
    // success livedata
    private val _flowers = MutableLiveData<List<FlowersResponseItem>>() // overwite
    val flowers: LiveData<List<FlowersResponseItem>> = _flowers // readonly

    // loading
    private val _loading = MutableLiveData<Boolean>()
    val loading: LiveData<Boolean> = _loading

    //error
    private val _error= MutableLiveData<String>()
    val error: LiveData<String> = _error

    fun fetchFlowers(){
        viewModelScope.launch {
            _loading.value = true // progress dialog should be displayed
            repository.getFlowers()
                .onSuccess { flowers ->
                    _flowers.value = flowers  // get the response
                    _loading.value = false // dismiss the dialog
                }
                .onFailure{ exception ->
                    _error.value= exception.message
                    _loading.value = false
                }
         }
        }
}