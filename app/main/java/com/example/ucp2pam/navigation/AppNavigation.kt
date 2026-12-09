package com.example.ucp2pam.navigation

import androidx.compose.runtime.*
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.ucp2pam.ui.screen.*
import com.example.ucp2pam.ui.viewmodel.AuthViewModel
import com.example.ucp2pam.ui.viewmodel.HewanViewModel

object Routes {
    const val LOGIN = "login"
    const val REGISTER = "register"
    const val LIST = "list"
    const val DETAIL = "detail/{id}"
    const val FORM = "form/{id}"   // id = -1 berarti tambah baru

    fun detail(id: Int) = "detail/$id"
    fun form(id: Int) = "form/$id"
}

@Composable
fun AppNavigation(
    startDestination: String,
    authVm: AuthViewModel,
    hewanVm: HewanViewModel
) {
    val nav = rememberNavController()
    val state by hewanVm.state.collectAsState()

    // Jika token ditolak server (401/403), paksa kembali ke login
    LaunchedEffect(state.sessionExpired) {
        if (state.sessionExpired) {
            hewanVm.consumeSessionExpired()
            nav.navigate(Routes.LOGIN) { popUpTo(0) { inclusive = true } }
        }
    }

    NavHost(navController = nav, startDestination = startDestination) {

        composable(Routes.LOGIN) {
            LoginScreen(
                vm = authVm,
                onLoginSuccess = {
                    nav.navigate(Routes.LIST) { popUpTo(Routes.LOGIN) { inclusive = true } }
                },
                onGoRegister = { nav.navigate(Routes.REGISTER) }
            )
        }

        composable(Routes.REGISTER) {
            RegisterScreen(
                vm = authVm,
                onRegisterSuccess = { nav.popBackStack() },
                onBack = { nav.popBackStack() }
            )
        }

        composable(Routes.LIST) {
            ListScreen(
                vm = hewanVm,
                onAdd = { nav.navigate(Routes.form(-1)) },
                onDetail = { nav.navigate(Routes.detail(it)) },
                onLogout = {
                    hewanVm.logout {
                        nav.navigate(Routes.LOGIN) { popUpTo(0) { inclusive = true } }
                    }
                }
            )
        }

        composable(
            Routes.DETAIL,
            arguments = listOf(navArgument("id") { type = NavType.IntType })
        ) { entry ->
            val id = entry.arguments?.getInt("id") ?: -1
            DetailScreen(
                id = id,
                vm = hewanVm,
                onBack = { nav.popBackStack() },
                onEdit = { nav.navigate(Routes.form(it)) }
            )
        }

        composable(
            Routes.FORM,
            arguments = listOf(navArgument("id") { type = NavType.IntType })
        ) { entry ->
            val id = entry.arguments?.getInt("id") ?: -1
            FormScreen(
                id = if (id == -1) null else id,
                vm = hewanVm,
                onDone = {
                    // setelah simpan: kembali ke list (hapus form dan detail dari backstack)
                    nav.popBackStack(Routes.LIST, inclusive = false)
                },
                onBack = { nav.popBackStack() }
            )
        }
    }
}

