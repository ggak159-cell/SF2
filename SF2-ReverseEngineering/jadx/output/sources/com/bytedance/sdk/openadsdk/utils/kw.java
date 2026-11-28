package com.bytedance.sdk.openadsdk.utils;

import android.content.Context;
import android.os.Build;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class kw {
    public static void zmn() {
        Context contextZmn = com.bytedance.sdk.openadsdk.core.kgc.zmn();
        if (contextZmn != null && com.bytedance.sdk.component.utils.cn.zn()) {
            String packageName = contextZmn.getPackageName();
            int i = contextZmn.getApplicationInfo().targetSdkVersion;
            try {
                String[] strArr = contextZmn.getPackageManager().getPackageInfo(packageName, 4096).requestedPermissions;
                if (strArr != null && strArr.length > 0) {
                    List<String> listFs = fs();
                    for (String str : strArr) {
                        if (str != null) {
                            listFs.remove(str);
                        }
                    }
                    if (!listFs.isEmpty()) {
                        Iterator<String> it = listFs.iterator();
                        while (it.hasNext()) {
                            new StringBuilder("    May be missing permissions：").append(it.next()).append("，Please refer to the access documentation");
                        }
                    }
                }
            } catch (Throwable unused) {
            }
            try {
                if (Build.VERSION.SDK_INT < 23 || i < 23) {
                    new StringBuilder("No adaptation required for dynamic permissions：target=").append(i).append("&phone=").append(Build.VERSION.SDK_INT).append(", require=23");
                }
            } catch (Throwable unused2) {
            }
        }
    }

    private static List<String> fs() {
        ArrayList arrayList = new ArrayList();
        arrayList.add("android.permission.INTERNET");
        arrayList.add("android.permission.ACCESS_NETWORK_STATE");
        arrayList.add("android.permission.WAKE_LOCK");
        return arrayList;
    }
}
