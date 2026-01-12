package com.tikkie.ui.components

import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.ArrowForward
import androidx.compose.material.icons.filled.Share
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.tikkie.ui.theme.AccentTeal
import com.tikkie.ui.theme.TextWhite

@Composable
fun TikkieAddButton(
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    FloatingActionButton(
        onClick = onClick,
        modifier = modifier.size(56.dp),
        containerColor = AccentTeal,
        contentColor = TextWhite,
        shape = CircleShape
    ) {
        Icon(
            imageVector = Icons.Default.Add,
            contentDescription = "Add Payment Request",
            modifier = Modifier.size(28.dp)
        )
    }
}

@Composable
fun TikkieNextButton(
    onClick: () -> Unit,
    enabled: Boolean = true,
    modifier: Modifier = Modifier
) {
    FloatingActionButton(
        onClick = onClick,
        modifier = modifier.size(56.dp),
        containerColor = if (enabled) AccentTeal else AccentTeal.copy(alpha = 0.3f),
        contentColor = TextWhite,
        shape = CircleShape
    ) {
        Icon(
            imageVector = Icons.Default.ArrowForward,
            contentDescription = "Next",
            modifier = Modifier.size(28.dp)
        )
    }
}

@Composable
fun TikkieShareButton(
    onClick: () -> Unit,
    enabled: Boolean = true,
    modifier: Modifier = Modifier
) {
    FloatingActionButton(
        onClick = onClick,
        modifier = modifier.size(56.dp),
        containerColor = if (enabled) AccentTeal else AccentTeal.copy(alpha = 0.3f),
        contentColor = TextWhite,
        shape = CircleShape
    ) {
        Icon(
            imageVector = Icons.Default.Share,
            contentDescription = "Share",
            modifier = Modifier.size(28.dp)
        )
    }
}

