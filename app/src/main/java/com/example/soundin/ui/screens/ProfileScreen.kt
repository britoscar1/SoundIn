package com.example.soundin.ui.screens

import android.widget.Space
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.soundin.ui.components.BottomNavBar
import com.example.soundin.ui.theme.SoundInTheme
import com.example.soundin.viewModel.UserSessionViewModel

@Composable
fun ProfileScreen(
    sessionViewModel: UserSessionViewModel,
    onLogout: () -> Unit
){
    val userName by sessionViewModel.username.collectAsStateWithLifecycle()
    val userEmail by sessionViewModel.email.collectAsStateWithLifecycle()
    var showLogoutDialog by remember { mutableStateOf(false)}

    if(showLogoutDialog) {
        AlertDialog(
            onDismissRequest = { showLogoutDialog = false},
            title = {Text("Logout")},
            text = {Text("Are you sure you want to logout")},
            confirmButton = {
                TextButton(onClick = {
                    showLogoutDialog = false
                    onLogout()
                }) {Text("Confirm", color = MaterialTheme.colorScheme.error)}
            },
            dismissButton ={
                TextButton(onClick = {
                    showLogoutDialog = false
                }) {
                    Text("Cancel")
                }
            }
        )
    }

    Column(
       modifier = Modifier
           .fillMaxSize()
           .padding(32.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        // Avatar circle with the user's initials
        Box(
            modifier = Modifier
                .size(120.dp)
                .background(
                    color = MaterialTheme.colorScheme.primary,
                    shape = CircleShape
                ),
            contentAlignment = Alignment.Center
        ){
            Text(
                text = userName.firstOrNull()?.uppercaseChar()?.toString() ?: "?",
                style = MaterialTheme.typography.headlineMedium,
                color = MaterialTheme.colorScheme.onPrimary
            )
        }
        Spacer(modifier = Modifier.height(16.dp))

        // Challenge Display the user's name and email
        Text(
            text = userName,
            style = MaterialTheme.typography.titleMedium,
        )

        Spacer(modifier = Modifier.height(8.dp))

        Text(
            text = userEmail,
            style = MaterialTheme.typography.titleMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
        Spacer(modifier = Modifier.height(16.dp))
        Button(
            onClick = {showLogoutDialog = true},
            modifier = Modifier.fillMaxWidth()
        ) { Text("Logout")}
    }
}

private val previewSessionViewModel: UserSessionViewModel = UserSessionViewModel()

@Preview(showBackground = true)
@Composable
fun ProfileScreenPreview() {
    SoundInTheme{
        ProfileScreen(
            sessionViewModel = previewSessionViewModel,
            onLogout = {}
        )
    }
}