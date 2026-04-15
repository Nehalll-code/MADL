// ══════════════════════════════════════════════════════════════════════
// LAB SOLUTIONS FILE 2: Labs 5-8
// ══════════════════════════════════════════════════════════════════════

// ─────────────────────────────────────────────────────────────────────
// LAB 5 Q1: Vehicle Parking Registration
// ─────────────────────────────────────────────────────────────────────
package com.example.lab5q1;
import android.content.Intent; import android.os.Bundle; import android.widget.*;
import androidx.appcompat.app.AppCompatActivity; import java.util.Random;
public class Lab5Q1_Main extends AppCompatActivity {
    @Override protected void onCreate(Bundle b) {
        super.onCreate(b); setContentView(R.layout.activity_main);
        Spinner sp=findViewById(R.id.spinnerVehicle);
        String[] types={"Car","Bike","Truck","Auto","Bus"};
        sp.setAdapter(new ArrayAdapter<>(this,android.R.layout.simple_spinner_dropdown_item,types));
        EditText etVeh=findViewById(R.id.etVehicleNum), etRc=findViewById(R.id.etRcNum);
        Button btnSubmit=findViewById(R.id.btnSubmit);
        btnSubmit.setOnClickListener(v->{
            String type=sp.getSelectedItem().toString();
            String vn=etVeh.getText().toString().trim(), rc=etRc.getText().toString().trim();
            if(vn.isEmpty()||rc.isEmpty()){Toast.makeText(this,"Fill all fields!",Toast.LENGTH_SHORT).show();return;}
            Intent i=new Intent(this,ConfirmActivity.class);
            i.putExtra("type",type);i.putExtra("vn",vn);i.putExtra("rc",rc); startActivity(i);
        });
    }
}
class ConfirmActivity extends AppCompatActivity {
    @Override protected void onCreate(Bundle b) {
        super.onCreate(b); setContentView(R.layout.activity_confirm);
        String type=getIntent().getStringExtra("type"), vn=getIntent().getStringExtra("vn"), rc=getIntent().getStringExtra("rc");
        ((TextView)findViewById(R.id.tvDetails)).setText("Type: "+type+"\nVehicle: "+vn+"\nRC: "+rc);
        String serial="PKG-"+(1000+new Random().nextInt(9000));
        findViewById(R.id.btnConfirm).setOnClickListener(v->Toast.makeText(this,"✅ Serial: "+serial,Toast.LENGTH_LONG).show());
        findViewById(R.id.btnEdit).setOnClickListener(v->finish());
    }
}


// ─────────────────────────────────────────────────────────────────────
// LAB 5 Q2: Travel Ticket Booking
// ─────────────────────────────────────────────────────────────────────
package com.example.lab5q2;
import android.app.DatePickerDialog; import android.content.Intent; import android.os.Bundle; import android.widget.*;
import androidx.appcompat.app.AppCompatActivity; import java.util.Calendar;
public class Lab5Q2 extends AppCompatActivity {
    String selectedDate=""; String[] cities={"Bangalore","Mumbai","Delhi","Chennai","Hyderabad"};
    @Override protected void onCreate(Bundle b) {
        super.onCreate(b); setContentView(R.layout.activity_main);
        Spinner spSrc=findViewById(R.id.spSource), spDst=findViewById(R.id.spDest);
        ArrayAdapter<String> a=new ArrayAdapter<>(this,android.R.layout.simple_spinner_dropdown_item,cities);
        spSrc.setAdapter(a); spDst.setAdapter(a);
        Button btnDate=findViewById(R.id.btnDate); ToggleButton toggle=findViewById(R.id.toggleTrip);
        Button btnSubmit=findViewById(R.id.btnSubmit), btnReset=findViewById(R.id.btnReset);
        Calendar cal=Calendar.getInstance();
        btnDate.setOnClickListener(v->new DatePickerDialog(this,(vw,y,m,d)->{
            selectedDate=d+"/"+(m+1)+"/"+y; ((Button)vw).setText(selectedDate);
        },cal.get(Calendar.YEAR),cal.get(Calendar.MONTH),cal.get(Calendar.DAY_OF_MONTH)).show());
        btnSubmit.setOnClickListener(v->{
            if(selectedDate.isEmpty()){Toast.makeText(this,"Select date!",Toast.LENGTH_SHORT).show();return;}
            Intent i=new Intent(this,TicketActivity.class);
            i.putExtra("from",spSrc.getSelectedItem().toString());
            i.putExtra("to",spDst.getSelectedItem().toString());
            i.putExtra("date",selectedDate);
            i.putExtra("type",toggle.isChecked()?"One-Way":"Round-Trip");
            startActivity(i);
        });
        btnReset.setOnClickListener(v->{spSrc.setSelection(0);spDst.setSelection(0);selectedDate="";btnDate.setText("Select Date");toggle.setChecked(true);});
    }
}
class TicketActivity extends AppCompatActivity {
    @Override protected void onCreate(Bundle b) {
        super.onCreate(b); setContentView(R.layout.activity_ticket);
        String from=getIntent().getStringExtra("from"), to=getIntent().getStringExtra("to"),
               date=getIntent().getStringExtra("date"), type=getIntent().getStringExtra("type");
        ((TextView)findViewById(R.id.tvTicket)).setText(
                "═══ TICKET ═══\nFrom : "+from+"\nTo   : "+to+"\nDate : "+date+"\nType : "+type);
    }
}


// ─────────────────────────────────────────────────────────────────────
// LAB 5 Q3: Movie Ticket Booking
// ─────────────────────────────────────────────────────────────────────
package com.example.lab5q3;
import android.app.*; import android.content.Intent; import android.os.Bundle; import android.widget.*;
import androidx.appcompat.app.AppCompatActivity; import java.util.Calendar;
public class Lab5Q3 extends AppCompatActivity {
    String sDate="",sTime=""; int selHour=0;
    @Override protected void onCreate(Bundle b) {
        super.onCreate(b); setContentView(R.layout.activity_main);
        Spinner spMov=findViewById(R.id.spMovie), spTh=findViewById(R.id.spTheatre);
        spMov.setAdapter(new ArrayAdapter<>(this,android.R.layout.simple_spinner_dropdown_item,new String[]{"KGF 3","Pushpa 3","Kalki 2898"}));
        spTh.setAdapter(new ArrayAdapter<>(this,android.R.layout.simple_spinner_dropdown_item,new String[]{"PVR Gold","INOX","Cinepolis"}));
        ToggleButton tPrem=findViewById(R.id.togglePremium);
        Button btnDate=findViewById(R.id.btnDate), btnTime=findViewById(R.id.btnTime), btnBook=findViewById(R.id.btnBook), btnReset=findViewById(R.id.btnReset);
        Calendar cal=Calendar.getInstance();
        btnDate.setOnClickListener(v->new DatePickerDialog(this,(vw,y,m,d)->{sDate=d+"/"+(m+1)+"/"+y;btnDate.setText(sDate);},cal.get(Calendar.YEAR),cal.get(Calendar.MONTH),cal.get(Calendar.DAY_OF_MONTH)).show());
        btnTime.setOnClickListener(v->new TimePickerDialog(this,(vw,h,min)->{selHour=h;sTime=String.format("%02d:%02d %s",h%12==0?12:h%12,min,h<12?"AM":"PM");btnTime.setText(sTime);},cal.get(Calendar.HOUR_OF_DAY),cal.get(Calendar.MINUTE),false).show());
        btnBook.setOnClickListener(v->{
            if(sDate.isEmpty()||sTime.isEmpty()){Toast.makeText(this,"Select date and time!",Toast.LENGTH_SHORT).show();return;}
            if(tPrem.isChecked()&&selHour<12){Toast.makeText(this,"Premium only after 12 PM!",Toast.LENGTH_SHORT).show();return;}
            Intent i=new Intent(this,BookingActivity.class);
            i.putExtra("movie",spMov.getSelectedItem().toString()); i.putExtra("theatre",spTh.getSelectedItem().toString());
            i.putExtra("date",sDate); i.putExtra("time",sTime); i.putExtra("type",tPrem.isChecked()?"Premium":"Standard");
            startActivity(i);
        });
        btnReset.setOnClickListener(v->{spMov.setSelection(0);spTh.setSelection(0);sDate="";sTime="";selHour=0;btnDate.setText("Select Date");btnTime.setText("Select Time");tPrem.setChecked(false);});
    }
}
class BookingActivity extends AppCompatActivity {
    @Override protected void onCreate(Bundle b) {
        super.onCreate(b); setContentView(R.layout.activity_booking);
        ((TextView)findViewById(R.id.tvBooking)).setText(
                "Movie  : "+getIntent().getStringExtra("movie")+
                "\nTheatre: "+getIntent().getStringExtra("theatre")+
                "\nDate   : "+getIntent().getStringExtra("date")+
                "\nTime   : "+getIntent().getStringExtra("time")+
                "\nType   : "+getIntent().getStringExtra("type")+
                "\n\nSeats: A1 A2 A3 B1 B2 B3 (Available)");
    }
}


// ─────────────────────────────────────────────────────────────────────
// LAB 6 Q1: XYZ Fitness Center Options Menu
// ─────────────────────────────────────────────────────────────────────
package com.example.lab6q1;
import android.os.Bundle; import android.view.*; import android.widget.*;
import androidx.appcompat.app.AppCompatActivity;
public class Lab6Q1 extends AppCompatActivity {
    TextView tvContent;
    @Override protected void onCreate(Bundle b) {
        super.onCreate(b); setContentView(R.layout.activity_main);
        tvContent=findViewById(R.id.tvContent);
        tvContent.setText("Welcome to XYZ Fitness Center!\nUse the menu to explore.");
    }
    @Override public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.menu_main,menu); return true;
    }
    @Override public boolean onOptionsItemSelected(MenuItem item) {
        int id=item.getItemId();
        if(id==R.id.menu_workout){tvContent.setText("Workout Plans:\n• Weight Loss\n• Cardio Blast\n• Muscle Building");}
        else if(id==R.id.menu_trainers){tvContent.setText("Trainers:\n• Raj Kumar - Strength\n• Priya Menon - Yoga");}
        else if(id==R.id.menu_member){tvContent.setText("Membership:\n• Basic ₹500/mo\n• Gold ₹1200/mo\n• Platinum ₹2000/mo");}
        else if(id==R.id.menu_contact){tvContent.setText("📞 +91-80-12345678\n✉ xyz@fitness.com");}
        else if(id==R.id.menu_about){tvContent.setText("ℹ XYZ Fitness Center - Premium gym since 2010");}
        else if(id==R.id.menu_home){tvContent.setText("🏠 Welcome to XYZ Fitness Center!");}
        return true;
    }
}


// ─────────────────────────────────────────────────────────────────────
// LAB 7 Q2: My Menu → Popup → Show Image
// ─────────────────────────────────────────────────────────────────────
package com.example.lab7q2;
import android.os.Bundle; import android.view.*; import android.widget.*;
import androidx.appcompat.app.AppCompatActivity;
public class Lab7Q2 extends AppCompatActivity {
    @Override protected void onCreate(Bundle b) {
        super.onCreate(b); setContentView(R.layout.activity_main);
        ImageView menuIcon=findViewById(R.id.menuIcon), imgDisplay=findViewById(R.id.imgDisplay);
        menuIcon.setOnClickListener(v->{
            PopupMenu popup=new PopupMenu(this,v);
            popup.getMenuInflater().inflate(R.menu.popup_menu,popup.getMenu());
            popup.setOnMenuItemClickListener(item->{
                if(item.getItemId()==R.id.image1){imgDisplay.setImageResource(R.drawable.image1);Toast.makeText(this,"Image 1!",Toast.LENGTH_SHORT).show();}
                else if(item.getItemId()==R.id.image2){imgDisplay.setImageResource(R.drawable.image2);Toast.makeText(this,"Image 2!",Toast.LENGTH_SHORT).show();}
                return true;
            });
            popup.show();
        });
    }
}


// ─────────────────────────────────────────────────────────────────────
// LAB 7 Q3: Digital Transformation — Popup Filter (Search/Highlight/Sort)
// ─────────────────────────────────────────────────────────────────────
package com.example.lab7q3;
import android.graphics.Color; import android.os.Bundle; import android.text.*;
import android.text.style.BackgroundColorSpan; import android.view.*; import android.widget.*;
import androidx.appcompat.app.*; import java.util.Arrays;
public class Lab7Q3 extends AppCompatActivity {
    TextView tvContent;
    String original="Digital Transformation is the process of integrating digital technology into all business areas, fundamentally changing how organizations operate and deliver value to customers. It encompasses AI, cloud computing, IoT, big data, and automation.";
    @Override protected void onCreate(Bundle b) {
        super.onCreate(b); setContentView(R.layout.activity_main);
        tvContent=findViewById(R.id.tvContent); tvContent.setText(original);
        Button btnFilter=findViewById(R.id.btnFilter);
        btnFilter.setOnClickListener(v->{
            PopupMenu popup=new PopupMenu(this,v);
            popup.getMenu().add(0,1,0,"Search Keywords");
            popup.getMenu().add(0,2,0,"Highlight");
            popup.getMenu().add(0,3,0,"Sort Alphabetically");
            popup.setOnMenuItemClickListener(item->{
                switch(item.getItemId()){
                    case 1: inputDialog("Search Keyword",kw->{Toast.makeText(this,original.toLowerCase().contains(kw.toLowerCase())?"Found: "+kw:"Not found: "+kw,Toast.LENGTH_LONG).show();}); break;
                    case 2: inputDialog("Word to Highlight",kw->{SpannableString ss=new SpannableString(original);int idx=original.indexOf(kw);if(idx!=-1)ss.setSpan(new BackgroundColorSpan(Color.YELLOW),idx,idx+kw.length(),0);tvContent.setText(ss);}); break;
                    case 3: String[] ws=original.split(" ");Arrays.sort(ws,String.CASE_INSENSITIVE_ORDER);tvContent.setText(String.join(" ",ws)); break;
                }
                return true;
            });
            popup.show();
        });
    }
    interface CB { void run(String s); }
    void inputDialog(String hint, CB cb) {
        EditText et=new EditText(this); et.setHint(hint);
        new AlertDialog.Builder(this).setTitle(hint).setView(et)
                .setPositiveButton("OK",(d,w)->cb.run(et.getText().toString()))
                .setNegativeButton("Cancel",null).show();
    }
}


// ─────────────────────────────────────────────────────────────────────
// LAB 8 Q1: Task Manager SQLite
// ─────────────────────────────────────────────────────────────────────
package com.example.lab8q1;
import android.content.*; import android.database.*; import android.database.sqlite.*;
import android.os.Bundle; import android.view.*; import android.widget.*;
import androidx.appcompat.app.*; import java.util.*;
public class Lab8Q1 extends AppCompatActivity {
    // DatabaseHelper (full CRUD) — see T09_SQLite_CRUD template
    // Table: tasks (id, name, due, priority)
    SQLiteDatabase db;
    List<String> taskList=new ArrayList<>(); List<Integer> taskIds=new ArrayList<>(); ArrayAdapter<String> adapter; ListView lv;
    @Override protected void onCreate(Bundle b) {
        super.onCreate(b); setContentView(R.layout.activity_main);
        db=openOrCreateDatabase("tasks.db",MODE_PRIVATE,null);
        db.execSQL("CREATE TABLE IF NOT EXISTS tasks(id INTEGER PRIMARY KEY AUTOINCREMENT,name TEXT,due TEXT,priority TEXT)");
        lv=findViewById(R.id.lvTasks); adapter=new ArrayAdapter<>(this,android.R.layout.simple_list_item_1,taskList);
        lv.setAdapter(adapter); loadTasks();
        findViewById(R.id.btnAdd).setOnClickListener(v->showDialog(-1));
        lv.setOnItemLongClickListener((p,v,pos,id)->{
            int tid=taskIds.get(pos);
            new AlertDialog.Builder(this).setTitle("Options").setItems(new String[]{"Edit","Delete"},(d,w)->{
                if(w==0)showDialog(tid); else{db.delete("tasks","id=?",new String[]{String.valueOf(tid)});loadTasks();}
            }).show(); return true;
        });
    }
    void loadTasks(){taskList.clear();taskIds.clear();Cursor c=db.rawQuery("SELECT * FROM tasks",null);while(c.moveToNext()){taskIds.add(c.getInt(0));taskList.add(c.getString(1)+" | "+c.getString(2)+" | "+c.getString(3));}c.close();adapter.notifyDataSetChanged();}
    void showDialog(int id){
        LinearLayout layout=new LinearLayout(this); layout.setOrientation(LinearLayout.VERTICAL); layout.setPadding(32,16,32,0);
        EditText etN=new EditText(this); etN.setHint("Task Name");
        EditText etD=new EditText(this); etD.setHint("Due Date");
        Spinner sp=new Spinner(this); sp.setAdapter(new ArrayAdapter<>(this,android.R.layout.simple_spinner_dropdown_item,new String[]{"High","Medium","Low"}));
        layout.addView(etN); layout.addView(etD); layout.addView(sp);
        new AlertDialog.Builder(this).setTitle(id==-1?"Add Task":"Edit Task").setView(layout)
                .setPositiveButton("Save",(d,w)->{
                    ContentValues cv=new ContentValues(); cv.put("name",etN.getText().toString()); cv.put("due",etD.getText().toString()); cv.put("priority",sp.getSelectedItem().toString());
                    if(id==-1)db.insert("tasks",null,cv); else db.update("tasks",cv,"id=?",new String[]{String.valueOf(id)});
                    loadTasks();
                }).setNegativeButton("Cancel",null).show();
    }
}


// ─────────────────────────────────────────────────────────────────────
// LAB 8 Q2: Grocery → Spinner + SQLite + Total
// ─────────────────────────────────────────────────────────────────────
package com.example.lab8q2;
import android.content.*; import android.database.*; import android.database.sqlite.*;
import android.os.Bundle; import android.widget.*;
import androidx.appcompat.app.AppCompatActivity;
public class Lab8Q2 extends AppCompatActivity {
    String[] items={"Rice","Dal","Milk","Bread","Eggs","Butter"}; int[] prices={60,100,50,40,80,120}; SQLiteDatabase db;
    @Override protected void onCreate(Bundle b) {
        super.onCreate(b); setContentView(R.layout.activity_main);
        db=openOrCreateDatabase("grocery.db",MODE_PRIVATE,null);
        db.execSQL("CREATE TABLE IF NOT EXISTS cart(item TEXT,price INTEGER)");
        Spinner sp=findViewById(R.id.spinner); sp.setAdapter(new ArrayAdapter<>(this,android.R.layout.simple_spinner_dropdown_item,items));
        Button btnAdd=findViewById(R.id.btnAdd); Button btnTotal=findViewById(R.id.btnTotal); TextView tv=findViewById(R.id.tvCart);
        btnAdd.setOnClickListener(v->{int pos=sp.getSelectedItemPosition();ContentValues cv=new ContentValues();cv.put("item",items[pos]);cv.put("price",prices[pos]);db.insert("cart",null,cv);Toast.makeText(this,items[pos]+" added!",Toast.LENGTH_SHORT).show();});
        btnTotal.setOnClickListener(v->{Cursor c=db.rawQuery("SELECT item,price FROM cart",null);StringBuilder sb=new StringBuilder("Cart:\n");int total=0;while(c.moveToNext()){sb.append(c.getString(0)).append(": ₹").append(c.getInt(1)).append("\n");total+=c.getInt(1);}c.close();sb.append("\nTotal: ₹").append(total);tv.setText(sb.toString());});
    }
}


// ─────────────────────────────────────────────────────────────────────
// LAB 8 Q3: Movie Review App
// ─────────────────────────────────────────────────────────────────────
package com.example.lab8q3;
import android.content.*; import android.database.*; import android.database.sqlite.*;
import android.os.Bundle; import android.widget.*;
import androidx.appcompat.app.*; import java.util.*;
public class Lab8Q3 extends AppCompatActivity {
    SQLiteDatabase db; List<String> movies=new ArrayList<>(); ArrayAdapter<String> adapter;
    @Override protected void onCreate(Bundle b) {
        super.onCreate(b); setContentView(R.layout.activity_main);
        db=openOrCreateDatabase("movies.db",MODE_PRIVATE,null);
        db.execSQL("CREATE TABLE IF NOT EXISTS reviews(id INTEGER PRIMARY KEY AUTOINCREMENT,name TEXT,year TEXT,rating INTEGER)");
        EditText etName=findViewById(R.id.etMovieName), etYear=findViewById(R.id.etYear);
        RatingBar rb=findViewById(R.id.ratingBar); ListView lv=findViewById(R.id.lvMovies);
        adapter=new ArrayAdapter<>(this,android.R.layout.simple_list_item_1,movies); lv.setAdapter(adapter); loadMovies();
        findViewById(R.id.btnSave).setOnClickListener(v->{
            String name=etName.getText().toString().trim(), year=etYear.getText().toString().trim();
            if(!name.isEmpty()){ContentValues cv=new ContentValues();cv.put("name",name);cv.put("year",year);cv.put("rating",(int)rb.getRating());db.insert("reviews",null,cv);loadMovies();}
        });
        lv.setOnItemClickListener((p,v,pos,id)->{
            Cursor c=db.rawQuery("SELECT * FROM reviews WHERE name=?",new String[]{movies.get(pos)});
            if(c.moveToFirst())new AlertDialog.Builder(this).setTitle("Review").setMessage("Movie: "+c.getString(1)+"\nYear: "+c.getString(2)+"\nRating: "+c.getInt(3)+"/5").setPositiveButton("OK",null).show();
            c.close();
        });
    }
    void loadMovies(){movies.clear();Cursor c=db.rawQuery("SELECT name FROM reviews",null);while(c.moveToNext())movies.add(c.getString(0));c.close();adapter.notifyDataSetChanged();}
}


// ─────────────────────────────────────────────────────────────────────
// LAB 8 Q5: Shared Preferences — persist text fields
// ─────────────────────────────────────────────────────────────────────
package com.example.lab8q5;
import android.content.*; import android.os.Bundle; import android.widget.*;
import androidx.appcompat.app.AppCompatActivity;
public class Lab8Q5 extends AppCompatActivity {
    SharedPreferences prefs;
    @Override protected void onCreate(Bundle b) {
        super.onCreate(b); setContentView(R.layout.activity_main);
        prefs=getSharedPreferences("UserPrefs",MODE_PRIVATE);
        EditText etName=findViewById(R.id.etName), etEmail=findViewById(R.id.etEmail), etCity=findViewById(R.id.etCity);
        etName.setText(prefs.getString("name","")); etEmail.setText(prefs.getString("email","")); etCity.setText(prefs.getString("city",""));
        findViewById(R.id.btnSave).setOnClickListener(v->{
            prefs.edit().putString("name",etName.getText().toString()).putString("email",etEmail.getText().toString()).putString("city",etCity.getText().toString()).apply();
            Toast.makeText(this,"✅ Saved!",Toast.LENGTH_SHORT).show();
        });
    }
    @Override protected void onStop() {
        super.onStop();
        EditText etName=findViewById(R.id.etName), etEmail=findViewById(R.id.etEmail), etCity=findViewById(R.id.etCity);
        if(etName!=null) prefs.edit().putString("name",etName.getText().toString()).putString("email",etEmail.getText().toString()).putString("city",etCity.getText().toString()).apply();
    }
}
