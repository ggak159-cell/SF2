package com.chartboost.sdk.impl;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: loaded from: classes2.dex */
public enum i9 {
    REQUEST_SUCCESS_START(200),
    REQUEST_SUCCESS_END(299),
    REDIRECTION_START(300),
    REDIRECTION_END(399);

    public static final /* synthetic */ EnumEntries h = EnumEntriesKt.enumEntries(a());
    public final int b;

    i9(int i) {
        this.b = i;
    }

    public final int b() {
        return this.b;
    }
}
