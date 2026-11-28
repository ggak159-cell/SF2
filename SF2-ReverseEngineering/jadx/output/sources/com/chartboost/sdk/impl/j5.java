package com.chartboost.sdk.impl;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: loaded from: classes2.dex */
public enum j5 {
    CONNECTION_UNKNOWN(-1),
    CONNECTION_ERROR(0),
    CONNECTION_WIFI(1),
    CONNECTION_MOBILE(2);

    public static final /* synthetic */ EnumEntries h = EnumEntriesKt.enumEntries(a());
    public final int b;

    j5(int i) {
        this.b = i;
    }

    public final int b() {
        return this.b;
    }
}
