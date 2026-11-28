package com.bytedance.sdk.component.hhw.zmn.fs;

import android.content.Context;
import android.support.v4.media.session.PlaybackStateCompat;
import android.text.TextUtils;
import com.bytedance.sdk.component.hhw.zmn.nps;
import com.bytedance.sdk.component.hhw.zmn.zmn.btk;

/* JADX INFO: loaded from: classes2.dex */
public class zmn {
    public static long zmn(int i, Context context) {
        return fs(i, context);
    }

    private static long fs(int i, Context context) {
        if (context == null) {
            return i;
        }
        Runtime runtime = Runtime.getRuntime();
        long jFreeMemory = runtime.freeMemory() / PlaybackStateCompat.ACTION_SET_CAPTIONING_ENABLED;
        long jMaxMemory = (runtime.maxMemory() / PlaybackStateCompat.ACTION_SET_CAPTIONING_ENABLED) - (runtime.totalMemory() / PlaybackStateCompat.ACTION_SET_CAPTIONING_ENABLED);
        if (jMaxMemory <= 0) {
            if (jFreeMemory <= 2) {
                return 1L;
            }
            if (jFreeMemory <= 10) {
                return Math.min(i, 10);
            }
            return Math.min((jFreeMemory / 2) * 10, i);
        }
        long j = ((jFreeMemory + jMaxMemory) - 10) / 2;
        if (j <= 2) {
            return 1L;
        }
        if (j <= 10) {
            return Math.min(i, 10);
        }
        return Math.min(j * 10, i);
    }

    public static boolean zmn() {
        btk btkVarZn = nps.hhw().zn();
        return (btkVarZn == null || TextUtils.isEmpty(btkVarZn.zmn())) ? false : true;
    }

    public static boolean fs() {
        btk btkVarZn = nps.hhw().zn();
        return (btkVarZn == null || TextUtils.isEmpty(btkVarZn.fs())) ? false : true;
    }

    public static boolean zn() {
        btk btkVarZn = nps.hhw().zn();
        return (btkVarZn == null || TextUtils.isEmpty(btkVarZn.fb())) ? false : true;
    }

    public static boolean fb() {
        btk btkVarZn = nps.hhw().zn();
        return (btkVarZn == null || TextUtils.isEmpty(btkVarZn.btk())) ? false : true;
    }

    public static boolean btk() {
        btk btkVarZn = nps.hhw().zn();
        return (btkVarZn == null || TextUtils.isEmpty(btkVarZn.zn())) ? false : true;
    }

    public static boolean hhw() {
        btk btkVarZn = nps.hhw().zn();
        return (btkVarZn == null || TextUtils.isEmpty(btkVarZn.hhw())) ? false : true;
    }
}
