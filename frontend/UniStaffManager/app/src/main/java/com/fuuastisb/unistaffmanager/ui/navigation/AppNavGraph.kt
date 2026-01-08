package com.fuuastisb.unistaffmanager.ui.navigation

import androidx.compose.runtime.Composable
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.fuuastisb.unistaffmanager.data.remote.RetrofitClient
import com.fuuastisb.unistaffmanager.data.repository.EmployeeRepository
import com.fuuastisb.unistaffmanager.ui.auth.changepassword.ChangePasswordScreen
import com.fuuastisb.unistaffmanager.ui.auth.forgotpassword.ForgotPasswordScreen
import com.fuuastisb.unistaffmanager.ui.auth.login.LoginScreen
import com.fuuastisb.unistaffmanager.ui.auth.resetpassword.ResetPasswordScreen
import com.fuuastisb.unistaffmanager.ui.dashboard.DashboardScreen
import com.fuuastisb.unistaffmanager.ui.hr.deparments.ManageDepartmentsScreen
import com.fuuastisb.unistaffmanager.ui.hr.designations.ManageDesignationsScreen
import com.fuuastisb.unistaffmanager.ui.hr.employees.EmployeeViewModel
import com.fuuastisb.unistaffmanager.ui.hr.employees.EmployeeViewModelFactory
import com.fuuastisb.unistaffmanager.ui.hr.employees.ManageEmployeesScreen


@Composable
fun AppNavGraph() {

    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = Routes.LOGIN
    ) {

        // 🔹 LOGIN
        composable(Routes.LOGIN) {
            LoginScreen(
                onForgotPasswordClick = {
                    navController.navigate(Routes.FORGOT_PASSWORD)
                },
                onLoginSuccess = { email, role ->
                    navController.navigate(
                        Routes.dashboard(email, role)
                    ) {
                        popUpTo(Routes.LOGIN) { inclusive = true }
                    }
                }
            )
        }

        // 🔹 FORGOT PASSWORD
        composable(Routes.FORGOT_PASSWORD) {
            ForgotPasswordScreen(
                onReturnToLogin = {
                    navController.popBackStack()
                },
                onNavigateToReset = { email ->
                    navController.navigate(
                        Routes.resetPassword(email)
                    )
                }
            )
        }

        // 🔹 RESET PASSWORD
        composable(Routes.RESET_PASSWORD) { backStackEntry ->
            val email =
                backStackEntry.arguments?.getString("email") ?: ""

            ResetPasswordScreen(
                email = email,
                onResetSuccess = {
                    navController.navigate(Routes.LOGIN) {
                        popUpTo(Routes.LOGIN) { inclusive = true }
                    }
                }
            )
        }

        composable(
            route = Routes.CHANGE_PASSWORD,
            arguments = listOf(navArgument("email") { type = NavType.StringType }) // Declare argument
        ) { backStackEntry ->
            val email = backStackEntry.arguments?.getString("email") ?: "" // Extract from entry
            ChangePasswordScreen(
                email = email,
                onSuccess = { navController.popBackStack() }
            )
        }


        // 🔹 DASHBOARD
        composable(Routes.DASHBOARD) { backStackEntry ->

            val email =
                backStackEntry.arguments?.getString("email") ?: ""
            val role =
                backStackEntry.arguments?.getString("role") ?: ""

            DashboardScreen(
                email = email,
                role = role,
                onNavigate = { route ->
                    navController.navigate(route){
                        launchSingleTop = true
                        restoreState = true
                    }
                },
                onLogout = {
                    navController.navigate(Routes.LOGIN) {
                        popUpTo(0){ inclusive = true}
                    }
                }
            )
        }

        composable(
            route = Routes.MANAGE_DEPARTMENTS,
            arguments = listOf(
                navArgument("email") { type = NavType.StringType },
                navArgument("role") { type = NavType.StringType }
            )
        ) { backStackEntry ->
            val email = backStackEntry.arguments?.getString("email") ?: ""
            val role = backStackEntry.arguments?.getString("role") ?: ""

            ManageDepartmentsScreen(
                email = email,
                role = role,
                onNavigate = { route ->
                    // Standardize navigation to avoid re-stacking
                    navController.navigate(route) {
                        launchSingleTop = true
                        restoreState = true
                        // Ensure navigating to Home clears previous modules
                        if (route.contains("dashboard")) {
                            popUpTo(Routes.dashboard(email, role)) { inclusive = true }
                        }
                    }
                },
                onLogout = {
                    navController.navigate(Routes.LOGIN) { popUpTo(0) }
                }
            )
        }


        composable(
            route = Routes.MANAGE_DESIGNATIONS,
            arguments = listOf(
                navArgument("email") { type = NavType.StringType },
                navArgument("role") { type = NavType.StringType }
            )
        ) { backStackEntry ->
            val email = backStackEntry.arguments?.getString("email") ?: ""
            val role = backStackEntry.arguments?.getString("role") ?: ""

            ManageDesignationsScreen(
                email = email,
                role = role,
                onNavigate = { route ->
                    navController.navigate(route) {
                        launchSingleTop = true // Prevents screen duplication
                        restoreState = true
                        if (route.contains("dashboard")) {
                            popUpTo(Routes.dashboard(email, role)) { inclusive = true }
                        }
                    }
                },
                onLogout = {
                    navController.navigate(Routes.LOGIN) { popUpTo(0) }
                }
            )
        }

        // In AppNavGraph.kt -> inside NavHost
//        composable(
//            route = Routes.MANAGE_EMPLOYEES,
//            arguments = listOf(
//                navArgument("email") { type = NavType.StringType },
//                navArgument("role") { type = NavType.StringType }
//            )
//        ) {
//            val repository = EmployeeRepository(
//                employeeApi = RetrofitClient.employeeApi,
//                departmentApi = RetrofitClient.departmentApi,
//                designationApi = RetrofitClient.designationApi
//            )
//            val factory = EmployeeViewModelFactory(repository)
//
//            val viewModel: EmployeeViewModel = viewModel(factory = factory)
//
//            ManageEmployeesScreen(viewModel = viewModel)
//        }
        composable(
            route = Routes.MANAGE_EMPLOYEES,
            arguments = listOf(
                navArgument("email") { type = NavType.StringType },
                navArgument("role") { type = NavType.StringType }
            )
        ) { backStackEntry ->

            val email = backStackEntry.arguments?.getString("email") ?: ""
            val role = backStackEntry.arguments?.getString("role") ?: ""

            val repository = EmployeeRepository(
                api = RetrofitClient.employeeApi,
                departmentApi = RetrofitClient.departmentApi,
                designationApi = RetrofitClient.designationApi
            )

            val factory = EmployeeViewModelFactory(repository)

            val viewModel: EmployeeViewModel = viewModel(factory = factory)

            ManageEmployeesScreen(
                navController = navController,
                viewModel = viewModel,
                email = email,
                role = role
            )
        }




    }
}
