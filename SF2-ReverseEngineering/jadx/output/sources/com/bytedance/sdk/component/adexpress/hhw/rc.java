package com.bytedance.sdk.component.adexpress.hhw;

import android.content.Context;
import android.text.TextUtils;
import android.view.animation.LinearInterpolator;
import android.view.animation.RotateAnimation;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;

/* JADX INFO: loaded from: classes2.dex */
public class rc extends FrameLayout {
    private final RotateAnimation fb;
    private final ImageView fs;
    private final TextView zmn;
    private final klz zn;

    public rc(Context context) {
        super(context);
        addView(com.bytedance.sdk.component.adexpress.zn.zmn.fb(context));
        this.zmn = (TextView) findViewById(2097610742);
        this.fs = (ImageView) findViewById(2097610745);
        this.zn = (klz) findViewById(2097610744);
        RotateAnimation rotateAnimation = new RotateAnimation(0.0f, 30.0f, 1, 0.65f, 1, 0.9f);
        this.fb = rotateAnimation;
        rotateAnimation.setDuration(300L);
        rotateAnimation.setRepeatMode(2);
        rotateAnimation.setRepeatCount(1);
        rotateAnimation.setInterpolator(new LinearInterpolator());
    }

    public void setText(String str) {
        if (TextUtils.isEmpty(str)) {
            str = "Slide or click to jump to the details page or third-party application";
        }
        TextView textView = this.zmn;
        if (textView != null) {
            textView.setText(str);
        }
    }

    public void zmn() {
        postDelayed(getHaloAnimation(), 300L);
    }

    public void fs() {
        this.fb.cancel();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Runnable getHaloAnimation() {
        return new Runnable() { // from class: com.bytedance.sdk.component.adexpress.hhw.rc.1
            @Override // java.lang.Runnable
            public void run() {
                rc.this.fs.startAnimation(rc.this.fb);
                rc.this.postDelayed(new Runnable() { // from class: com.bytedance.sdk.component.adexpress.hhw.rc.1.1
                    @Override // java.lang.Runnable
                    public void run() {
                        rc.this.zn.zmn(4);
                    }
                }, 100L);
                rc.this.postDelayed(new Runnable() { // from class: com.bytedance.sdk.component.adexpress.hhw.rc.1.2
                    @Override // java.lang.Runnable
                    public void run() {
                        rc.this.zn.zmn(4);
                    }
                }, 300L);
                rc rcVar = rc.this;
                rcVar.postDelayed(rcVar.getHaloAnimation(), 1200L);
            }
        };
    }
}
