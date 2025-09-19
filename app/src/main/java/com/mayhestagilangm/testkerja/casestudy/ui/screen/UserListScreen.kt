package com.mayhestagilangm.testkerja.casestudy.ui.screen

import android.content.res.Configuration
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import coil.compose.rememberAsyncImagePainter
import com.mayhestagilangm.testkerja.casestudy.domain.model.User
import com.mayhestagilangm.testkerja.casestudy.ui.viewmodel.SortMode
import com.mayhestagilangm.testkerja.casestudy.ui.viewmodel.UserViewModel
import org.koin.androidx.compose.getViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun UserListScreen(
    onUserClick: (Int) -> Unit,
    viewModel: UserViewModel = getViewModel()
) {
    val state = viewModel.state.collectAsState().value
    val config = LocalConfiguration.current
    val isLandscape = config.orientation == Configuration.ORIENTATION_LANDSCAPE
    val users = viewModel.getFilteredUsers()

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Users") },
                actions = {
                    IconButton(onClick = { viewModel.onSort(SortMode.ASC) }) { Text("A↑") }
                    IconButton(onClick = { viewModel.onSort(SortMode.DESC) }) { Text("A↓") }
                }
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .padding(padding)
                .fillMaxSize()
        ) {
            OutlinedTextField(
                value = state.query,
                onValueChange = { viewModel.onSearch(it) },
                label = { Text("Search by name") },
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(8.dp)
            )

            when (val uiState = state.uiState) {
                is com.mayhestagilangm.testkerja.casestudy.ui.viewmodel.UiState.Loading -> {
                    Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                        CircularProgressIndicator()
                    }
                }
                is com.mayhestagilangm.testkerja.casestudy.ui.viewmodel.UiState.Error -> {
                    Column(
                        modifier = Modifier.fillMaxSize(),
                        verticalArrangement = Arrangement.Center,
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Text("Error: ${uiState.message}")
                        Spacer(Modifier.height(8.dp))
                        Button(onClick = { viewModel.fetchUsers() }) { Text("Retry") }
                    }
                }
                is com.mayhestagilangm.testkerja.casestudy.ui.viewmodel.UiState.Success,
                is com.mayhestagilangm.testkerja.casestudy.ui.viewmodel.UiState.Idle -> {
                    LazyColumn(modifier = Modifier.fillMaxSize()) {
                        items(users) { user ->
                            UserListItem(user = user, isLandscape = isLandscape, onClick = { onUserClick(user.id) })
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun UserListItem(user: User, isLandscape: Boolean, onClick: () -> Unit) {
    val bgColor = if (isLandscape) {
        when {
            user.age <= 30 -> androidx.compose.ui.graphics.Color(0xFFB8E986)
            user.age in 31..40 -> androidx.compose.ui.graphics.Color(0xFFFFF59D)
            else -> androidx.compose.ui.graphics.Color(0xFFFFCC80)
        }
    } else androidx.compose.ui.graphics.Color.White

    Card(
        modifier = Modifier
            .padding(8.dp)
            .fillMaxWidth()
            .clickable { onClick() }
            .background(bgColor),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
    ) {
        Row(
            modifier = Modifier.padding(12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Image(
                painter = rememberAsyncImagePainter(user.image),
                contentDescription = "${user.firstName} ${user.lastName}",
                modifier = Modifier.size(60.dp)
            )
            Spacer(modifier = Modifier.width(12.dp))
            Column {
                Text("${user.firstName} ${user.lastName}", fontWeight = FontWeight.Bold)
                Text("Age: ${user.age}")
                Text("Company: ${user.company.title}")
            }
        }
    }
}

