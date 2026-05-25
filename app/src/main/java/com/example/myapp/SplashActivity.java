package com.example.myapp;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;

public class SplashActivity extends BaseActivity {
    private static final int ENTER_HOME=0x01; //当为1时，进入到App主页
    private static final int ENTER_SPLASH=0x00; //当为0时，进入到引导页，滑动页
    private static final String FILE_NAME="first"; //存储文件的名字，"isfirst"变量判断是true还是false
    private int waitTime=3*1000; // 首页停留3秒
    private SharedPreferences sharedPreferences; // 定义一个简单存储对象
    private Handler mHandler; //定义一个消息处理对象
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.splash);  //设置启动的界面
        getPreference(); //打开文件
        handlerMessage(); //接收消息
        into(); //发送消息
    }
    private void handlerMessage() //接收消息
    {
        mHandler=new Handler(new Handler.Callback() {
            @Override
            public boolean handleMessage(Message msg) {  //消息处理
                if (msg.what==ENTER_HOME) //不是第一次运行，跳转主页
                {
                    Intent mHomeIntent=new Intent(SplashActivity.this, MainActivity.class);
                    startActivity(mHomeIntent); //执行跳转
                }
                else
                { //如果是第一次运行，修改存储的值，把isfirst由true改成flase
                    SharedPreferences.Editor mEditor=sharedPreferences.edit(); //初始化编辑对象
                    mEditor.putBoolean("isFirst",false); // 修改值
                    mEditor.commit(); //提交
                    Intent mHomeIntent=new Intent(SplashActivity.this,GuideActivity.class);//跳转引导页
                    startActivity(mHomeIntent); //执行跳转
                }
                finish(); //关闭自己，启动页面关闭
                return false;
            }
        });


    }
    //发送消息
    private void into()
    {
        if (sharedPreferences.getBoolean("isFirst",true)) //判断是否第一次运行
        {
            mHandler.sendEmptyMessageDelayed(ENTER_SPLASH,waitTime); //发送一条空消息，消息参数0,延迟3秒发送
        }
        else
        {
            mHandler.sendEmptyMessageDelayed(ENTER_HOME,waitTime); //发送一条空消息，消息参数1,延迟3秒发送
        }

    }

    //打开文件
    private void getPreference()
    {
        sharedPreferences=getSharedPreferences(FILE_NAME, Context.MODE_PRIVATE); //以私有模式打开文件

    }


}
