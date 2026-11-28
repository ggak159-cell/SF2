package com.bytedance.adsdk.zmn.fs.fs.zmn;

import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class rt extends olo {
    public rt() {
        super(com.bytedance.adsdk.zmn.fs.fb.zn.NOT_EQ);
    }

    @Override // com.bytedance.adsdk.zmn.fs.fs.zmn
    public Object zmn(Map<String, JSONObject> map) {
        Object objZmn = this.zmn.zmn(map);
        Object objZmn2 = this.fs.zmn(map);
        if (objZmn == null && objZmn2 == null) {
            return Boolean.FALSE;
        }
        if (objZmn == null && objZmn2 != null) {
            return Boolean.TRUE;
        }
        if (objZmn != null && objZmn2 == null) {
            return Boolean.TRUE;
        }
        if ((objZmn instanceof Number) && (objZmn2 instanceof Number)) {
            return Boolean.valueOf(!com.bytedance.adsdk.zmn.fs.btk.zmn.fs.zmn((Number) objZmn, (Number) objZmn2));
        }
        return Boolean.valueOf(!objZmn.equals(objZmn2));
    }
}
