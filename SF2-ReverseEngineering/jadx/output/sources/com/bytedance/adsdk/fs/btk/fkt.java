package com.bytedance.adsdk.fs.btk;

import android.graphics.PointF;
import android.util.JsonReader;
import android.util.JsonToken;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class fkt implements vlj<com.bytedance.adsdk.fs.zn.fs.rt> {
    public static final fkt zmn = new fkt();

    private fkt() {
    }

    @Override // com.bytedance.adsdk.fs.btk.vlj
    /* JADX INFO: renamed from: zmn, reason: merged with bridge method [inline-methods] */
    public com.bytedance.adsdk.fs.zn.fs.rt fs(JsonReader jsonReader, float f) throws IOException {
        if (jsonReader.peek() == JsonToken.BEGIN_ARRAY) {
            jsonReader.beginArray();
        }
        jsonReader.beginObject();
        List<PointF> listZmn = null;
        List<PointF> listZmn2 = null;
        List<PointF> listZmn3 = null;
        boolean zNextBoolean = false;
        while (true) {
            if (jsonReader.hasNext()) {
                String strNextName = jsonReader.nextName();
                strNextName.hashCode();
                switch (strNextName) {
                    case "c":
                        zNextBoolean = jsonReader.nextBoolean();
                        break;
                    case "i":
                        listZmn2 = kw.zmn(jsonReader, f);
                        break;
                    case "o":
                        listZmn3 = kw.zmn(jsonReader, f);
                        break;
                    case "v":
                        listZmn = kw.zmn(jsonReader, f);
                        break;
                    default:
                        jsonReader.skipValue();
                        break;
                }
            } else {
                jsonReader.endObject();
                if (jsonReader.peek() == JsonToken.END_ARRAY) {
                    jsonReader.endArray();
                }
                if (listZmn == null || listZmn2 == null || listZmn3 == null) {
                    throw new IllegalArgumentException("Shape data was missing information.");
                }
                if (listZmn.isEmpty()) {
                    return new com.bytedance.adsdk.fs.zn.fs.rt(new PointF(), false, Collections.emptyList());
                }
                int size = listZmn.size();
                PointF pointF = listZmn.get(0);
                ArrayList arrayList = new ArrayList(size);
                for (int i = 1; i < size; i++) {
                    PointF pointF2 = listZmn.get(i);
                    int i2 = i - 1;
                    arrayList.add(new com.bytedance.adsdk.fs.zn.zmn(com.bytedance.adsdk.fs.hhw.btk.zmn(listZmn.get(i2), listZmn3.get(i2)), com.bytedance.adsdk.fs.hhw.btk.zmn(pointF2, listZmn2.get(i)), pointF2));
                }
                if (zNextBoolean) {
                    PointF pointF3 = listZmn.get(0);
                    int i3 = size - 1;
                    arrayList.add(new com.bytedance.adsdk.fs.zn.zmn(com.bytedance.adsdk.fs.hhw.btk.zmn(listZmn.get(i3), listZmn3.get(i3)), com.bytedance.adsdk.fs.hhw.btk.zmn(pointF3, listZmn2.get(0)), pointF3));
                }
                return new com.bytedance.adsdk.fs.zn.fs.rt(pointF, zNextBoolean, arrayList);
            }
        }
    }
}
