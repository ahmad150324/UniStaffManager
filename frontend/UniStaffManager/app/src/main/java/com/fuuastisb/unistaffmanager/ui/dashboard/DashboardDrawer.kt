package com.fuuastisb.unistaffmanager.ui.dashboard

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.material3.Divider
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import com.fuuastisb.unistaffmanager.R
import com.fuuastisb.unistaffmanager.ui.navigation.Routes
//
//@Composable
//fun DashboardDrawer(
//    items: List<DashboardItem>,
//    onNavigate: (String) -> Unit,
//    onLogout: () -> Unit
//) {
//    Column(
//        modifier = Modifier
//            .fillMaxSize()
//            .background(Color.White)
//    ) {
//
//        Spacer(Modifier.height(64.dp)) // below top bar
//
//        items.forEach { item ->
//            Row(
//                modifier = Modifier
//                    .fillMaxWidth()
//                    .clickable { onNavigate(item.route) }
//                    .padding(16.dp),
//                verticalAlignment = Alignment.CenterVertically
//            ) {
//                Image(
//                    painter = painterResource(item.icon),
//                    contentDescription = item.title,
//                    modifier = Modifier.size(24.dp)
//                )
//                Spacer(Modifier.width(16.dp))
//                Text(item.title,
//                    color = Color. Black)
//            }
//        }
//
//        Spacer(modifier = Modifier.weight(1f))
//
//        Divider()
//        DashboardItem(
//            title = "Change Password",
//            icon = R.drawable.key,   // your icon
//            route = Routes.CHANGE_PASSWORD
////            onClick = {
////                navController.navigate(
////                    Routes.CHANGE_PASSWORD + "?email=$email"
////                )
////            }
//        )
//        Row(
//            modifier = Modifier
//                .fillMaxWidth()
//                .clickable { onLogout() }
//                .padding(16.dp),
//            verticalAlignment = Alignment.CenterVertically
//        ) {
//            Image(
//                painter = painterResource(R.drawable.logout),
//                contentDescription = "Logout",
//                modifier = Modifier.size(24.dp)
//            )
//            Spacer(Modifier.width(16.dp))
//            Text("Logout",
//                color = Color. Black)
//        }
//    }
//}

@Composable
fun DashboardDrawer(
    items: List<DashboardItem>,
    onNavigate: (String) -> Unit,
    onLogout: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.White)
    ) {

        Spacer(Modifier.height(64.dp)) // below TopBar

        // 🔹 Main dashboard items
        items.forEachIndexed { index, item ->
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .clickable { onNavigate(item.route) }
                    .padding(16.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Image(
                    painter = painterResource(item.icon),
                    contentDescription = item.title,
                    modifier = Modifier.size(24.dp)
                )
                Spacer(Modifier.width(16.dp))
                Text(item.title, color = Color.Black)
            }

            // 🔹 If this is the "Home" item (index 0), show a divider
            if (index == 0) {
                Divider(modifier = Modifier.padding(horizontal = 8.dp), color = Color.LightGray)
            }
        }

        Spacer(modifier = Modifier.weight(1f))

        Divider()

        // 🔹 Change Password (ALWAYS above logout)
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .clickable { onNavigate(Routes.CHANGE_PASSWORD) }
                .padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Image(
                painter = painterResource(R.drawable.key),
                contentDescription = null,
                modifier = Modifier.size(24.dp)
            )
            Spacer(Modifier.width(16.dp))
            Text("Change Password", color = Color.Black)
        }

        Divider()

        // 🔹 Logout (ALWAYS last)
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .clickable { onLogout() }
                .padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Image(
                painter = painterResource(R.drawable.logout),
                contentDescription = "Logout",
                modifier = Modifier.size(24.dp)
            )
            Spacer(Modifier.width(16.dp))
            Text("Logout", color = Color.Black)
        }
    }
}
