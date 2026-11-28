package com.bytedance.sdk.openadsdk.fb.btk.fs;

import com.bytedance.sdk.component.utils.iqz;
import java.io.File;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class zg extends zn {
    private int fb;
    private long fs;
    private final com.bykv.vk.openvk.zmn.zmn.zmn.zn.zn zmn;
    private long zn;

    public zg(com.bykv.vk.openvk.zmn.zmn.zmn.zn.zn znVar) {
        this.zmn = znVar;
    }

    public void zmn(long j) {
        this.fs = j;
    }

    public void fs(long j) {
        this.zn = j;
    }

    public void zmn(int i) {
        this.fb = i;
    }

    @Override // com.bytedance.sdk.openadsdk.fb.btk.fs.zn
    public void zmn(JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        try {
            jSONObject.put("video_start_duration", this.fs);
            jSONObject.put("video_cache_size", this.zn);
            jSONObject.put("is_auto_play", this.fb);
        } catch (Throwable th) {
            iqz.zn("FeedPlayModel", th.getMessage());
        }
    }

    @Override // com.bytedance.sdk.openadsdk.fb.btk.fs.zn
    public void zmn(zmn zmnVar) throws Throwable {
        if (this.zmn.rp()) {
            String strBtk = this.zmn.btk();
            String strOlo = this.zmn.olo();
            File fileFs = com.bykv.vk.openvk.zmn.zmn.fs.fb.fs.fs(strBtk, strOlo);
            File fileZn = com.bykv.vk.openvk.zmn.zmn.fs.fb.fs.zn(strBtk, strOlo);
            if (fileZn.exists()) {
                fileFs = fileZn;
            }
            try {
                zmnVar.fb().put("moov_box_pos", com.bykv.vk.openvk.zmn.zmn.zmn.nps.fb.zmn(fileFs));
            } catch (JSONException unused) {
            }
        }
    }
}
