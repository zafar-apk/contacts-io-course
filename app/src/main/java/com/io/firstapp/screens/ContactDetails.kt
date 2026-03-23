package com.io.firstapp.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.io.firstapp.model.Contact

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ContactDetailsScreen(
    contact: Contact,
    onEditContact: (Contact) -> Unit
) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(contact.name ?: "")
                },
                actions = {
                    IconButton(onClick = { onEditContact(contact) }) {
                        Icon(
                            Icons.Default.Edit,
                            contentDescription = null
                        )
                    }
                }
            )
        }
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(it)
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Text(contact.phone ?: "")
            Text(contact.email ?: "")
            Text(contact.address ?: "")
        }
    }
}

@Preview
@Composable
fun ContactDetailsPreview() {
    ContactDetailsScreen(
        contact = Contact(
            id = 0,
            name = "John Doe",
            email = "johndoe@gmail.com",
            phone = "+1 650 555 2222",
            address = "Boston, Usa, New Street 71"
        ),
        onEditContact = {}
    )
}
