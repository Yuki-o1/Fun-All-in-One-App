package com.example.myapp;



import android.os.Bundle;

import androidx.appcompat.app.ActionBar;
import androidx.appcompat.app.AppCompatActivity;

public class BaseActivity extends AppCompatActivity {
    //其他Activity继承自它
    //基础类设置为全屏，无标题题栏
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        ActionBar actionBar=getSupportActionBar(); // 初始化标题栏
        if (actionBar!=null)  //判断有没有标题栏
        {
            // 如果有，隐藏
            actionBar.hide(); //调用方法隐藏标题
        }
    }
}

