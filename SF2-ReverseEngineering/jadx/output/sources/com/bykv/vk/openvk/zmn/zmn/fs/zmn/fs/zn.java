package com.bykv.vk.openvk.zmn.zmn.fs.zmn.fs;

import android.content.Context;
import android.os.Build;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes2.dex */
public class zn {
    public static final ConcurrentHashMap<String, fs> zmn = new ConcurrentHashMap<>();

    public static synchronized void zmn(Context context, com.bykv.vk.openvk.zmn.zmn.zmn.zn.zn znVar, com.bykv.vk.openvk.zmn.zmn.zmn.btk.zmn.InterfaceC0039zmn interfaceC0039zmn) {
        if (znVar == null) {
            return;
        }
        if (Build.VERSION.SDK_INT >= 23) {
            ConcurrentHashMap<String, fs> concurrentHashMap = zmn;
            fs fsVar = concurrentHashMap.get(znVar.olo());
            if (fsVar == null) {
                fsVar = new fs(context, znVar);
                concurrentHashMap.put(znVar.olo(), fsVar);
                Object[] objArr = new Object[3];
                Integer.valueOf(znVar.hhw());
                znVar.olo();
            }
            fsVar.zmn(interfaceC0039zmn);
        }
        Object[] objArr2 = new Object[3];
        Integer.valueOf(znVar.hhw());
        znVar.olo();
    }

    public static synchronized void zmn(com.bykv.vk.openvk.zmn.zmn.zmn.zn.zn znVar) {
        if (Build.VERSION.SDK_INT >= 23) {
            fs fsVarRemove = zmn.remove(znVar.olo());
            if (fsVarRemove != null) {
                fsVarRemove.zmn(true);
            }
            Object[] objArr = new Object[3];
            Integer.valueOf(znVar.hhw());
            znVar.olo();
        }
    }
}
