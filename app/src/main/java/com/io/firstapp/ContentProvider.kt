package com.io.firstapp

import android.content.Context
import android.database.Cursor
import android.provider.ContactsContract

// 3. Читаем контакты через ContentResolver
fun loadContacts(context: Context): List<Contact> {
    val contacts = mutableListOf<Contact>()

    val resolver = context.contentResolver
    val cursor: Cursor? = resolver.query(
        ContactsContract.CommonDataKinds.Phone.CONTENT_URI, // URI
        arrayOf(                                            // projection (нужные колонки)
            ContactsContract.CommonDataKinds.Phone.DISPLAY_NAME,
            ContactsContract.CommonDataKinds.Phone.NUMBER
        ),
        null,  // selection (WHERE)
        null,  // selectionArgs
        ContactsContract.CommonDataKinds.Phone.DISPLAY_NAME + " DESC" // sortOrder
    )

    cursor?.use { item ->
        val nameCol = item.getColumnIndexOrThrow(
            ContactsContract.CommonDataKinds.Phone.DISPLAY_NAME
        )
        val phoneCol = item.getColumnIndexOrThrow(
            ContactsContract.CommonDataKinds.Phone.NUMBER
        )

        while (item.moveToNext()) {
            contacts.add(
                Contact(
                    name  = item.getString(nameCol),
                    phone = item.getString(phoneCol)
                )
            )
        }
    }

    return contacts
}

data class Contact(val name: String, val phone: String)