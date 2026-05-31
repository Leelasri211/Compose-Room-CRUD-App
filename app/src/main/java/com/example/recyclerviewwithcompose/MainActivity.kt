package com.example.recyclerviewwithcompose

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.viewModels
import androidx.compose.material3.MaterialTheme
import com.example.recyclerviewwithcompose.ui.ItemListScreen
import com.example.recyclerviewwithcompose.viewmodel.ItemViewModel


class MainActivity : ComponentActivity() {

    private val viewModel: ItemViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme  {
                ItemListScreen(viewModel = viewModel)
            }
        }
    }
}