package com.example.menu_app.ui

import androidx.lifecycle.ViewModel
import com.example.menu_app.data.OrderItem
import com.example.menu_app.data.OrderUiState
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update


class OrderViewModel : ViewModel() {

    private val _uiState = MutableStateFlow(OrderUiState())
    val uiState: StateFlow<OrderUiState> = _uiState.asStateFlow()


    fun addItem(item: OrderItem) {
        _uiState.update { currentState ->
            val updatedItems = currentState.items.toMutableList()
            val existingItem = updatedItems.find { it.name == item.name }

            if (existingItem != null) {
                existingItem.quantity++
            } else {
                updatedItems.add(item.copy(quantity = 1))
            }
            currentState.copy(
                items = updatedItems,
                totalPrice = calculateTotalPrice(updatedItems)
            )
        }
    }


    fun updateItemQuantity(item: OrderItem, newQuantity: Int) {
        _uiState.update { currentState ->
            val updatedItems = currentState.items.toMutableList()
            if (newQuantity <= 0) {
                updatedItems.removeIf { it.name == item.name }
            } else {
                val itemToUpdate = updatedItems.find { it.name == item.name }
                itemToUpdate?.quantity = newQuantity
            }
            currentState.copy(
                items = updatedItems,
                totalPrice = calculateTotalPrice(updatedItems)
            )
        }
    }
    private fun calculateTotalPrice(items: List<OrderItem>): Double {
        return items.sumOf { it.price * it.quantity }
    }
    fun resetOrder() {
        _uiState.value = OrderUiState()
    }
}
