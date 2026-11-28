package com.chartboost.sdk.impl;

import com.google.android.exoplayer2.offline.Download;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
public final class y6 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Download f4880a;

    public y6(Download download) {
        Intrinsics.checkNotNullParameter(download, "download");
        this.f4880a = download;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof y6) && Intrinsics.areEqual(this.f4880a, ((y6) obj).f4880a);
    }

    public int hashCode() {
        return this.f4880a.hashCode();
    }

    public String toString() {
        return "DownloadWrapper(download=" + this.f4880a + ")";
    }

    public final Download a() {
        return this.f4880a;
    }

    public final String f() {
        String string = this.f4880a.request.uri.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    public final String b() {
        String id = this.f4880a.request.id;
        Intrinsics.checkNotNullExpressionValue(id, "id");
        return id;
    }

    public final int d() {
        return this.f4880a.state;
    }

    public final long e() {
        return this.f4880a.updateTimeMs;
    }

    public final float c() {
        return this.f4880a.getPercentDownloaded();
    }
}
