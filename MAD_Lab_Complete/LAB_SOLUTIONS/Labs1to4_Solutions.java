// ══════════════════════════════════════════════════════════════════════
// LAB SOLUTIONS FILE 1: Labs 1-4, All Questions
// ══════════════════════════════════════════════════════════════════════

// ─────────────────────────────────────────────────────────────────────
// LAB 1 Q1: Display text with justification, colors, fonts
// ─────────────────────────────────────────────────────────────────────
// activity_main.xml:
/*
<LinearLayout xmlns:android="http://schemas.android.com/apk/res/android"
    android:layout_width="match_parent" android:layout_height="match_parent"
    android:orientation="vertical" android:padding="16dp">

    <TextView android:layout_width="match_parent" android:layout_height="wrap_content"
        android:text="Welcome to Android!" android:textSize="24sp"
        android:textColor="#E91E63" android:textStyle="bold"
        android:gravity="center" android:fontFamily="serif"
        android:layout_marginBottom="12dp"/>

    <TextView android:layout_width="match_parent" android:layout_height="wrap_content"
        android:text="Android is an open-source Linux-based Operating System developed by Google."
        android:textSize="16sp" android:textColor="#1565C0" android:textStyle="italic"
        android:justificationMode="inter_word" android:layout_marginBottom="12dp"/>

    <TextView android:layout_width="match_parent" android:layout_height="wrap_content"
        android:text="Monospace Font Example" android:textSize="18sp"
        android:textColor="#2E7D32" android:fontFamily="monospace" android:gravity="end"/>
</LinearLayout>
*/

// MainActivity.java:
package com.example.lab1q1;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
public class MainActivity extends AppCompatActivity {
    @Override protected void onCreate(Bundle b) { super.onCreate(b); setContentView(R.layout.activity_main); }
}


// ─────────────────────────────────────────────────────────────────────
// LAB 1 Q2: Find hello_world in XML and modify text
// ─────────────────────────────────────────────────────────────────────
/*
XML: <TextView android:id="@+id/hello_world" android:text="Hello World!" .../>
     <Button android:id="@+id/btnModify" android:text="Modify Text"/>
*/
package com.example.lab1q2;
import android.os.Bundle; import android.widget.*;
import androidx.appcompat.app.AppCompatActivity;
public class Lab1Q2 extends AppCompatActivity {
    @Override protected void onCreate(Bundle b) {
        super.onCreate(b); setContentView(R.layout.activity_main);
        TextView tv = findViewById(R.id.hello_world);
        Button btn = findViewById(R.id.btnModify);
        btn.setOnClickListener(v -> {
            tv.setText("Text Modified Successfully!");
            tv.setTextColor(0xFF1565C0); tv.setTextSize(28);
        });
    }
}


// ─────────────────────────────────────────────────────────────────────
// LAB 2 Q1: Activity Lifecycle Logger
// ─────────────────────────────────────────────────────────────────────
package com.example.lab2q1;
import android.os.Bundle; import android.util.Log; import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
public class Lab2Q1 extends AppCompatActivity {
    TextView tvLog; StringBuilder log = new StringBuilder();
    void addLog(String m) { log.append("► ").append(m).append("\n"); if(tvLog!=null) tvLog.setText(log); Log.d("LC",m); }
    @Override protected void onCreate(Bundle b)  { super.onCreate(b);  setContentView(R.layout.activity_main); tvLog=findViewById(R.id.tvLog); addLog("onCreate()"); }
    @Override protected void onStart()           { super.onStart();    addLog("onStart()"); }
    @Override protected void onResume()          { super.onResume();   addLog("onResume()"); }
    @Override protected void onPause()           { super.onPause();    addLog("onPause()"); }
    @Override protected void onStop()            { super.onStop();     addLog("onStop()"); }
    @Override protected void onDestroy()         { super.onDestroy();  addLog("onDestroy()"); }
}


// ─────────────────────────────────────────────────────────────────────
// LAB 2 Q2: Calculator App
// ─────────────────────────────────────────────────────────────────────
package com.example.lab2q2;
import android.content.Intent; import android.os.Bundle; import android.widget.*;
import androidx.appcompat.app.AppCompatActivity;
public class Lab2Q2_Main extends AppCompatActivity {
    EditText etN1, etN2;
    @Override protected void onCreate(Bundle b) {
        super.onCreate(b); setContentView(R.layout.activity_main);
        etN1=findViewById(R.id.etNum1); etN2=findViewById(R.id.etNum2);
        findViewById(R.id.btnAdd).setOnClickListener(v->calc("+"));
        findViewById(R.id.btnSub).setOnClickListener(v->calc("-"));
        findViewById(R.id.btnMul).setOnClickListener(v->calc("×"));
        findViewById(R.id.btnDiv).setOnClickListener(v->calc("÷"));
    }
    void calc(String op) {
        String s1=etN1.getText().toString(), s2=etN2.getText().toString();
        if(s1.isEmpty()||s2.isEmpty()){Toast.makeText(this,"Enter both numbers",Toast.LENGTH_SHORT).show();return;}
        double n1=Double.parseDouble(s1), n2=Double.parseDouble(s2), res=0;
        if(op.equals("+"))res=n1+n2; else if(op.equals("-"))res=n1-n2;
        else if(op.equals("×"))res=n1*n2;
        else{if(n2==0){Toast.makeText(this,"Division by zero!",Toast.LENGTH_SHORT).show();return;}res=n1/n2;}
        Intent i=new Intent(this,ResultActivity.class);
        i.putExtra("expr", n1+" "+op+" "+n2+" = "+res); startActivity(i);
    }
}
class ResultActivity extends AppCompatActivity {
    @Override protected void onCreate(Bundle b) {
        super.onCreate(b); setContentView(R.layout.activity_result);
        ((TextView)findViewById(R.id.tvResult)).setText(getIntent().getStringExtra("expr"));
        findViewById(R.id.btnBack).setOnClickListener(v->finish());
    }
}


// ─────────────────────────────────────────────────────────────────────
// LAB 2 Q4: Open URL in browser
// ─────────────────────────────────────────────────────────────────────
package com.example.lab2q4;
import android.content.Intent; import android.net.Uri; import android.os.Bundle; import android.widget.*;
import androidx.appcompat.app.AppCompatActivity;
public class Lab2Q4 extends AppCompatActivity {
    @Override protected void onCreate(Bundle b) {
        super.onCreate(b); setContentView(R.layout.activity_main);
        EditText et=findViewById(R.id.etUrl); Button btn=findViewById(R.id.btnOpen);
        btn.setOnClickListener(v->{
            String url=et.getText().toString().trim();
            if(!url.startsWith("http")) url="https://"+url;
            startActivity(new Intent(Intent.ACTION_VIEW, Uri.parse(url)));
        });
    }
}


// ─────────────────────────────────────────────────────────────────────
// LAB 3 Q2: Sports List → Toast on click
// ─────────────────────────────────────────────────────────────────────
package com.example.lab3q2;
import android.os.Bundle; import android.widget.*;
import androidx.appcompat.app.AppCompatActivity;
public class Lab3Q2 extends AppCompatActivity {
    String[] sports={"Cricket","Football","Badminton","Tennis","Basketball","Swimming","Hockey","Table Tennis"};
    @Override protected void onCreate(Bundle b) {
        super.onCreate(b); setContentView(R.layout.activity_main);
        ListView lv=findViewById(R.id.lvSports);
        lv.setAdapter(new ArrayAdapter<>(this,android.R.layout.simple_list_item_1,sports));
        lv.setOnItemClickListener((p,v,pos,id)->
                Toast.makeText(this,"Selected sport: "+sports[pos],Toast.LENGTH_LONG).show());
    }
}


// ─────────────────────────────────────────────────────────────────────
// LAB 4 Q1: Button + ToggleButton → Toast
// ─────────────────────────────────────────────────────────────────────
package com.example.lab4q1;
import android.os.Bundle; import android.widget.*;
import androidx.appcompat.app.AppCompatActivity;
public class Lab4Q1 extends AppCompatActivity {
    @Override protected void onCreate(Bundle b) {
        super.onCreate(b); setContentView(R.layout.activity_main);
        Button btn=findViewById(R.id.btn);
        ToggleButton toggle=findViewById(R.id.toggle);
        btn.setOnClickListener(v->Toast.makeText(this,"🔘 Button Clicked!",Toast.LENGTH_SHORT).show());
        toggle.setOnCheckedChangeListener((bt,c)->Toast.makeText(this,c?"✅ Toggle ON":"❌ Toggle OFF",Toast.LENGTH_SHORT).show());
    }
}


// ─────────────────────────────────────────────────────────────────────
// LAB 4 Q4: Food Order App — CheckBox + lock after submit
// ─────────────────────────────────────────────────────────────────────
package com.example.lab4q4;
import android.content.Intent; import android.os.Bundle; import android.widget.*;
import androidx.appcompat.app.AppCompatActivity; import java.util.*;
public class Lab4Q4 extends AppCompatActivity {
    CheckBox cbBurger,cbPizza,cbPasta,cbDosa,cbSandwich; Button btnSubmit;
    @Override protected void onCreate(Bundle b) {
        super.onCreate(b); setContentView(R.layout.activity_main);
        cbBurger=findViewById(R.id.cbBurger); cbPizza=findViewById(R.id.cbPizza);
        cbPasta=findViewById(R.id.cbPasta);   cbDosa=findViewById(R.id.cbDosa);
        cbSandwich=findViewById(R.id.cbSandwich); btnSubmit=findViewById(R.id.btnSubmit);
        btnSubmit.setOnClickListener(v->{
            ArrayList<String> items=new ArrayList<>(); ArrayList<Integer> prices=new ArrayList<>();
            if(cbBurger.isChecked()){items.add("Burger");prices.add(120);}
            if(cbPizza.isChecked()) {items.add("Pizza"); prices.add(250);}
            if(cbPasta.isChecked()) {items.add("Pasta"); prices.add(180);}
            if(cbDosa.isChecked())  {items.add("Dosa");  prices.add(80);}
            if(cbSandwich.isChecked()){items.add("Sandwich");prices.add(100);}
            if(items.isEmpty()){Toast.makeText(this,"Select at least one!",Toast.LENGTH_SHORT).show();return;}
            // Lock
            cbBurger.setEnabled(false);cbPizza.setEnabled(false);cbPasta.setEnabled(false);
            cbDosa.setEnabled(false);cbSandwich.setEnabled(false);btnSubmit.setEnabled(false);
            Intent i=new Intent(this,OrderSummaryActivity.class);
            i.putStringArrayListExtra("items",items); i.putIntegerArrayListExtra("prices",prices);
            startActivity(i);
        });
    }
}
class OrderSummaryActivity extends AppCompatActivity {
    @Override protected void onCreate(Bundle b) {
        super.onCreate(b); setContentView(R.layout.activity_order_summary);
        ArrayList<String> items=getIntent().getStringArrayListExtra("items");
        ArrayList<Integer> prices=getIntent().getIntegerArrayListExtra("prices");
        StringBuilder sb=new StringBuilder("Order Summary:\n\n"); int total=0;
        for(int i=0;i<items.size();i++){sb.append(items.get(i)).append(" ... ₹").append(prices.get(i)).append("\n");total+=prices.get(i);}
        sb.append("\nTOTAL: ₹").append(total);
        ((TextView)findViewById(R.id.tvSummary)).setText(sb.toString());
    }
}
