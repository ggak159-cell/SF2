package com.bytedance.adsdk.zmn.fs.fs.zmn;

import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class zg extends olo {
    public zg() {
        super(com.bytedance.adsdk.zmn.fs.fb.zn.LT_EQ);
    }

    @Override // com.bytedance.adsdk.zmn.fs.fs.zmn
    public Object zmn(Map<String, JSONObject> map) {
        Object objZmn;
        Object objZmn2 = this.zmn.zmn(map);
        if (objZmn2 == null || (objZmn = this.fs.zmn(map)) == null) {
            return null;
        }
        return Boolean.valueOf(!((Boolean) com.bytedance.adsdk.zmn.fs.btk.zmn.zn.zmn(objZmn2, (Number) objZmn)).booleanValue());
    }
}
