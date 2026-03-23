package com.io.firstapp.nav

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.toRoute
import com.io.firstapp.model.Contact
import com.io.firstapp.screens.ContactDetailsScreen
import com.io.firstapp.screens.ContactListScreen
import com.io.firstapp.screens.EditContactScreen
import kotlinx.serialization.Serializable

sealed class ContactDestinations {

    @Serializable
    data object ContactList : ContactDestinations()

    @Serializable
    data class ContactDetails(
        val id: Int = 0,
        val name: String = "",
        val email: String = "",
        val phone: String = "",
        val address: String = ""
    ) : ContactDestinations()

    @Serializable
    data class EditContact(
        val id: Int? = null,
        val name: String? = null,
        val email: String? = null,
        val phone: String? = null,
        val address: String? = null
    ) : ContactDestinations()
}

@Composable
fun AppNavigation(modifier: Modifier) {
    val navController: NavHostController = rememberNavController()
    NavHost(
        navController = navController,
        startDestination = ContactDestinations.ContactList,
        modifier = modifier
    ) {
        composable<ContactDestinations.ContactList> {
            ContactListScreen(
                onContactClick = { contact ->
                    navController.navigate(
                        ContactDestinations.ContactDetails(
                            id = contact.id ?: 0,
                            name = contact.name ?: "",
                            email = contact.email ?: "",
                            phone = contact.phone ?: "",
                            address = contact.address ?: ""
                        )
                    )
                },
                onAddContact = {
                    navController.navigate(ContactDestinations.EditContact())
                }
            )
        }

        composable<ContactDestinations.ContactDetails> { backStackEntry ->
            val route = backStackEntry.toRoute<ContactDestinations.ContactDetails>()
            val contact = Contact(
                id = route.id,
                name = route.name,
                email = route.email,
                phone = route.phone,
                address = route.address
            )
            ContactDetailsScreen(
                contact = contact,
                onEditContact = {
                    navController.navigate(
                        ContactDestinations.EditContact(
                            id = contact.id,
                            name = contact.name,
                            email = contact.email,
                            phone = contact.phone,
                            address = contact.address
                        )
                    )
                }
            )
        }

        composable<ContactDestinations.EditContact> { backStackEntry ->
            val route = backStackEntry.toRoute<ContactDestinations.EditContact>()
            val contact = Contact(
                id = route.id,
                name = route.name,
                email = route.email,
                phone = route.phone,
                address = route.address
            )
            EditContactScreen(
                contact = contact,
                onContactSaved = { newContact ->
                    navController.popBackStack(
                        route = ContactDestinations.ContactList::class,
                        inclusive = false
                    )
                    navController.navigate(
                        ContactDestinations.ContactDetails(
                            id = newContact.id ?: 0,
                            name = newContact.name ?: "",
                            email = newContact.email ?: "",
                            phone = newContact.phone ?: "",
                            address = newContact.address ?: ""
                        )
                    )
                }
            )
        }
    }
}