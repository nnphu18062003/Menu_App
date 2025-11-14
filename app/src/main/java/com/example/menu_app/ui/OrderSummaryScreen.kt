package com.example.menu_app.ui

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.KeyboardArrowDown
import androidx.compose.material.icons.filled.KeyboardArrowUp
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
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
fun OrderSummaryScreen(
    orderUiState: OrderUiState,
    onCancelButtonClicked: () -> Unit,
    onPayButtonClicked: () -> Unit,
    onQuantityChanged: (OrderItem, Int) -> Unit,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .padding(16.dp)
            .fillMaxSize()
    ) {
        LazyColumn(
            modifier = Modifier.weight(1f),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            items(orderUiState.items) { item ->
                SummaryItemRow(
                    item = item,
                    onQuantityChanged = { newQuantity ->
                        onQuantityChanged(item, newQuantity)
                    }
                )
            }
        }

        Divider(
            modifier = Modifier.padding(vertical = 16.dp),
            thickness = 1.dp,
            color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.12f)
        )

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = "Total:",
                style = MaterialTheme.typography.titleLarge
            )
            Text(
                text = NumberFormat.getCurrencyInstance(Locale("vi", "VN")).format(orderUiState.totalPrice),
                style = MaterialTheme.typography.headlineSmall,
                color = MaterialTheme.colorScheme.primary,
                fontWeight = FontWeight.Bold
            )
        }

        Spacer(Modifier.height(24.dp))

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            OutlinedButton(onClick = onCancelButtonClicked, modifier = Modifier.weight(1f)) {
                Text(stringResource(R.string.cancel))
            }
            Button(onClick = onPayButtonClicked, modifier = Modifier.weight(1f)) {
                Text(stringResource(R.string.pay))
            }
        }
    }
}

@Composable
fun SummaryItemRow(
    item: OrderItem,
    onQuantityChanged: (Int) -> Unit,
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier
            .fillMaxWidth()
            .padding(vertical = 8.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Column(modifier = Modifier.weight(1f)) {
            // Dòng chứa tên món ăn
            Text(
                text = item.name,
                style = MaterialTheme.typography.bodyLarge,
                fontWeight = FontWeight.Bold
            )

            Spacer(Modifier.height(8.dp))


            Row(verticalAlignment = Alignment.CenterVertically) {
                // Ảnh nhỏ của món ăn
                Image(
                    painter = painterResource(id = item.imageRes),
                    contentDescription = item.name,
                    contentScale = ContentScale.Crop,
                    modifier = Modifier
                        .size(50.dp)
                        .clip(RoundedCornerShape(8.dp))
                )

                Spacer(Modifier.width(16.dp))

                val formattedPrice = NumberFormat.getCurrencyInstance(Locale("vi", "VN")).format(item.price)
                Text(
                    text = formattedPrice,
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.primary
                )
            }
        }

        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(4.dp)
        ) {
            IconButton(
                onClick = { onQuantityChanged(item.quantity + 1) },
                modifier = Modifier.size(24.dp)
            ) {
                Icon(Icons.Default.KeyboardArrowUp, contentDescription = stringResource(R.string.increase_quantity))
            }

            Text(item.quantity.toString(), modifier = Modifier.padding(horizontal = 8.dp))

            IconButton(
                onClick = { onQuantityChanged(item.quantity - 1) },
                modifier = Modifier.size(24.dp)
            ) {
                Icon(Icons.Default.KeyboardArrowDown, contentDescription = stringResource(R.string.decrease_quantity))
            }
        }
    }
}
@Preview
@Composable
fun OrderSummaryPreview() {
    Menu_AppTheme {
        val mockMenuItems = DataSource.loadOrderItems(LocalContext.current)
        val item1 = mockMenuItems[0].copy(quantity = 2)
        val item2 = mockMenuItems[1].copy(quantity = 1)
        OrderSummaryScreen(
            orderUiState = OrderUiState(
                items = listOf(item1, item2),
                totalPrice = (item1.price * item1.quantity) + (item2.price * item2.quantity)
            ),
            onCancelButtonClicked = {},
            onPayButtonClicked = {},
            onQuantityChanged = { _, _ -> }
        )
    }
}