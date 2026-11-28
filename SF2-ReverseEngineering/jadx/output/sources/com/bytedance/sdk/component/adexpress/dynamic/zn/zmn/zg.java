package com.bytedance.sdk.component.adexpress.dynamic.zn.zmn;

import android.view.MotionEvent;
import android.view.View;

/* JADX INFO: loaded from: classes2.dex */
public class zg implements View.OnTouchListener {
    private float btk;
    private float fb;
    private final boolean fs;
    private float hhw;
    private float nps;
    private final com.bytedance.sdk.component.adexpress.dynamic.zn.zg zmn;
    private final int zn = 10;

    public zg(com.bytedance.sdk.component.adexpress.dynamic.zn.zg zgVar, boolean z) {
        this.zmn = zgVar;
        this.fs = z;
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        com.bytedance.sdk.component.adexpress.dynamic.zn.zg zgVar;
        com.bytedance.sdk.component.adexpress.dynamic.zn.zg zgVar2;
        int action = motionEvent.getAction();
        if (action == 0) {
            this.fb = motionEvent.getX();
            this.btk = motionEvent.getY();
            Object[] objArr = new Object[3];
            Float.valueOf(this.fb);
            String str = ", mStartY: " + this.btk;
        } else if (action == 1) {
            this.hhw = motionEvent.getX();
            this.nps = motionEvent.getY();
            Object[] objArr2 = new Object[3];
            Float.valueOf(this.hhw);
            String str2 = ", mEndY: " + this.nps;
            if (!this.fs && (zgVar2 = this.zmn) != null) {
                zgVar2.zmn();
            } else {
                float f = this.hhw - this.fb;
                float f2 = this.nps - this.btk;
                float fSqrt = (float) Math.sqrt((f * f) + (f2 * f2));
                Object[] objArr3 = new Object[2];
                Float.valueOf(fSqrt);
                float fFs = com.bytedance.sdk.component.adexpress.fb.nps.fs(com.bytedance.sdk.component.adexpress.fb.zmn(), Math.abs(fSqrt));
                Object[] objArr4 = new Object[5];
                Float.valueOf(fFs);
                Integer.valueOf(10);
                if (fFs > 10.0f && (zgVar = this.zmn) != null) {
                    zgVar.zmn();
                }
            }
        }
        return true;
    }
}
