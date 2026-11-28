package com.chartboost.sdk.impl;

import android.content.SharedPreferences;
import com.chartboost.sdk.privacy.model.CCPA;
import com.chartboost.sdk.privacy.model.COPPA;
import com.chartboost.sdk.privacy.model.Custom;
import com.chartboost.sdk.privacy.model.DataUseConsent;
import com.chartboost.sdk.privacy.model.GDPR;
import com.chartboost.sdk.privacy.model.LGPD;
import com.ironsource.X3;
import java.util.HashMap;
import java.util.Iterator;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class gf {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final HashMap f4548a = new HashMap();
    public final SharedPreferences b;
    public final p7 c;

    public gf(SharedPreferences sharedPreferences, p7 p7Var) {
        this.b = sharedPreferences;
        this.c = p7Var;
        b();
    }

    public HashMap a() {
        return this.f4548a;
    }

    public final void c() {
        if (this.b != null) {
            JSONArray jSONArray = new JSONArray();
            Iterator it = this.f4548a.values().iterator();
            while (it.hasNext()) {
                jSONArray.put(a((DataUseConsent) it.next()));
            }
            a(this.b, jSONArray);
        }
    }

    /* JADX WARN: Code duplicated, block: B:49:0x00e6  */
    public final void b() {
        DataUseConsent gdpr;
        SharedPreferences sharedPreferences = this.b;
        if (sharedPreferences != null) {
            String string = sharedPreferences.getString("privacy_standards", "");
            if (string.isEmpty()) {
                return;
            }
            try {
                JSONArray jSONArray = new JSONArray(string);
                int length = jSONArray.length();
                for (int i = 0; i < length; i++) {
                    JSONObject jSONObject = jSONArray.getJSONObject(i);
                    String string2 = jSONObject.getString("privacyStandard");
                    String string3 = jSONObject.getString(X3.j.b0);
                    byte b = -1;
                    int iHashCode = string2.hashCode();
                    if (iHashCode != -1172350233) {
                        if (iHashCode != 3168159) {
                            if (iHashCode != 3319983) {
                                if (iHashCode == 94846581 && string2.equals(COPPA.COPPA_STANDARD)) {
                                    b = 2;
                                }
                            } else if (string2.equals(LGPD.LGPD_STANDARD)) {
                                b = 3;
                            }
                        } else if (string2.equals("gdpr")) {
                            b = 0;
                        }
                    } else if (string2.equals("us_privacy")) {
                        b = 1;
                    }
                    if (b == 0) {
                        GDPR.GDPR_CONSENT gdpr_consent = GDPR.GDPR_CONSENT.BEHAVIORAL;
                        if (gdpr_consent.getValue().equals(string3)) {
                            gdpr = new GDPR(gdpr_consent);
                        } else {
                            GDPR.GDPR_CONSENT gdpr_consent2 = GDPR.GDPR_CONSENT.NON_BEHAVIORAL;
                            if (gdpr_consent2.getValue().equals(string3)) {
                                gdpr = new GDPR(gdpr_consent2);
                            } else {
                                gdpr = null;
                            }
                        }
                    } else if (b == 1) {
                        CCPA.CCPA_CONSENT ccpa_consent = CCPA.CCPA_CONSENT.OPT_IN_SALE;
                        if (ccpa_consent.getValue().equals(string3)) {
                            gdpr = new CCPA(ccpa_consent);
                        } else {
                            CCPA.CCPA_CONSENT ccpa_consent2 = CCPA.CCPA_CONSENT.OPT_OUT_SALE;
                            if (ccpa_consent2.getValue().equals(string3)) {
                                gdpr = new CCPA(ccpa_consent2);
                            } else {
                                gdpr = null;
                            }
                        }
                    } else if (b == 2) {
                        gdpr = new COPPA(jSONObject.getBoolean(X3.j.b0));
                    } else if (b != 3) {
                        gdpr = new Custom(jSONObject.getString("privacyStandard"), jSONObject.getString(X3.j.b0));
                    } else {
                        gdpr = new LGPD(jSONObject.getBoolean(X3.j.b0));
                    }
                    if (gdpr != null) {
                        this.f4548a.put(gdpr.getPrivacyStandard(), gdpr);
                    } else {
                        b(string2);
                        xb.a("Failed to load consent: " + string2, null);
                    }
                }
            } catch (JSONException e) {
                a(e);
                e.printStackTrace();
            }
        }
    }

    public void a(String str) {
        this.f4548a.remove(str);
        c();
    }

    public void b(DataUseConsent dataUseConsent) {
        xb.a("Added privacy standard: " + dataUseConsent.getPrivacyStandard() + " with consent: " + dataUseConsent.getConsent(), null);
        this.f4548a.put(dataUseConsent.getPrivacyStandard(), dataUseConsent);
        c();
    }

    public final void a(SharedPreferences sharedPreferences, JSONArray jSONArray) {
        if (sharedPreferences == null || jSONArray == null) {
            return;
        }
        sharedPreferences.edit().putString("privacy_standards", jSONArray.toString()).apply();
    }

    public final void b(String str) {
        this.c.mo542track(s5.a(si.d.PERSISTED_DATA_READING_ERROR, str, "", ""));
    }

    public final void a(JSONException jSONException) {
        this.c.mo542track(s5.a(si.d.DECODING_ERROR, jSONException.getMessage(), "", ""));
    }

    public final JSONObject a(DataUseConsent dataUseConsent) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("privacyStandard", dataUseConsent.getPrivacyStandard());
            jSONObject.put(X3.j.b0, dataUseConsent.getConsent());
        } catch (JSONException e) {
            e.printStackTrace();
        }
        return jSONObject;
    }
}
