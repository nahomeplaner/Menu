package com.example.foodapp.shared.remote

import com.example.foodapp.shared.model.Order
import com.google.firebase.database.DataSnapshot
import com.google.firebase.database.DatabaseError
import com.google.firebase.database.FirebaseDatabase
import com.google.firebase.database.ValueEventListener

class FirebaseOrderService {

    private val db = FirebaseDatabase.getInstance().getReference("orders")

    // Place a new order (Customer App)
    fun placeOrder(order: Order, onComplete: (Boolean) -> Unit) {
        val id = order.orderId.ifEmpty { db.push().key ?: "" }
        val finalOrder = order.copy(orderId = id)
        
        db.child(id).setValue(finalOrder).addOnCompleteListener {
            onComplete(it.isSuccessful)
        }
    }

    // Listen to orders in real-time (Supplier App)
    fun listenToOrders(onUpdate: (List<Order>) -> Unit) {
        db.addValueEventListener(object : ValueEventListener {
            override fun onDataChange(snapshot: DataSnapshot) {
                val orders = snapshot.children.mapNotNull { it.getValue(Order::class.java) }
                onUpdate(orders.sortedByDescending { it.timestamp })
            }
            override fun onCancelled(error: DatabaseError) {}
        })
    }

    // Update status (e.g., PENDING -> PREPARING)
    fun updateOrderStatus(orderId: String, newStatus: String, onComplete: (Boolean) -> Unit) {
        db.child(orderId).child("status").setValue(newStatus).addOnCompleteListener {
            onComplete(it.isSuccessful)
        }
    }
}
