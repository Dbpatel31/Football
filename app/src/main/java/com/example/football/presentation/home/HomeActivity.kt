package com.example.football.presentation.home

import android.os.Bundle
import android.util.Log
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.football.data.mapper.toData
import com.example.football.data.model.Data
import com.example.football.databinding.ActivityHomeBinding
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.launch

@AndroidEntryPoint
class HomeActivity : AppCompatActivity() {
    private lateinit var b: ActivityHomeBinding
    private val viewModel : HomeViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
//        enableEdgeToEdge()
        b= ActivityHomeBinding.inflate(layoutInflater)
        setContentView(b.root)
//        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
//            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
//            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
//            insets
//        }
        val recyclerView= b.recyclerView
        recyclerView.layoutManager=LinearLayoutManager(this)
        val adapter= PlayerAdapter()
        recyclerView.adapter= adapter

        lifecycleScope.launch {
           viewModel.playersFromDB.collect{ list->
               Log.d("DB_FLOW", "Players: ${list.size}")
               val dataList = list.map { it.toData() }
               Log.d("DB_FLOW", "Mapped Data: ${dataList.size}")
               adapter.submitList(dataList)
           }
        }
        lifecycleScope.launch {
            viewModel.fecthPlayers()
        }
    }
}