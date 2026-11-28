package com.chartboost.sdk.impl;

import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes2.dex */
public final class u3 {
    public static final a c = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f4801a;
    public final long b;

    public u3(String originalUrl, long j) {
        Intrinsics.checkNotNullParameter(originalUrl, "originalUrl");
        this.f4801a = originalUrl;
        this.b = j;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof u3)) {
            return false;
        }
        u3 u3Var = (u3) obj;
        return Intrinsics.areEqual(this.f4801a, u3Var.f4801a) && this.b == u3Var.b;
    }

    public int hashCode() {
        return (this.f4801a.hashCode() * 31) + Long.hashCode(this.b);
    }

    public String toString() {
        return "CacheMetadata(originalUrl=" + this.f4801a + ", expiryTimestampMillis=" + this.b + ")";
    }

    public final String b() {
        return this.f4801a;
    }

    public final long a() {
        return this.b;
    }

    public static final class a {
        public final u3 a(String content) {
            Object next;
            Object next2;
            Intrinsics.checkNotNullParameter(content, "content");
            try {
                List<String> listLines = StringsKt.lines(content);
                Iterator<T> it = listLines.iterator();
                do {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                } while (!StringsKt.startsWith$default((String) next, "url=", false, 2, (Object) null));
                String str = (String) next;
                Iterator<T> it2 = listLines.iterator();
                do {
                    if (!it2.hasNext()) {
                        next2 = null;
                        break;
                    }
                    next2 = it2.next();
                } while (!StringsKt.startsWith$default((String) next2, "expiry=", false, 2, (Object) null));
                String str2 = (String) next2;
                if (str != null && str2 != null) {
                    String strSubstring = str.substring(4);
                    Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                    String strSubstring2 = str2.substring(7);
                    Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
                    Long longOrNull = StringsKt.toLongOrNull(strSubstring2);
                    if (longOrNull != null) {
                        return new u3(strSubstring, longOrNull.longValue());
                    }
                }
            } catch (Exception unused) {
            }
            return null;
        }

        public a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public final String c() {
        return "url=" + this.f4801a + "\nexpiry=" + this.b;
    }
}
