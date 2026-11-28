package com.bytedance.sdk.openadsdk.utils;

import android.content.Intent;
import android.content.IntentFilter;
import android.os.SystemClock;
import android.util.Log;

/* JADX INFO: loaded from: classes2.dex */
public class nps {
    static float fs = 0.0f;
    static int zmn = -1;
    private static long zn;

    private static void zmn(Intent intent) {
        if (intent.getIntExtra("status", -1) == 2) {
            zmn = 1;
        } else {
            zmn = 0;
        }
        fs = (intent.getIntExtra("level", -1) * 100) / intent.getIntExtra("scale", -1);
        new StringBuilder("updateFromIntent: status=").append(zmn).append(", level=").append(fs);
    }

    public static zmn zmn() {
        if (zn == 0 || SystemClock.elapsedRealtime() - zn > 60000) {
            Intent intentRegisterReceiver = com.bytedance.sdk.openadsdk.core.kgc.zmn().registerReceiver(null, new IntentFilter("android.intent.action.BATTERY_CHANGED"));
            Log.d("BatteryDataWatcher", "obtainCurrentState: registerReceiver result is ".concat(String.valueOf(intentRegisterReceiver)));
            if (intentRegisterReceiver != null) {
                zmn(intentRegisterReceiver);
                zn = SystemClock.elapsedRealtime();
            }
        }
        zmn zmnVar = new zmn(zmn, fs);
        new StringBuilder("obtainCurrentState: ").append(zmnVar.zmn).append(", ").append(zmnVar.fs);
        return zmnVar;
    }

    public static class zmn {
        public final float fs;
        public final int zmn;

        public zmn(int i, float f) {
            this.zmn = i;
            this.fs = f;
        }
    }
}
