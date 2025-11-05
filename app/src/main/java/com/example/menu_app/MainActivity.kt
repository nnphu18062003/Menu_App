package com.example.menu_app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.verticalScroll
import androidx.compose.ui.Alignment
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Scaffold
import androidx.compose.ui.unit.dp
import com.example.menu_app.model.Menu
import com.example.menu_app.data.DataSource
import com.example.menu_app.ui.theme.Menu_AppTheme
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Menu_AppTheme {
                MenuApp()
            }
        }
    }
}
    @Composable
    fun MenuApp(){
        MenuList(
            menuList = DataSource().loadMenu(),
        )
    }
    @Composable
    fun MenuList(menuList: List<Menu>, modifier: Modifier = Modifier){
        LazyColumn(
            modifier = modifier,
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            items(menuList) { menu ->
                MenuCard(
                    menu = menu
                )
            }
        }
    }
    @Composable
    fun MenuCard(menu: Menu, modifier: Modifier = Modifier){
        Card(modifier = Modifier.padding(horizontal = 8.dp)) {
            Row(
                modifier = Modifier
                    .padding(16.dp)
                    .fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Image(
                    painter = painterResource(id = menu.imageResourceId),
                    contentDescription = stringResource(id = menu.stringResourceId),
                    modifier = Modifier
                        .size(88.dp)
                        .padding(end = 16.dp),
                    contentScale = ContentScale.Crop
                )
                Column(modifier = Modifier.weight(1f),
                    verticalArrangement = Arrangement.spacedBy(4.dp)
                ) {
                   Text(
                       text = LocalContext.current.getString(menu.stringResourceId),
                       style = MaterialTheme.typography.headlineSmall
                   )
                    Text(
                        text = LocalContext.current.getString(menu.descriptionResourceId),
                        style = MaterialTheme.typography.bodyLarge
                    )
                    Text(
                        text = LocalContext.current.getString(menu.priceResourceId),
                        style = MaterialTheme.typography.bodyMedium
                    )
                }
            }
        }

    }
    @Preview
    @Composable
    private fun NguyenNgocPhu()
    {
        MenuCard(
            menu = Menu(R.string.menu1, R.drawable.img_7675, R.string.price1, R.string.description1))
    }

