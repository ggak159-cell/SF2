package com.bytedance.adsdk.fs.zmn.zmn;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class phc implements com.bytedance.adsdk.fs.zmn.fs.zmn.InterfaceC0042zmn, zn {
    private final com.bytedance.adsdk.fs.zmn.fs.zmn<?, Float> btk;
    private final com.bytedance.adsdk.fs.zn.fs.kw.zmn fb;
    private final boolean fs;
    private final com.bytedance.adsdk.fs.zmn.fs.zmn<?, Float> hhw;
    private final com.bytedance.adsdk.fs.zmn.fs.zmn<?, Float> nps;
    private final String zmn;
    private final List<com.bytedance.adsdk.fs.zmn.fs.zmn.InterfaceC0042zmn> zn = new ArrayList();

    @Override // com.bytedance.adsdk.fs.zmn.zmn.zn
    public void zmn(List<zn> list, List<zn> list2) {
    }

    public phc(com.bytedance.adsdk.fs.zn.zn.zmn zmnVar, com.bytedance.adsdk.fs.zn.fs.kw kwVar) {
        this.zmn = kwVar.zmn();
        this.fs = kwVar.hhw();
        this.fb = kwVar.fs();
        com.bytedance.adsdk.fs.zmn.fs.zmn<Float, Float> zmnVarZmn = kwVar.fb().zmn();
        this.btk = zmnVarZmn;
        com.bytedance.adsdk.fs.zmn.fs.zmn<Float, Float> zmnVarZmn2 = kwVar.zn().zmn();
        this.hhw = zmnVarZmn2;
        com.bytedance.adsdk.fs.zmn.fs.zmn<Float, Float> zmnVarZmn3 = kwVar.btk().zmn();
        this.nps = zmnVarZmn3;
        zmnVar.zmn(zmnVarZmn);
        zmnVar.zmn(zmnVarZmn2);
        zmnVar.zmn(zmnVarZmn3);
        zmnVarZmn.zmn(this);
        zmnVarZmn2.zmn(this);
        zmnVarZmn3.zmn(this);
    }

    @Override // com.bytedance.adsdk.fs.zmn.fs.zmn.InterfaceC0042zmn
    public void zmn() {
        for (int i = 0; i < this.zn.size(); i++) {
            this.zn.get(i).zmn();
        }
    }

    void zmn(com.bytedance.adsdk.fs.zmn.fs.zmn.InterfaceC0042zmn interfaceC0042zmn) {
        this.zn.add(interfaceC0042zmn);
    }

    com.bytedance.adsdk.fs.zn.fs.kw.zmn fs() {
        return this.fb;
    }

    public com.bytedance.adsdk.fs.zmn.fs.zmn<?, Float> zn() {
        return this.btk;
    }

    public com.bytedance.adsdk.fs.zmn.fs.zmn<?, Float> fb() {
        return this.hhw;
    }

    public com.bytedance.adsdk.fs.zmn.fs.zmn<?, Float> btk() {
        return this.nps;
    }

    public boolean hhw() {
        return this.fs;
    }
}
