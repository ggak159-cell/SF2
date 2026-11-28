package com.chartboost.sdk.impl;

import com.tapjoy.TJAdUnitConstants;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: loaded from: classes2.dex */
public enum dc {
    VAST("vast"),
    HTML(TJAdUnitConstants.String.HTML),
    NATIVE("native");

    public static final /* synthetic */ EnumEntries g = EnumEntriesKt.enumEntries(a());
    public final String b;

    dc(String str) {
        this.b = str;
    }

    public final String b() {
        return this.b;
    }
}
