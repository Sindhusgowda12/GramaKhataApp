//package com.example.gramakhata
//
//import androidx.compose.runtime.mutableStateOf
//import androidx.compose.runtime.getValue
//import androidx.compose.runtime.setValue
//
//class Customer(
//    val name: String,
//    val phone: String,
//    dueAmount: Int = 0
//) {
//    var due by mutableStateOf(dueAmount)
//}
package com.example.gramakhata

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue

class Customer(
    val name: String,
    val phone: String,
    dueAmount: Int = 0
) {
    var due by mutableStateOf(dueAmount)
}