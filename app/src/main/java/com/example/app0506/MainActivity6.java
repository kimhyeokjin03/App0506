package com.example.app0506;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.ListView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;

public class MainActivity6 extends AppCompatActivity {

    ArrayList<MyItem> alist;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main6);
        alist = new ArrayList<MyItem>();
        MyItem mi;
        mi = new MyItem(R.drawable.ic_launcher,"삼성");alist.add(mi);
        mi = new MyItem(R.drawable.galaxy1,"갤럭시");alist.add(mi);
        mi = new MyItem(R.drawable.galaxy2,"갤폰");alist.add(mi);
        MyAdapter ma = new MyAdapter(this, alist, R.layout.myitem);
        ListView myList = (ListView)findViewById(R.id.listView3);
        myList.setAdapter(ma);
    }
}

class MyItem {
    MyItem(int icon, String name){
        this.icon = icon;
        this.name = name;
    }
    int icon;
    String name;
}

class MyAdapter extends BaseAdapter {

    Context context;
    LayoutInflater inflater;
    ArrayList<MyItem> alist;
    int layout;

    
    // 구조체를 별도로 사용하기 때문에 그에 맞는 MyAdapter 사용
    public MyAdapter(Context context, ArrayList<MyItem> alist, int layout) {
        super();
        this.context = context;
        inflater = (LayoutInflater)context.getSystemService(Context.LAYOUT_INFLATER_SERVICE);
        this.alist = alist;
        this.layout = layout;
    }
    @Override
    public int getCount() {
        // TODO Auto-generated method stub
        return alist.size();
    }
    @Override
    public Object getItem(int position) {
        // TODO Auto-generated method stub
        return alist.get(position).name;
    }
    @Override
    public long getItemId(int position) {
        // TODO Auto-generated method stub
        return position;
    }

    // 각 아이템당 뷰를 생성하는 메소드
    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        // TODO Auto-generated method stub
        final int pos = position;
        if (convertView == null) {
            convertView = inflater.inflate(layout, parent, false);
        }
        ImageView img = (ImageView)convertView.findViewById(R.id.imageView1);
        img.setImageResource(alist.get(position).icon);
        TextView tv = (TextView)convertView.findViewById(R.id.textView1);
        tv.setText(alist.get(position).name);

        Button btn = (Button)convertView.findViewById(R.id.radioButton1);
        btn.setOnClickListener(new Button.OnClickListener() {

            @Override
            public void onClick(View v) {
                // TODO Auto-generated method stub
                String str = alist.get(pos).name +"를 주문합니다.";
                Toast.makeText(context, str, Toast.LENGTH_SHORT).show();
            }

        });
        return convertView;
    }

}


// Chap 12 사용자 정의형 어댑터 뷰.docx