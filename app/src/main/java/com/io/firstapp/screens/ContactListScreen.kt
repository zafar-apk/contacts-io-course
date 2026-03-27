package com.io.firstapp.screens

import android.Manifest
import android.util.Log
import android.widget.Toast
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material3.BasicAlertDialog
import androidx.compose.material3.Card
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.DialogProperties
import com.google.accompanist.permissions.ExperimentalPermissionsApi
import com.google.accompanist.permissions.isGranted
import com.google.accompanist.permissions.rememberPermissionState
import com.google.accompanist.permissions.shouldShowRationale
import com.io.firstapp.ContactStorage
import com.io.firstapp.loadContacts
import com.io.firstapp.model.Contact
import com.io.firstapp.ui.theme.Typography

@OptIn(ExperimentalMaterial3Api::class, ExperimentalPermissionsApi::class)
@Composable
fun ContactListScreen(
    onContactClick: (Contact) -> Unit,
    onAddContact: () -> Unit
) {
    val context = LocalContext.current

    Log.d("test777", "ContactListScreen: test")

    val contactsPermissionState = rememberPermissionState(
        permission = Manifest.permission.READ_CONTACTS,
        onPermissionResult = { result ->
            if (result) {
                Toast.makeText(context, "Согласие", Toast.LENGTH_SHORT).show()
                val systemContacts = loadContacts(context).map {
                    Contact(
                        id = ContactStorage.getId(),
                        name = it.name,
                        phone = it.phone,
                        email = "",
                        address = ""
                    )
                }
                ContactStorage.contacts.addAll(systemContacts)
                // Согласие
            } else {
                Toast.makeText(context, "Отказ", Toast.LENGTH_SHORT).show()
                // Отказ
            }
        }
    )

    var searchValue: String by remember {
        mutableStateOf("")
    }
    var showDeleteDialog by remember {
        mutableStateOf(false)
    }
    var toDeleteContact: Int? by remember {
        mutableStateOf(null)
    }
    LaunchedEffect(true) {
        Log.d("test777", "ContactListScreen: LAUNCH")
        contactsPermissionState.launchPermissionRequest()
    }
    Scaffold(
        floatingActionButton = {
            FloatingActionButton(onClick = { onAddContact() }) {
                Icon(
                    Icons.Default.Add,
                    contentDescription = null
                )
            }
        }
    ) { paddingValues ->
        Column(modifier = Modifier.padding(paddingValues).verticalScroll(rememberScrollState())) {
            TextField(
                modifier = Modifier.fillMaxWidth(),
                value = searchValue,
                onValueChange = { newText -> searchValue = newText },
                placeholder = {
                    Text("Поиск")
                }
            )

            Spacer(modifier = Modifier.size(size = 16.dp))

            ContactStorage.contacts.forEach { contact ->
                ContactItem(
                    contact = contact,
                    onContactClick = onContactClick,
                    onContactDelete = { contact ->
                        showDeleteDialog = true
                        toDeleteContact = contact.id
                    }
                )
            }
        }
    }

    if (showDeleteDialog) {
        BasicAlertDialog(
            onDismissRequest = {
                showDeleteDialog = false
            },
            modifier = Modifier,
            properties = DialogProperties(),
            content = {
                val contactName = ContactStorage.contacts.firstOrNull {
                    it.id == toDeleteContact
                }?.name
                Card {
                    Column(modifier = Modifier.padding(24.dp)) {
                        Text("Подтвердите действие")
                        Text("Вы действительно хотите удалить контакт $contactName?")
                        Row {
                            OutlinedButton(
                                onClick = { showDeleteDialog = false }
                            ) {
                                Text("Отмена")
                            }

                            OutlinedButton(
                                onClick = {
                                    ContactStorage.contacts.removeIf {
                                        Log.d(
                                            "test777",
                                            "ToDelete: ${it.id}, state: ${toDeleteContact}"
                                        )
                                        it.id == toDeleteContact
                                    }
                                    showDeleteDialog = false
                                }
                            ) {
                                Text("Подтвердить")
                            }
                        }
                    }
                }
            }
        )
    }
}

@Composable
fun ContactItem(
    contact: Contact,
    onContactClick: (Contact) -> Unit,
    onContactDelete: (Contact) -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clickable(
                onClick = {
                    onContactClick(contact)
                }
            )
            .padding(
                vertical = 8.dp,
                horizontal = 16.dp
            ),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Text(
            text = contact.name ?: "",
            style = Typography.bodyMedium
        )

        Icon(
            modifier = Modifier.clickable(
                onClick = { onContactDelete(contact) }
            ),
            imageVector = Icons.Default.Delete,
            contentDescription = null,
            tint = Color.Red
        )
    }

}

@Preview
@Composable
fun ContactItemPreview() {
    ContactItem(
        contact = Contact(
            id = 0,
            name = "John Doe",
            email = "johndoe@gmail.com",
            phone = "+1 650 555 2222",
            address = "Boston, Usa, New Street 71"
        ),
        onContactClick = { },
        onContactDelete = { }
    )
}

@Preview
@Composable
fun ContactListPreview() {
    ContactListScreen(
        onContactClick = {},
        onAddContact = {}
    )
}
