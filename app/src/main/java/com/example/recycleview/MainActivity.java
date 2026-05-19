package com.example.recycleview;

import android.annotation.SuppressLint;
import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.recycleview.Adapters.FoodAdapter;
import com.example.recycleview.Models.FoodModels;

import java.util.ArrayList;


    public class MainActivity extends AppCompatActivity {

        RecyclerView recyclerView;
        @SuppressLint("MissingInflatedId")
        @Override
        protected void onCreate(Bundle savedInstanceState) {
            super.onCreate(savedInstanceState);
            setContentView(R.layout.activity_main);
            recyclerView = findViewById(R.id.reView);

            ArrayList<FoodModels> arrlist = new ArrayList<>();
            arrlist.add(new FoodModels(R.drawable.burger , " Burger"));
            arrlist.add(new FoodModels(R.drawable.bird1,  "Sparrow"));
            arrlist.add(new FoodModels(R.drawable.coffee,  "Coffee"));
            arrlist.add(new FoodModels(R.drawable.apple,  "Apple Tree"));


            //now using the Adapter

            FoodAdapter adapter = new FoodAdapter(arrlist, this);
            recyclerView.setAdapter(adapter);

            //vertical linear layout manager
            LinearLayoutManager layoutManager = new LinearLayoutManager(this);
            recyclerView.setLayoutManager(layoutManager);
        }
    }
