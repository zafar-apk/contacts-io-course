package com.io.firstapp

import androidx.collection.mutableObjectListOf
import androidx.compose.runtime.mutableStateListOf
import com.io.firstapp.model.Contact

object ContactStorage {

    private var ids = 2

    val contacts = mutableStateListOf<Contact>(
         Contact(
            id = 1,
            name = "John Doe",
            email = "johndoe@gmail.com",
            phone = "+1 650 555 2222",
            address = "Boston, Usa, New Street 71"
        )
    )

    fun getId(): Int {
        val id = ids
        ids++
        return id
    }
}