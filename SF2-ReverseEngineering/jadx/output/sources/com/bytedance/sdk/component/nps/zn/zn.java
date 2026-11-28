package com.bytedance.sdk.component.nps.zn;

import android.net.Uri;
import android.text.TextUtils;
import com.google.firebase.sessions.settings.RemoteSettings;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes2.dex */
public class zn {
    private static final zn zmn = new zn();
    private final Object fs = new Object();
    private volatile List<String> zn = new ArrayList();
    private final ConcurrentHashMap<String, Integer> fb = new ConcurrentHashMap<>();
    private final ConcurrentHashMap<String, Long> btk = new ConcurrentHashMap<>();
    private volatile boolean hhw = false;
    private volatile int nps = 10;
    private volatile long zg = 1800000;

    private zn() {
    }

    public static zn zmn() {
        return zmn;
    }

    public void zmn(btk btkVar) {
        if (this.hhw == btkVar.zmn && this.nps == btkVar.fs && this.zg == btkVar.zn) {
            return;
        }
        this.hhw = btkVar.zmn;
        this.nps = btkVar.fs;
        this.zg = btkVar.zn;
        String.format("Config updated: enable=%b, K=%d, Cooldown=%dms", Boolean.valueOf(this.hhw), Integer.valueOf(this.nps), Long.valueOf(this.zg));
    }

    private String zmn(String str) {
        if (str == null) {
            return null;
        }
        try {
            Uri uri = Uri.parse(str);
            String host = uri.getHost();
            String path = uri.getPath();
            if (host != null && path != null) {
                if (path.isEmpty()) {
                    path = RemoteSettings.FORWARD_SLASH_STRING;
                }
                return host + path;
            }
        } catch (Exception unused) {
        }
        return null;
    }

    private String zmn(String str, String str2, List<String> list) {
        if (str.equals(zmn(str2))) {
            return str2;
        }
        for (String str3 : list) {
            if (str.equals(zmn(str3))) {
                return str3;
            }
        }
        return null;
    }

    public List<String> zmn(String str, List<String> list) {
        if (list == null || list.isEmpty()) {
            ArrayList arrayList = new ArrayList();
            arrayList.add(str);
            return arrayList;
        }
        if (!this.hhw) {
            return fs(str, list);
        }
        String strZmn = zmn(str);
        if (strZmn == null) {
            return fs(str, list);
        }
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        List<String> list2 = this.zn;
        Iterator<String> it = list2.iterator();
        while (it.hasNext()) {
            String strZmn2 = zmn(it.next(), str, list);
            if (strZmn2 != null && !arrayList2.contains(strZmn2)) {
                arrayList2.add(strZmn2);
            }
        }
        for (String str2 : list) {
            if (!list2.contains(zmn(str2)) && !arrayList2.contains(str2)) {
                arrayList3.add(str2);
            }
        }
        if (!arrayList2.isEmpty() && !arrayList3.isEmpty()) {
            arrayList2.addAll(1, arrayList3);
        } else if (arrayList2.isEmpty() && !arrayList3.isEmpty()) {
            arrayList2.addAll(arrayList3);
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet(arrayList2);
        linkedHashSet.add(str);
        linkedHashSet.addAll(list);
        ArrayList arrayList4 = new ArrayList(linkedHashSet);
        Long l = this.btk.get(strZmn);
        if (!(l != null && System.currentTimeMillis() < l.longValue()) && arrayList4.remove(str)) {
            arrayList4.add(0, str);
        }
        new StringBuilder("Scheduled URLs: ").append(arrayList4);
        return arrayList4;
    }

    public void zmn(String str, String str2, boolean z) {
        if ((z || com.bytedance.sdk.component.nps.zmn.nps()) && this.hhw && !TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
            String strZmn = zmn(str);
            String strZmn2 = zmn(str2);
            if (strZmn == null || strZmn2 == null) {
                return;
            }
            boolean zEquals = str.equals(str2);
            synchronized (this.fs) {
                ArrayList arrayList = new ArrayList(this.zn);
                boolean zFs = false;
                if (zEquals) {
                    if (z) {
                        this.fb.remove(strZmn2);
                        this.btk.remove(strZmn2);
                        zFs = zmn(arrayList, strZmn2);
                        new StringBuilder("Primary PathKey(").append(strZmn2).append(") recovered. Moved to front.");
                    } else {
                        long jCurrentTimeMillis = System.currentTimeMillis();
                        Long l = this.btk.get(strZmn2);
                        if (l != null && jCurrentTimeMillis < l.longValue()) {
                            zFs = fs(arrayList, strZmn2);
                            new StringBuilder("Primary PathKey(").append(strZmn2).append(") failed while in cooldown. Moved to back immediately.");
                        } else {
                            Integer num = this.fb.get(strZmn2);
                            int iIntValue = (num == null ? 0 : num.intValue()) + 1;
                            this.fb.put(strZmn2, Integer.valueOf(iIntValue));
                            int i = this.nps;
                            new StringBuilder("Primary PathKey(").append(strZmn2).append(") failed. Streak: ").append(iIntValue).append(RemoteSettings.FORWARD_SLASH_STRING).append(i);
                            if (iIntValue >= i) {
                                long j = this.zg;
                                this.btk.put(strZmn2, Long.valueOf(jCurrentTimeMillis + j));
                                boolean zFs2 = fs(arrayList, strZmn2);
                                this.fb.remove(strZmn2);
                                new StringBuilder("Primary PathKey(").append(strZmn2).append(") demoted! Cooldown: ").append(j).append("ms. Moved to back.");
                                zFs = zFs2;
                            }
                        }
                    }
                } else if (z) {
                    Long l2 = this.btk.get(strZmn2);
                    if (l2 != null && l2.longValue() > System.currentTimeMillis()) {
                        zFs = zmn(arrayList, strZmn);
                        new StringBuilder("Backup PathKey(").append(strZmn).append(") succeeded while Primary(").append(strZmn2).append(") is demoted. Backup moved to front.");
                    } else {
                        new StringBuilder("Backup PathKey(").append(strZmn).append(") succeeded but Primary is healthy. Keep order.");
                    }
                } else {
                    zFs = fs(arrayList, strZmn);
                    new StringBuilder("Backup PathKey(").append(strZmn).append(") failed. Moved to back.");
                }
                if (zFs) {
                    while (arrayList.size() > 15) {
                        arrayList.remove(arrayList.size() - 1);
                    }
                    this.zn = arrayList;
                }
            }
        }
    }

    private List<String> fs(String str, List<String> list) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(str);
        if (list != null) {
            arrayList.addAll(list);
        }
        return arrayList;
    }

    private boolean zmn(List<String> list, String str) {
        if (!list.isEmpty() && list.get(0).equals(str)) {
            return false;
        }
        list.remove(str);
        list.add(0, str);
        return true;
    }

    private boolean fs(List<String> list, String str) {
        if (!list.contains(str)) {
            list.add(str);
            return true;
        }
        if (list.get(list.size() - 1).equals(str)) {
            return false;
        }
        list.remove(str);
        list.add(str);
        return true;
    }
}
