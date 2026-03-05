package com.roblesmoreno.dashboard.feature_circle

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.roblesmoreno.dashboard.feature_circle.data.ContactDatabase
import com.roblesmoreno.dashboard.feature_circle.data.ContactEntity
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class ContactViewModel(application: Application) : AndroidViewModel(application) {
    private val db = ContactDatabase.getDatabase(application)
    private val contactDao = db.contactDao()

    val contacts: StateFlow<List<ContactEntity>> = contactDao.getAllContacts()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    fun addContact(name: String, email: String, phone: String) {
        viewModelScope.launch {
            contactDao.insertContact(ContactEntity(name = name, email = email, phone = phone))
        }
    }
}
