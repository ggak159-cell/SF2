package com.bytedance.adsdk.ugeno.yoga;

/* JADX INFO: loaded from: classes2.dex */
public class klz extends YogaNodeJNIBase {
    protected void finalize() throws Throwable {
        try {
            mw();
        } finally {
            super.finalize();
        }
    }

    public void mw() {
        if (this.zmn != 0) {
            long j = this.zmn;
            this.zmn = 0L;
            YogaNative.jni_YGNodeFinalizeJNI(j);
        }
    }
}
