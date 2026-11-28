package com.bytedance.sdk.component.adexpress.fb;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes2.dex */
public class fb {
    public static void zmn(com.bytedance.sdk.component.zg.fs.zn znVar, int i) {
        if (znVar == null) {
            return;
        }
        com.bytedance.sdk.component.adexpress.zmn.zmn.zn znVarZn = com.bytedance.sdk.component.adexpress.zmn.zmn.zmn.zmn().zn();
        ExecutorService executorServiceRt = znVarZn != null ? znVarZn.rt() : null;
        if (executorServiceRt != null) {
            znVar.setPriority(i);
            executorServiceRt.execute(znVar);
        }
    }

    public static void fs(com.bytedance.sdk.component.zg.fs.zn znVar, int i) {
        if (znVar == null) {
            return;
        }
        com.bytedance.sdk.component.adexpress.zmn.zmn.zn znVarZn = com.bytedance.sdk.component.adexpress.zmn.zmn.zmn.zmn().zn();
        ExecutorService executorServiceMw = znVarZn != null ? znVarZn.mw() : null;
        if (executorServiceMw != null) {
            znVar.setPriority(i);
            executorServiceMw.execute(znVar);
        }
    }

    public static ScheduledFuture zmn(Runnable runnable, long j, TimeUnit timeUnit) {
        if (runnable == null) {
            return null;
        }
        com.bytedance.sdk.component.adexpress.zmn.zmn.zn znVarZn = com.bytedance.sdk.component.adexpress.zmn.zmn.zmn.zmn().zn();
        ScheduledExecutorService scheduledExecutorServiceCn = znVarZn != null ? znVarZn.cn() : null;
        if (scheduledExecutorServiceCn != null) {
            return scheduledExecutorServiceCn.schedule(runnable, j, timeUnit);
        }
        return null;
    }
}
