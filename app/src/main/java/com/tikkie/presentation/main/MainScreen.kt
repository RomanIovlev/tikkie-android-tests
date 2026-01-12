package com.tikkie.presentation.main

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.Group
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.tikkie.ui.components.PaymentCard
import com.tikkie.ui.components.TikkieAddButton
import com.tikkie.ui.components.TikkieTopBar
import com.tikkie.ui.theme.BottomNavBackground
import com.tikkie.ui.theme.DarkBackground
import com.tikkie.ui.theme.IconGray
import com.tikkie.ui.theme.TextWhite
import org.koin.androidx.compose.koinViewModel

@Composable
fun MainScreen(
    onNavigateToCreateRequest: () -> Unit,
    onNavigateToPaymentDetails: (String) -> Unit,
    viewModel: MainViewModel = koinViewModel()
) {
    val paymentRequests by viewModel.paymentRequests.collectAsStateWithLifecycle()
    
    Scaffold(
        topBar = { TikkieTopBar() },
        bottomBar = { BottomNavigationBar() },
        floatingActionButton = {
            TikkieAddButton(
                onClick = onNavigateToCreateRequest,
                modifier = Modifier.testTag("fab_create_request")
            )
        },
        containerColor = DarkBackground
    ) { paddingValues ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .padding(horizontal = 16.dp)
                .testTag("payments_list"),
            verticalArrangement = Arrangement.spacedBy(12.dp),
            contentPadding = PaddingValues(vertical = 16.dp)
        ) {
            items(paymentRequests) { payment ->
                PaymentCard(
                    paymentRequest = payment,
                    onClick = { onNavigateToPaymentDetails(payment.id) },
                    modifier = Modifier.testTag("payment_card_${payment.id}")
                )
            }
        }
    }
}

@Composable
fun BottomNavigationBar(
    modifier: Modifier = Modifier
) {
    NavigationBar(
        modifier = modifier,
        containerColor = BottomNavBackground,
        contentColor = TextWhite
    ) {
        NavigationBarItem(
            selected = true,
            onClick = { },
            icon = {
                Text(
                    text = "€",
                    style = MaterialTheme.typography.titleLarge,
                    color = TextWhite
                )
            },
            label = {
                Text(
                    text = "Tikkies",
                    color = TextWhite
                )
            },
            colors = NavigationBarItemDefaults.colors(
                selectedIconColor = TextWhite,
                selectedTextColor = TextWhite,
                indicatorColor = Color.Transparent,
                unselectedIconColor = IconGray,
                unselectedTextColor = IconGray
            )
        )
        
        NavigationBarItem(
            selected = false,
            onClick = { },
            icon = {
                BadgedBox(
                    badge = {
                        Badge(
                            containerColor = Color.Red,
                            contentColor = Color.White
                        ) {
                            Text("10")
                        }
                    }
                ) {
                    Icon(
                        imageVector = Icons.Default.Favorite,
                        contentDescription = "Deals",
                        tint = IconGray
                    )
                }
            },
            label = {
                Text(
                    text = "Deals",
                    color = IconGray
                )
            },
            colors = NavigationBarItemDefaults.colors(
                selectedIconColor = TextWhite,
                selectedTextColor = TextWhite,
                indicatorColor = Color.Transparent,
                unselectedIconColor = IconGray,
                unselectedTextColor = IconGray
            )
        )
        
        NavigationBarItem(
            selected = false,
            onClick = { },
            icon = {
                Icon(
                    imageVector = Icons.Default.Group,
                    contentDescription = "Groepjes",
                    tint = IconGray
                )
            },
            label = {
                Text(
                    text = "Groepjes",
                    color = IconGray
                )
            },
            colors = NavigationBarItemDefaults.colors(
                selectedIconColor = TextWhite,
                selectedTextColor = TextWhite,
                indicatorColor = Color.Transparent,
                unselectedIconColor = IconGray,
                unselectedTextColor = IconGray
            )
        )
    }
}

