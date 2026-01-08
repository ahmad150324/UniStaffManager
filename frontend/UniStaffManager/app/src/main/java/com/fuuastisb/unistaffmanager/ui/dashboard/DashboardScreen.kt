package com.fuuastisb.unistaffmanager.ui.dashboard

import android.widget.Toast
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.fuuastisb.unistaffmanager.R
import com.fuuastisb.unistaffmanager.ui.navigation.Routes
import kotlinx.coroutines.launch

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DashboardScreen(
    email: String,
    role: String,
    onNavigate: (String) -> Unit,
    onLogout: () -> Unit
) {
    val context = LocalContext.current
    val viewModel = remember { DashboardViewModel() }
    val items = viewModel.getDashboardItems(role,email)

    val drawerState = rememberDrawerState(DrawerValue.Closed)
    val scope = rememberCoroutineScope()

    ModalNavigationDrawer(
        drawerState = drawerState,
        drawerContent = {
            DashboardDrawer(
                items = items,
                onNavigate = { route ->
                    if (route == Routes.CHANGE_PASSWORD) {
                        // Pass the current user's email to the route
                        onNavigate(Routes.changePassword(email))
                    } else {
                        onNavigate(route)
                    }
                },
                onLogout = onLogout
            )
        }
    ) {
        Scaffold(
            containerColor = Color.White,
            topBar = {
                TopAppBar(
                    title = { Text("UniStaff Manager") },
                    colors = TopAppBarDefaults.topAppBarColors(
                        containerColor = Color(0xFF01411C),
                        titleContentColor = Color.White,
                        navigationIconContentColor = Color.White
                    ),
                    navigationIcon = {
                        IconButton(onClick = {
                            scope.launch { drawerState.open() }
                        }) {
                            Icon(Icons.Default.Menu, null)
                        }
                    }
                )
            }
        ) { padding ->

            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(padding)
                    .background(Color.White)
            ) {

                Image(
                    painter = painterResource(R.drawable.uni_logo),
                    contentDescription = null,
                    modifier = Modifier
                        .size(120.dp)
                        .align(Alignment.CenterHorizontally)
                        .padding(top = 24.dp)
                )

                LazyVerticalGrid(
                    columns = GridCells.Fixed(2),
                    modifier = Modifier.fillMaxSize(),
                    contentPadding = PaddingValues(16.dp),
                    horizontalArrangement = Arrangement.spacedBy(16.dp),
                    verticalArrangement = Arrangement.spacedBy(16.dp)
                ) {
                    items(items) { item ->
                        DashboardCard(item) {
//                            if (item.route == Routes.MANAGE_DEPARTMENTS) {
//                                onNavigate(Routes.manageDepartments(email, role))
//                            } else {
//                                onNavigate(item.route)
//                            }
                            when (item.route) {
                                Routes.MANAGE_DEPARTMENTS -> onNavigate(Routes.manageDepartments(email, role))
                                Routes.MANAGE_DESIGNATIONS -> onNavigate(Routes.manageDesignations(email, role))
                                Routes.MANAGE_EMPLOYEES -> onNavigate(Routes.manageEmployees(email, role))
                                else -> onNavigate(item.route)
                            }
                        }
                    }
                }
            }
        }
    }
}

@Preview(showSystemUi = true)
@Composable
fun PreviewDashboard() {
    DashboardScreen(
        email = "employee@fuuast.edu.pk",
        role = "EMPLOYEE",
        onNavigate = {},
        onLogout = {}
    )
}



