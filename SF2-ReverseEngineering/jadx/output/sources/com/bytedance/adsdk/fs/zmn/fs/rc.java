package com.bytedance.adsdk.fs.zmn.fs;

import android.graphics.PointF;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class rc extends nps<PointF> {
    private final PointF fb;

    public rc(List<com.bytedance.adsdk.fs.nps.zmn<PointF>> list) {
        super(list);
        this.fb = new PointF();
    }

    @Override // com.bytedance.adsdk.fs.zmn.fs.zmn
    /* JADX INFO: renamed from: fs, reason: merged with bridge method [inline-methods] */
    public PointF zmn(com.bytedance.adsdk.fs.nps.zmn<PointF> zmnVar, float f) {
        return zmn(zmnVar, f, f, f);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.bytedance.adsdk.fs.zmn.fs.zmn
    /* JADX INFO: renamed from: fs, reason: merged with bridge method [inline-methods] */
    public PointF zmn(com.bytedance.adsdk.fs.nps.zmn<PointF> zmnVar, float f, float f2, float f3) {
        if (zmnVar.zmn == null || zmnVar.fs == null) {
            throw new IllegalStateException("Missing values for keyframe.");
        }
        PointF pointF = zmnVar.zmn;
        PointF pointF2 = zmnVar.fs;
        if (this.zn != null) {
            zmnVar.nps.floatValue();
            fb();
            zg();
            throw null;
        }
        this.fb.set(pointF.x + (f2 * (pointF2.x - pointF.x)), pointF.y + (f3 * (pointF2.y - pointF.y)));
        return this.fb;
    }
}
