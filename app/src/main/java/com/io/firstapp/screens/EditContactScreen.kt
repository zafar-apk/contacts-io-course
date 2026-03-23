package com.io.firstapp.screens

import android.widget.Toast
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Button
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.tooling.preview.Preview
import com.io.firstapp.ContactStorage
import com.io.firstapp.model.Contact

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun EditContactScreen(contact: Contact, onContactSaved: (Contact) -> Unit) {
    var name by remember {
        mutableStateOf(contact.name ?: "")
    }
    var phone by remember {
        mutableStateOf(contact.phone ?: "")
    }
    var address by remember {
        mutableStateOf(contact.address ?: "")
    }
    var email by remember {
        mutableStateOf(contact.email ?: "")
    }
    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(contact.name ?: "Новый контакт")
                }
            )
        }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .padding(paddingValues)
                .fillMaxWidth(),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            ContactInput(
                label = "Имя",
                value = name,
                onValueChange = { name = it }
            )
            ContactInput(
                label = "Телефон",
                value = phone,
                onValueChange = { phone = it },
                keyboardType = KeyboardType.Phone,
                isError = phone.length < 9,
                supportingText = "Поле телефон должен иметь минимум 9 символов"
            )
            ContactInput(
                label = "Адрес",
                value = address,
                onValueChange = { address = it }
            )
            ContactInput(
                label = "Email",
                value = email,
                onValueChange = { email = it }
            )

            val context = LocalContext.current
            Button(
                onClick = {
                    val isEditMode = contact.id != null
                    val id = contact.id
                    val contact = Contact(
                        id = ContactStorage.getId(),
                        name = name,
                        email = email,
                        phone = phone,
                        address = address
                    )
                    if (isEditMode) {
                        ContactStorage.contacts.removeIf { it.id == id }
                    }
                    ContactStorage.contacts.add(contact)
                    Toast.makeText(context, "Контакт сохранен", Toast.LENGTH_SHORT).show()
                    onContactSaved(contact)
                }
            ) {
                Text("Сохранить")
            }
        }
    }
}

@Composable
fun ContactInput(
    modifier: Modifier = Modifier,
    label: String,
    value: String,
    onValueChange: (String) -> Unit,
    keyboardType: KeyboardType = KeyboardType.Text,
    isError: Boolean = false,
    supportingText: String? = null
) {
    Column(modifier = modifier) {
        Text(label)

        OutlinedTextField(
            value = value,
            onValueChange = onValueChange,
            keyboardOptions = KeyboardOptions(
                keyboardType = keyboardType
            ),
            isError = isError,
            supportingText = {
                if (isError) Text(supportingText ?: "")
            }
        )
    }
}

@Preview
@Composable
fun EditContactPreview() {
    EditContactScreen(
        contact = Contact(
            id = 0,
            name = "John Doe",
            email = "johndoe@gmail.com",
            phone = "+1 650 555 2222",
            address = "Boston, Usa, New Street 71"
        ),
        onContactSaved = {}
    )
}