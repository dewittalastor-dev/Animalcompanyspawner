package com.animalcompany.spawner;

import android.app.Activity;
import android.os.Bundle;
import android.graphics.Color;
import android.view.Gravity;
import android.widget.*;
import android.text.TextWatcher;
import android.text.Editable;
import java.util.*;

public class MainActivity extends Activity {

    LinearLayout root, items;
    EditText search;
    String selected = "";

    String[] catalog = {
        "Food", "Tools", "Weapons", "Collectibles", "Gadgets", "Materials", "Other Items"
    };

    @Override
    public void onCreate(Bundle b) {
        super.onCreate(b);

        root = new LinearLayout(this);
        root.setOrientation(1);
        root.setPadding(24,30,24,20);
        root.setBackgroundColor(Color.rgb(15,18,30));

        TextView title = new TextView(this);
        title.setText("ANIMAL COMPANY");
        title.setTextColor(Color.CYAN);
        title.setTextSize(27);
        title.setGravity(Gravity.CENTER);
        root.addView(title);

        TextView subtitle = new TextView(this);
        subtitle.setText("ITEM SPAWNER  |  QUEST EDITION");
        subtitle.setTextColor(Color.WHITE);
        subtitle.setGravity(Gravity.CENTER);
        subtitle.setPadding(0,10,0,25);
        root.addView(subtitle);

        search = new EditText(this);
        search.setHint("Search items...");
        search.setSingleLine(true);
        search.setTextColor(Color.WHITE);
        search.setHintTextColor(Color.GRAY);
        root.addView(search);

        items = new LinearLayout(this);
        items.setOrientation(1);

        ScrollView scroll = new ScrollView(this);
        scroll.addView(items);
        root.addView(scroll, new LinearLayout.LayoutParams(
            -1, 0, 1
        ));

        Button spawn = new Button(this);
        spawn.setText("SPAWN SELECTED ITEM");
        root.addView(spawn);

        spawn.setOnClickListener(v -> {
            Toast.makeText(this,
                selected.isEmpty()
                ? "Select an item first"
                : "Game spawning integration is not connected",
                Toast.LENGTH_LONG).show();
        });

        search.addTextChangedListener(new TextWatcher() {
            public void beforeTextChanged(CharSequence s,int a,int c,int d){}
            public void onTextChanged(CharSequence s,int a,int before,int count){
                showItems(s.toString());
            }
            public void afterTextChanged(Editable e){}
        });

        showItems("");
        setContentView(root);
    }

    void showItems(String query) {
        items.removeAllViews();

        for(String item : catalog) {
            if(!item.toLowerCase().contains(query.toLowerCase()))
                continue;

            Button button = new Button(this);
            button.setText(item);
            items.addView(button);

            button.setOnClickListener(v -> {
                selected = item;
                Toast.makeText(this,
                    "Selected: " + item,
                    Toast.LENGTH_SHORT).show();
            });
        }
    }
}
