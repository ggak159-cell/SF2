package com.bytedance.sdk.component.adexpress.hhw;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import android.view.animation.PathInterpolator;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.mbridge.msdk.foundation.entity.CampaignEx;

/* JADX INFO: loaded from: classes2.dex */
public class phc extends RelativeLayout {
    private TextView btk;
    private AnimatorSet bvs;
    private TextView fb;
    private ImageView fs;
    private AnimatorSet hhw;
    private String iv;
    private AnimatorSet nps;
    private int rc;
    private AnimatorSet zg;
    private ImageView zmn;
    private ImageView zn;

    public phc(Context context) {
        super(context);
        this.hhw = new AnimatorSet();
        this.nps = new AnimatorSet();
        this.zg = new AnimatorSet();
        this.bvs = new AnimatorSet();
        this.rc = 100;
        zmn(context);
    }

    public phc(Context context, String str) {
        super(context);
        this.hhw = new AnimatorSet();
        this.nps = new AnimatorSet();
        this.zg = new AnimatorSet();
        this.bvs = new AnimatorSet();
        this.rc = 100;
        setClipChildren(false);
        this.iv = str;
        zmn(context);
    }

    protected void zmn(Context context) {
        if (context == null) {
            context = com.bytedance.sdk.component.adexpress.fb.zmn();
        }
        if (CampaignEx.CLICKMODE_ON.equals(this.iv)) {
            addView(com.bytedance.sdk.component.adexpress.zn.zmn.hhw(context));
            this.rc = (int) (((double) this.rc) * 1.25d);
        } else {
            addView(com.bytedance.sdk.component.adexpress.zn.zmn.btk(context));
        }
        this.zmn = (ImageView) findViewById(2097610734);
        this.fs = (ImageView) findViewById(2097610735);
        this.fb = (TextView) findViewById(2097610730);
        this.zn = (ImageView) findViewById(2097610733);
        this.btk = (TextView) findViewById(2097610731);
    }

    public AnimatorSet getSlideUpAnimatorSet() {
        return this.hhw;
    }

    public void zmn() {
        zn();
        this.hhw.start();
        this.hhw.addListener(new AnimatorListenerAdapter() { // from class: com.bytedance.sdk.component.adexpress.hhw.phc.1
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                super.onAnimationEnd(animator);
                phc.this.postDelayed(new Runnable() { // from class: com.bytedance.sdk.component.adexpress.hhw.phc.1.1
                    @Override // java.lang.Runnable
                    public void run() {
                        phc.this.hhw.start();
                    }
                }, 200L);
            }
        });
    }

    public void zn() {
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this.zmn, "alpha", 0.0f, 1.0f);
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(this.zmn, "alpha", 1.0f, 0.0f);
        ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(this.zmn, "translationY", 0.0f, com.bytedance.sdk.component.adexpress.fb.nps.zmn(getContext(), -this.rc));
        if (Build.VERSION.SDK_INT >= 21) {
            objectAnimatorOfFloat3.setInterpolator(new PathInterpolator(0.2f, 0.0f, 0.3f, 1.0f));
        } else {
            objectAnimatorOfFloat3.setInterpolator(com.bytedance.sdk.component.adexpress.zmn.fs.fb.zmn(0.2f, 0.0f, 0.3f, 1.0f));
        }
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(0, (int) com.bytedance.sdk.component.adexpress.fb.nps.zmn(getContext(), this.rc));
        valueAnimatorOfInt.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.bytedance.sdk.component.adexpress.hhw.phc.2
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                if (phc.this.zn != null) {
                    Integer num = (Integer) valueAnimator.getAnimatedValue();
                    RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) phc.this.zn.getLayoutParams();
                    layoutParams.height = num.intValue();
                    phc.this.zn.setLayoutParams(layoutParams);
                }
            }
        });
        if (Build.VERSION.SDK_INT >= 21) {
            valueAnimatorOfInt.setInterpolator(new PathInterpolator(0.2f, 0.0f, 0.3f, 1.0f));
        } else {
            valueAnimatorOfInt.setInterpolator(com.bytedance.sdk.component.adexpress.zmn.fs.fb.zmn(0.2f, 0.0f, 0.3f, 1.0f));
        }
        ObjectAnimator objectAnimatorOfFloat4 = ObjectAnimator.ofFloat(this.zn, "alpha", 0.0f, 1.0f);
        ObjectAnimator objectAnimatorOfFloat5 = ObjectAnimator.ofFloat(this.zn, "alpha", 1.0f, 0.0f);
        ObjectAnimator objectAnimatorOfFloat6 = ObjectAnimator.ofFloat(this.fs, "alpha", 0.0f, 1.0f);
        ObjectAnimator objectAnimatorOfFloat7 = ObjectAnimator.ofFloat(this.fs, "alpha", 1.0f, 0.0f);
        ObjectAnimator objectAnimatorOfFloat8 = ObjectAnimator.ofFloat(this.fs, "scaleX", 0.0f, 1.0f);
        ObjectAnimator objectAnimatorOfFloat9 = ObjectAnimator.ofFloat(this.fs, "scaleY", 0.0f, 1.0f);
        ObjectAnimator objectAnimatorOfFloat10 = ObjectAnimator.ofFloat(this.fs, "translationY", 0.0f, com.bytedance.sdk.component.adexpress.fb.nps.zmn(getContext(), -this.rc));
        if (Build.VERSION.SDK_INT >= 21) {
            objectAnimatorOfFloat10.setInterpolator(new PathInterpolator(0.2f, 0.0f, 0.3f, 1.0f));
        } else {
            objectAnimatorOfFloat10.setInterpolator(com.bytedance.sdk.component.adexpress.zmn.fs.fb.zmn(0.2f, 0.0f, 0.3f, 1.0f));
        }
        this.nps.setDuration(50L);
        this.bvs.setDuration(1500L);
        this.zg.setDuration(50L);
        this.nps.playTogether(objectAnimatorOfFloat2, objectAnimatorOfFloat7, objectAnimatorOfFloat5);
        this.zg.playTogether(objectAnimatorOfFloat, objectAnimatorOfFloat6, objectAnimatorOfFloat8, objectAnimatorOfFloat9, objectAnimatorOfFloat4);
        this.bvs.playTogether(objectAnimatorOfFloat3, valueAnimatorOfInt, objectAnimatorOfFloat10);
        this.hhw.playSequentially(this.zg, this.bvs, this.nps);
    }

    public void fs() {
        try {
            AnimatorSet animatorSet = this.hhw;
            if (animatorSet != null) {
                animatorSet.cancel();
            }
            AnimatorSet animatorSet2 = this.zg;
            if (animatorSet2 != null) {
                animatorSet2.cancel();
            }
            AnimatorSet animatorSet3 = this.nps;
            if (animatorSet3 != null) {
                animatorSet3.cancel();
            }
            AnimatorSet animatorSet4 = this.bvs;
            if (animatorSet4 != null) {
                animatorSet4.cancel();
            }
        } catch (Exception e) {
            e.getMessage();
        }
    }

    public void setGuideText(String str) {
        TextView textView = this.fb;
        if (textView != null) {
            textView.setText(str);
        }
    }

    public void setSlideText(String str) {
        if (this.btk != null) {
            if (TextUtils.isEmpty(str)) {
                this.btk.setText("");
            } else {
                this.btk.setText(str);
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        fs();
    }
}
