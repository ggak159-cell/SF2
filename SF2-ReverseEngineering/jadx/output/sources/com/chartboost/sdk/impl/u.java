package com.chartboost.sdk.impl;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: loaded from: classes2.dex */
public enum u {
    BANNER,
    INTERSTITIAL,
    REWARDED;

    public static final /* synthetic */ EnumEntries f = EnumEntriesKt.enumEntries(a());

    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f4797a;

        static {
            int[] iArr = new int[u.values().length];
            try {
                iArr[u.BANNER.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            f4797a = iArr;
        }
    }

    public final boolean b() {
        return a.f4797a[ordinal()] == 1;
    }
}
