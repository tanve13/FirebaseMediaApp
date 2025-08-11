package com.tanveer.firebasemediaapp.viewModel

import android.content.Context
import android.net.Uri
import android.util.Log
import android.widget.Toast
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.tanveer.firebasemediaapp.repository.MediaRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class MediaViewModel : ViewModel() {
    private val _imageUri = MutableStateFlow<Uri?>(null)
    val imageUri: StateFlow<Uri?> = _imageUri
    private val _date = MutableStateFlow("")
    val date: StateFlow<String> = _date
    private val _time = MutableStateFlow("")
    val time: StateFlow<String> = _time

    private val repository = MediaRepository()

    fun setImageUri(Uri: Uri?) {
        _imageUri.value = Uri
    }

    fun setDate(selectedDate: String) {
        _date.value = selectedDate
    }

    fun setTime(selectedTime: String) {
        _time.value = selectedTime
    }

    fun uploadMediaToFirebase(context: Context) {
        val uri = _imageUri.value
        val date = _date.value
        val time = _time.value
        if (uri != null && date.isNotEmpty() && time.isNotEmpty()) {
            viewModelScope.launch {
                try {
                   Toast.makeText(context,"Uploading.....",Toast.LENGTH_SHORT)

                    val result = repository.uploadMedia(uri,date,time)
                    if (result){
                        Toast.makeText(context,"Upload successfully!",Toast.LENGTH_SHORT).show()
                        Log.d("FirebaseUpload","Uplaod failed")
                    }else{
                        Toast.makeText(context,"Upload failed!",Toast.LENGTH_SHORT).show()

                    }
                }catch (e:Exception){
                    Toast.makeText(context,"Error:${e.message}",Toast.LENGTH_LONG).show()
                    Log.d("FirebaseUpload","Exception : ${e.message}")
                }
            }
        }else{
            Toast.makeText(context,"Please fill all fields!",Toast.LENGTH_SHORT).show()
        }
    }
}