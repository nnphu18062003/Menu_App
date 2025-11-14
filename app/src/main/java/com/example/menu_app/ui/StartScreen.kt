package com.example.menu_app.ui

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.KeyboardArrowDown
import androidx.compose.material.icons.filled.KeyboardArrowUp
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.menu_app.R
import com.example.menu_app.data.OrderItem
import com.example.menu_app.data.OrderUiState
import java.text.NumberFormat
import java.util.Locale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.tooling.preview.Preview
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.menu_app.data.DataSource
import com.example.menu_app.ui.theme.Menu_AppTheme

@Composable
fun StartScreen(
    menuItems: List<OrderItem>,
    orderUiState: OrderUiState,
    orderViewModel: OrderViewModel,
    onNextButtonClicked: () -> Unit,
    modifier: Modifier = Modifier
) {
    var selectedItemName by remember { mutableStateOf<String?>(null) }

    Column(
        modifier = modifier
            .padding(horizontal = 16.dp)
            .fillMaxSize()
    ) {
        Spacer(Modifier.height(16.dp))
        Text(stringResource(R.string.choose_dish), style = MaterialTheme.typography.headlineSmall)
        Spacer(Modifier.height(16.dp))

        LazyColumn(
            modifier = Modifier.weight(1f),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            items(menuItems) { menuItem ->
                val quantity = orderUiState.items.find { it.name == menuItem.name }?.quantity ?: 0
                MenuItemRow(
                    item = menuItem,
                    quantity = quantity,
                    isExpanded = selectedItemName == menuItem.name,
                    onItemClicked = {
                        selectedItemName = if (selectedItemName == menuItem.name) null else menuItem.name
                    },
                    onQuantityChanged = { newQuantity ->
                        if (quantity == 0 && newQuantity == 1) {
                            orderViewModel.addItem(menuItem)
                        } else {
                            orderViewModel.updateItemQuantity(menuItem, newQuantity)
                        }
                    }
                )
            }
        }

        Spacer(Modifier.height(16.dp))
        val formattedTotalPrice = NumberFormat.getCurrencyInstance(Locale("vi", "VN")).format(orderUiState.totalPrice)
        Text(
            text = "Subtotal: $formattedTotalPrice",
            style = MaterialTheme.typography.headlineSmall
        )
        Spacer(Modifier.height(8.dp))

        Button(
            onClick = onNextButtonClicked,
            enabled = orderUiState.items.isNotEmpty(),
            modifier = Modifier
                .fillMaxWidth()
                .padding(bottom = 16.dp)
        ) {
            Text(stringResource(R.string.review_order))
        }
    }
}

@Composable
fun MenuItemRow(
    item: OrderItem,
    quantity: Int,
    isExpanded: Boolean,
    onItemClicked: () -> Unit,
    onQuantityChanged: (Int) -> Unit,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier.fillMaxWidth(),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Column {
            Row(
                modifier = Modifier.clickable { onItemClicked() },
                verticalAlignment = Alignment.CenterVertically
            ) {
                Image(
                    painter = painterResource(id = item.imageRes),
                    contentDescription = item.name,
                    modifier = Modifier
                        .size(100.dp)
                        .clip(RoundedCornerShape(topStart = 8.dp, bottomStart = 8.dp)),
                    contentScale = ContentScale.Crop
                )
                Row(
                    modifier = Modifier
                        .padding(horizontal = 16.dp, vertical = 8.dp)
                        .fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column(modifier = Modifier.weight(1f)) {
                        Text(item.name, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                        Spacer(Modifier.height(4.dp))
                        val formattedPrice = NumberFormat.getCurrencyInstance(Locale("vi", "VN")).format(item.price)
                        Text(formattedPrice, style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.primary)
                    }
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        QuantitySelector(
                            quantity = quantity,
                            onQuantityChanged = onQuantityChanged
                        )
                    }
                }
            }

            AnimatedVisibility(visible = isExpanded) {
                Column(modifier = Modifier.padding(start = 16.dp, end = 16.dp, bottom = 16.dp)) {
                    Divider(modifier = Modifier.padding(vertical = 8.dp))
                    Text(
                        text = stringResource(id = item.descriptionRes),
                        style = MaterialTheme.typography.bodySmall
                    )
                }
            }
        }
    }
}

@Composable
fun QuantitySelector(
    quantity: Int,
    onQuantityChanged: (Int) -> Unit,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier,
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(4.dp)
    ) {
        IconButton(
            onClick = { onQuantityChanged(quantity + 1) },
            modifier = Modifier.size(24.dp)
        ) {
            Icon(Icons.Default.KeyboardArrowUp, contentDescription = stringResource(R.string.increase_quantity))
        }

        Text(
            text = quantity.toString(),
            style = MaterialTheme.typography.bodyLarge,
            fontWeight = FontWeight.Bold
        )

        IconButton(
            onClick = { onQuantityChanged(quantity - 1) },
            enabled = quantity > 0,
            modifier = Modifier.size(24.dp)
        ) {
            Icon(Icons.Default.KeyboardArrowDown, contentDescription = stringResource(R.string.decrease_quantity))
        }
    }
}

@Preview
@Composable
fun StartScreenPreview() {
    Menu_AppTheme {
        StartScreen(
            menuItems = DataSource.loadOrderItems(LocalContext.current),
            orderUiState = OrderUiState(),
            orderViewModel = viewModel(),
            onNextButtonClicked = {}
        )
    }
}