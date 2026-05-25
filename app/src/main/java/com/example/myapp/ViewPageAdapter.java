package com.example.myapp;

import android.content.Context;
import android.content.Intent;
import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.viewpager.widget.PagerAdapter;
import androidx.viewpager.widget.ViewPager;

import java.util.List;

public class ViewPageAdapter extends PagerAdapter {
    private Context mcontext; //上下文对象
    private List<Integer> mList; //图片的数据集合
    private LayoutInflater mInflater; //定义布局
    public ViewPageAdapter(Context mContext,List<Integer> mList)//构造方法
    {
        this.mcontext=mContext;
        this.mList=mList;
        this.mInflater=(LayoutInflater)mContext.getSystemService(Context.LAYOUT_INFLATER_SERVICE);
    }
    @Override  //返回集合的大小
    public int getCount() {
        return mList.size();
    }

    @Override //判断两个对象是否相同
    public boolean isViewFromObject(@NonNull View view, @NonNull Object object) {
        return view.equals((View) object);
    }

    @NonNull
    @Override //初始化视图，设定显示的界面
    public Object instantiateItem(@NonNull ViewGroup container, int position) {
        View view=(View)mInflater.inflate(R.layout.guide_item,container,false); //滑动页界面
        RelativeLayout mLayout=(RelativeLayout)view.findViewById(R.id.picture);
        TextView mTextview=(TextView)view.findViewById(R.id.enter_tv);
        mLayout.setBackgroundResource(mList.get(position)); //加载背景图片
        //设置按钮跳转
        if (position==mList.size()-1)   //表示最后一页
        {
            mTextview.setVisibility(View.VISIBLE);
            mTextview.setBackgroundColor(Color.YELLOW);
        }
        else
        {
            mTextview.setVisibility(View.GONE); //不是最后一页，隐藏按钮
        }
        mTextview.setOnClickListener(new View.OnClickListener() { //点击事件
            @Override
            public void onClick(View v) {
                GuideActivity mGactivity=(GuideActivity)mcontext; //定义从哪里开始跳转
                mcontext.startActivity(new Intent(mcontext, MainActivity.class)); // 从引导页跳转到主页
            }
        });
        ((ViewPager)container).addView(view,0); //将视图加入到滑动页
        return view;
    }

    @Override
    public void destroyItem(@NonNull View container, int position, @NonNull Object object) {
        ((ViewPager)container).removeView((View)object);
    }

    @Override
    public int getItemPosition(@NonNull Object object) {
        return POSITION_NONE;
    }
}

