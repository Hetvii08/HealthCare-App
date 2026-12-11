package com.hetvi.healthcare;
import android.content.*;
import android.database.Cursor;
import android.database.sqlite.*;

public class HealthDb extends SQLiteOpenHelper {
 public HealthDb(Context c){super(c,"healthcare.db",null,1);}
 @Override public void onCreate(SQLiteDatabase db){db.execSQL("CREATE TABLE records (id INTEGER PRIMARY KEY AUTOINCREMENT, type TEXT NOT NULL, item TEXT NOT NULL, person TEXT NOT NULL, detail TEXT NOT NULL, status TEXT NOT NULL, report TEXT NOT NULL DEFAULT '', created TEXT DEFAULT CURRENT_TIMESTAMP)");}
 @Override public void onUpgrade(SQLiteDatabase db,int oldVersion,int newVersion){throw new IllegalStateException("Migration required");}
 public long add(String type,String item,String person,String detail){ContentValues v=new ContentValues();v.put("type",type);v.put("item",item);v.put("person",person);v.put("detail",detail);v.put("status","Requested (demo)");return getWritableDatabase().insert("records",null,v);}
 public Cursor all(){return getReadableDatabase().query("records",null,null,null,null,null,"id DESC");}
 public void cancel(long id){ContentValues v=new ContentValues();v.put("status","Cancelled");getWritableDatabase().update("records",v,"id=?",new String[]{String.valueOf(id)});}
 public void report(long id,String note){ContentValues v=new ContentValues();v.put("report",note);getWritableDatabase().update("records",v,"id=? AND type=? AND status<>?",new String[]{String.valueOf(id),"Lab test","Cancelled"});}
}
