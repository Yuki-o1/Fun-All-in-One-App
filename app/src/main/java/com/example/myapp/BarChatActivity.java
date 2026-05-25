package com.example.myapp;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Context;
import android.graphics.Color;
import android.os.Bundle;
import android.util.Log;
import android.widget.ImageView;

import com.bumptech.glide.Glide;
import com.github.mikephil.charting.charts.BarChart;
import com.github.mikephil.charting.components.Legend;
import com.github.mikephil.charting.components.XAxis;
import com.github.mikephil.charting.data.BarData;
import com.github.mikephil.charting.data.BarDataSet;
import com.github.mikephil.charting.data.BarEntry;
import com.github.mikephil.charting.utils.ColorTemplate;
import com.youth.banner.Banner;
import com.youth.banner.BannerConfig;
import com.youth.banner.Transformer;
import com.youth.banner.listener.OnBannerListener;
import com.youth.banner.loader.ImageLoader;

import java.util.ArrayList;

public class BarChatActivity extends BaseActivity implements OnBannerListener {
    private Banner banner; //轮播控件
    private ArrayList<String> list_path;  //四个图片的地址
    private ArrayList<String> list_title; //四个名字
    public BarChart barChart; // 定义柱形图
    private ArrayList<BarEntry> entries=new ArrayList<BarEntry>(); //数据集合
    public BarDataSet dataSet;
    //y轴值
    public ArrayList<String> labels=new ArrayList<String>();
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_bar_chat);
        //初始化控件
        initView();
        barChart=(BarChart)findViewById(R.id.bar_chat);
        //添加数据
        initEntriesData();
        //添加X轴值
        initLableData();
        show(); //显示图表
    }
    private void show()
    {
        dataSet=new BarDataSet(entries,"书籍销量（本）");
        dataSet.setColors(ColorTemplate.COLORFUL_COLORS);
        BarData data=new BarData(labels,dataSet);
        //关闭Y轴
        barChart.getAxisRight().setEnabled(false);
        //X轴显示到下面
        barChart.getXAxis().setPosition(XAxis.XAxisPosition.BOTTOM);
        //装载数据
        barChart.setData(data);
        barChart.animateY(2000);//动画时长
        barChart.setDescription("");
        barChart.setDescriptionTextSize(14f);
        barChart.setDescriptionColor(Color.BLACK);
        //设置比例图
        Legend mLegend=barChart.getLegend();
        mLegend.setEnabled(false);

    }
    private void initLableData()
    {
        labels.add("一月");
        labels.add("二月");
        labels.add("三月");
        labels.add("四月");
        labels.add("五月");
        labels.add("六月");
        labels.add("七月");
        labels.add("八月");
        labels.add("九月");
        labels.add("十月");
        labels.add("十一月");
        labels.add("十二月");
    }
    private void initEntriesData()
    {
        entries.add(new BarEntry(400f,0));
        entries.add(new BarEntry(800f,1));
        entries.add(new BarEntry(600f,2));
        entries.add(new BarEntry(1500f,3));
        entries.add(new BarEntry(400f,4));
        entries.add(new BarEntry(500f,5));
        entries.add(new BarEntry(900f,6));
        entries.add(new BarEntry(600f,7));
        entries.add(new BarEntry(700f,8));
        entries.add(new BarEntry(1300f,9));
        entries.add(new BarEntry(1900f,10));
        entries.add(new BarEntry(2000f,11));
    }
    private  void initView()
    {
        banner=(Banner)findViewById(R.id.lunbo);
        //初始化两个集合
        list_path=new ArrayList<>();
        list_title=new ArrayList<>(); //标题
        list_path.add("https://img2.baidu.com/it/u=1287560213,406414172&fm=253&fmt=auto&app=138&f=GIF?w=1078&h=462");
        list_path.add("https://inews.gtimg.com/newsapp_match/0/14596306372/0");
        list_path.add("https://img1.baidu.com/it/u=3552437981,1555877073&fm=253&fmt=auto&app=138&f=JPEG?w=500&h=313");
        list_path.add("https://t12.baidu.com/it/u=2928326131,173112524&fm=30&app=106&f=PNG?w=640&h=225&s=7F02438518603803409189C103009093");
        list_title.add("好好学习");
        list_title.add("天天向上");
        list_title.add("热爱劳动");
        list_title.add("卫生文明");
        //设置样式
        banner.setBannerStyle(BannerConfig.CIRCLE_INDICATOR_TITLE_INSIDE);
        //设置图片加载器
        banner.setImageLoader(new MyLoader());
        //设置图片地址
        banner.setImages(list_path);
        //设置动画效果
        banner.setBannerAnimation(Transformer.Default);
        //设置标题
        banner.setBannerTitles(list_title);
        //设置轮播间隔时间
        banner.setDelayTime(3000); //3秒一张
        //是否设置为自动
        banner.isAutoPlay(true);
        // 设置指示器
        banner.setIndicatorGravity(BannerConfig.CENTER)
                .setOnBannerListener(this)
                .start();  //启动
    }

    @Override
    public void OnBannerClick(int position) {  //点击轮播图，打开一个东西
        Log.i("tag","你点了第"+position+"张轮播图");
    }

    //自定义图片加载器
    private class MyLoader extends ImageLoader
    {
        @Override
        public void displayImage(Context context, Object path, ImageView imageView) {
            Glide.with(context).load((String) path).into(imageView); //加载网络图片
        }
    }
}

