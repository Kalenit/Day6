package com.example.flowersmarket

import android.os.Bundle
import android.util.Log
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.lifecycle.ViewModelProvider
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.flowersmarket.databinding.ActivityMainBinding
import com.example.flowersmarket.ui.FlowersAdapter
import com.example.flowersmarket.viewmodel.FlowersViewModel


/**
 * 1 initialize the VM object
 * 2 Observer the changes in livedata
 * 3 Assign the value to recyclerview adapter
 */
class MainActivity : AppCompatActivity() {

    private lateinit var viewModel: FlowersViewModel
    private lateinit var binding: ActivityMainBinding
    private lateinit var adapter: FlowersAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)


        // setup recyclerview
        setUpRecyclerView()
        setUpViewModel()
        observeData()
        viewModel.fetchFlowers()



        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }

    private fun setUpRecyclerView() {
        binding.rvFlowers.layoutManager = LinearLayoutManager(this)

    }

    private fun observeData() {
        // error, loading , success
        viewModel.flowers.observe(this){ flowers ->
            Log.i("Data", flowers[0].name)
            // recyclerview UI
            binding.rvFlowers.adapter= FlowersAdapter(flowers)

        }

        viewModel.loading.observe(this){ isLoading ->
            // progressDialog
        }
        viewModel.error.observe(this){ errorMsg ->
            Toast.makeText(this, errorMsg, Toast.LENGTH_LONG).show()
                //error UI

        }


    }

    private fun setUpViewModel() {
        // TODO: Hilt DI
        viewModel = ViewModelProvider(this)[FlowersViewModel::class.java]
    }
}