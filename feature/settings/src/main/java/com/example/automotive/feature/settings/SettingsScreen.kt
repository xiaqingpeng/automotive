package com.example.automotive.feature.settings

import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun SettingsScreen(
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(24.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Text(
            text = "设置",
            style = MaterialTheme.typography.displaySmall
        )
        
        HorizontalDivider()
        
        // 显示设置
        SettingsSection(title = "显示") {
            var darkMode by remember { mutableStateOf(true) }
            SettingItem(
                icon = Icons.Default.Settings,
                title = "深色模式",
                subtitle = "使用深色主题",
                trailing = {
                    Switch(
                        checked = darkMode,
                        onCheckedChange = { darkMode = it }
                    )
                }
            )
            
            var brightness by remember { mutableFloatStateOf(0.7f) }
            SettingItem(
                icon = Icons.Default.Star,
                title = "亮度",
                subtitle = "调整屏幕亮度",
                trailing = {
                    Slider(
                        value = brightness,
                        onValueChange = { brightness = it },
                        modifier = Modifier.width(200.dp)
                    )
                }
            )
        }
        
        // 音频设置
        SettingsSection(title = "音频") {
            var volume by remember { mutableFloatStateOf(0.5f) }
            SettingItem(
                icon = Icons.Default.Notifications,
                title = "音量",
                subtitle = "调整系统音量",
                trailing = {
                    Slider(
                        value = volume,
                        onValueChange = { volume = it },
                        modifier = Modifier.width(200.dp)
                    )
                }
            )
        }
        
        // 系统设置
        SettingsSection(title = "系统") {
            SettingItem(
                icon = Icons.Default.Info,
                title = "关于",
                subtitle = "版本 1.0.0"
            )
            
            SettingItem(
                icon = Icons.Default.Refresh,
                title = "系统更新",
                subtitle = "检查更新"
            )
        }
    }
}

@Composable
fun SettingsSection(
    title: String,
    content: @Composable ColumnScope.() -> Unit
) {
    Card(
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Text(
                text = title,
                style = MaterialTheme.typography.titleLarge
            )
            content()
        }
    }
}

@Composable
fun SettingItem(
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    title: String,
    subtitle: String,
    trailing: @Composable (() -> Unit)? = null
) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Row(
            horizontalArrangement = Arrangement.spacedBy(16.dp),
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier.weight(1f)
        ) {
            Icon(
                imageVector = icon,
                contentDescription = title,
                tint = MaterialTheme.colorScheme.primary
            )
            Column {
                Text(
                    text = title,
                    style = MaterialTheme.typography.bodyLarge
                )
                Text(
                    text = subtitle,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }
        
        trailing?.invoke()
    }
}
