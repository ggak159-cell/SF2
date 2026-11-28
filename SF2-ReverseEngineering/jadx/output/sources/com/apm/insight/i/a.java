package com.apm.insight.i;

import android.content.Context;
import android.text.TextUtils;
import java.util.UUID;

/* JADX INFO: compiled from: DeviceUuidFactory.java */
/* JADX INFO: loaded from: classes2.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static volatile UUID f3759a = null;
    private static String b = "";

    public static synchronized String a(Context context) {
        if (TextUtils.isEmpty(b)) {
            new a(context);
            UUID uuid = f3759a;
            if (uuid != null) {
                b = uuid.toString();
            }
        }
        return b;
    }

    /*  JADX ERROR: JadxRuntimeException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't find top splitter block for handler:B:25:0x003f
        	at jadx.core.utils.BlockUtils.getTopSplitterForHandler(BlockUtils.java:1478)
        	at jadx.core.dex.visitors.regions.maker.ExcHandlersRegionMaker.collectHandlerRegions(ExcHandlersRegionMaker.java:53)
        	at jadx.core.dex.visitors.regions.maker.ExcHandlersRegionMaker.process(ExcHandlersRegionMaker.java:38)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:27)
        */
    private a(android.content.Context r4) {
        /*
            r3 = this;
            r3.<init>()
            java.util.UUID r0 = com.apm.insight.i.a.f3759a
            if (r0 != 0) goto L51
            java.lang.Class<com.apm.insight.i.a> r0 = com.apm.insight.i.a.class
            monitor-enter(r0)
            java.util.UUID r1 = com.apm.insight.i.a.f3759a     // Catch: java.lang.Throwable -> L4e
            if (r1 != 0) goto L4c
            com.apm.insight.runtime.o r1 = com.apm.insight.runtime.o.a()     // Catch: java.lang.Throwable -> L4e
            java.lang.String r1 = r1.c()     // Catch: java.lang.Throwable -> L4e
            if (r1 == 0) goto L1f
            java.util.UUID r4 = java.util.UUID.fromString(r1)     // Catch: java.lang.Throwable -> L4e
            com.apm.insight.i.a.f3759a = r4     // Catch: java.lang.Throwable -> L4e
            goto L4c
        L1f:
            r1 = 0
            android.content.ContentResolver r4 = r4.getContentResolver()     // Catch: java.lang.Throwable -> L2a
            java.lang.String r2 = "android_id"
            java.lang.String r1 = android.provider.Settings.Secure.getString(r4, r2)     // Catch: java.lang.Throwable -> L2a
        L2a:
            if (r1 == 0) goto L39
            java.lang.String r4 = "utf8"
            byte[] r4 = r1.getBytes(r4)     // Catch: java.lang.Throwable -> L3f
            java.util.UUID r4 = java.util.UUID.nameUUIDFromBytes(r4)     // Catch: java.lang.Throwable -> L3f
            com.apm.insight.i.a.f3759a = r4     // Catch: java.lang.Throwable -> L3f
            goto L3f
        L39:
            java.util.UUID r4 = java.util.UUID.randomUUID()     // Catch: java.lang.Throwable -> L3f
            com.apm.insight.i.a.f3759a = r4     // Catch: java.lang.Throwable -> L3f
        L3f:
            com.apm.insight.runtime.o r4 = com.apm.insight.runtime.o.a()     // Catch: java.lang.Throwable -> L4c
            java.util.UUID r1 = com.apm.insight.i.a.f3759a     // Catch: java.lang.Throwable -> L4c
            java.lang.String r1 = r1.toString()     // Catch: java.lang.Throwable -> L4c
            r4.b(r1)     // Catch: java.lang.Throwable -> L4c
        L4c:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L4e
            return
        L4e:
            r4 = move-exception
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L4e
            throw r4
        L51:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.apm.insight.i.a.<init>(android.content.Context):void");
    }
}
