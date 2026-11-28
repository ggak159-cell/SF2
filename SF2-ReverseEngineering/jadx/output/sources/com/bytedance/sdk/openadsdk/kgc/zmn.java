package com.bytedance.sdk.openadsdk.kgc;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import com.bytedance.sdk.component.zg.zmn.hhw;
import com.bytedance.sdk.openadsdk.BusMonitorDependWrapper;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class zmn {
    private static Context fb;
    private fs hhw;
    private com.bytedance.sdk.openadsdk.kgc.zn.zmn nps;
    private Boolean zg;
    public static final long zmn = com.bytedance.sdk.openadsdk.kgc.fb.zmn.zmn();
    private static final String[] fs = {"_id", "sdk_version", "scene", "start_count", "success_count", "fail_count", "rit", "tag", "label", "timestamp", "mediation", "is_init", "extra"};
    private static final long zn = System.currentTimeMillis();
    private final ArrayList<fb> btk = new ArrayList<>();
    private final Runnable bvs = new Runnable() { // from class: com.bytedance.sdk.openadsdk.kgc.zmn.1
        @Override // java.lang.Runnable
        public void run() {
            if (!zmn.this.fb() || zmn.this.btk.isEmpty()) {
                return;
            }
            zmn zmnVar = zmn.this;
            zmnVar.zmn(zmnVar.btk);
            zmn.this.btk.clear();
        }
    };
    private int iv = 0;
    private final Runnable rc = new Runnable() { // from class: com.bytedance.sdk.openadsdk.kgc.zmn.4
        @Override // java.lang.Runnable
        public void run() {
            int i;
            int i2;
            try {
                SQLiteDatabase sQLiteDatabaseFs = com.bytedance.sdk.openadsdk.kgc.zmn.zmn.fs();
                if (sQLiteDatabaseFs != null) {
                    String[] strArr = {String.valueOf(zmn.this.hhw.getOnceLogInterval() < 86400000 ? zmn.zn : zmn.zmn)};
                    int iMax = Math.max(10, zmn.this.hhw.getOnceLogCount());
                    int i3 = iMax > 100 ? 10 : iMax;
                    Cursor cursorQuery = sQLiteDatabaseFs.query("monitor_table", zmn.fs, "timestamp < ?", strArr, null, null, null, String.valueOf(i3));
                    if (cursorQuery != null) {
                        ArrayList arrayList = new ArrayList();
                        ArrayList arrayList2 = new ArrayList();
                        int columnIndex = cursorQuery.getColumnIndex("_id");
                        int columnIndex2 = cursorQuery.getColumnIndex("sdk_version");
                        int columnIndex3 = cursorQuery.getColumnIndex("scene");
                        int columnIndex4 = cursorQuery.getColumnIndex("start_count");
                        int columnIndex5 = cursorQuery.getColumnIndex("success_count");
                        int columnIndex6 = cursorQuery.getColumnIndex("fail_count");
                        int columnIndex7 = cursorQuery.getColumnIndex("rit");
                        int columnIndex8 = cursorQuery.getColumnIndex("tag");
                        int columnIndex9 = cursorQuery.getColumnIndex("label");
                        int columnIndex10 = cursorQuery.getColumnIndex("timestamp");
                        int columnIndex11 = cursorQuery.getColumnIndex("mediation");
                        int i4 = i3;
                        int columnIndex12 = cursorQuery.getColumnIndex("is_init");
                        try {
                            int columnIndex13 = cursorQuery.getColumnIndex("extra");
                            while (cursorQuery.moveToNext()) {
                                ArrayList arrayList3 = arrayList;
                                com.bytedance.sdk.openadsdk.kgc.fs.zmn zmnVar = new com.bytedance.sdk.openadsdk.kgc.fs.zmn();
                                if (columnIndex >= 0) {
                                    long j = cursorQuery.getLong(columnIndex);
                                    zmnVar.zmn(j);
                                    arrayList2.add(String.valueOf(j));
                                }
                                if (columnIndex2 >= 0) {
                                    zmnVar.zmn(cursorQuery.getString(columnIndex2));
                                }
                                if (columnIndex3 >= 0) {
                                    zmnVar.fs(cursorQuery.getString(columnIndex3));
                                }
                                if (columnIndex4 >= 0) {
                                    zmnVar.zmn(cursorQuery.getInt(columnIndex4));
                                }
                                if (columnIndex5 >= 0) {
                                    zmnVar.fs(cursorQuery.getInt(columnIndex5));
                                }
                                if (columnIndex6 >= 0) {
                                    zmnVar.zn(cursorQuery.getInt(columnIndex6));
                                }
                                if (columnIndex7 >= 0) {
                                    zmnVar.zn(cursorQuery.getString(columnIndex7));
                                }
                                if (columnIndex8 >= 0) {
                                    zmnVar.fb(cursorQuery.getString(columnIndex8));
                                }
                                if (columnIndex9 >= 0) {
                                    zmnVar.btk(cursorQuery.getString(columnIndex9));
                                }
                                if (columnIndex10 >= 0) {
                                    i = columnIndex10;
                                    zmnVar.fs(cursorQuery.getLong(i));
                                } else {
                                    i = columnIndex10;
                                }
                                if (columnIndex11 >= 0) {
                                    i2 = columnIndex11;
                                    zmnVar.hhw(cursorQuery.getString(i2));
                                } else {
                                    i2 = columnIndex11;
                                }
                                if (columnIndex12 >= 0) {
                                    zmnVar.fb(cursorQuery.getInt(columnIndex12));
                                }
                                if (columnIndex13 >= 0) {
                                    zmnVar.nps(cursorQuery.getString(columnIndex13));
                                }
                                arrayList3.add(zmnVar);
                                arrayList = arrayList3;
                                columnIndex2 = columnIndex2;
                                int i5 = i;
                                columnIndex11 = i2;
                                columnIndex = columnIndex;
                                columnIndex10 = i5;
                            }
                            ArrayList arrayList4 = arrayList;
                            cursorQuery.close();
                            if (arrayList4.isEmpty()) {
                                return;
                            }
                            zmn.this.hhw.onMonitorUpload(arrayList4);
                            SQLiteDatabase sQLiteDatabaseZmn = com.bytedance.sdk.openadsdk.kgc.zmn.zmn.zmn();
                            if (sQLiteDatabaseZmn != null && sQLiteDatabaseZmn.isOpen()) {
                                StringBuilder sb = new StringBuilder();
                                sb.append("_id IN (");
                                for (int i6 = 0; i6 < arrayList2.size(); i6++) {
                                    sb.append("?");
                                    if (i6 < arrayList2.size() - 1) {
                                        sb.append(StringUtils.COMMA);
                                    }
                                }
                                sb.append(")");
                                sQLiteDatabaseZmn.delete("monitor_table", sb.toString(), (String[]) arrayList2.toArray(new String[0]));
                                if (zmn.this.nps != null) {
                                    zmn.this.nps.zmn(zmn.zn);
                                }
                            }
                            if (arrayList4.size() < i4 || zmn.this.iv > 1000) {
                                return;
                            }
                            zmn.this.zmn(false);
                        } catch (Throwable unused) {
                        }
                    }
                }
            } catch (Throwable unused2) {
            }
        }
    };

    static /* synthetic */ int fb(zmn zmnVar) {
        int i = zmnVar.iv;
        zmnVar.iv = i + 1;
        return i;
    }

    private zmn(fs fsVar) {
        try {
            this.hhw = new BusMonitorDependWrapper(fsVar);
            this.nps = new com.bytedance.sdk.openadsdk.kgc.zn.zmn(fsVar.getContext());
            fb = fsVar.getContext();
        } catch (Throwable unused) {
        }
    }

    public static zmn zmn(fs fsVar) {
        return new zmn(fsVar);
    }

    public static Context zmn() {
        Context context = fb;
        return context != null ? context : BusMonitorDependWrapper.getReflectContext();
    }

    public void zmn(final fb fbVar) {
        if (fbVar == null || !fb()) {
            return;
        }
        final hhw handler = this.hhw.getHandler();
        handler.zmn(new Runnable() { // from class: com.bytedance.sdk.openadsdk.kgc.zmn.2
            @Override // java.lang.Runnable
            public void run() {
                zmn.this.btk.add(fbVar);
                if (zmn.this.btk.size() >= 10) {
                    handler.fs(zmn.this.bvs);
                    zmn zmnVar = zmn.this;
                    zmnVar.zmn(zmnVar.btk);
                    zmn.this.btk.clear();
                }
            }
        });
        handler.fs(this.bvs);
        handler.zmn(this.bvs, 5000L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean fb() {
        if (this.zg == null) {
            fs fsVar = this.hhw;
            this.zg = Boolean.valueOf((fsVar == null || fsVar.getContext() == null || !this.hhw.isMonitorOpen() || this.hhw.getHandler() == null) ? false : true);
        }
        return this.zg.booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zmn(List<fb> list) {
        com.bytedance.sdk.openadsdk.kgc.fs.zmn zmnVarZmn;
        if (list == null || list.isEmpty()) {
            return;
        }
        SQLiteDatabase sQLiteDatabase = null;
        try {
            SQLiteDatabase sQLiteDatabaseZmn = com.bytedance.sdk.openadsdk.kgc.zmn.zmn.zmn();
            if (sQLiteDatabaseZmn != null) {
                try {
                    sQLiteDatabaseZmn.beginTransaction();
                    for (int i = 0; i < list.size(); i++) {
                        fb fbVar = list.get(i);
                        if (fbVar != null && (zmnVarZmn = fbVar.zmn()) != null) {
                            Cursor cursorQuery = sQLiteDatabaseZmn.query("monitor_table", fs, "sdk_version = ? AND scene = ? AND rit = ? AND tag = ? AND label = ? AND mediation = ? AND is_init = ? AND timestamp = ? AND extra = ?", new String[]{zmnVarZmn.fs(), zmnVarZmn.zn(), zmnVarZmn.nps(), zmnVarZmn.zg(), zmnVarZmn.bvs(), zmnVarZmn.rc(), String.valueOf(zmnVarZmn.klz()), String.valueOf(zmnVarZmn.iv()), zmnVarZmn.mw()}, null, null, null);
                            if (cursorQuery != null) {
                                if (cursorQuery.moveToNext()) {
                                    int columnIndex = cursorQuery.getColumnIndex("_id");
                                    if (columnIndex >= 0) {
                                        zmnVarZmn.zmn(cursorQuery.getLong(columnIndex));
                                    }
                                    int columnIndex2 = cursorQuery.getColumnIndex("start_count");
                                    if (columnIndex2 >= 0) {
                                        zmnVarZmn.zmn(cursorQuery.getInt(columnIndex2) + zmnVarZmn.fb());
                                    }
                                    int columnIndex3 = cursorQuery.getColumnIndex("success_count");
                                    if (columnIndex3 >= 0) {
                                        zmnVarZmn.fs(cursorQuery.getInt(columnIndex3) + zmnVarZmn.btk());
                                    }
                                    int columnIndex4 = cursorQuery.getColumnIndex("fail_count");
                                    if (columnIndex4 >= 0) {
                                        zmnVarZmn.zn(cursorQuery.getInt(columnIndex4) + zmnVarZmn.hhw());
                                    }
                                }
                                cursorQuery.close();
                            }
                            ContentValues contentValues = new ContentValues();
                            if (zmnVarZmn.zmn() > 0) {
                                contentValues.put("_id", Long.valueOf(zmnVarZmn.zmn()));
                            }
                            contentValues.put("sdk_version", zmnVarZmn.fs());
                            contentValues.put("scene", zmnVarZmn.zn());
                            contentValues.put("start_count", Integer.valueOf(zmnVarZmn.fb()));
                            contentValues.put("success_count", Integer.valueOf(zmnVarZmn.btk()));
                            contentValues.put("fail_count", Integer.valueOf(zmnVarZmn.hhw()));
                            contentValues.put("rit", zmnVarZmn.nps());
                            contentValues.put("tag", zmnVarZmn.zg());
                            contentValues.put("label", zmnVarZmn.bvs());
                            contentValues.put("timestamp", Long.valueOf(zmnVarZmn.iv()));
                            contentValues.put("mediation", zmnVarZmn.rc());
                            contentValues.put("is_init", Integer.valueOf(zmnVarZmn.klz()));
                            contentValues.put("extra", zmnVarZmn.mw());
                            sQLiteDatabaseZmn.insertWithOnConflict("monitor_table", null, contentValues, 5);
                        }
                    }
                    sQLiteDatabaseZmn.setTransactionSuccessful();
                } catch (Throwable unused) {
                    sQLiteDatabase = sQLiteDatabaseZmn;
                    if (sQLiteDatabase != null) {
                        try {
                            sQLiteDatabase.endTransaction();
                            return;
                        } catch (Throwable unused2) {
                            return;
                        }
                    }
                    return;
                }
            }
            if (sQLiteDatabaseZmn != null) {
                try {
                    sQLiteDatabaseZmn.endTransaction();
                } catch (Throwable unused3) {
                }
            }
        } catch (Throwable unused4) {
        }
    }

    public void zmn(final boolean z) {
        final hhw handler = this.hhw.getHandler();
        fs fsVar = this.hhw;
        if (fsVar == null || handler == null || fsVar.getContext() == null || this.nps == null || !fb()) {
            return;
        }
        handler.zmn(new Runnable() { // from class: com.bytedance.sdk.openadsdk.kgc.zmn.3
            @Override // java.lang.Runnable
            public void run() {
                try {
                    zmn.fb(zmn.this);
                    if (z) {
                        long jZmn = zmn.this.nps.zmn();
                        if (jZmn == 0) {
                            zmn.this.nps.zmn(System.currentTimeMillis());
                            return;
                        } else if (com.bytedance.sdk.openadsdk.kgc.fb.zmn.zmn(jZmn)) {
                            if (System.currentTimeMillis() - jZmn < ((long) zmn.this.hhw.getUploadIntervalTime())) {
                                return;
                            }
                        }
                    }
                    handler.zmn(zmn.this.rc);
                } catch (Throwable unused) {
                }
            }
        }, Math.max(this.hhw.getOnceLogInterval(), 10000));
    }
}
