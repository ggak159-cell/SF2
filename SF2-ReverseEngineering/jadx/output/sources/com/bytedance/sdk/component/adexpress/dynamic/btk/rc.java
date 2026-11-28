package com.bytedance.sdk.component.adexpress.dynamic.btk;

import android.text.TextUtils;
import android.widget.TextView;
import com.bytedance.sdk.component.adexpress.fs.mw;
import com.bytedance.sdk.component.utils.doe;
import com.google.firebase.crashlytics.internal.common.IdManager;
import com.yandex.div2.PhoneMasks;
import java.text.DecimalFormat;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class rc {
    private static String fs;
    private static final Set<String> zmn = Collections.unmodifiableSet(new HashSet(Arrays.asList("dislike", "close", "close-fill", "webview-close")));

    /* JADX WARN: Code duplicated, block: B:224:0x0483  */
    /* JADX WARN: Code duplicated, block: B:227:0x0491 A[Catch: Exception -> 0x04a2, JSONException -> 0x04a6, TryCatch #1 {JSONException -> 0x04a6, blocks: (B:183:0x03ab, B:185:0x0403, B:187:0x0408, B:189:0x0410, B:197:0x0425, B:199:0x042c, B:201:0x0438, B:203:0x0440, B:206:0x0447, B:210:0x0451, B:216:0x0465, B:218:0x046d, B:220:0x0473, B:222:0x047b, B:234:0x04a2, B:225:0x0487, B:227:0x0491, B:232:0x049b, B:212:0x045a), top: B:278:0x03ab }] */
    /* JADX WARN: Code duplicated, block: B:229:0x0497 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:231:0x049a  */
    public static fs.zn zmn(String str, String str2, String str3, boolean z, boolean z2, int i, com.bytedance.sdk.component.adexpress.dynamic.fb.zg zgVar, double d, int i2, double d2, String str4, mw mwVar) {
        int i3;
        int i4;
        float f;
        float f2;
        fs.zn znVarZmn;
        int i5;
        com.bytedance.sdk.component.adexpress.dynamic.fb.hhw hhwVarBtk;
        String strOptString = str;
        int i6 = i;
        String strFb = mwVar.fb();
        int iNps = mwVar.nps();
        if (com.bytedance.sdk.component.adexpress.fb.fs() && i2 != 4 && (TextUtils.equals(str2, "text_star") || TextUtils.equals(str2, "score-count") || TextUtils.equals(str2, "score-count-type-1") || TextUtils.equals(str2, "score-count-type-2"))) {
            return new fs.zn(0.0f, 0.0f);
        }
        fs.zn znVar = new fs.zn();
        if (strOptString.startsWith("<svg") || zmn.contains(str2)) {
            try {
                if ("close".equals(str2) || (com.bytedance.sdk.component.adexpress.fb.fs() && "close-fill".equals(str2))) {
                    float fOptDouble = (float) new JSONObject(str3).optDouble("fontSize");
                    znVar.zmn = fOptDouble;
                    znVar.fs = fOptDouble;
                    return znVar;
                }
            } catch (Exception unused) {
            }
            znVar.zmn = 10.0f;
            znVar.fs = 10.0f;
            return znVar;
        }
        if ("logo".equals(str2)) {
            if (!com.bytedance.sdk.component.adexpress.fb.fs() && ((!TextUtils.isEmpty(str) && strOptString.contains("adx:")) || fs())) {
                if (fs()) {
                    return zmn(znVar, strOptString, str3, fs);
                }
                return zmn(znVar, strOptString, str3, "");
            }
            znVar.zmn = "union".equals(strOptString) ? 14.0f : 20.0f;
            znVar.fs = 10.0f;
            if (com.bytedance.sdk.component.adexpress.fb.fs()) {
                String strKjb = mwVar.kjb();
                if ("union".equals(strOptString) && TextUtils.isEmpty(strKjb)) {
                    znVar.zmn = 0.0f;
                }
                String str5 = str2 + strOptString;
                float fFs = (float) fs(str3);
                if (str5.contains("logoad")) {
                    String strZak = mwVar.zak();
                    if (TextUtils.isEmpty(strZak)) {
                        znVar.zmn = 0.0f;
                    } else {
                        return zmn(strZak, str3);
                    }
                }
                znVar.fs = fFs;
            }
            return znVar;
        }
        if ("development-name".equals(str2)) {
            strOptString = doe.zmn(com.bytedance.sdk.component.adexpress.fb.zmn(), "tt_text_privacy_development") + strOptString;
        }
        if ("app-version".equals(str2)) {
            strOptString = doe.zmn(com.bytedance.sdk.component.adexpress.fb.zmn(), "tt_text_privacy_app_version") + strOptString;
        }
        if ("score-count".equals(str2)) {
            try {
                i3 = Integer.parseInt(strOptString);
            } catch (NumberFormatException unused2) {
                i3 = 0;
            }
            if (com.bytedance.sdk.component.adexpress.fb.fs() && i3 < 0) {
                return new fs.zn(0.0f, 0.0f);
            }
            return zmn("(" + String.format(doe.zmn(com.bytedance.sdk.component.adexpress.fb.zmn(), "tt_comment_num"), Integer.valueOf(i3)) + ")", str3);
        }
        if ("score-count-type-2".equals(str2)) {
            try {
                i4 = Integer.parseInt(strOptString);
            } catch (NumberFormatException unused3) {
                i4 = 0;
            }
            if (com.bytedance.sdk.component.adexpress.fb.fs() && i4 < 0) {
                return new fs.zn(0.0f, 0.0f);
            }
            return zmn("(" + String.format(new DecimalFormat("###,###,###").format(i4), Integer.valueOf(i4)) + ")", str3);
        }
        if ("feedback-dislike".equals(str2) && com.bytedance.sdk.component.adexpress.fb.fs()) {
            fs.zn znVar2 = new fs.zn();
            float fFs2 = (float) fs(str3);
            znVar2.zmn = fFs2;
            znVar2.fs = fFs2;
            return znVar2;
        }
        if ("skip-with-time-countdown".equals(str2) || TextUtils.equals("skip-with-countdowns-video-countdown", str2)) {
            if (mwVar.zmn() && com.bytedance.sdk.component.adexpress.fb.hhw.fs(strFb)) {
                if (((int) (d + 0.5d)) - iNps < 10) {
                    return com.bytedance.sdk.component.adexpress.fb.fs() ? zmn("0s", str3) : zmn(String.format(doe.zmn(com.bytedance.sdk.component.adexpress.fb.zmn(), "tt_reward_full_skip"), "0"), str3);
                }
                return com.bytedance.sdk.component.adexpress.fb.fs() ? zmn("00s", str3) : zmn(String.format(doe.zmn(com.bytedance.sdk.component.adexpress.fb.zmn(), "tt_reward_full_skip"), PhoneMasks.EXTRA_NUMBERS), str3);
            }
            if (d < 10.0d) {
                return zmn("0S", str3);
            }
            return zmn("00S", str3);
        }
        if (TextUtils.equals("skip-with-countdowns-skip-btn", str2)) {
            return zmn("| " + doe.zmn(com.bytedance.sdk.component.adexpress.fb.zmn(), "tt_reward_screen_skip_tx"), str3);
        }
        if (TextUtils.equals("skip-with-countdowns-skip-countdown", str2)) {
            return zmn("| ".concat(String.valueOf(String.format(doe.zmn(com.bytedance.sdk.component.adexpress.fb.zmn(), "tt_reward_full_skip_count_down"), PhoneMasks.EXTRA_NUMBERS))), str3);
        }
        if ("skip-with-time-skip-btn".equals(str2)) {
            fs.zn znVarZmn2 = zmn("| " + doe.zmn(com.bytedance.sdk.component.adexpress.fb.zmn(), "tt_reward_screen_skip_tx"), str3);
            if (com.bytedance.sdk.component.adexpress.fb.fs()) {
                try {
                    znVarZmn2.fs = (float) ((((double) znVarZmn2.fs) * new JSONObject(str3).optDouble("lineHeight")) / 1.2d);
                } catch (Throwable unused4) {
                }
                znVarZmn2.zmn = znVarZmn2.fs;
            }
            return znVarZmn2;
        }
        if ("skip".equals(str2)) {
            return zmn(doe.zmn(com.bytedance.sdk.component.adexpress.fb.zmn(), "tt_reward_screen_skip_tx"), str3);
        }
        if ("timedown".equals(str2)) {
            return zmn(IdManager.DEFAULT_VERSION_NAME, str3);
        }
        if ("text_star".equals(str2)) {
            if (com.bytedance.sdk.component.adexpress.fb.fs() && (d2 < 0.0d || d2 > 5.0d)) {
                return new fs.zn(0.0f, 0.0f);
            }
            return zmn(IdManager.DEFAULT_VERSION_NAME, str3);
        }
        if (TextUtils.equals("privacy-detail", str2)) {
            return zmn("Permission list | Privacy policy", str3);
        }
        if ("arrowButton".equals(str2)) {
            return zmn("Download", str3);
        }
        if ("text".equals(str2) && com.bytedance.sdk.component.adexpress.fb.fs() && TextUtils.isEmpty(strOptString) && (hhwVarBtk = zgVar.iv().btk()) != null) {
            strOptString = hhwVarBtk.rje() != null ? zgVar.iv().btk().rje().optString(com.bytedance.sdk.component.adexpress.fb.nps.zn(com.bytedance.sdk.component.adexpress.fb.zmn())) : "";
        }
        if ("fillButton".equals(str2) || "text".equals(str2) || "button".equals(str2) || "downloadWithIcon".equals(str2) || "downloadButton".equals(str2) || "laceButton".equals(str2) || "cardButton".equals(str2) || "colourMixtureButton".equals(str2) || "arrowButton".equals(str2) || (("source".equals(str2) && (!com.bytedance.sdk.component.adexpress.fb.fs() || !"open_ad".equals(strFb))) || TextUtils.equals("app-version", str2) || TextUtils.equals("development-name", str2))) {
            return zmn(strOptString, str3);
        }
        try {
            JSONObject jSONObject = new JSONObject(str3);
            int length = strOptString.length();
            float fOptDouble2 = (float) jSONObject.optDouble("fontSize");
            float fOptDouble3 = (float) jSONObject.optDouble("letterSpacing");
            float fOptDouble4 = (float) jSONObject.optDouble("lineHeight");
            float fOptDouble5 = (float) jSONObject.optDouble("maxWidth");
            float f3 = (length * (fOptDouble2 + fOptDouble3)) - fOptDouble3;
            new StringBuilder("getDomSizeFromNative letterSpacing==").append(fOptDouble3).append(",lineHeight==").append(fOptDouble4).append(",maxWidth ==").append(fOptDouble5).append(",totalStrLength").append(f3);
            if ("muted".equals(str2)) {
                znVar.zmn = fOptDouble2;
                znVar.fs = fOptDouble2;
                return znVar;
            }
            if ("star".equals(str2)) {
                if (com.bytedance.sdk.component.adexpress.fb.fs() && (d2 < 0.0d || d2 > 5.0d || i2 != 4)) {
                    return new fs.zn(0.0f, 0.0f);
                }
                fs.zn znVarZmn3 = zmn("str", str3);
                znVarZmn3.zmn = fOptDouble2 * 5.0f;
                return znVarZmn3;
            }
            if ("icon".equals(str2)) {
                znVar.zmn = fOptDouble2;
                znVar.fs = fOptDouble2;
                return znVar;
            }
            if (!z) {
                f = (float) (((double) (fOptDouble4 * fOptDouble2)) * 1.2d);
                if (f3 <= fOptDouble5) {
                    f2 = f3;
                }
                if (!"title".equals(str2) || (com.bytedance.sdk.component.adexpress.fb.fs() && "open_ad".equals(strFb) && "source".equals(str2))) {
                    try {
                        znVarZmn = zmn(strOptString.replace('\n', ' '), str3, false);
                        if (z) {
                            i5 = ((int) (f3 / fOptDouble5)) + 1;
                            if (z2 || i5 < i6) {
                                i6 = i5;
                            }
                            znVarZmn.fs *= i6;
                        }
                        return znVarZmn;
                    } catch (Exception unused5) {
                    }
                }
                znVar.zmn = f2;
                znVar.fs = f;
                return znVar;
            }
            int i7 = ((int) (f3 / fOptDouble5)) + 1;
            if (z2 && i7 >= i6) {
                i7 = i6;
            }
            f = (float) (((double) (fOptDouble4 * fOptDouble2 * i7)) * 1.2d);
            f2 = fOptDouble5;
            if (!"title".equals(str2)) {
                znVarZmn = zmn(strOptString.replace('\n', ' '), str3, false);
                if (z) {
                    i5 = ((int) (f3 / fOptDouble5)) + 1;
                    if (z2) {
                        i6 = i5;
                    } else {
                        i6 = i5;
                    }
                    znVarZmn.fs *= i6;
                }
                return znVarZmn;
            }
            znVarZmn = zmn(strOptString.replace('\n', ' '), str3, false);
            if (z) {
                i5 = ((int) (f3 / fOptDouble5)) + 1;
                if (z2) {
                    i6 = i5;
                } else {
                    i6 = i5;
                }
                znVarZmn.fs *= i6;
            }
            return znVarZmn;
            return znVar;
        } catch (JSONException unused6) {
        }
    }

    public static String zmn(String str) {
        String[] strArrSplit;
        return (TextUtils.isEmpty(str) || (strArrSplit = str.split("adx:")) == null || strArrSplit.length < 2) ? "" : strArrSplit[1];
    }

    private static fs.zn zmn(fs.zn znVar, String str, String str2, String str3) {
        if (str.contains("union")) {
            znVar.zmn = 0.0f;
            znVar.fs = 0.0f;
        } else {
            if (TextUtils.isEmpty(str3)) {
                str3 = zmn(str);
            }
            if (TextUtils.isEmpty(str3)) {
                znVar.zmn = 0.0f;
                znVar.fs = 0.0f;
            } else {
                return zmn(str3, str2);
            }
        }
        return znVar;
    }

    public static fs.zn zmn(String str, String str2) {
        return zmn(str, str2, false);
    }

    public static fs.zn zmn(String str, String str2, boolean z) {
        fs.zn znVar = new fs.zn();
        try {
            JSONObject jSONObject = new JSONObject(str2);
            int[] iArrZmn = zmn(str, (float) fs(str2), z);
            znVar.zmn = iArrZmn[0];
            znVar.fs = iArrZmn[1];
            if (jSONObject.optDouble("lineHeight", 1.0d) == 0.0d) {
                znVar.fs = 0.0f;
            }
        } catch (Exception unused) {
        }
        return znVar;
    }

    public static double fs(String str) {
        try {
            return Double.parseDouble(new JSONObject(str).optString("fontSize"));
        } catch (Throwable unused) {
            return 0.0d;
        }
    }

    public static int[] zmn(String str, float f, boolean z) {
        int[] iArrFs = fs(str, f, z);
        return new int[]{com.bytedance.sdk.component.adexpress.fb.nps.fs(com.bytedance.sdk.component.adexpress.fb.zmn(), iArrFs[0]), com.bytedance.sdk.component.adexpress.fb.nps.fs(com.bytedance.sdk.component.adexpress.fb.zmn(), iArrFs[1])};
    }

    public static int[] fs(String str, float f, boolean z) {
        try {
            TextView textView = new TextView(com.bytedance.sdk.component.adexpress.fb.zmn());
            textView.setTextSize(f);
            textView.setText(str);
            textView.setIncludeFontPadding(false);
            if (z) {
                textView.setSingleLine();
            }
            textView.measure(-2, -2);
            return new int[]{textView.getMeasuredWidth() + 2, textView.getMeasuredHeight() + 2};
        } catch (Exception unused) {
            return new int[]{0, 0};
        }
    }

    public static String zmn() {
        return fs;
    }

    public static boolean fs() {
        return !TextUtils.isEmpty(fs);
    }
}
