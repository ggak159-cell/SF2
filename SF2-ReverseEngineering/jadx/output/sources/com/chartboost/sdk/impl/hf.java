package com.chartboost.sdk.impl;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
public final class hf {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final jf f4568a;
    public final Function0 b;

    public hf(jf target, Function0 onReached) {
        Intrinsics.checkNotNullParameter(target, "target");
        Intrinsics.checkNotNullParameter(onReached, "onReached");
        this.f4568a = target;
        this.b = onReached;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof hf)) {
            return false;
        }
        hf hfVar = (hf) obj;
        return Intrinsics.areEqual(this.f4568a, hfVar.f4568a) && Intrinsics.areEqual(this.b, hfVar.b);
    }

    public int hashCode() {
        return (this.f4568a.hashCode() * 31) + this.b.hashCode();
    }

    public String toString() {
        return "ProgressEvent(target=" + this.f4568a + ", onReached=" + this.b + ")";
    }

    public final jf b() {
        return this.f4568a;
    }

    public final Function0 a() {
        return this.b;
    }
}
