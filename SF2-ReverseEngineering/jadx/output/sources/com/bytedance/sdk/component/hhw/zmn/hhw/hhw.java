package com.bytedance.sdk.component.hhw.zmn.hhw;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.text.TextUtils;
import java.util.LinkedList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class hhw implements btk {
    private Context zmn;

    public static String fs() {
        return "CREATE TABLE IF NOT EXISTS trackurl (_id INTEGER PRIMARY KEY AUTOINCREMENT,id TEXT UNIQUE,url TEXT ,replaceholder INTEGER default 0, retry INTEGER default 0)";
    }

    public hhw(Context context) {
        this.zmn = context;
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0092 A[DONT_GENERATE, PHI: r1
      0x0092: PHI (r1v4 android.database.Cursor) = (r1v3 android.database.Cursor), (r1v1 android.database.Cursor) binds: [B:27:0x00a4, B:18:0x0090] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // com.bytedance.sdk.component.hhw.zmn.hhw.btk
    public List<fb> zmn() {
        LinkedList linkedList = new LinkedList();
        Cursor cursorZmn = com.bytedance.sdk.component.hhw.zmn.zmn.zmn.zn.zmn(this.zmn, "trackurl", null, null, null, null, null, null);
        if (cursorZmn != null) {
            while (cursorZmn.moveToNext()) {
                try {
                    String string = cursorZmn.getString(cursorZmn.getColumnIndex("id"));
                    String string2 = cursorZmn.getString(cursorZmn.getColumnIndex("url"));
                    boolean z = cursorZmn.getInt(cursorZmn.getColumnIndex("replaceholder")) > 0;
                    int i = cursorZmn.getInt(cursorZmn.getColumnIndex("retry"));
                    int i2 = cursorZmn.getInt(cursorZmn.getColumnIndex("url_type"));
                    String string3 = cursorZmn.getString(cursorZmn.getColumnIndex("ad_id"));
                    String string4 = cursorZmn.getString(cursorZmn.getColumnIndex("error_code"));
                    String string5 = cursorZmn.getString(cursorZmn.getColumnIndex("error_msg"));
                    fb fbVar = new fb(string, string2, z, i2, string3);
                    fbVar.zmn(i);
                    if (!TextUtils.isEmpty(string4)) {
                        fbVar.zmn(string4);
                    }
                    if (!TextUtils.isEmpty(string5)) {
                        fbVar.fs(string5);
                    }
                    linkedList.add(fbVar);
                } catch (Throwable unused) {
                    if (cursorZmn != null) {
                        try {
                            cursorZmn.close();
                            cursorZmn = null;
                        } finally {
                            if (cursorZmn != null) {
                                cursorZmn.close();
                            }
                        }
                    }
                }
            }
            if (cursorZmn != null) {
            }
        }
        return linkedList;
    }

    @Override // com.bytedance.sdk.component.hhw.zmn.hhw.btk
    public fb zmn(String str) {
        Cursor cursorZmn = com.bytedance.sdk.component.hhw.zmn.zmn.zmn.zn.zmn(this.zmn, "trackurl", null, "id=?", new String[]{str}, null, null, null);
        if (cursorZmn != null && cursorZmn.moveToFirst()) {
            try {
                String string = cursorZmn.getString(cursorZmn.getColumnIndex("id"));
                String string2 = cursorZmn.getString(cursorZmn.getColumnIndex("url"));
                boolean z = cursorZmn.getInt(cursorZmn.getColumnIndex("replaceholder")) > 0;
                int i = cursorZmn.getInt(cursorZmn.getColumnIndex("retry"));
                int i2 = cursorZmn.getInt(cursorZmn.getColumnIndex("url_type"));
                String string3 = cursorZmn.getString(cursorZmn.getColumnIndex("ad_id"));
                String string4 = cursorZmn.getString(cursorZmn.getColumnIndex("error_code"));
                String string5 = cursorZmn.getString(cursorZmn.getColumnIndex("error_msg"));
                fb fbVar = new fb(string, string2, z, i2, string3);
                fbVar.zmn(i);
                if (!TextUtils.isEmpty(string4)) {
                    fbVar.zmn(string4);
                }
                if (!TextUtils.isEmpty(string5)) {
                    fbVar.fs(string5);
                }
                cursorZmn.close();
                return fbVar;
            } catch (Throwable th) {
                try {
                    th.getMessage();
                    cursorZmn.close();
                    cursorZmn = null;
                } catch (Throwable th2) {
                    cursorZmn.close();
                    throw th2;
                }
            }
        }
        if (cursorZmn != null) {
            cursorZmn.close();
        }
        return null;
    }

    @Override // com.bytedance.sdk.component.hhw.zmn.hhw.btk
    public void zmn(fb fbVar) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("id", fbVar.zmn());
        contentValues.put("url", fbVar.fs());
        contentValues.put("replaceholder", Integer.valueOf(fbVar.zn() ? 1 : 0));
        contentValues.put("retry", Integer.valueOf(fbVar.fb()));
        contentValues.put("url_type", Integer.valueOf(fbVar.btk()));
        contentValues.put("ad_id", fbVar.hhw());
        contentValues.put("error_code", fbVar.nps());
        contentValues.put("error_msg", fbVar.bvs());
        com.bytedance.sdk.component.hhw.zmn.zmn.zmn.zn.zmn(this.zmn, "trackurl", contentValues);
    }

    @Override // com.bytedance.sdk.component.hhw.zmn.hhw.btk
    public void fs(fb fbVar) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("id", fbVar.zmn());
        contentValues.put("url", fbVar.fs());
        contentValues.put("replaceholder", Integer.valueOf(fbVar.zn() ? 1 : 0));
        contentValues.put("retry", Integer.valueOf(fbVar.fb()));
        contentValues.put("error_code", fbVar.nps());
        contentValues.put("error_msg", fbVar.bvs());
        contentValues.put("url_type", Integer.valueOf(fbVar.btk()));
        contentValues.put("ad_id", fbVar.hhw());
        com.bytedance.sdk.component.hhw.zmn.zmn.zmn.zn.zmn(this.zmn, "trackurl", contentValues, "id=?", new String[]{fbVar.zmn()});
    }

    @Override // com.bytedance.sdk.component.hhw.zmn.hhw.btk
    public void zn(fb fbVar) {
        com.bytedance.sdk.component.hhw.zmn.zmn.zmn.zn.zmn(this.zmn, "trackurl", "id=?", new String[]{fbVar.zmn()});
    }
}
