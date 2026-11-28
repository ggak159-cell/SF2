package com.bytedance.sdk.component.adexpress.dynamic.animation.view;

import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.Region;
import android.graphics.Shader;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.internal.view.SupportMenu;
import com.bytedance.sdk.component.adexpress.dynamic.dynamicview.rc;
import com.bytedance.sdk.component.adexpress.dynamic.fb.nps;

/* JADX INFO: loaded from: classes2.dex */
public class zn {
    private int btk;
    private int fb;
    private int hhw;
    Paint zmn;
    Path fs = new Path();
    Path zn = new Path();

    public zn() {
        Paint paint = new Paint();
        this.zmn = paint;
        paint.setAntiAlias(true);
    }

    public void zmn(Canvas canvas, IAnimation iAnimation, View view) {
        int iIntValue;
        int iIntValue2;
        String str;
        if (iAnimation.getRippleValue() != 0.0f) {
            if (com.bytedance.sdk.component.adexpress.zmn.zmn.zmn.zmn().zn() != null) {
                float[] fArrFs = null;
                try {
                    str = (String) view.getTag(2097610712);
                    try {
                        fArrFs = nps.fs(str);
                    } catch (Exception unused) {
                    }
                } catch (Exception unused2) {
                    str = "";
                }
                if (str.startsWith("#")) {
                    this.zmn.setColor(Color.parseColor(str));
                    this.zmn.setAlpha(90);
                } else if (fArrFs != null) {
                    this.zmn.setColor(com.bytedance.sdk.component.adexpress.fb.nps.zmn(fArrFs[3] * (1.0f - iAnimation.getRippleValue()), fArrFs[0] / 256.0f, fArrFs[1] / 256.0f, fArrFs[2] / 256.0f));
                }
            }
            ((ViewGroup) view.getParent()).setClipChildren(true);
            int i = this.fb;
            int i2 = this.btk;
            canvas.drawCircle(i, i2, Math.min(i, i2) * 2 * iAnimation.getRippleValue(), this.zmn);
        }
        if (iAnimation.getShineValue() != 0.0f) {
            if (view.getParent() != null) {
                ((ViewGroup) view.getParent()).setClipChildren(true);
            }
            if (view.getParent().getParent() != null) {
                ((ViewGroup) view.getParent().getParent()).setClipChildren(true);
            }
            this.fs.reset();
            try {
                iIntValue2 = ((Integer) view.getTag(2097610711)).intValue();
            } catch (Exception unused3) {
                iIntValue2 = 0;
            }
            if (iIntValue2 >= 0) {
                int shineValue = ((int) ((((this.fb * 4) + (iIntValue2 * 2)) + (this.btk * 2)) * iAnimation.getShineValue())) - ((this.btk * 2) + iIntValue2);
                float f = shineValue;
                int i3 = this.btk;
                this.zmn.setShader(new LinearGradient(f, 0.0f, ((iIntValue2 + i3) / 2) + shineValue, i3 / 2, new int[]{Color.parseColor("#20ffffff"), Color.parseColor("#60ffffff"), Color.parseColor("#65ffffff")}, (float[]) null, Shader.TileMode.MIRROR));
                this.zmn.setStrokeWidth(this.fb * 2);
                Path path = this.zn;
                if (path != null) {
                    canvas.clipPath(path, Region.Op.INTERSECT);
                }
                int i4 = shineValue + iIntValue2;
                int i5 = this.btk;
                canvas.drawLine(f, 0.0f, i4 + i5, i5, this.zmn);
            }
        }
        if (iAnimation.getMarqueeValue() != 0.0f) {
            try {
                iIntValue = ((Integer) view.getTag(2097610709)).intValue();
            } catch (Exception unused4) {
                iIntValue = 0;
            }
            if (iIntValue >= 0) {
                this.fs.reset();
                this.fs.moveTo(0.0f, 0.0f);
                this.fs.lineTo(this.fb * 2, 0.0f);
                this.fs.lineTo(this.fb * 2, this.btk * 2);
                this.fs.lineTo(0.0f, this.btk * 2);
                this.fs.lineTo(0.0f, 0.0f);
                this.zmn.setShader(new LinearGradient(0.0f, 0.0f, this.fb * 2, this.btk * 2, new int[]{(int) (iAnimation.getMarqueeValue() * (-65536.0f)), (int) ((1.0f - iAnimation.getMarqueeValue()) * (-65536.0f))}, (float[]) null, Shader.TileMode.CLAMP));
                this.zmn.setColor(SupportMenu.CATEGORY_MASK);
                this.zmn.setStyle(Paint.Style.STROKE);
                this.zmn.setStrokeWidth(iIntValue);
                canvas.drawPath(this.fs, this.zmn);
            }
        }
    }

    public void zmn(View view, float f) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        layoutParams.width = (int) (this.hhw * f);
        view.setTranslationX((this.hhw - layoutParams.width) / 2);
        if (view instanceof rc) {
            int i = 0;
            while (true) {
                ViewGroup viewGroup = (ViewGroup) view;
                if (i >= viewGroup.getChildCount()) {
                    break;
                }
                viewGroup.getChildAt(i).setTranslationX((-(this.hhw - layoutParams.width)) / 2);
                i++;
            }
        }
        view.setLayoutParams(layoutParams);
    }

    public void zmn(View view, int i, int i2) {
        String str;
        this.fb = i / 2;
        this.btk = i2 / 2;
        if (this.hhw == 0 && view.getLayoutParams().width > 0) {
            this.hhw = view.getLayoutParams().width;
        }
        try {
            str = (String) view.getTag(2097610710);
            try {
                this.zn.addRoundRect(new RectF(0.0f, 0.0f, i, i2), i2 / 2, i2 / 2, Path.Direction.CW);
            } catch (Exception unused) {
            }
        } catch (Exception unused2) {
            str = "";
        }
        if ("right".equals(str)) {
            view.setPivotX(this.fb * 2);
            view.setPivotY(this.btk);
        } else if ("left".equals(str)) {
            view.setPivotX(0.0f);
            view.setPivotY(this.btk);
        } else {
            view.setPivotX(this.fb);
            view.setPivotY(this.btk);
        }
    }
}
