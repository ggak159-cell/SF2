package com.bytedance.sdk.openadsdk.core.mw;

import android.content.Context;
import android.graphics.Typeface;
import android.os.Build;
import android.text.TextUtils;
import androidx.core.view.GravityCompat;
import androidx.core.view.ViewCompat;
import com.bytedance.adsdk.ugeno.nps.zg;
import com.google.common.base.Ascii;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* JADX INFO: loaded from: classes2.dex */
public class fs {
    private int btk;
    private int bvs;
    private float cn;
    private float cyb;
    private boolean iqz;
    private TextUtils.TruncateAt iv;
    private float kgc;
    private float klz;
    private Context kw;
    private int mw;
    private int nps;
    private float olo;
    private float rc;
    private boolean rt;
    protected String zmn;
    protected int fs = ViewCompat.MEASURED_STATE_MASK;
    private float zn = 12.0f;
    private float fb = -1.0f;
    private int hhw = Integer.MAX_VALUE;
    private int zg = GravityCompat.START;

    public fs(Context context, boolean z) {
        this.iqz = true;
        this.kw = context;
        this.iqz = z;
    }

    public void zmn(com.bytedance.adsdk.ugeno.bvs.hhw.zmn zmnVar) {
        if (zmnVar == null) {
            return;
        }
        if (!TextUtils.isEmpty(this.zmn)) {
            zmnVar.setText(TextUtils.equals(AbstractJsonLexerKt.NULL, this.zmn) ? "" : this.zmn);
        }
        zmnVar.setTextSize(1, this.zn);
        zmnVar.setMinTextSize(zg.zmn(this.kw, this.fb));
        zmnVar.setTextColor(this.fs);
        zmnVar.setGravity(this.zg);
        zmnVar.setLines(this.nps);
        zmnVar.setMaxLines(this.hhw);
        int i = this.bvs;
        if (i != Integer.MAX_VALUE) {
            zmnVar.setPaintFlags(i);
        }
        zmnVar.setEllipsize(this.iv);
        if (this.rc > 0.0f) {
            if (this.iqz) {
                zn(zmnVar);
            } else {
                fs(zmnVar);
            }
        }
        zmnVar.setTypeface(zmn((int) this.klz));
        fb(zmnVar);
        float fZmn = zg.zmn(this.kw, this.zn);
        if (fZmn > 0.0f) {
            zmnVar.setLetterSpacing(this.kgc / fZmn);
        }
        zmnVar.setIncludeFontPadding(false);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public void zmn(String str, String str2) {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            return;
        }
        str.hashCode();
        byte b = -1;
        switch (str.hashCode()) {
            case -1589741021:
                if (str.equals("shadowColor")) {
                    b = 0;
                }
                break;
            case -1230714651:
                if (str.equals("shadowOffsetX")) {
                    b = 1;
                }
                break;
            case -1230714650:
                if (str.equals("shadowOffsetY")) {
                    b = 2;
                }
                break;
            case -1065511464:
                if (str.equals("textAlign")) {
                    b = 3;
                }
                break;
            case -1063571914:
                if (str.equals("textColor")) {
                    b = 4;
                }
                break;
            case -1048634236:
                if (str.equals("textStyle")) {
                    b = 5;
                }
                break;
            case -1021145689:
                if (str.equals("shadowBlur")) {
                    b = 6;
                }
                break;
            case -1003668786:
                if (str.equals("textSize")) {
                    b = 7;
                }
                break;
            case -879295043:
                if (str.equals("textDecoration")) {
                    b = 8;
                }
                break;
            case -734428249:
                if (str.equals("fontWeight")) {
                    b = 9;
                }
                break;
            case -515807685:
                if (str.equals("lineHeight")) {
                    b = 10;
                }
                break;
            case 3556653:
                if (str.equals("text")) {
                    b = Ascii.VT;
                }
                break;
            case 102977279:
                if (str.equals("lines")) {
                    b = Ascii.FF;
                }
                break;
            case 188702929:
                if (str.equals("ellipsis")) {
                    b = Ascii.CR;
                }
                break;
            case 351195968:
                if (str.equals("minTextSize")) {
                    b = Ascii.SO;
                }
                break;
            case 390232059:
                if (str.equals("maxLines")) {
                    b = Ascii.SI;
                }
                break;
            case 2111078717:
                if (str.equals("letterSpacing")) {
                    b = Ascii.DLE;
                }
                break;
        }
        switch (b) {
            case 0:
                this.mw = com.bytedance.adsdk.ugeno.nps.zmn.zmn(str2);
                this.rt = true;
                break;
            case 1:
                this.cn = zg.zmn(this.kw, com.bytedance.adsdk.ugeno.nps.zn.zmn(str2, 0.0f));
                break;
            case 2:
                this.cyb = zg.zmn(this.kw, com.bytedance.adsdk.ugeno.nps.zn.zmn(str2, 0.0f));
                break;
            case 3:
                this.zg = zmn(str2);
                break;
            case 4:
                this.fs = com.bytedance.adsdk.ugeno.nps.zmn.zmn(str2);
                break;
            case 5:
                this.btk = fs(str2);
                break;
            case 6:
                this.olo = com.bytedance.adsdk.ugeno.nps.zn.zmn(str2, 0.0f);
                break;
            case 7:
                this.zn = com.bytedance.adsdk.ugeno.nps.zn.zmn(str2, 0.0f);
                break;
            case 8:
                this.bvs = fb(str2);
                break;
            case 9:
                float fZmn = com.bytedance.adsdk.ugeno.nps.zn.zmn(str2, -1.0f);
                this.klz = fZmn;
                if (fZmn < 1.0f || fZmn > 1000.0f) {
                    this.klz = 400.0f;
                }
                break;
            case 10:
                this.rc = com.bytedance.adsdk.ugeno.nps.zn.zmn(str2, 1.0f);
                break;
            case 11:
                this.zmn = str2;
                break;
            case 12:
                this.nps = com.bytedance.adsdk.ugeno.nps.zn.zmn(str2, 0);
                break;
            case 13:
                this.iv = zn(str2);
                break;
            case 14:
                this.fb = com.bytedance.adsdk.ugeno.nps.zn.zmn(str2, -1.0f);
                break;
            case 15:
                int iZmn = com.bytedance.adsdk.ugeno.nps.zn.zmn(str2, Integer.MAX_VALUE);
                this.hhw = iZmn > 0 ? iZmn : Integer.MAX_VALUE;
                break;
            case 16:
                this.kgc = zg.zmn(this.kw, com.bytedance.adsdk.ugeno.nps.zn.zmn(str2, 0.0f));
                break;
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    private int zmn(String str) {
        str.hashCode();
        byte b = -1;
        switch (str.hashCode()) {
            case -1364013995:
                if (str.equals("center")) {
                    b = 0;
                }
                break;
            case -348726240:
                if (str.equals("center_vertical")) {
                    b = 1;
                }
                break;
            case 3317767:
                if (str.equals("left")) {
                    b = 2;
                }
                break;
            case 108511772:
                if (str.equals("right")) {
                    b = 3;
                }
                break;
            case 1063616078:
                if (str.equals("center_horizontal")) {
                    b = 4;
                }
                break;
        }
        switch (b) {
            case 0:
                return 17;
            case 1:
                return 16;
            case 2:
            default:
                return 3;
            case 3:
                return 5;
            case 4:
                return 1;
        }
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0035  */
    private int fs(String str) {
        byte b;
        int iHashCode = str.hashCode();
        if (iHashCode != -1178781136) {
            if (iHashCode != -1039745817) {
                if (iHashCode == 3029637 && str.equals("bold")) {
                    b = 0;
                } else {
                    b = -1;
                }
            } else if (str.equals("normal")) {
                b = 2;
            } else {
                b = -1;
            }
        } else if (str.equals("italic")) {
            b = 1;
        } else {
            b = -1;
        }
        if (b != 0) {
            return b != 1 ? 0 : 2;
        }
        return 1;
    }

    private Typeface zmn(int i) {
        if (Build.VERSION.SDK_INT >= 28) {
            return Typeface.create(Typeface.DEFAULT, i, false);
        }
        return i >= 700 ? Typeface.DEFAULT_BOLD : Typeface.DEFAULT;
    }

    private TextUtils.TruncateAt zn(String str) {
        if (TextUtils.equals(str, "none")) {
            return null;
        }
        return TextUtils.TruncateAt.END;
    }

    private int fb(String str) {
        str.hashCode();
        switch (str) {
            case "underline":
                return 8;
            case "strikethrough":
                return 16;
            case "none":
            default:
                return Integer.MAX_VALUE;
        }
    }

    private void fs(com.bytedance.adsdk.ugeno.bvs.hhw.zmn zmnVar) {
        zmnVar.setLineSpacing(0.0f, this.rc);
    }

    private void zn(com.bytedance.adsdk.ugeno.bvs.hhw.zmn zmnVar) {
        float f = this.rc;
        if (f <= 3.0f) {
            zmnVar.setLineSpacing(0.0f, f);
        } else if (Build.VERSION.SDK_INT >= 28) {
            int iRound = Math.round(zg.zmn(this.kw, (this.rc - (this.zn * 1.2f)) / 2.0f));
            zmnVar.setPadding(zmnVar.getPaddingLeft(), zmnVar.getPaddingTop() + iRound, zmnVar.getPaddingRight(), zmnVar.getPaddingBottom() + iRound);
            zmnVar.setLineHeight(Math.round(zg.zmn(this.kw, this.rc)));
        }
    }

    private void fb(com.bytedance.adsdk.ugeno.bvs.hhw.zmn zmnVar) {
        if (this.iqz) {
            if (this.rt) {
                float f = this.olo;
                if (f <= 0.0f) {
                    f = 1.0E-5f;
                }
                zmnVar.setShadowLayer(f, this.cn, this.cyb, this.mw);
                return;
            }
            return;
        }
        zmnVar.setShadowLayer(this.olo, this.cn, this.cyb, this.mw);
    }
}
