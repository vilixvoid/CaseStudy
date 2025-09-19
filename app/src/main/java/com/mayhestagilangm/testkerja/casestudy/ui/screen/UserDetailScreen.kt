package com.mayhestagilangm.testkerja.casestudy.ui.screen

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import coil.compose.rememberAsyncImagePainter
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
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp)
            ) {
                Image(
                    painter = rememberAsyncImagePainter(user.image),
                    contentDescription = "${user.firstName} ${user.lastName}",
                    modifier = Modifier
                        .height(200.dp)
                        .fillMaxWidth()
                )
                Spacer(modifier = Modifier.height(16.dp))
                Text("${user.firstName} ${user.lastName}", style = MaterialTheme.typography.headlineMedium)
                Spacer(modifier = Modifier.height(8.dp))
                Text("Age: ${user.age}")
                Text("Company: ${user.company.title} - ${user.company.name}")
                Text("Birth Date: ${user.birthDate}")
                Text("Phone: ${user.phone}")
                Text("Email: ${user.email}")
            }
        }
    }
}

