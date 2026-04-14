package com.example.automotive.ui

import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavDestination.Companion.hierarchy
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.example.automotive.feature.media.MediaScreen
import com.example.automotive.feature.settings.SettingsScreen

sealed class Screen(val route: String, val title: String, val icon: androidx.compose.ui.graphics.vector.ImageVector) {
    object Home : Screen("home", "主页", Icons.Default.Home)
    object Media : Screen("media", "媒体", Icons.Default.PlayArrow)
    object Settings : Screen("settings", "设置", Icons.Default.Settings)
}

@Composable
fun AutomotiveApp(
    modifier: Modifier = Modifier
) {
    val navController = rememberNavController()
    val items = listOf(Screen.Home, Screen.Media, Screen.Settings)
    
    Scaffold(
        modifier = modifier,
        bottomBar = {
            NavigationBar {
                val navBackStackEntry by navController.currentBackStackEntryAsState()
                val currentDestination = navBackStackEntry?.destination
                
                items.forEach { screen ->
                    NavigationBarItem(
                        icon = { Icon(screen.icon, contentDescription = screen.title) },
                        label = { Text(screen.title) },
                        selected = currentDestination?.hierarchy?.any { it.route == screen.route } == true,
                        onClick = {
                            navController.navigate(screen.route) {
                                popUpTo(navController.graph.findStartDestination().id) {
                                    saveState = true
                                }
                                launchSingleTop = true
                                restoreState = true
                            }
                        }
                    )
                }
            }
        }
    ) { innerPadding ->
        NavHost(
            navController = navController,
            startDestination = Screen.Home.route,
            modifier = Modifier.padding(innerPadding)
        ) {
            composable(Screen.Home.route) {
                HomeScreen()
            }
            composable(Screen.Media.route) {
                MediaScreen()
            }
            composable(Screen.Settings.route) {
                SettingsScreen()
            }
        }
    }
}

@Composable
fun HomeScreen() {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Text(
            text = "Enterprise Automotive OS",
            style = MaterialTheme.typography.displayMedium
        )
        
        Text(
            text = "欢迎使用车载系统",
            style = MaterialTheme.typography.headlineMedium
        )
        
        HorizontalDivider(modifier = Modifier.padding(vertical = 8.dp))
        
        Card(
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(
                modifier = Modifier.padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Text(
                    text = "系统信息",
                    style = MaterialTheme.typography.titleLarge
                )
                Text("版本: 1.0.0")
                Text("平台: Android Automotive OS")
                Text("架构: Clean Architecture + MVVM")
            }
        }
        
        Card(
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(
                modifier = Modifier.padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Text(
                    text = "技术栈",
                    style = MaterialTheme.typography.titleLarge
                )
                Text("• Jetpack Compose")
                Text("• Hilt 依赖注入")
                Text("• Kotlin Coroutines")
                Text("• Material Design 3")
                Text("• 模块化架构")
            }
        }
    }
}
