package com.example.myapp;

import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;

import java.util.Random;

public class PokeActivity extends BaseActivity {
    private TextView output; //输出的结果
    private ImageView imageFace; //笑脸
    private ImageView image1,image2,image3; // 三张牌
    private Button button_s,button_e;
    private static int[] poker={R.drawable.poker_a,R.drawable.poker_2,R.drawable.poker_3};

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_poke);
        //初始化控件
        initView();
        randomxp(); //洗牌
        //点击牌1，监听是否选中了黑桃A
        image1.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                image1.setImageDrawable(getResources().getDrawable(poker[0]));
                image2.setImageDrawable(getResources().getDrawable(poker[1]));
                image3.setImageDrawable(getResources().getDrawable(poker[2]));
                //设置另两张的透明度
                image2.setAlpha(100);//设置没有选中的牌渐隐
                image3.setAlpha(100);
                if (poker[0]==R.drawable.poker_a) //说明选中了
                {
                    output.setText("WOW，选对了，你很牛，你怎么做到的！");
                    imageFace.setImageDrawable(getResources().getDrawable(R.drawable.qq_suprise));
                }
                else
                {
                    output.setText("真遗憾，这次运气不好，再来一次吧!");
                    imageFace.setImageDrawable(getResources().getDrawable(R.drawable.qq_despise));

                }

            }
        });
        //点击牌2，监听是否选中了黑桃A
        image2.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                image1.setImageDrawable(getResources().getDrawable(poker[0]));
                image2.setImageDrawable(getResources().getDrawable(poker[1]));
                image3.setImageDrawable(getResources().getDrawable(poker[2]));
                //设置另两张的透明度
                image1.setAlpha(100);//设置没有选中的牌渐隐
                image3.setAlpha(100);
                if (poker[1]==R.drawable.poker_a) //说明选中了
                {
                    output.setText("WOW，选对了，你很牛，你怎么做到的！");
                    imageFace.setImageDrawable(getResources().getDrawable(R.drawable.qq_suprise));
                }
                else
                {
                    output.setText("真遗憾，这次运气不好，再来一次吧!");
                    imageFace.setImageDrawable(getResources().getDrawable(R.drawable.qq_despise));

                }
            }
        });
        //点击牌3，监听是否选中了黑桃A
        image3.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                image1.setImageDrawable(getResources().getDrawable(poker[0]));
                image2.setImageDrawable(getResources().getDrawable(poker[1]));
                image3.setImageDrawable(getResources().getDrawable(poker[2]));
                //设置另两张的透明度
                image1.setAlpha(100);//设置没有选中的牌渐隐
                image2.setAlpha(100);
                if (poker[2]==R.drawable.poker_a) //说明选中了
                {
                    output.setText("WOW，选对了，你很牛，你怎么做到的！");
                    imageFace.setImageDrawable(getResources().getDrawable(R.drawable.qq_suprise));
                }
                else
                {
                    output.setText("真遗憾，这次运气不好，再来一次吧!");
                    imageFace.setImageDrawable(getResources().getDrawable(R.drawable.qq_despise));
                }
            }
        });
        //启动按钮
        button_s.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                output.setText("猜猜看黑桃A是哪一张？");
                imageFace.setImageDrawable(getResources().getDrawable(R.drawable.qq_laugh));
                image1.setImageDrawable(getResources().getDrawable(R.drawable.poker_back));
                image2.setImageDrawable(getResources().getDrawable(R.drawable.poker_back));
                image3.setImageDrawable(getResources().getDrawable(R.drawable.poker_back));
                image1.setAlpha(255); //完全不够明
                image2.setAlpha(255);
                image3.setAlpha(255);
                randomxp(); //重新洗牌
            }
        });
        button_e.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish();//退出程序
            }
        });
    }
    private void randomxp()
    {
        Random random=new Random(); //产生随机数对象
        int temp1=0;
        int temp2=0; //下标
        for (int i=0;i<3;i++)
        {
            temp1=random.nextInt(3);//产生一个0-2的随机数
            temp2=poker[i];//把当前的扑克存起来
            //交换当前扑克和随机数存的扑克
            poker[i]=poker[temp1];
            poker[temp1]=temp2;
        }

    }
    private void initView() //初始化所有控件
    {
        output=(TextView)findViewById(R.id.output);
        imageFace=(ImageView)findViewById(R.id.imageface);
        image1=(ImageView)findViewById(R.id.image1);
        image2=(ImageView)findViewById(R.id.image2);
        image3=(ImageView)findViewById(R.id.image3);
        button_e=(Button)findViewById(R.id.end);
        button_s=(Button)findViewById(R.id.start);

    }
}
