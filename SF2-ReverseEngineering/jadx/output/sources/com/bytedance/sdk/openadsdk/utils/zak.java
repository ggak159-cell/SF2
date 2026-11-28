package com.bytedance.sdk.openadsdk.utils;

import android.os.Build;
import android.text.TextUtils;
import com.helpshift.util.Utils;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.concurrent.Callable;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes2.dex */
public class zak {
    private static String btk = null;
    public static boolean fs = false;
    private static int hhw = Integer.MAX_VALUE;
    public static boolean zmn;
    private static final CharSequence zn = "amigo";
    private static final CharSequence fb = "funtouch";
    private static final ConcurrentHashMap<String, String> nps = new ConcurrentHashMap<>();

    public static String zmn() {
        if (!TextUtils.isEmpty(btk)) {
            return btk;
        }
        String strZmn = com.bytedance.sdk.openadsdk.core.iv.zmn("sdk_local_rom_info", Utils.TIME_7DAYS_MILLIS);
        btk = strZmn;
        if (TextUtils.isEmpty(strZmn)) {
            String strNqi = nqi();
            btk = strNqi;
            com.bytedance.sdk.openadsdk.core.iv.zmn("sdk_local_rom_info", strNqi);
        }
        return btk;
    }

    public static boolean fs() {
        try {
            String strZmn = zmn();
            if (TextUtils.isEmpty(strZmn) || !strZmn.startsWith("miui")) {
                return false;
            }
            String str = Build.VERSION.INCREMENTAL;
            return !TextUtils.isEmpty(str) && str.toLowerCase().startsWith("v12");
        } catch (Throwable unused) {
            return false;
        }
    }

    private static String nqi() {
        if (cyb()) {
            return olo();
        }
        if (hhw()) {
            return mw();
        }
        if (zn()) {
            return kgc();
        }
        if (kw()) {
            return iqz();
        }
        String strRt = rt();
        if (!TextUtils.isEmpty(strRt)) {
            return strRt;
        }
        if (zg()) {
            return nps();
        }
        if (bvs()) {
            return iv();
        }
        if (btk()) {
            return fb();
        }
        String strRc = rc();
        return !TextUtils.isEmpty(strRc) ? strRc : Build.DISPLAY;
    }

    public static boolean zn() {
        return Build.DISPLAY.contains("Flyme") || Build.USER.equals("flyme");
    }

    public static String fb() {
        return fb("ro.build.uiversion") + "_" + Build.DISPLAY;
    }

    public static boolean btk() {
        String str = Build.MANUFACTURER + Build.BRAND;
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        String lowerCase = str.toLowerCase();
        return lowerCase.contains("360") || lowerCase.contains("qiku");
    }

    public static boolean hhw() {
        if (!fs) {
            try {
                if (Class.forName("miui.os.Build") != null) {
                    zmn = true;
                    fs = true;
                    return true;
                }
            } catch (Exception unused) {
            }
            fs = true;
        }
        return zmn;
    }

    public static String nps() {
        return fb("ro.vivo.os.build.display.id") + "_" + fb("ro.vivo.product.version");
    }

    public static boolean zg() {
        String strFb = fb("ro.vivo.os.build.display.id");
        return !TextUtils.isEmpty(strFb) && strFb.toLowerCase().contains(fb);
    }

    public static boolean bvs() {
        return !TextUtils.isEmpty(Build.DISPLAY) && Build.DISPLAY.toLowerCase().contains(zn);
    }

    public static String iv() {
        return Build.DISPLAY + "_" + fb("ro.gn.sv.version");
    }

    public static String rc() {
        return klz() ? "eui_" + fb("ro.letv.release.version") + "_" + Build.DISPLAY : "";
    }

    public static boolean klz() {
        return !TextUtils.isEmpty(fb("ro.letv.release.version"));
    }

    public static String mw() {
        return hhw() ? "miui_" + fb("ro.miui.ui.version.name") + "_" + Build.VERSION.INCREMENTAL : "";
    }

    public static String rt() {
        String strCn = cn();
        return (strCn == null || !strCn.toLowerCase().contains("emotionui")) ? "" : strCn + "_" + Build.DISPLAY;
    }

    public static String cn() {
        return fb("ro.build.version.emui");
    }

    public static boolean cyb() {
        return "smartisan".equalsIgnoreCase(Build.MANUFACTURER) || "smartisan".equalsIgnoreCase(Build.BRAND);
    }

    public static String olo() {
        if (cyb()) {
            try {
                return "smartisan_".concat(String.valueOf(fb("ro.smartisan.version")));
            } catch (Throwable unused) {
            }
        }
        return Build.DISPLAY;
    }

    public static String kgc() {
        String str = Build.DISPLAY;
        return (str == null || !str.toLowerCase().contains("flyme")) ? "" : str;
    }

    public static boolean kw() {
        if (hhw == Integer.MAX_VALUE) {
            String str = Build.MANUFACTURER;
            String strBvs = oub.bvs("kllk");
            if (!TextUtils.isEmpty(str) && str.toLowerCase().contains(strBvs)) {
                hhw = 1;
            } else {
                hhw = 0;
            }
        }
        return hhw == 1;
    }

    public static String iqz() {
        if (!kw()) {
            return "";
        }
        return "coloros_" + fb(oub.bvs("ro.build.version.kllkrom")) + "_" + Build.DISPLAY;
    }

    public static boolean phc() {
        try {
            return (!TextUtils.isEmpty(Build.BRAND) && Build.BRAND.toLowerCase().startsWith("huawei")) || (!TextUtils.isEmpty(Build.MANUFACTURER) && Build.MANUFACTURER.toLowerCase().startsWith("huawei"));
        } catch (Throwable unused) {
            return false;
        }
    }

    public static boolean zmn(String str) {
        if (TextUtils.isEmpty(str)) {
            str = cn();
        }
        return (!TextUtils.isEmpty(str) && str.toLowerCase().startsWith("emotionui")) || phc();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String zn(String str) {
        BufferedReader bufferedReader;
        Throwable th;
        String line = "";
        Process process = null;
        try {
            try {
                try {
                    Process processExec = Runtime.getRuntime().exec("getprop ".concat(String.valueOf(str)));
                    try {
                        bufferedReader = new BufferedReader(new InputStreamReader(processExec.getInputStream()), 1024);
                        try {
                            line = bufferedReader.readLine();
                            processExec.exitValue();
                            bufferedReader.close();
                        } catch (IllegalThreadStateException unused) {
                            process = processExec;
                            try {
                                process.destroy();
                            } catch (Throwable unused2) {
                            }
                            if (bufferedReader != null) {
                                bufferedReader.close();
                            }
                            return line;
                        } catch (Throwable th2) {
                            th = th2;
                            try {
                                com.bytedance.sdk.component.utils.iqz.zmn("ToolUtils", "Unable to read sysprop ".concat(String.valueOf(str)), th);
                                return line;
                            } finally {
                                if (bufferedReader != null) {
                                    try {
                                        bufferedReader.close();
                                    } catch (IOException e) {
                                        com.bytedance.sdk.component.utils.iqz.zmn("ToolUtils", "Exception while closing InputStream", e);
                                    }
                                }
                            }
                        }
                    } catch (IllegalThreadStateException unused3) {
                        bufferedReader = null;
                    }
                } catch (IOException e2) {
                    com.bytedance.sdk.component.utils.iqz.zmn("ToolUtils", "Exception while closing InputStream", e2);
                }
            } catch (IllegalThreadStateException unused4) {
                bufferedReader = null;
            }
            return line;
        } catch (Throwable th3) {
            bufferedReader = null;
            th = th3;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static String fb(String str) {
        String str2;
        Object[] objArr = new Object[3];
        String str3 = nps.get(str);
        if (str3 != null) {
            return str3;
        }
        try {
            if (TextUtils.isEmpty("")) {
                final com.bytedance.sdk.component.zg.fs.fs fsVar = new com.bytedance.sdk.component.zg.fs.fs(new zmn(str), 5, 2);
                nu.zn((Runnable) new com.bytedance.sdk.component.zg.fs.zn("_getSystemPropertyTask") { // from class: com.bytedance.sdk.openadsdk.utils.zak.1
                    @Override // java.lang.Runnable
                    public void run() {
                        fsVar.run();
                    }
                });
                str2 = (String) fsVar.get(1L, TimeUnit.SECONDS);
            } else {
                str2 = "";
            }
        } catch (Throwable unused) {
        }
        return str2 == null ? "" : str2;
    }

    public static class zmn implements Callable<String> {
        private final String zmn;

        public zmn(String str) {
            this.zmn = str;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: zmn, reason: merged with bridge method [inline-methods] */
        public String call() throws Exception {
            String str = (String) zak.nps.get(this.zmn);
            if (str != null) {
                return str;
            }
            long jCurrentTimeMillis = System.currentTimeMillis();
            String strZn = zak.zn(this.zmn);
            new StringBuilder("property:").append(strZn).append(", use time :").append(System.currentTimeMillis() - jCurrentTimeMillis);
            if (strZn != null) {
                zak.nps.put(this.zmn, strZn);
            }
            return strZn;
        }
    }
}
