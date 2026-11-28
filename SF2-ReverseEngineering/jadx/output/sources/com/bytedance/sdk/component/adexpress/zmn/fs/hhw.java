package com.bytedance.sdk.component.adexpress.zmn.fs;

import android.content.ContentValues;
import android.database.Cursor;
import android.text.TextUtils;
import android.util.Log;
import android.util.LruCache;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes2.dex */
public class hhw {
    private static volatile hhw fs = null;
    public static int zmn = 20;
    private volatile ConcurrentHashMap<String, com.bytedance.sdk.component.adexpress.zmn.zn.zn> btk;
    private final Object fb = new Object();
    private AtomicBoolean hhw = new AtomicBoolean(false);
    private LruCache<String, com.bytedance.sdk.component.adexpress.zmn.zn.fs> nps = new LruCache<String, com.bytedance.sdk.component.adexpress.zmn.zn.fs>(zmn) { // from class: com.bytedance.sdk.component.adexpress.zmn.fs.hhw.1
        /* JADX INFO: Access modifiers changed from: protected */
        @Override // android.util.LruCache
        /* JADX INFO: renamed from: zmn, reason: merged with bridge method [inline-methods] */
        public int sizeOf(String str, com.bytedance.sdk.component.adexpress.zmn.zn.fs fsVar) {
            return 1;
        }
    };
    private Set<String> zn = Collections.synchronizedSet(new HashSet());

    public static void zmn(int i) {
        zmn = i;
    }

    public static hhw zmn() {
        if (fs == null) {
            synchronized (hhw.class) {
                if (fs == null) {
                    fs = new hhw();
                }
            }
        }
        return fs;
    }

    private hhw() {
    }

    com.bytedance.sdk.component.adexpress.zmn.zn.fs zmn(String str) {
        com.bytedance.sdk.component.adexpress.zmn.zn.fs fsVar;
        com.bytedance.sdk.component.adexpress.zmn.zn.fs fsVarZmn;
        if (TextUtils.isEmpty(str) || com.bytedance.sdk.component.adexpress.zmn.zmn.zmn.zmn().fs() == null) {
            return null;
        }
        synchronized (this.fb) {
            fsVar = this.nps.get(String.valueOf(str));
        }
        if (fsVar != null) {
            return fsVar;
        }
        Cursor cursorZmn = com.bytedance.sdk.component.adexpress.zmn.zmn.zmn.zmn().fs().zmn("template_diff_new", null, "id=?", new String[]{str}, null, null, null);
        if (cursorZmn != null) {
            try {
                if (cursorZmn.moveToFirst()) {
                    do {
                        String string = cursorZmn.getString(cursorZmn.getColumnIndex("rit"));
                        String string2 = cursorZmn.getString(cursorZmn.getColumnIndex("id"));
                        String string3 = cursorZmn.getString(cursorZmn.getColumnIndex("md5"));
                        String string4 = cursorZmn.getString(cursorZmn.getColumnIndex("url"));
                        String string5 = cursorZmn.getString(cursorZmn.getColumnIndex("data"));
                        fsVarZmn = new com.bytedance.sdk.component.adexpress.zmn.zn.fs().zmn(string).fs(string2).zn(string3).fb(string4).btk(string5).hhw(cursorZmn.getString(cursorZmn.getColumnIndex("version"))).zmn(Long.valueOf(cursorZmn.getLong(cursorZmn.getColumnIndex("update_time"))));
                        synchronized (this.fb) {
                            this.nps.put(string2, fsVarZmn);
                        }
                        this.zn.add(string2);
                    } while (cursorZmn.moveToNext());
                    cursorZmn.close();
                    return fsVarZmn;
                }
            } catch (Throwable unused) {
            }
            cursorZmn.close();
        }
        return null;
    }

    Set<String> fs(String str) {
        if (!TextUtils.isEmpty(str) && com.bytedance.sdk.component.adexpress.zmn.zmn.zmn.zmn().fs() != null) {
            HashSet hashSet = new HashSet();
            Cursor cursorZmn = com.bytedance.sdk.component.adexpress.zmn.zmn.zmn.zmn().fs().zmn("template_diff_new", null, "rit=?", new String[]{str}, null, null, null);
            try {
                if (cursorZmn != null) {
                    try {
                        if (cursorZmn.moveToFirst()) {
                            do {
                                hashSet.add(cursorZmn.getString(cursorZmn.getColumnIndex("id")));
                            } while (cursorZmn.moveToNext());
                            return hashSet;
                        }
                    } catch (Exception e) {
                        Log.e("TmplDbHelper", "", e);
                    }
                }
            } finally {
                cursorZmn.close();
            }
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:31:0x00f3  */
    List<com.bytedance.sdk.component.adexpress.zmn.zn.fs> fs() {
        if (com.bytedance.sdk.component.adexpress.zmn.zmn.zmn.zmn().fs() == null) {
            return null;
        }
        boolean z = this.hhw.get();
        this.hhw.set(true);
        ArrayList arrayList = new ArrayList();
        Cursor cursorZmn = com.bytedance.sdk.component.adexpress.zmn.zmn.zmn.zmn().fs().zmn("template_diff_new", null, null, null, null, null, null);
        if (cursorZmn != null) {
            while (cursorZmn.moveToNext()) {
                try {
                    String string = cursorZmn.getString(cursorZmn.getColumnIndex("rit"));
                    String string2 = cursorZmn.getString(cursorZmn.getColumnIndex("id"));
                    String string3 = cursorZmn.getString(cursorZmn.getColumnIndex("md5"));
                    String string4 = cursorZmn.getString(cursorZmn.getColumnIndex("url"));
                    String string5 = cursorZmn.getString(cursorZmn.getColumnIndex("data"));
                    String string6 = cursorZmn.getString(cursorZmn.getColumnIndex("version"));
                    arrayList.add(new com.bytedance.sdk.component.adexpress.zmn.zn.fs().zmn(string).fs(string2).zn(string3).fb(string4).btk(string5).hhw(string6).zmn(Long.valueOf(cursorZmn.getLong(cursorZmn.getColumnIndex("update_time")))));
                    synchronized (this.fb) {
                        this.nps.put(string2, (com.bytedance.sdk.component.adexpress.zmn.zn.fs) arrayList.get(arrayList.size() - 1));
                    }
                    this.zn.add(string2);
                    if (!z && com.bytedance.sdk.component.adexpress.zmn.zmn.zmn.zmn().hhw() != null) {
                        if (this.btk == null) {
                            this.btk = new ConcurrentHashMap<>();
                        }
                        if (string2 != null && !this.btk.contains(string2)) {
                            this.btk.put(string2, new com.bytedance.sdk.component.adexpress.zmn.zn.zn(string, string2, string3));
                        }
                    }
                } catch (Throwable unused) {
                    if (cursorZmn != null) {
                        cursorZmn.close();
                    }
                }
            }
            if (cursorZmn != null) {
                cursorZmn.close();
            }
        }
        return arrayList;
    }

    void zmn(com.bytedance.sdk.component.adexpress.zmn.zn.fs fsVar, boolean z) {
        if (fsVar == null || com.bytedance.sdk.component.adexpress.zmn.zmn.zmn.zmn().fs() == null || TextUtils.isEmpty(fsVar.fs())) {
            return;
        }
        Cursor cursorZmn = com.bytedance.sdk.component.adexpress.zmn.zmn.zmn.zmn().fs().zmn("template_diff_new", null, "id=?", new String[]{fsVar.fs()}, null, null, null);
        boolean z2 = cursorZmn != null && cursorZmn.getCount() > 0;
        String string = null;
        if (cursorZmn != null) {
            try {
                string = cursorZmn.moveToFirst() ? cursorZmn.getString(cursorZmn.getColumnIndex("rit")) : null;
                cursorZmn.close();
            } catch (Throwable unused) {
            }
        }
        ContentValues contentValues = new ContentValues();
        contentValues.put("rit", fsVar.zmn());
        contentValues.put("id", fsVar.fs());
        contentValues.put("md5", fsVar.zn());
        contentValues.put("url", fsVar.fb());
        contentValues.put("data", fsVar.btk());
        contentValues.put("version", fsVar.hhw());
        contentValues.put("update_time", fsVar.nps());
        if (z2) {
            com.bytedance.sdk.component.adexpress.zmn.zmn.zmn.zmn().fs().zmn("template_diff_new", contentValues, "id=?", new String[]{fsVar.fs()});
        } else {
            com.bytedance.sdk.component.adexpress.zmn.zmn.zmn.zmn().fs().zmn("template_diff_new", contentValues);
        }
        synchronized (this.fb) {
            this.nps.put(fsVar.fs(), fsVar);
        }
        this.zn.add(fsVar.fs());
        if (z) {
            return;
        }
        try {
            if (com.bytedance.sdk.component.adexpress.zmn.zmn.zmn.zmn().hhw() == null) {
                return;
            }
            if (this.btk == null) {
                this.btk = new ConcurrentHashMap<>();
            }
            com.bytedance.sdk.component.adexpress.zmn.zn.zn znVar = new com.bytedance.sdk.component.adexpress.zmn.zn.zn(fsVar.zmn(), fsVar.fs(), fsVar.zn());
            this.btk.put(fsVar.fs(), znVar);
            if (string != null) {
                com.bytedance.sdk.component.adexpress.zmn.zmn.zmn.zmn().hhw();
                znVar.fs();
            }
            com.bytedance.sdk.component.adexpress.zmn.zmn.zmn.zmn().hhw();
            fsVar.zmn();
        } catch (Throwable unused2) {
        }
    }

    void zmn(Set<String> set) {
        if (set == null || set.isEmpty() || com.bytedance.sdk.component.adexpress.zmn.zmn.zmn.zmn().fs() == null) {
            return;
        }
        String[] strArr = (String[]) set.toArray(new String[set.size()]);
        if (strArr.length > 0) {
            for (int i = 0; i < strArr.length; i++) {
                fb(strArr[i]);
                com.bytedance.sdk.component.adexpress.zmn.zmn.zmn.zmn().fs().zmn("template_diff_new", "id=?", new String[]{strArr[i]});
                zn(strArr[i]);
            }
        }
    }

    void zn(String str) {
        com.bytedance.sdk.component.adexpress.zmn.zn.zn znVar;
        try {
            if (this.btk == null || this.btk.isEmpty() || (znVar = this.btk.get(str)) == null) {
                return;
            }
            if (!TextUtils.isEmpty(znVar.zmn()) && com.bytedance.sdk.component.adexpress.zmn.zmn.zmn.zmn().hhw() != null) {
                com.bytedance.sdk.component.adexpress.zmn.zmn.zmn.zmn().hhw();
            }
            this.btk.remove(str);
        } catch (Throwable unused) {
        }
    }

    private void fb(String str) {
        LruCache<String, com.bytedance.sdk.component.adexpress.zmn.zn.fs> lruCache;
        if (TextUtils.isEmpty(str) || (lruCache = this.nps) == null || lruCache.size() <= 0) {
            return;
        }
        synchronized (this.fb) {
            this.nps.remove(str);
        }
    }

    public static String zn() {
        return new StringBuilder("CREATE TABLE IF NOT EXISTS template_diff_new (_id INTEGER PRIMARY KEY AUTOINCREMENT,rit TEXT ,id TEXT UNIQUE,md5 TEXT ,url TEXT , data TEXT , version TEXT , update_time TEXT)").toString();
    }
}
