package com.bytedance.adsdk.ugeno.core;

import android.content.Context;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import com.tapjoy.TJAdUnitConstants;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class zmn {
    private long btk;
    private long fb;
    private float fs;
    private String hhw;
    private String zmn;
    private List<C0046zmn> zn;

    public String zmn() {
        return this.zmn;
    }

    public void zmn(String str) {
        this.zmn = str;
    }

    public void zmn(float f) {
        this.fs = f;
    }

    public float fs() {
        return this.fs;
    }

    public List<C0046zmn> zn() {
        return this.zn;
    }

    public void zmn(List<C0046zmn> list) {
        this.zn = list;
    }

    public long fb() {
        return this.fb;
    }

    public void zmn(long j) {
        this.fb = j;
    }

    public long btk() {
        return this.btk;
    }

    public void fs(long j) {
        this.btk = j;
    }

    public String hhw() {
        return this.hhw;
    }

    public void fs(String str) {
        this.hhw = str;
    }

    public static zmn zmn(String str, com.bytedance.adsdk.ugeno.fs.zn znVar) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            return zmn(new JSONObject(str), znVar);
        } catch (JSONException unused) {
            return null;
        }
    }

    public static zmn zmn(JSONObject jSONObject, com.bytedance.adsdk.ugeno.fs.zn znVar) {
        return zmn(jSONObject, null, znVar);
    }

    public static zmn zmn(JSONObject jSONObject, JSONObject jSONObject2, com.bytedance.adsdk.ugeno.fs.zn znVar) {
        if (jSONObject == null) {
            return null;
        }
        zmn zmnVar = new zmn();
        zmnVar.zmn(jSONObject.optString("ordering"));
        String strOptString = jSONObject.optString("loop");
        if (TextUtils.equals("infinite", strOptString)) {
            zmnVar.zmn(-1.0f);
        } else {
            try {
                zmnVar.zmn(Float.parseFloat(strOptString));
            } catch (NumberFormatException unused) {
                zmnVar.zmn(0.0f);
            }
        }
        zmnVar.zmn(jSONObject.optLong("duration", 0L));
        zmnVar.fs(com.bytedance.adsdk.ugeno.nps.zn.zmn(com.bytedance.adsdk.ugeno.zn.fs.zmn(jSONObject.optString("startDelay"), znVar.klz()), 0L));
        zmnVar.fs(jSONObject.optString("loopMode"));
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("animators");
        if (jSONArrayOptJSONArray != null) {
            ArrayList arrayList = new ArrayList();
            for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i);
                if (jSONObject2 != null) {
                    com.bytedance.adsdk.ugeno.nps.fs.zmn(jSONObject2, jSONObjectOptJSONObject);
                }
                arrayList.add(C0046zmn.zmn(jSONObjectOptJSONObject, znVar));
            }
            zmnVar.zmn(arrayList);
        }
        return zmnVar;
    }

    /* JADX INFO: renamed from: com.bytedance.adsdk.ugeno.core.zmn$zmn, reason: collision with other inner class name */
    public static class C0046zmn {
        private String btk;
        private String bvs;
        private long fb;
        private float fs;
        private float hhw;
        private String iv;
        private float nps;
        private float[] zg;
        private long zmn;
        private String zn;

        public long zmn() {
            return this.zmn;
        }

        public void zmn(long j) {
            this.zmn = j;
        }

        public float fs() {
            return this.fs;
        }

        public void zmn(float f) {
            this.fs = f;
        }

        public String zn() {
            return this.zn;
        }

        public void zmn(String str) {
            this.zn = str;
        }

        public long fb() {
            return this.fb;
        }

        public void fs(long j) {
            this.fb = j;
        }

        public String btk() {
            return this.btk;
        }

        public void fs(String str) {
            this.btk = str;
        }

        public float hhw() {
            return this.hhw;
        }

        public void fs(float f) {
            this.hhw = f;
        }

        public float nps() {
            return this.nps;
        }

        public void zn(float f) {
            this.nps = f;
        }

        public float[] zg() {
            return this.zg;
        }

        public void zmn(float[] fArr) {
            this.zg = fArr;
        }

        public String bvs() {
            return this.bvs;
        }

        public String iv() {
            return this.iv;
        }

        public void zn(String str) {
            this.iv = str;
        }

        public void fb(String str) {
            this.bvs = str;
        }

        public static C0046zmn zmn(JSONObject jSONObject, com.bytedance.adsdk.ugeno.fs.zn znVar) {
            if (jSONObject == null) {
                return null;
            }
            C0046zmn c0046zmn = new C0046zmn();
            c0046zmn.zmn(jSONObject.optLong("duration"));
            String strOptString = jSONObject.optString("loop");
            if (TextUtils.equals("infinite", strOptString)) {
                c0046zmn.zmn(-1.0f);
            } else {
                try {
                    c0046zmn.zmn(Float.parseFloat(strOptString));
                } catch (NumberFormatException unused) {
                    c0046zmn.zmn(0.0f);
                }
            }
            c0046zmn.zmn(jSONObject.optString("loopMode"));
            c0046zmn.fs(jSONObject.optString("type"));
            if (TextUtils.equals(c0046zmn.btk(), "ripple")) {
                c0046zmn.zn(jSONObject.optString("rippleColor"));
            }
            View viewRc = znVar.rc();
            Context context = viewRc != null ? viewRc.getContext() : null;
            if (TextUtils.equals(c0046zmn.btk(), "backgroundColor")) {
                String strZmn = com.bytedance.adsdk.ugeno.zn.fs.zmn(jSONObject.optString("valueTo"), znVar.klz());
                int iZmn = com.bytedance.adsdk.ugeno.nps.zmn.zmn(jSONObject.optString("valueFrom"));
                int iZmn2 = com.bytedance.adsdk.ugeno.nps.zmn.zmn(strZmn);
                c0046zmn.fs(iZmn);
                c0046zmn.zn(iZmn2);
            } else if ((TextUtils.equals(c0046zmn.btk(), "translateX") || TextUtils.equals(c0046zmn.btk(), "translateY")) && context != null) {
                try {
                    float fZmn = com.bytedance.adsdk.ugeno.nps.zg.zmn(context, (float) jSONObject.optDouble("valueFrom"));
                    float fZmn2 = com.bytedance.adsdk.ugeno.nps.zg.zmn(context, (float) jSONObject.optDouble("valueTo"));
                    c0046zmn.fs(fZmn);
                    c0046zmn.zn(fZmn2);
                } catch (Exception unused2) {
                    Log.e(TJAdUnitConstants.String.SPLIT_VIEW_ANIMATION, "animation ");
                }
            } else {
                c0046zmn.fs((float) jSONObject.optDouble("valueFrom"));
                c0046zmn.zn((float) jSONObject.optDouble("valueTo"));
            }
            c0046zmn.fb(jSONObject.optString("interpolator"));
            String strZmn2 = com.bytedance.adsdk.ugeno.zn.fs.zmn(jSONObject.optString("startDelay"), znVar.klz());
            Log.d("TAG", "createAnimationModel: ");
            c0046zmn.fs(com.bytedance.adsdk.ugeno.nps.zn.zmn(strZmn2, 0L));
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("values");
            if (jSONArrayOptJSONArray != null && jSONArrayOptJSONArray.length() > 0) {
                float[] fArr = new float[jSONArrayOptJSONArray.length()];
                int i = 0;
                if ((TextUtils.equals(c0046zmn.btk(), "translateX") || TextUtils.equals(c0046zmn.btk(), "translateY")) && context != null) {
                    while (i < jSONArrayOptJSONArray.length()) {
                        fArr[i] = com.bytedance.adsdk.ugeno.nps.zg.zmn(context, (float) zmn.zmn(jSONArrayOptJSONArray.optString(i), znVar.klz()));
                        i++;
                    }
                } else {
                    while (i < jSONArrayOptJSONArray.length()) {
                        fArr[i] = (float) zmn.zmn(jSONArrayOptJSONArray.optString(i), znVar.klz());
                        i++;
                    }
                }
                c0046zmn.zmn(fArr);
            }
            return c0046zmn;
        }
    }

    public static double zmn(Object obj, JSONObject jSONObject) {
        if (obj instanceof String) {
            return com.bytedance.adsdk.ugeno.nps.zn.zmn(com.bytedance.adsdk.ugeno.zn.fs.zmn((String) obj, jSONObject), 0.0d);
        }
        if (obj instanceof Double) {
            return ((Double) obj).doubleValue();
        }
        if (obj instanceof Long) {
            return ((Double) obj).doubleValue();
        }
        if (obj instanceof Integer) {
            return ((Double) obj).doubleValue();
        }
        return 0.0d;
    }
}
