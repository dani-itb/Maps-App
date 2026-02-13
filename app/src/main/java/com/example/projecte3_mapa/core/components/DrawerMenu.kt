package com.example.projecte3_mapa.core.components

import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Divider
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.ModalDrawerSheet
import androidx.compose.material3.NavigationDrawerItem
import androidx.compose.material3.NavigationDrawerItemDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.projecte3_mapa.core.navigation.Destination

@Composable
fun DrawerMenu(currentRoute: String?, onNavigate: (Destination) -> Unit) {
    ModalDrawerSheet {
        Spacer(Modifier.height(16.dp))
        Text(text = "Menú", modifier = Modifier.padding(16.dp))
        HorizontalDivider(Modifier.padding(horizontal = 16.dp))
        DrawerItem.entries.filter { it != DrawerItem.Logout }.forEach { item ->
            val selected = currentRoute == item.destination.toString()
            NavigationDrawerItem(
                icon = {Icon(imageVector = item.icon, contentDescription = item.text)},
                label = { Text(text = item.text) },
                selected = selected,
                onClick = { onNavigate(item.destination) },
                modifier = Modifier.padding(NavigationDrawerItemDefaults.ItemPadding)
            )
        }
        Spacer(modifier = Modifier.weight(1f))
        HorizontalDivider(Modifier.padding(horizontal = 16.dp))
        val logoutItem = DrawerItem.Logout
        NavigationDrawerItem(
            icon = { Icon(imageVector = logoutItem.icon, contentDescription = logoutItem.text) },
            label = { Text(text = logoutItem.text) },
            selected = false,
            onClick = { onNavigate(logoutItem.destination) },
            modifier = Modifier.padding(NavigationDrawerItemDefaults.ItemPadding)
        )
        Spacer(Modifier.height(16.dp))
    }
}