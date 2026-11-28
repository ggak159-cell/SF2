package com.chartboost.sdk.impl;

import com.tapjoy.TJAdUnitConstants;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: loaded from: classes2.dex */
public enum zc {
    DEFAULT("default"),
    EXPANDED("expanded"),
    HIDDEN(TJAdUnitConstants.String.HIDDEN),
    LOADING("loading"),
    RESIZED("resized");

    public static final /* synthetic */ EnumEntries i = EnumEntriesKt.enumEntries(a());
    public final String b;

    zc(String str) {
        this.b = str;
    }

    public final String b() {
        return this.b;
    }
}
