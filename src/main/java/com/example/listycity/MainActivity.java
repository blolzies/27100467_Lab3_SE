package com.example.listycity;

import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ListView;
import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;
import java.util.Arrays;


public class MainActivity extends AppCompatActivity implements AddCityFragment.AddCityDialogListener {

    ListView cityList;
    CityArrayAdapter cityAdapter;
    ArrayList<City> dataList;
    int selectedPosition = -1;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        cityList = findViewById(R.id.city_list);


        final EditText addCityEditText = findViewById(R.id.add_city_editText);
        Button addCityButton = findViewById(R.id.add_city_button);
        Button deleteCityButton = findViewById(R.id.delete_city_button);


        String[] cities = {"Layyah", "Gojal", "Mandi Bahauddin", "Spin Boldak", "Zhob", "Ismaila", "Mahudand", "Bhakkar", "Sehwan"};
        String[] provinces = {"Punjab", "GB", "Punjab", "Kandahar", "Balochistan", "KP", "KP", "Punjab", "Sindh"};

        dataList = new ArrayList<>();
        for (int i = 0; i < cities.length; i++) {
            dataList.add(new City(cities[i], provinces[i]));
        }


        cityAdapter = new CityArrayAdapter(this, dataList);
        cityList.setAdapter(cityAdapter);


        addCityButton.setOnClickListener(v -> {
            new AddCityFragment().show(getSupportFragmentManager(), "ADD_CITY");
        });


        cityList.setOnItemClickListener((adapterView, view, position, id) -> {
            selectedPosition = position;
            City selectedCity = dataList.get(position);
            AddCityFragment.newInstance(selectedCity).show(getSupportFragmentManager(), "EDIT_CITY");
        });


        deleteCityButton.setOnClickListener(v -> {
            if (selectedPosition != -1) {
                dataList.remove(selectedPosition);
                cityAdapter.notifyDataSetChanged();
                selectedPosition = -1;
            }
        });
    }

    @Override
    public void addCity(City city) {
        cityAdapter.add(city);
        cityAdapter.notifyDataSetChanged();
    }

    @Override
    public void onEditCity(City city, String newName, String newProvince) {
        city.setName(newName);
        city.setProvince(newProvince);
        cityAdapter.notifyDataSetChanged();
    }
}