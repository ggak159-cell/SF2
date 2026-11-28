package com.bytedance.adsdk.zmn.fs.fs.zmn;

import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class kgc extends olo {
    private static final ThreadLocal<StringBuilder> fb = new ThreadLocal<StringBuilder>() { // from class: com.bytedance.adsdk.zmn.fs.fs.zmn.kgc.1
        /* JADX INFO: Access modifiers changed from: protected */
        @Override // java.lang.ThreadLocal
        /* JADX INFO: renamed from: zmn, reason: merged with bridge method [inline-methods] */
        public StringBuilder initialValue() {
            return new StringBuilder();
        }
    };

    public kgc() {
        super(com.bytedance.adsdk.zmn.fs.fb.zn.PLUS);
    }

    @Override // com.bytedance.adsdk.zmn.fs.fs.zmn
    public Object zmn(Map<String, JSONObject> map) {
        Object objZmn;
        Object objZmn2 = this.zmn.zmn(map);
        if (objZmn2 == null || (objZmn = this.fs.zmn(map)) == null) {
            return null;
        }
        if ((objZmn2 instanceof String) || (objZmn instanceof String)) {
            StringBuilder sb = fb.get();
            sb.append(objZmn2).append(objZmn);
            String string = sb.toString();
            sb.setLength(0);
            return string;
        }
        return com.bytedance.adsdk.zmn.fs.btk.zmn.zg.zmn((Number) objZmn2, (Number) objZmn);
    }
}
