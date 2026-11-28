package com.chartboost.sdk.impl;

import androidx.core.graphics.Insets;
import androidx.core.view.WindowInsetsCompat;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
public final class cg {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f4495a;
    public final int b;
    public final float c;
    public final WindowInsetsCompat d;
    public final Insets e;

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof cg)) {
            return false;
        }
        cg cgVar = (cg) obj;
        return this.f4495a == cgVar.f4495a && this.b == cgVar.b && Float.compare(this.c, cgVar.c) == 0 && Intrinsics.areEqual(this.d, cgVar.d) && Intrinsics.areEqual(this.e, cgVar.e);
    }

    public int hashCode() {
        int iHashCode = ((((Integer.hashCode(this.f4495a) * 31) + Integer.hashCode(this.b)) * 31) + Float.hashCode(this.c)) * 31;
        WindowInsetsCompat windowInsetsCompat = this.d;
        int iHashCode2 = (iHashCode + (windowInsetsCompat == null ? 0 : windowInsetsCompat.hashCode())) * 31;
        Insets insets = this.e;
        return iHashCode2 + (insets != null ? insets.hashCode() : 0);
    }

    public String toString() {
        return "RenderingContainer(width=" + this.f4495a + ", height=" + this.b + ", density=" + this.c + ", windowInsets=" + this.d + ", systemInsets=" + this.e + ")";
    }

    public cg(int i, int i2, float f, WindowInsetsCompat windowInsetsCompat, Insets insets) {
        this.f4495a = i;
        this.b = i2;
        this.c = f;
        this.d = windowInsetsCompat;
        this.e = insets;
    }

    public final int d() {
        return this.f4495a;
    }

    public final int b() {
        return this.b;
    }

    public final float a() {
        return this.c;
    }

    public final Insets c() {
        return this.e;
    }

    public /* synthetic */ cg(int i, int i2, float f, WindowInsetsCompat windowInsetsCompat, Insets insets, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(i, i2, f, (i3 & 8) != 0 ? null : windowInsetsCompat, (i3 & 16) != 0 ? null : insets);
    }
}
