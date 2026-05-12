package com.example.app0506;
import java.util.ArrayList;



import android.os.Bundle;
import android.app.Activity;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.ListView;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity7 extends AppCompatActivity {

    ArrayList<Item> itemList;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main7);
        itemList = new ArrayList<Item>();
        Item item;
        item = new Item(1,"a","a","a","a"); itemList.add(item);
        item = new Item(2,"b","b","b","b"); itemList.add(item);
        item = new Item(3,"c","c","c","c"); itemList.add(item);

        MultiAdapter1 MyAdapter = new MultiAdapter1(this, itemList);

        ListView MyList;
        MyList=(ListView)findViewById(R.id.listView4);
        MyList.setAdapter(MyAdapter);
    }
}

class Item {
    String ed1, ed2, ed3, ed4;
    int type;
    Item(int type, String ed1, String ed2, String ed3, String ed4){
        this.type = type;
        this.ed1 = ed1; this.ed2 = ed2; this.ed3 = ed3; this.ed4 = ed4;
    }
}

class MultiAdapter1 extends BaseAdapter {

    LayoutInflater mInflater;
    ArrayList<Item> list;

    public MultiAdapter1(Context context, ArrayList<Item> arItem) {
        mInflater = (LayoutInflater)context.getSystemService(
                Context.LAYOUT_INFLATER_SERVICE);
        list = arItem;
    }


    public int getCount() {
        return list.size();
    }

    @Override
    public Object getItem(int position) {
        return list.get(position);
    }

    @Override
    public long getItemId(int position) {
        return position;
    }

    public int getViewTypeCount() {
        return 3;
    }

    public View getView(int position, View convertView, ViewGroup parent) {

        int res = 0;
        switch (list.get(position).type) {
            case 1:
                res = R.layout.itemtext1;
                break;
            case 2:
                res = R.layout.itemtext2;
                break;
            case 3:
                res = R.layout.itemtext3;
                break;
        }
        convertView = mInflater.inflate(res, parent, false);
        switch (list.get(position).type) {
            case 1:
                EditText edit1 = (EditText)convertView.findViewById(R.id.editText1);
                edit1.setText(list.get(position).ed1);
                break;
            case 2:
                EditText edit2 = (EditText)convertView.findViewById(R.id.editText2);
                edit2.setText(list.get(position).ed2);
                EditText edit3 = (EditText)convertView.findViewById(R.id.editText3);
                edit3.setText(list.get(position).ed3);
                break;
            case 3:
                EditText edit4 = (EditText)convertView.findViewById(R.id.editText4);
                edit4.setText(list.get(position).ed4);
                break;

        }
        return convertView;
    }

}
