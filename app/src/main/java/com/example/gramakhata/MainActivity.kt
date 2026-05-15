//package com.example.gramakhata
//
//import android.content.Intent
//import android.net.Uri
//import android.os.Bundle
//import androidx.activity.ComponentActivity
//import androidx.activity.compose.setContent
//import androidx.activity.enableEdgeToEdge
//import androidx.compose.foundation.layout.*
//import androidx.compose.foundation.lazy.LazyColumn
//import androidx.compose.foundation.lazy.items
//import androidx.compose.material3.*
//import androidx.compose.runtime.*
//import androidx.compose.ui.Modifier
//import androidx.compose.ui.platform.LocalContext
//import androidx.compose.ui.unit.dp
//import androidx.navigation.NavController
//import androidx.navigation.compose.*
//import com.example.gramakhata.ui.theme.GramaKhataTheme
//
//class MainActivity : ComponentActivity() {
//
//    companion object {
//        val customerList = mutableStateListOf<Customer>()
//    }
//
//    override fun onCreate(savedInstanceState: Bundle?) {
//        super.onCreate(savedInstanceState)
//
//        enableEdgeToEdge()
//
//        setContent {
//
//            GramaKhataTheme {
//
//                val navController = rememberNavController()
//
//                Scaffold { innerPadding ->
//
//                    NavHost(
//                        navController = navController,
//                        startDestination = "home",
//                        modifier = Modifier.padding(innerPadding)
//                    ) {
//
//                        composable("home") {
//                            HomeScreen(navController)
//                        }
//
//                        composable("add_customer") {
//                            AddCustomerScreen(navController)
//                        }
//                    }
//                }
//            }
//        }
//    }
//}
//
//@Composable
//fun HomeScreen(navController: NavController) {
//
//    val context = LocalContext.current
//
//    Column(
//        modifier = Modifier
//            .fillMaxSize()
//            .padding(16.dp)
//    ) {
//
//        Text(
//            text = "Grama Khata",
//            style = MaterialTheme.typography.headlineMedium,
//            color = MaterialTheme.colorScheme.primary
//        )
//
//        Spacer(modifier = Modifier.height(16.dp))
//
//        LazyColumn(
//            modifier = Modifier.weight(1f)
//        ) {
//
//            items(MainActivity.customerList) { customer ->
//
//                Card(
//                    colors = CardDefaults.cardColors(
//                        containerColor = MaterialTheme.colorScheme.primaryContainer
//                    ),
//                    modifier = Modifier
//                        .fillMaxWidth()
//                        .padding(vertical = 6.dp)
//                ) {
//
//                    Column(
//                        modifier = Modifier.padding(16.dp)
//                    ) {
//
//                        Text(
//                            text = "Name: ${customer.name}",
//                            style = MaterialTheme.typography.titleMedium
//                        )
//
//                        Text(text = "Phone: ${customer.phone}")
//
//                        Spacer(modifier = Modifier.height(8.dp))
//
//                        Text(
//                            text = "Due: ₹${customer.due}",
//                            style = MaterialTheme.typography.bodyLarge
//                        )
//
//                        Spacer(modifier = Modifier.height(12.dp))
//
//                        Row(
//                            modifier = Modifier.fillMaxWidth(),
//                            horizontalArrangement = Arrangement.SpaceBetween
//                        ) {
//
//                            Button(
//                                onClick = {
//                                    customer.due += 100
//                                },
//                                colors = ButtonDefaults.buttonColors(
//                                    containerColor = MaterialTheme.colorScheme.secondary
//                                )
//                            ) {
//                                Text("+₹100")
//                            }
//
//                            Button(
//                                colors = ButtonDefaults.buttonColors(
//                                    containerColor = MaterialTheme.colorScheme.error
//                                ),
//                                onClick = {
//                                    MainActivity.customerList.remove(customer)
//                                }
//                            ) {
//                                Text("Delete")
//                            }
//                        }
//
//                        Spacer(modifier = Modifier.height(12.dp))
//
//                        Button(
//                            onClick = {
//
//                                val message =
//                                    "Namaskara ${customer.name}, your due amount is ₹${customer.due}"
//
//                                val intent = Intent(Intent.ACTION_VIEW)
//
//                                intent.data = Uri.parse(
//                                    "https://wa.me/${customer.phone}?text=${Uri.encode(message)}"
//                                )
//
//                                context.startActivity(intent)
//                            },
//                            modifier = Modifier.fillMaxWidth()
//                        ) {
//                            Text("WhatsApp Reminder")
//                        }
//                    }
//                }
//            }
//        }
//
//        Button(
//            onClick = {
//                navController.navigate("add_customer")
//            },
//            modifier = Modifier.fillMaxWidth(),
//            colors = ButtonDefaults.buttonColors(
//                containerColor = MaterialTheme.colorScheme.primary
//            )
//        ) {
//            Text("Add Customer")
//        }
//    }
//}
//
//@Composable
//fun AddCustomerScreen(navController: NavController) {
//
//    var name by remember { mutableStateOf("") }
//    var phone by remember { mutableStateOf("") }
//
//    Column(
//        modifier = Modifier
//            .fillMaxSize()
//            .padding(16.dp)
//    ) {
//
//        Text(
//            text = "Add Customer",
//            style = MaterialTheme.typography.headlineMedium
//        )
//
//        Spacer(modifier = Modifier.height(16.dp))
//
//        OutlinedTextField(
//            value = name,
//            onValueChange = {
//                name = it
//            },
//            label = {
//                Text("Customer Name")
//            },
//            modifier = Modifier.fillMaxWidth()
//        )
//
//        Spacer(modifier = Modifier.height(8.dp))
//
//        OutlinedTextField(
//            value = phone,
//            onValueChange = {
//                phone = it
//            },
//            label = {
//                Text("Phone Number")
//            },
//            modifier = Modifier.fillMaxWidth()
//        )
//
//        Spacer(modifier = Modifier.height(16.dp))
//
//        Button(
//            onClick = {
//
//                if (name.isNotEmpty() && phone.isNotEmpty()) {
//
//                    MainActivity.customerList.add(
//                        Customer(
//                            name = name,
//                            phone = phone
//                        )
//                    )
//                }
//
//                navController.popBackStack()
//            },
//            modifier = Modifier.fillMaxWidth()
//        ) {
//            Text("Save Customer")
//        }
//    }
//}
package com.example.gramakhata

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import androidx.navigation.compose.*
import com.example.gramakhata.ui.theme.GramaKhataTheme

class MainActivity : ComponentActivity() {

    companion object {
        val customerList = mutableStateListOf<Customer>()
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        enableEdgeToEdge()

        setContent {
            GramaKhataTheme {

                val navController = rememberNavController()

                Scaffold { innerPadding ->

                    NavHost(
                        navController = navController,
                        startDestination = "home",
                        modifier = Modifier.padding(innerPadding)
                    ) {

                        composable("home") {
                            HomeScreen(navController)
                        }

                        composable("add_customer") {
                            AddCustomerScreen(navController)
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun HomeScreen(navController: NavController) {

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {

        Text(
            text = "Grama Khata",
            style = MaterialTheme.typography.headlineMedium
        )

        Spacer(modifier = Modifier.height(16.dp))

        LazyColumn(
            modifier = Modifier.weight(1f)
        ) {

            items(MainActivity.customerList) { customer ->

                var dueText by remember { mutableStateOf("") }

                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 8.dp),
                    colors = CardDefaults.cardColors(
                        containerColor = MaterialTheme.colorScheme.primaryContainer
                    )
                ) {

                    Column(
                        modifier = Modifier.padding(16.dp)
                    ) {

                        Text("Name: ${customer.name}")
                        Text("Phone: ${customer.phone}")
                        Text("Due: ₹${customer.due}")

                        Spacer(modifier = Modifier.height(8.dp))

                        OutlinedTextField(
                            value = dueText,
                            onValueChange = {
                                dueText = it
                            },
                            label = {
                                Text("Enter Due Amount")
                            },
                            modifier = Modifier.fillMaxWidth()
                        )

                        Spacer(modifier = Modifier.height(8.dp))

                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {

                            Button(
                                onClick = {

                                    val amount = dueText.toIntOrNull()

                                    if (amount != null) {
                                        customer.due += amount
                                        dueText = ""
                                    }
                                },
                                colors = ButtonDefaults.buttonColors(
                                    containerColor = MaterialTheme.colorScheme.primary
                                )
                            ) {
                                Text("Update Due")
                            }

                            Button(
                                onClick = {
                                    MainActivity.customerList.remove(customer)
                                },
                                colors = ButtonDefaults.buttonColors(
                                    containerColor = MaterialTheme.colorScheme.error
                                )
                            ) {
                                Text("Delete")
                            }
                        }

                        Spacer(modifier = Modifier.height(8.dp))

                        val context = LocalContext.current

                        Button(
                            onClick = {

                                val message =
                                    "Namaskara ${customer.name}, your due amount is ₹${customer.due}"

                                val url =
                                    "https://wa.me/91${customer.phone}?text=${Uri.encode(message)}"

                                val intent = Intent(Intent.ACTION_VIEW)
                                intent.data = Uri.parse(url)

                                context.startActivity(intent)
                            },
                            modifier = Modifier.fillMaxWidth(),
                            colors = ButtonDefaults.buttonColors(
                                containerColor = MaterialTheme.colorScheme.tertiary
                            )
                        ) {
                            Text("WhatsApp Reminder")
                        }
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(8.dp))

        Button(
            onClick = {
                navController.navigate("add_customer")
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Add Customer")
        }
    }
}

@Composable
fun AddCustomerScreen(navController: NavController) {

    var name by remember { mutableStateOf("") }
    var phone by remember { mutableStateOf("") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {

        Text(
            text = "Add Customer",
            style = MaterialTheme.typography.headlineMedium
        )

        Spacer(modifier = Modifier.height(16.dp))

        OutlinedTextField(
            value = name,
            onValueChange = {
                name = it
            },
            label = {
                Text("Customer Name")
            },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(8.dp))

        OutlinedTextField(
            value = phone,
            onValueChange = {
                phone = it
            },
            label = {
                Text("Phone Number")
            },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(16.dp))

        Button(
            onClick = {

                if (name.isNotEmpty() && phone.isNotEmpty()) {

                    MainActivity.customerList.add(
                        Customer(
                            name = name,
                            phone = phone
                        )
                    )
                }

                navController.popBackStack()
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Save Customer")
        }
    }
}