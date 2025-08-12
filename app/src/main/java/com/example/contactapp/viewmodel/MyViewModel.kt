package com.example.contactapp.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.contactapp.model.database.Contact
import com.example.contactapp.model.database.ContactDatabase
import dagger.hilt.android.lifecycle.HiltViewModel
import jakarta.inject.Inject
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

@HiltViewModel
class MyViewModel @Inject constructor(
    private val dataBase: ContactDatabase
   ) :ViewModel() {
       private val _getContacts =MutableStateFlow<List<Contact>>(emptyList())
    val getContacts = _getContacts.asStateFlow()

    fun getAllContacts() {
        viewModelScope.launch(Dispatchers.IO) {
            dataBase.getDao().getAllContacts().collect {
                _getContacts.value = it
            }
        }
    }

    fun addContacts(name: String, phoneNumber: String, email: String, image: ByteArray?=null,id: Int?=null) {
        viewModelScope.launch(Dispatchers.IO) {
            val contact=Contact(
                name = name,
                phoneNumber = phoneNumber,
                email = email,
                image = image,
                id = id
            )
            dataBase.getDao().upsertContact(contact)
        }
    }

    fun deleteContact(contact: Contact) {
        viewModelScope.launch(Dispatchers.IO) {
            dataBase.getDao().deleteContact(contact)
        }
    }

}