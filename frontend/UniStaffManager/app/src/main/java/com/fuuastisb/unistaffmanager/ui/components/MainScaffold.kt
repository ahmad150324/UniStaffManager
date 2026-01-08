package com.fuuastisb.unistaffmanager.ui.components

import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import com.fuuastisb.unistaffmanager.ui.dashboard.DashboardDrawer
import com.fuuastisb.unistaffmanager.ui.dashboard.DashboardItem
import com.fuuastisb.unistaffmanager.ui.dashboard.DashboardViewModel
import com.fuuastisb.unistaffmanager.ui.navigation.Routes
import kotlinx.coroutines.launch
import com.fuuastisb.unistaffmanager.R

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MainScaffold(
    title: String,
    email: String,
    role: String,
    onNavigate: (String) -> Unit,
    onLogout: () -> Unit,
    content: @Composable (PaddingValues) -> Unit
) {
    val viewModel = remember { DashboardViewModel() }

    // CRITICAL: Re-calculate items whenever email or role changes
    val drawerItems = remember(role, email) {
        val baseItems = viewModel.getDashboardItems(role,email)
        val home = DashboardItem("Home", R.drawable.uni_logo, Routes.dashboard(email, role))
        listOf(home) + baseItems
    }

    val drawerState = rememberDrawerState(DrawerValue.Closed)
    val scope = rememberCoroutineScope()

    ModalNavigationDrawer(
        drawerState = drawerState,
        drawerContent = {
            DashboardDrawer(
                items = drawerItems,
                onNavigate = { route ->
                    scope.launch { drawerState.close() }
                    when {
                        route.contains("dashboard") -> onNavigate(Routes.dashboard(email, role))
                        route.contains("manage_departments") -> onNavigate(Routes.manageDepartments(email, role))
                        route.contains("manage_designations") -> onNavigate(Routes.manageDesignations(email, role))
                        route.contains("manage_employees") -> onNavigate(Routes.manageEmployees(email, role))
                        route.contains("change_password") -> onNavigate(Routes.changePassword(email))
                        else -> onNavigate(route)
                    }
                },
                onLogout = onLogout
            )
        }
    ) {
        Scaffold(
            topBar = {
                TopAppBar(
                    title = { Text(title) },
                    navigationIcon = {
                        IconButton(onClick = { scope.launch { drawerState.open() } }) {
                            Icon(Icons.Default.Menu, contentDescription = "Menu")
                        }
                    },
                    colors = TopAppBarDefaults.topAppBarColors(
                        containerColor = Color(0xFF01411C),
                        titleContentColor = Color.White,
                        navigationIconContentColor = Color.White
                    )
                )
            },
            containerColor = Color.White
        ) { padding ->
            Box(modifier = Modifier.padding(padding)) {
                content(padding)
            }
        }
    }
}