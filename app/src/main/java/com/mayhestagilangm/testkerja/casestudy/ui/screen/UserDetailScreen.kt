package com.mayhestagilangm.testkerja.casestudy.ui.screen

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.mayhestagilangm.testkerja.casestudy.domain.model.User
import com.mayhestagilangm.testkerja.casestudy.ui.viewmodel.UiState
import com.mayhestagilangm.testkerja.casestudy.ui.viewmodel.UserViewModel
import org.koin.androidx.compose.getViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun UserDetailScreen(
    userId: Int,
    onBack: () -> Unit,
    viewModel: UserViewModel = getViewModel()
) {
    val state = viewModel.state.collectAsState().value
    val user: User? = (state.uiState as? UiState.Success)?.users?.find { it.id == userId }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Detail User") },
                navigationIcon = {
                    IconButton(onClick = onBack) { Text("<") }
                }
            )
        }
    ) { padding ->
        if (user == null) {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(padding),
                contentAlignment = Alignment.Center
            ) {
                Text("User not found")
            }
        } else {
            Column(modifier = Modifier.padding(16.dp)) {
                Text(
                    "${user.firstName} ${user.lastName}",
                    style = MaterialTheme.typography.headlineMedium
                )
                Spacer(Modifier.height(8.dp))
                Text("Age: ${user.age}")
                Text("Email: ${user.email}")
                Text("Phone: ${user.phone}")
                Text("Username: ${user.username}")
            }
        }
    }
}
