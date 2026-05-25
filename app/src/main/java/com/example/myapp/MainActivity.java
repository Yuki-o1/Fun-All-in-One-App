package com.example.myapp;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.BaseAdapter;
import android.widget.GridView;
import android.widget.ImageView;
import android.widget.TextView;

import java.util.ArrayList;
import java.util.List;

public class MainActivity extends BaseActivity { //程序的主页，图标做各个的入口
    // 定义一个gridview的网格控件
    private GridView gridView;
    //设置图片数组
    private int[] images=new int[]{R.mipmap.yii,R.mipmap.er,R.mipmap.san5,
            R.mipmap.four1,R.mipmap.five2,R.mipmap.six2,R.mipmap.seven2,
            R.mipmap.eight2,R.mipmap.nine1
    };
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        //初始化控件
        initView();
    }
    //跳转方法
    private void startOther(Class cls)
    {
        Intent intent=new Intent(MainActivity.this,cls);
        startActivity(intent); //执行跳转
    }
    private void initView()
    {
        gridView=(GridView)findViewById(R.id.home_gv);
        PictureAdapter adapter=new PictureAdapter(null,images,this);//调用构造方法
        gridView.setAdapter(adapter); // 绑定适配器
        //点击进入到不同的应用界面
        gridView.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> parent, View view, int position, long id) {
                switch (position)
                {
                    case 0:
                        startOther(PokeActivity.class); //跳转到扑克程序
                        break;
                    case 1:
                        startOther(BarChatActivity.class); //跳转到轮播图第二个图标
                        break;
                    case 2:
                        startOther(CalculatorActivity.class); //跳转到轮播图第三个图标
                        break;
                    case 3:
                        startOther(MemoActivity.class); //跳转到轮播图第四个图标
                        break;
                    case 4:
                        startOther(SceneryActivity.class); //跳转到轮播图第五个图标
                        break;
                    case 5:
                        startOther(WuZiQiActivity.class); //跳转到轮播图第六个图标
                        break;
                    case 6:
                        startOther(VideoActivity.class); //跳转到轮播图第七个图标
                        break;
                    case 7:
                        startOther(DrawActivity.class); //跳转到轮播图第七个图标
                        break;
                }
            }
        });

    }

    class PictureAdapter extends BaseAdapter   //创建一个适配器类
    {
        private LayoutInflater inflater;
        private List<Pic> pictures; // 图像集合
        public PictureAdapter(String[] titles, int[] images, Context context)
        {
            pictures=new ArrayList<Pic>(); // 定义一个图片集合
            inflater=LayoutInflater.from(context); //界面初始化
            for (int i=0;i<images.length;i++)  //执行循环向里面添加数据
            {
                Pic pic=new Pic("功能"+i,images[i]);  //应用的名字和图标
                pictures.add(pic);  //把名称和图标放入到集合中
            }
        }

        @Override
        public int getCount() {//返回集合的大小
            if (null!=pictures)
                return pictures.size();
            else
                return 0;
        }

        @Override
        public Object getItem(int position) {
            return pictures.get(position);
        }

        @Override
        public long getItemId(int position) {
            return position; //当前位置的索引
        }

        @Override //数据和控件的绑定
        public View getView(int position, View convertView, ViewGroup parent) {
            ViewHolder viewHolder;
            if (convertView==null)
            {
                convertView=inflater.inflate(R.layout.home_item_layout,null);
                viewHolder=new ViewHolder();
                viewHolder.title=(TextView)convertView.findViewById(R.id.home_gv_tv);
                viewHolder.image=(ImageView)convertView.findViewById(R.id.home_gv_iv);
                convertView.setTag(viewHolder);
            }
            else
            {
                viewHolder=(ViewHolder)convertView.getTag();
            }
            viewHolder.title.setText(pictures.get(position).getTitle());
            viewHolder.image.setImageResource(pictures.get(position).getImageId());
            return convertView;
        }
    }
    class ViewHolder   //控件操作类
    {
        public TextView title; //应用名称
        public ImageView image; //图标

    }
    class Pic   //创建pic实体类
    {
        private String title; //标题
        private int imageId; //图片索引

        public Pic(String title, int imageId) { //创建构造方法
            this.title = title;
            this.imageId = imageId;
        }
        public Pic()
        {}

        public String getTitle() {
            return title;
        }

        public void setTitle(String title) {
            this.title = title;
        }

        public int getImageId() {
            return imageId;
        }

        public void setImageId(int imageId) {
            this.imageId = imageId;
        }
    }
}

