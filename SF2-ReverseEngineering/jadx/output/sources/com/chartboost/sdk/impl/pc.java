package com.chartboost.sdk.impl;

import android.content.Context;
import android.provider.Settings;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
public final class pc implements ad {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f4727a;

    public pc(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.f4727a = context;
    }

    @Override // com.chartboost.sdk.impl.ad
    public xc a() {
        int i = this.f4727a.getResources().getConfiguration().orientation;
        if (i == 1) {
            return xc.PORTRAIT;
        }
        if (i != 2) {
            return null;
        }
        return xc.LANDSCAPE;
    }

    @Override // com.chartboost.sdk.impl.ad
    public boolean isLocked() {
        return Settings.System.getInt(this.f4727a.getContentResolver(), "accelerometer_rotation", 0) != 0;
    }
}
