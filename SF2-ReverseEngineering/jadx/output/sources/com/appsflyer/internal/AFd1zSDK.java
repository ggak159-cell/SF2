package com.appsflyer.internal;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public interface AFd1zSDK {
    int AFAdRevenueData();

    boolean getCurrencyIso4217Code();

    boolean getCurrencyIso4217Code(String... strArr);

    List<ExceptionInfo> getMediationNetwork();

    void getMediationNetwork(int i, int i2);

    String getRevenue(Throwable th, String str);
}
