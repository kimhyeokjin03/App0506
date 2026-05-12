package com.example.app0506;

import java.util.ArrayList;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.Toast;

public class MainActivity5 extends AppCompatActivity {
    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main5);

        final ArrayList<String> midList = new ArrayList<String>();
        ListView list = (ListView) findViewById(R.id.listView2);

        final ArrayAdapter<String> adapter = new ArrayAdapter<String>(this,
                android.R.layout.simple_list_item_single_choice, midList);
        list.setChoiceMode(ListView.CHOICE_MODE_SINGLE);
        list.setAdapter(adapter);

        final EditText edtItem = (EditText) findViewById(R.id.editTextText6);
        Button btnAdd = (Button) findViewById(R.id.button9);
        Button btnDel = (Button) findViewById(R.id.button10);
        Button btnCopy = (Button) findViewById(R.id.button11);
        Button btnEdit = (Button) findViewById(R.id.button12);
        Button btnUp = (Button) findViewById(R.id.button13);

        btnAdd.setOnClickListener(new View.OnClickListener() {
            public void onClick(View v) {
                midList.add(edtItem.getText().toString());
                adapter.notifyDataSetChanged();
            }
        });

        btnDel.setOnClickListener(new View.OnClickListener() {
            public void onClick(View v) {
                int position = list.getCheckedItemPosition();
                if(position != ListView.INVALID_POSITION){
                    midList.remove(position);
                    adapter.notifyDataSetChanged();
                } else {
                    Toast.makeText(getApplicationContext(), "삭제할 항목을 선택하세요", Toast.LENGTH_SHORT).show();
                }
            }
        });

        btnCopy.setOnClickListener(new View.OnClickListener() {
            public void onClick(View v) {
                int position = list.getCheckedItemPosition();
                if(position != ListView.INVALID_POSITION){
                    midList.add(position, midList.get(position));
                    adapter.notifyDataSetChanged();
                } else {
                    Toast.makeText(getApplicationContext(), "복사할 항목을 선택하세요", Toast.LENGTH_SHORT).show();
                }
            }
        });

        btnEdit.setOnClickListener(new View.OnClickListener() {
            public void onClick(View v) {
                int position = list.getCheckedItemPosition();
                if(position != ListView.INVALID_POSITION){
                    midList.set(position, edtItem.getText().toString());
                    adapter.notifyDataSetChanged();
                } else {
                    Toast.makeText(getApplicationContext(), "수정할 항목을 선택하세요", Toast.LENGTH_SHORT).show();
                }
            }
        });

        btnUp.setOnClickListener(new View.OnClickListener() {
            public void onClick(View v) {
                int position = list.getCheckedItemPosition();
                if(position != ListView.INVALID_POSITION){
                    String temp = midList.get(position);
                    String temp2 = midList.get(position-1);
                    midList.set(position, temp2);
                    midList.set(position-1, temp);
                    adapter.notifyDataSetChanged();
                } else {
                    Toast.makeText(getApplicationContext(), "올릴 항목을 선택하세요", Toast.LENGTH_SHORT).show();
                }
            }
        });

        list.setOnItemLongClickListener(new AdapterView.OnItemLongClickListener() {
            public boolean onItemLongClick(AdapterView<?> arg0, View arg1,
                                           int arg2, long arg3) {
                midList.remove(arg2);
                adapter.notifyDataSetChanged();
                return false;
            }
        });

    }

}
