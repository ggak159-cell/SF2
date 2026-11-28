package com.facebook.ads.redexgen.core;

import com.facebook.ads.androidx.media3.common.Timeline;
import com.facebook.video.heroplayer.exocustom.MetaExoPlayerCustomization;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.6x, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C16786x {
    public static final C3138mL A0E = new C3138mL(new Object());
    public final int A00;
    public final long A01;
    public final long A02;
    public final Timeline A03;
    public final C3138mL A04;
    public final C3138mL A05;
    public final C3128mA A06;
    public final EL A07;

    @MetaExoPlayerCustomization(type = {"NEW_CLASS_ARG"}, value = "Start Stall Logging")
    public final EnumC2867hX A08;

    @MetaExoPlayerCustomization(type = {"NEW_CLASS_ARG"}, value = "Determine if stall is from Audio for logging")
    public final boolean A09;
    public final boolean A0A;
    public volatile long A0B;
    public volatile long A0C;
    public volatile long A0D;

    public C16786x(Timeline timeline, long j, C3128mA c3128mA, EL el) {
        this(timeline, A0E, j, -9223372036854775807L, 1, false, c3128mA, el, A0E, j, j, j, EnumC2867hX.A09, false);
    }

    @MetaExoPlayerCustomization(type = {"FEATURE_LOGIC"}, value = "Customized to call base constructor")
    public C16786x(Timeline timeline, C3138mL c3138mL, long j, long j2, int i, boolean z, C3128mA c3128mA, EL el, C3138mL c3138mL2, long j3, long j4, long j5) {
        this(timeline, c3138mL, j, j2, i, z, c3128mA, el, c3138mL2, j3, j4, j5, EnumC2867hX.A09, false);
    }

    @MetaExoPlayerCustomization(type = {"FEATURE_LOGIC"}, value = "Customized to add new parameters")
    public C16786x(@MetaExoPlayerCustomization(type = {"NEW_METHOD_ARGS"}) Timeline timeline, @MetaExoPlayerCustomization(type = {"NEW_METHOD_ARGS"}) C3138mL c3138mL, long j, long j2, int i, boolean z, C3128mA c3128mA, EL el, C3138mL c3138mL2, long j3, long j4, long j5, EnumC2867hX enumC2867hX, boolean z2) {
        this.A03 = timeline;
        this.A05 = c3138mL;
        this.A02 = j;
        this.A01 = j2;
        this.A0C = j;
        this.A00 = i;
        this.A0A = z;
        this.A06 = c3128mA;
        this.A07 = el;
        this.A04 = c3138mL2;
        this.A0B = j3;
        this.A0D = j4;
        this.A0C = j5;
        this.A08 = enumC2867hX;
        this.A09 = z2;
    }

    public static void A00(C16786x c16786x, C16786x c16786x2) {
        c16786x2.A0C = c16786x.A0C;
        c16786x2.A0B = c16786x.A0B;
        c16786x2.A0D = c16786x.A0D;
    }

    public final C16786x A01(int i) {
        C16786x c16786x = new C16786x(this.A03, this.A05, this.A02, this.A01, i, this.A0A, this.A06, this.A07, this.A04, this.A0B, this.A0D, this.A0C, this.A08, this.A09);
        A00(this, c16786x);
        return c16786x;
    }

    @MetaExoPlayerCustomization(type = {"FEATURE_LOGIC"}, value = "Stall Reason Logging in Hero")
    public final C16786x A02(int i, EnumC2867hX enumC2867hX, boolean z) {
        C16786x c16786x = new C16786x(this.A03, this.A05, this.A02, this.A01, i, this.A0A, this.A06, this.A07, this.A04, this.A0B, this.A0D, this.A0C, enumC2867hX, z);
        A00(this, c16786x);
        return c16786x;
    }

    @MetaExoPlayerCustomization(type = {"FEATURE_LOGIC"}, value = "To track Audio Stalls for Logging")
    public final C16786x A03(int i, boolean z) {
        C16786x c16786x = new C16786x(this.A03, this.A05, this.A02, this.A01, i, this.A0A, this.A06, this.A07, this.A04, this.A0B, this.A0D, this.A0C, this.A08, z);
        A00(this, c16786x);
        return c16786x;
    }

    public final C16786x A04(Timeline timeline) {
        C16786x c16786x = new C16786x(timeline, this.A05, this.A02, this.A01, this.A00, this.A0A, this.A06, this.A07, this.A04, this.A0B, this.A0D, this.A0C, this.A08, this.A09);
        A00(this, c16786x);
        return c16786x;
    }

    public final C16786x A05(C3138mL c3138mL) {
        return new C16786x(this.A03, this.A05, this.A02, this.A01, this.A00, this.A0A, this.A06, this.A07, c3138mL, this.A0B, this.A0D, this.A0C, this.A08, this.A09);
    }

    public final C16786x A06(C3138mL c3138mL, long j, long j2, long j3) {
        long j4 = j2;
        Timeline timeline = this.A03;
        if (!c3138mL.A00()) {
            j4 = -9223372036854775807L;
        }
        return new C16786x(timeline, c3138mL, j, j4, this.A00, this.A0A, this.A06, this.A07, this.A04, this.A0B, j3, j);
    }

    public final C16786x A07(C3128mA c3128mA, EL el) {
        C16786x c16786x = new C16786x(this.A03, this.A05, this.A02, this.A01, this.A00, this.A0A, c3128mA, el, this.A04, this.A0B, this.A0D, this.A0C, this.A08, this.A09);
        A00(this, c16786x);
        return c16786x;
    }

    public final C16786x A08(boolean z) {
        C16786x c16786x = new C16786x(this.A03, this.A05, this.A02, this.A01, this.A00, z, this.A06, this.A07, this.A04, this.A0B, this.A0D, this.A0C, this.A08, this.A09);
        A00(this, c16786x);
        return c16786x;
    }
}
