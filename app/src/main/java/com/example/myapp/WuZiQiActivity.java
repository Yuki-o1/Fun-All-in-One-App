package com.example.myapp;

import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;

public class WuZiQiActivity extends BaseActivity {
    private WuZi wuzi;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.actitvity_wuziqi);
        wuzi=(WuZi) findViewById(R.id.wuziqi);
    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.main,menu);
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        int id=item.getItemId();
        if (id==R.id.setting){
            wuzi.restart();
            return true;
        }
        return super.onOptionsItemSelected(item);
    }
}
