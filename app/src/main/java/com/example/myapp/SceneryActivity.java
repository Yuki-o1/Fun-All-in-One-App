package com.example.myapp;

import android.os.Bundle;
import android.view.Window;
import android.widget.GridView;
import android.widget.SimpleAdapter;

import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class SceneryActivity extends AppCompatActivity {
    private GridView gridView;
    private List<Map<String, Object>> data_list;
    private SimpleAdapter simpleAdapter;

    //将图片资源封装到一个数组中
    private int[] image = {R.drawable.mslg, R.drawable.njdx, R.drawable.stfdx,
                            R.drawable.jqdx, R.drawable.hfdx, R.drawable.jzlg,
                            R.drawable.dglg, R.drawable.slslb, R.drawable.ucl};
    private String[] imageName = {"麻省理工学院","牛津大学","斯坦福大学","剑桥大学","哈弗大学","加州理工学院","帝国理工大学","苏黎世联邦理工大学","伦敦大学学院"};

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        supportRequestWindowFeature(Window.FEATURE_NO_TITLE);
        setContentView(R.layout.activity_scenery);

        initView();
    }

    private void initView(){
        gridView = (GridView) findViewById(R.id.photo_gv);
        //新建List
        data_list = new ArrayList<Map<String, Object>>();
        //获取数据
        getData();
        //新建适配器
        String [] from = {"image", "text"};
        int[] to = {R.id.sight_img, R.id.sight_name_tv};
        simpleAdapter = new SimpleAdapter(this, data_list, R.layout.sight_image_item, from, to);
        //配置适配器
        gridView.setAdapter(simpleAdapter);

    }

    public List<Map<String, Object>> getData(){
        for (int i = 0; i < image.length; i++){
            Map<String, Object> map = new HashMap<String, Object>();
            map.put("image",image[i]);
            map.put("text", imageName[i]);
            data_list.add(map);
        }
        return data_list;
    }
}