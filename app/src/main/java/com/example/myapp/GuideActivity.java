package com.example.myapp;

import androidx.appcompat.app.AppCompatActivity;
import androidx.viewpager.widget.ViewPager;

import android.os.Bundle;
import android.view.Gravity;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;

import java.util.ArrayList;
import java.util.List;

public class GuideActivity extends BaseActivity implements ViewPager.OnPageChangeListener {
    private ViewPageAdapter mAdapter; //滑动页适配器
    private List<Integer> mPictureList; //滑动页的图片的集合
    private LinearLayout mpointsetLayout; //放底下的小圆点
    private  ViewPager mViewPager; //滑动页控件
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.guide_show);  //设置引导页界面
        initData(); //初始化图片集合
        initView(); //控件初始化
        initpoint(); // 圆点初始化显示
        setViewPager(); //绑定数据
    }
    private void setViewPager()
    {
        mAdapter=new ViewPageAdapter(this,mPictureList);
        mViewPager.setAdapter(mAdapter); //滑动页绑定适配器
        mViewPager.setOnPageChangeListener(this);
        mViewPager.setCurrentItem(0); //默认显示第一页
    }
    private void initpoint() //第一个圆点是橙色，其他的是灰色
    {
        mpointsetLayout.removeAllViews(); //清空线性布局
        for(int i=0;i<mPictureList.size();i++)
        {
            ImageView imageView=new ImageView(this); //生成小圆点图片
            if (i==0)
            {
                imageView.setBackgroundResource(R.drawable.page_indicator_focused); //第一张为橙色
            }
            else
            {
                imageView.setBackgroundResource(R.drawable.page_indicator_unfocused);//否则为灰色
            }
            //设置图片的属性，大小，居中
            imageView.setLayoutParams(new LinearLayout.LayoutParams(20,20, Gravity.CENTER));
            FrameLayout.LayoutParams params=new FrameLayout.LayoutParams(new ViewGroup.LayoutParams(50,50));
            params.leftMargin=50; //左边距
            params.rightMargin=50;
            mpointsetLayout.addView(imageView,params); // 将图片加入布局
        }
    }
    private void initView()
    {
        mpointsetLayout=(LinearLayout)findViewById(R.id.point_show_layout);
        mViewPager=(ViewPager)findViewById(R.id.picture_show_vp); // 初始化滑动页控件
    }
    private void initData() //放图片和控件
    {
        mPictureList=new ArrayList<Integer>(); //初始化集合
        mPictureList.add(R.drawable.bj12);
        mPictureList.add(R.drawable.bj11);
        mPictureList.add(R.drawable.bj13); //放三张图片到集合中

    }
    @Override
    public void onPageScrolled(int position, float positionOffset, int positionOffsetPixels) {

    }

    @Override  //页面发生变化时
    public void onPageSelected(int position) {
        selectPointShow(position); //圆点发生变化
    }

    @Override
    public void onPageScrollStateChanged(int state) {

    }
    private void selectPointShow(int index)
    {
        for (int i=0;i<mpointsetLayout.getChildCount();i++) //对孩子做遍历
        {
            ImageView imageView=(ImageView)mpointsetLayout.getChildAt(i); //初始化该图片
            if (i==index) //当前页面和索引号相同，圆点是橙色
            {
                imageView.setBackgroundResource(R.drawable.page_indicator_focused);
            }
            else
            {
                imageView.setBackgroundResource(R.drawable.page_indicator_unfocused);
            }
        }
    }
}

