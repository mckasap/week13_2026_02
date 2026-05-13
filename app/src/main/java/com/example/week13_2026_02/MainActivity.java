package com.example.week13_2026_02;

import android.os.Bundle;
import android.view.ContextMenu;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.widget.Button;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {
    Button b;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        b=(Button) findViewById(R.id.button);
        registerForContextMenu(b);


    }

    @Override
    public void onCreateContextMenu(ContextMenu menu, View v, ContextMenu.ContextMenuInfo menuInfo) {
        super.onCreateContextMenu(menu, v, menuInfo);
        MenuInflater inflater= new MenuInflater(this);
        inflater.inflate(R.menu.menu,menu);
        menu.setHeaderTitle("Menu");

    }


    @Override
    public void onContextMenuClosed(@NonNull Menu menu) {
        super.onContextMenuClosed(menu);
    }

    @Override
    public boolean onContextItemSelected(@NonNull MenuItem item) {


        if(item.getItemId()==R.id.ilk)
                Toast.makeText(this,"İLK MENU",Toast.LENGTH_SHORT).show();
        else if(item.getItemId()==R.id.ikinci)
                Toast.makeText(this,"İkinci",Toast.LENGTH_SHORT).show();
        else if (item.getItemId()==R.id.ucuncu)
                Toast.makeText(this,"üçünüc MENU",Toast.LENGTH_SHORT).show();
         else if (item.getItemId()==R.id.dorduncu)
                Toast.makeText(this,"dördüncü MENU",Toast.LENGTH_SHORT).show();
        return super.onContextItemSelected(item);
        }

    }
