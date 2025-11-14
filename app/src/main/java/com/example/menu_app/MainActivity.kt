package com.example.menu_app

import android.content.Context
import android.os.Bundle
import androidx.compose.foundation.layout.padding
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.platform.LocalContext
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import androidx.room.util.copy
import com.example.menu_app.MenuAppScreen
import com.example.menu_app.data.DataSource
import com.example.menu_app.data.OrderItem
import com.example.menu_app.ui.MenuAppBar
import com.example.menu_app.ui.OrderSummaryScreen
import com.example.menu_app.ui.OrderViewModel
import com.example.menu_app.ui.StartScreen
import com.example.menu_app.ui.theme.Menu_AppTheme
import android.content.Intent
import android.icu.text.NumberFormat
import com.example.menu_app.data.OrderUiState

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            Menu_AppTheme {
                MenuApp()
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MenuApp(
    navController: NavHostController = rememberNavController()
) {
    val backStackEntry by navController.currentBackStackEntryAsState()
    val currentScreen = MenuAppScreen.valueOf(
        backStackEntry?.destination?.route ?: MenuAppScreen.Start.name
    )
    val context = LocalContext.current
    val menuItems = DataSource.loadOrderItems(context)

    Scaffold(
        topBar = {
            MenuAppBar(
                currentScreenTitle = currentScreen.title,
                canNavigateBack = navController.previousBackStackEntry != null,
                navigateUp = { navController.navigateUp() }
            )
        }
    ) { innerPadding ->
        val orderViewModel: OrderViewModel = viewModel()
        val orderUiState by orderViewModel.uiState.collectAsState()

        NavHost(
            navController = navController,
            startDestination = MenuAppScreen.Start.name,
            modifier = androidx.compose.ui.Modifier.padding(innerPadding) // Áp dụng padding từ Scaffold
        ) {
            composable(route = MenuAppScreen.Start.name) {
                val orderUiState by orderViewModel.uiState.collectAsState()
                StartScreen(
                    menuItems = menuItems,
                    orderUiState = orderUiState,
                    orderViewModel = orderViewModel,
                    onNextButtonClicked = { navController.navigate(MenuAppScreen.Summary.name) }
                )
            }

            composable(route = MenuAppScreen.Summary.name) {
                val orderUiState by orderViewModel.uiState.collectAsState()
                OrderSummaryScreen(
                    orderUiState = orderUiState,
                    onCancelButtonClicked = {
                        orderViewModel.resetOrder()
                        navController.popBackStack(MenuAppScreen.Start.name, inclusive = false)
                    },
                    onPayButtonClicked = {
                        shareOrder(context, orderUiState)
                    },
                    onQuantityChanged = { item: OrderItem, quantity: Int ->
                        orderViewModel.updateItemQuantity(item, quantity)
                    }
                )
            }
        }
    }
}
private fun shareOrder(context: Context, orderUiState: OrderUiState) {
    val orderDetails = orderUiState.items.joinToString("\n") {
        val formattedPrice = NumberFormat.getCurrencyInstance(java.util.Locale("vi", "VN")).format(it.price)
        "- ${it.name} (x${it.quantity}): ${formattedPrice}"
    }
    val formattedTotalPrice = NumberFormat.getCurrencyInstance(java.util.Locale("vi", "VN")).format(orderUiState.totalPrice)

    val summary = context.getString(
        R.string.order_details,
        orderDetails,
        formattedTotalPrice
    )

    val intent = Intent(Intent.ACTION_SEND).apply {
        type = "text/plain"
        putExtra(Intent.EXTRA_SUBJECT, context.getString(R.string.new_menu_order))
        putExtra(Intent.EXTRA_TEXT, summary)
    }

    context.startActivity(
        Intent.createChooser(
            intent,
            context.getString(R.string.share_order)
        )
    )
}


