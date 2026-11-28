package com.bytedance.sdk.openadsdk.core;

import android.app.Application;
import android.content.Context;
import android.view.ViewConfiguration;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes2.dex */
public class kgc {
    private static volatile nqi<com.bytedance.sdk.openadsdk.fb.zmn> fs = null;
    private static volatile Context zmn = null;
    private static int zn = -1;

    public static Context zmn() {
        if (zmn == null) {
            fs(null);
        }
        return zmn;
    }

    public static Context zmn(Context context) {
        if (context == null) {
            context = zmn();
        }
        if (context instanceof Application) {
            return context;
        }
        if (context != null) {
            return context.getApplicationContext();
        }
        return null;
    }

    public static void fs(Context context) {
        if (zmn == null) {
            synchronized (kgc.class) {
                if (zmn == null) {
                    if (context != null) {
                        zmn = context;
                        Context applicationContext = context.getApplicationContext();
                        if (applicationContext != null) {
                            zmn = applicationContext;
                        }
                        return;
                    }
                    try {
                        Application applicationZmn = zmn.zmn();
                        if (applicationZmn != null) {
                            zmn = applicationZmn;
                        }
                    } catch (Throwable unused) {
                    }
                }
            }
        }
    }

    public static int fs() {
        Context contextZmn;
        if (zn < 0 && (contextZmn = zmn()) != null) {
            zn = ViewConfiguration.get(contextZmn).getScaledTouchSlop();
        }
        return zn;
    }

    public static nqi<com.bytedance.sdk.openadsdk.fb.zmn> zn() {
        if (fs == null) {
            synchronized (kgc.class) {
                if (fs == null) {
                    fs = new uqh(zmn);
                }
            }
        }
        return fs;
    }

    public static com.bytedance.sdk.openadsdk.core.settings.rc fb() {
        return com.bytedance.sdk.openadsdk.core.settings.rc.fs();
    }

    public static com.bytedance.sdk.openadsdk.cyb.fs.zn btk() {
        if (!com.bytedance.sdk.openadsdk.core.settings.nps.zmn()) {
            return com.bytedance.sdk.openadsdk.cyb.fs.fb.zmn();
        }
        return com.bytedance.sdk.openadsdk.fb.zmn.fs.zmn();
    }

    private static class zmn {
        private static volatile Application zmn;

        public static Application zmn() {
            return zmn;
        }

        static {
            try {
                Object objFs = fs();
                zmn = (Application) objFs.getClass().getMethod("getApplication", new Class[0]).invoke(objFs, new Object[0]);
            } catch (Throwable th) {
                com.bytedance.sdk.component.utils.iqz.zmn("MyApplication", "application get failed", th);
            }
        }

        private static Object fs() {
            try {
                Method method = Class.forName("android.app.ActivityThread").getMethod("currentActivityThread", new Class[0]);
                method.setAccessible(true);
                return method.invoke(null, new Object[0]);
            } catch (Throwable th) {
                com.bytedance.sdk.component.utils.iqz.zmn("MyApplication", "ActivityThread get error, maybe api level <= 4.2.2", th);
                return null;
            }
        }
    }
}
