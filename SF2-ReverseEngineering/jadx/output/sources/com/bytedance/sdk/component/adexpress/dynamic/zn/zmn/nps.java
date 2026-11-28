package com.bytedance.sdk.component.adexpress.dynamic.zn.zmn;

import android.graphics.RectF;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import java.lang.ref.SoftReference;

/* JADX INFO: loaded from: classes2.dex */
public class nps implements View.OnTouchListener {
    private static int zn = 10;
    private int btk;
    private com.bytedance.sdk.component.adexpress.dynamic.zn.zg fb;
    private float fs;
    private float zmn;
    private RectF hhw = new RectF();
    private long nps = 0;
    private final int zg = 200;
    private final int bvs = 3;
    private SoftReference<View> iv = new SoftReference<>(null);

    public nps(com.bytedance.sdk.component.adexpress.dynamic.zn.zg zgVar, int i, final ViewGroup viewGroup) {
        this.btk = zn;
        this.fb = zgVar;
        if (i > 0) {
            this.btk = i;
        }
        if (viewGroup != null) {
            viewGroup.post(new Runnable() { // from class: com.bytedance.sdk.component.adexpress.dynamic.zn.zmn.nps.1
                @Override // java.lang.Runnable
                public void run() {
                    View viewFindViewById = viewGroup.findViewById(2097610746);
                    nps.this.iv = new SoftReference(viewFindViewById);
                }
            });
        }
    }

    private RectF zmn(View view) {
        if (view == null) {
            return new RectF();
        }
        int[] iArr = new int[2];
        view.getLocationOnScreen(iArr);
        return new RectF(iArr[0], iArr[1], iArr[0] + view.getWidth(), iArr[1] + view.getHeight());
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        com.bytedance.sdk.component.adexpress.dynamic.zn.zg zgVar;
        com.bytedance.sdk.component.adexpress.dynamic.zn.zg zgVar2;
        int action = motionEvent.getAction();
        if (action == 0) {
            this.hhw = zmn(this.iv.get());
            this.zmn = motionEvent.getRawX();
            this.fs = motionEvent.getRawY();
            this.nps = System.currentTimeMillis();
        } else if (action == 1) {
            RectF rectF = this.hhw;
            if (rectF != null && !rectF.contains(this.zmn, this.fs)) {
                return false;
            }
            float rawX = motionEvent.getRawX();
            float rawY = motionEvent.getRawY();
            float fAbs = Math.abs(rawX - this.zmn);
            float fAbs2 = Math.abs(rawY - this.fs);
            int iFs = com.bytedance.sdk.component.adexpress.fb.nps.fs(com.bytedance.sdk.component.adexpress.fb.zmn(), Math.abs(rawX - this.zmn));
            int i = zn;
            if (fAbs < i || fAbs2 < i) {
                if ((System.currentTimeMillis() - this.nps < 200 || (fAbs < 3.0f && fAbs2 < 3.0f)) && (zgVar = this.fb) != null) {
                    zgVar.zmn();
                }
            } else if (rawX > this.zmn && iFs > this.btk && (zgVar2 = this.fb) != null) {
                zgVar2.zmn();
            }
        }
        return true;
    }
}
