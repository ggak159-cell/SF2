package com.chartboost.sdk.impl;

import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public final class t5 {
    public static final a e = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p1 f4787a;
    public final String b;
    public final boolean c;
    public final List d;

    public t5(p1 p1Var, String str, boolean z, List clickTrackers) {
        Intrinsics.checkNotNullParameter(clickTrackers, "clickTrackers");
        this.f4787a = p1Var;
        this.b = str;
        this.c = z;
        this.d = clickTrackers;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof t5)) {
            return false;
        }
        t5 t5Var = (t5) obj;
        return Intrinsics.areEqual(this.f4787a, t5Var.f4787a) && Intrinsics.areEqual(this.b, t5Var.b) && this.c == t5Var.c && Intrinsics.areEqual(this.d, t5Var.d);
    }

    public int hashCode() {
        p1 p1Var = this.f4787a;
        int iHashCode = (p1Var == null ? 0 : p1Var.hashCode()) * 31;
        String str = this.b;
        return ((((iHashCode + (str != null ? str.hashCode() : 0)) * 31) + Boolean.hashCode(this.c)) * 31) + this.d.hashCode();
    }

    public String toString() {
        return "CtaConfig(appInstallButton=" + this.f4787a + ", buttonHtml=" + this.b + ", showOnEndcard=" + this.c + ", clickTrackers=" + this.d + ")";
    }

    public final p1 a() {
        return this.f4787a;
    }

    public final String b() {
        return this.b;
    }

    public final boolean d() {
        return this.c;
    }

    public final List c() {
        return this.d;
    }

    public static final class a {
        public a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final t5 a(JSONObject jSONObject) {
            String str = null;
            if (jSONObject == null) {
                return null;
            }
            ArrayList arrayList = new ArrayList();
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("click");
            if (jSONArrayOptJSONArray != null) {
                int length = jSONArrayOptJSONArray.length();
                for (int i = 0; i < length; i++) {
                    String strOptString = jSONArrayOptJSONArray.optString(i);
                    if (strOptString != null) {
                        Intrinsics.checkNotNull(strOptString);
                        if (!(!StringsKt.isBlank(strOptString))) {
                            strOptString = null;
                        }
                        if (strOptString != null) {
                            arrayList.add(strOptString);
                        }
                    }
                }
            }
            p1 p1VarA = p1.d.a(jSONObject.optJSONObject("app_install_button"));
            String strOptString2 = jSONObject.optString("button_html");
            Intrinsics.checkNotNull(strOptString2);
            if ((!StringsKt.isBlank(strOptString2)) && !Intrinsics.areEqual(strOptString2, AbstractJsonLexerKt.NULL)) {
                str = strOptString2;
            }
            return new t5(p1VarA, str, jSONObject.optBoolean("show_on_endcard", false), arrayList);
        }
    }
}
