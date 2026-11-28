package com.facebook.ads.redexgen.core;

import com.facebook.ads.sync.SyncModifiableBundle;
import java.util.Map;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Bj, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public abstract class AbstractC1780Bj implements InterfaceC2735fK {
    public final EnumC2727fC A00;
    public final AbstractC15521z A01;

    public AbstractC1780Bj(AbstractC15521z abstractC15521z, EnumC2727fC enumC2727fC) {
        this.A01 = abstractC15521z;
        this.A00 = enumC2727fC;
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC2735fK
    public void A45(Map<InterfaceC2718f2, EnumC2740fP> map, Map<SyncModifiableBundle, EnumC2727fC> map2) {
        map2.put(null, this.A00);
    }
}
