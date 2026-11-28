package com.bytedance.sdk.openadsdk.utils;

import android.net.Uri;
import android.text.TextUtils;
import android.util.Base64;
import android.util.Log;
import com.ironsource.C3733ua;

/* JADX INFO: loaded from: classes2.dex */
public class hgd {
    private static String zmn;

    public static boolean zn() {
        return false;
    }

    public static boolean zmn() {
        return com.bytedance.sdk.component.utils.cn.zn() && com.bytedance.sdk.openadsdk.core.iv.fs().cn() && com.bytedance.sdk.openadsdk.core.iv.fs().olo();
    }

    public static String zmn(String str) {
        try {
            if (!zmn()) {
                return str;
            }
            String strKgc = com.bytedance.sdk.openadsdk.core.iv.fs().kgc();
            if (TextUtils.isEmpty(strKgc)) {
                return str;
            }
            Log.d("TestHelperUtils", "AnyDoorId=".concat(String.valueOf(strKgc)));
            return Uri.parse(str).buildUpon().appendQueryParameter(fs(), strKgc).appendQueryParameter(C3733ua.b, "5001121").toString();
        } catch (Throwable unused) {
            return str;
        }
    }

    public static String fs() {
        if (TextUtils.isEmpty(zmn)) {
            zmn = new String(Base64.decode("ZGV2aWNlX2lk", 0));
        }
        return zmn;
    }
}
