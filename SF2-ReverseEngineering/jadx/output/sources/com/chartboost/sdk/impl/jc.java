package com.chartboost.sdk.impl;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: loaded from: classes2.dex */
public enum jc {
    UNKNOWN(0),
    HTML(1),
    VIDEO(2),
    AUDIO(3),
    NATIVE(4);

    public static final /* synthetic */ EnumEntries i = EnumEntriesKt.enumEntries(a());
    public final int b;

    public static EnumEntries b() {
        return i;
    }

    jc(int i2) {
        this.b = i2;
    }

    public final int c() {
        return this.b;
    }
}
