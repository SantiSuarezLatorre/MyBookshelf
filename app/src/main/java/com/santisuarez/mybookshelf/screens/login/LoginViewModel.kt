package com.santisuarez.mybookshelf.screens.login

import android.util.Log
import android.util.Patterns
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.google.firebase.auth.FirebaseAuth

class LoginViewModel(private val auth: FirebaseAuth) : ViewModel() {
    private val _userName = MutableLiveData<String>()
    val userName: LiveData<String> = _userName

    private val _password = MutableLiveData<String>()
    val password: LiveData<String> = _password

    private val _isLoginEnable = MutableLiveData<Boolean>()
    val isLoginEnable: LiveData<Boolean> = _isLoginEnable

    fun onLoginChange(userName: String, password: String) {
        _userName.value = userName
        _password.value = password
        _isLoginEnable.value = enableLogin(userName, password)
    }

    private fun enableLogin(userName: String, password: String) =
        Patterns.EMAIL_ADDRESS.matcher(userName).matches()
            && password.length > 7

    fun registerUser() {
        auth.createUserWithEmailAndPassword(
            _userName.value.toString(),
            _password.value.toString()
        ).addOnCompleteListener {
            Log.i(
                "Boton registrasrse",
                if (it.isSuccessful)
                    "Usuario registrado con ID: ${auth.currentUser?.uid}"
                else
                    "Fallo en el registro ${it.exception.toString()}"
            )
        }
    }
}
