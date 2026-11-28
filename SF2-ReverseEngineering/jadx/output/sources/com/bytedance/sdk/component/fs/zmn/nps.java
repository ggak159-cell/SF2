package com.bytedance.sdk.component.fs.zmn;

import androidx.webkit.ProxyConfig;
import com.ironsource.B5;
import java.net.MalformedURLException;
import java.net.URL;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import kotlin.text.Typography;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* JADX INFO: loaded from: classes2.dex */
public final class nps {
    private static final char[] fb = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};
    private final String btk;
    private final String bvs;
    final String fs;
    private final String hhw;
    private final String iv;
    private final List<String> nps;
    private final List<String> zg;
    final String zmn;
    final int zn;

    nps(zmn zmnVar) {
        this.zmn = zmnVar.zmn;
        this.btk = zmn(zmnVar.fs, false);
        this.hhw = zmn(zmnVar.zn, false);
        this.fs = zmnVar.fb;
        this.zn = zmnVar.zmn();
        this.nps = zmn(zmnVar.hhw, false);
        this.zg = zmnVar.nps != null ? zmn(zmnVar.nps, true) : null;
        this.bvs = zmnVar.zg != null ? zmn(zmnVar.zg, false) : null;
        this.iv = zmnVar.toString();
    }

    public URL zmn() {
        try {
            return new URL(this.iv);
        } catch (MalformedURLException e) {
            throw new RuntimeException(e);
        }
    }

    public String fs() {
        if (this.btk.isEmpty()) {
            return "";
        }
        int length = this.zmn.length() + 3;
        String str = this.iv;
        return this.iv.substring(length, com.bytedance.sdk.component.fs.zmn.fs.bvs.zmn(str, length, str.length(), ":@"));
    }

    public String zn() {
        if (this.hhw.isEmpty()) {
            return "";
        }
        return this.iv.substring(this.iv.indexOf(58, this.zmn.length() + 3) + 1, this.iv.indexOf(64));
    }

    public static int zmn(String str) {
        if (str.equals(ProxyConfig.MATCH_HTTP)) {
            return 80;
        }
        return str.equals("https") ? 443 : -1;
    }

    static void zmn(StringBuilder sb, List<String> list) {
        int size = list.size();
        for (int i = 0; i < size; i++) {
            sb.append('/');
            sb.append(list.get(i));
        }
    }

    public List<String> fb() {
        int iIndexOf = this.iv.indexOf(47, this.zmn.length() + 3);
        String str = this.iv;
        int iZmn = com.bytedance.sdk.component.fs.zmn.fs.bvs.zmn(str, iIndexOf, str.length(), "?#");
        ArrayList arrayList = new ArrayList();
        while (iIndexOf < iZmn) {
            int i = iIndexOf + 1;
            int iZmn2 = com.bytedance.sdk.component.fs.zmn.fs.bvs.zmn(this.iv, i, iZmn, '/');
            arrayList.add(this.iv.substring(i, iZmn2));
            iIndexOf = iZmn2;
        }
        return arrayList;
    }

    public String btk() {
        if (this.zg == null) {
            return null;
        }
        int iIndexOf = this.iv.indexOf(63) + 1;
        String str = this.iv;
        return this.iv.substring(iIndexOf, com.bytedance.sdk.component.fs.zmn.fs.bvs.zmn(str, iIndexOf, str.length(), '#'));
    }

    static void fs(StringBuilder sb, List<String> list) {
        int size = list.size();
        for (int i = 0; i < size; i += 2) {
            String str = list.get(i);
            String str2 = list.get(i + 1);
            if (i > 0) {
                sb.append(Typography.amp);
            }
            sb.append(str);
            if (str2 != null) {
                sb.append(B5.U);
                sb.append(str2);
            }
        }
    }

    static List<String> fs(String str) {
        ArrayList arrayList = new ArrayList();
        int i = 0;
        while (i <= str.length()) {
            int iIndexOf = str.indexOf(38, i);
            if (iIndexOf == -1) {
                iIndexOf = str.length();
            }
            int iIndexOf2 = str.indexOf(61, i);
            if (iIndexOf2 == -1 || iIndexOf2 > iIndexOf) {
                arrayList.add(str.substring(i, iIndexOf));
                arrayList.add(null);
            } else {
                arrayList.add(str.substring(i, iIndexOf2));
                arrayList.add(str.substring(iIndexOf2 + 1, iIndexOf));
            }
            i = iIndexOf + 1;
        }
        return arrayList;
    }

    public static nps zn(String str) {
        zmn zmnVar = new zmn();
        if (zmnVar.zmn((nps) null, str) == zmn.EnumC0068zmn.SUCCESS) {
            return zmnVar.fs();
        }
        return null;
    }

    public boolean equals(Object obj) {
        return (obj instanceof nps) && ((nps) obj).iv.equals(this.iv);
    }

    public int hashCode() {
        return this.iv.hashCode();
    }

    public String toString() {
        return this.iv;
    }

    public static final class zmn {
        String fb;
        final List<String> hhw;
        List<String> nps;
        String zg;
        String zmn;
        String fs = "";
        String zn = "";
        int btk = -1;

        /* JADX INFO: renamed from: com.bytedance.sdk.component.fs.zmn.nps$zmn$zmn, reason: collision with other inner class name */
        enum EnumC0068zmn {
            SUCCESS,
            MISSING_SCHEME,
            UNSUPPORTED_SCHEME,
            INVALID_PORT,
            INVALID_HOST
        }

        public zmn() {
            ArrayList arrayList = new ArrayList();
            this.hhw = arrayList;
            arrayList.add("");
        }

        public zmn zmn(String str) {
            Objects.requireNonNull(str, "scheme == null");
            if (str.equalsIgnoreCase(ProxyConfig.MATCH_HTTP)) {
                this.zmn = ProxyConfig.MATCH_HTTP;
            } else if (str.equalsIgnoreCase("https")) {
                this.zmn = "https";
            } else {
                throw new IllegalArgumentException("unexpected scheme: ".concat(String.valueOf(str)));
            }
            return this;
        }

        public zmn fs(String str) {
            Objects.requireNonNull(str, "host == null");
            String strBtk = btk(str, 0, str.length());
            if (strBtk == null) {
                throw new IllegalArgumentException("unexpected host: ".concat(String.valueOf(str)));
            }
            this.fb = strBtk;
            return this;
        }

        int zmn() {
            int i = this.btk;
            return i != -1 ? i : nps.zmn(this.zmn);
        }

        public zmn zn(String str) {
            Objects.requireNonNull(str, "encodedPathSegments == null");
            return zmn(str, true);
        }

        private zmn zmn(String str, boolean z) {
            int i = 0;
            do {
                int iZmn = com.bytedance.sdk.component.fs.zmn.fs.bvs.zmn(str, i, str.length(), "/\\");
                zmn(str, i, iZmn, iZmn < str.length(), z);
                i = iZmn + 1;
            } while (i <= str.length());
            return this;
        }

        public zmn fb(String str) {
            this.nps = str != null ? nps.fs(nps.zmn(str, " \"'<>#", true, false, true, true)) : null;
            return this;
        }

        public zmn zmn(String str, String str2) {
            Objects.requireNonNull(str, "encodedName == null");
            if (this.nps == null) {
                this.nps = new ArrayList();
            }
            this.nps.add(nps.zmn(str, " \"'<>#&=", true, false, true, true));
            this.nps.add(str2 != null ? nps.zmn(str2, " \"'<>#&=", true, false, true, true) : null);
            return this;
        }

        public nps fs() {
            if (this.zmn == null) {
                throw new IllegalStateException("scheme == null");
            }
            if (this.fb == null) {
                throw new IllegalStateException("host == null");
            }
            return new nps(this);
        }

        public String toString() {
            StringBuilder sb = new StringBuilder();
            sb.append(this.zmn);
            sb.append("://");
            if (!this.fs.isEmpty() || !this.zn.isEmpty()) {
                sb.append(this.fs);
                if (!this.zn.isEmpty()) {
                    sb.append(AbstractJsonLexerKt.COLON);
                    sb.append(this.zn);
                }
                sb.append('@');
            }
            if (this.fb.indexOf(58) != -1) {
                sb.append(AbstractJsonLexerKt.BEGIN_LIST);
                sb.append(this.fb);
                sb.append(AbstractJsonLexerKt.END_LIST);
            } else {
                sb.append(this.fb);
            }
            int iZmn = zmn();
            if (iZmn != nps.zmn(this.zmn)) {
                sb.append(AbstractJsonLexerKt.COLON);
                sb.append(iZmn);
            }
            nps.zmn(sb, this.hhw);
            if (this.nps != null) {
                sb.append('?');
                nps.fs(sb, this.nps);
            }
            if (this.zg != null) {
                sb.append('#');
                sb.append(this.zg);
            }
            return sb.toString();
        }

        EnumC0068zmn zmn(nps npsVar, String str) {
            int iZmn;
            int i;
            int iZmn2 = com.bytedance.sdk.component.fs.zmn.fs.bvs.zmn(str, 0, str.length());
            int iFs = com.bytedance.sdk.component.fs.zmn.fs.bvs.fs(str, iZmn2, str.length());
            if (fs(str, iZmn2, iFs) != -1) {
                if (str.regionMatches(true, iZmn2, "https:", 0, 6)) {
                    this.zmn = "https";
                    iZmn2 += 6;
                } else if (str.regionMatches(true, iZmn2, "http:", 0, 5)) {
                    this.zmn = ProxyConfig.MATCH_HTTP;
                    iZmn2 += 5;
                } else {
                    return EnumC0068zmn.UNSUPPORTED_SCHEME;
                }
            } else if (npsVar != null) {
                this.zmn = npsVar.zmn;
            } else {
                return EnumC0068zmn.MISSING_SCHEME;
            }
            int iZn = zn(str, iZmn2, iFs);
            char c = '?';
            char c2 = '#';
            if (iZn >= 2 || npsVar == null || !npsVar.zmn.equals(this.zmn)) {
                boolean z = false;
                boolean z2 = false;
                int i2 = iZmn2 + iZn;
                while (true) {
                    iZmn = com.bytedance.sdk.component.fs.zmn.fs.bvs.zmn(str, i2, iFs, "@/\\?#");
                    byte bCharAt = iZmn != iFs ? str.charAt(iZmn) : (byte) -1;
                    if (bCharAt == -1 || bCharAt == c2 || bCharAt == 47 || bCharAt == 92 || bCharAt == c) {
                        break;
                    }
                    if (bCharAt == 64) {
                        if (!z) {
                            int iZmn3 = com.bytedance.sdk.component.fs.zmn.fs.bvs.zmn(str, i2, iZmn, AbstractJsonLexerKt.COLON);
                            i = iZmn;
                            String strZmn = nps.zmn(str, i2, iZmn3, " \"':;<=>@[]^`{}|/\\?#", true, false, false, true, null);
                            if (z2) {
                                strZmn = this.fs + "%40" + strZmn;
                            }
                            this.fs = strZmn;
                            if (iZmn3 != i) {
                                this.zn = nps.zmn(str, iZmn3 + 1, i, " \"':;<=>@[]^`{}|/\\?#", true, false, false, true, null);
                                z = true;
                            }
                            z2 = true;
                        } else {
                            i = iZmn;
                            this.zn += "%40" + nps.zmn(str, i2, i, " \"':;<=>@[]^`{}|/\\?#", true, false, false, true, null);
                        }
                        i2 = i + 1;
                        c = '?';
                        c2 = '#';
                    }
                }
                int iFb = fb(str, i2, iZmn);
                int i3 = iFb + 1;
                if (i3 < iZmn) {
                    this.fb = btk(str, i2, iFb);
                    int iHhw = hhw(str, i3, iZmn);
                    this.btk = iHhw;
                    if (iHhw == -1) {
                        return EnumC0068zmn.INVALID_PORT;
                    }
                } else {
                    this.fb = btk(str, i2, iFb);
                    this.btk = nps.zmn(this.zmn);
                }
                if (this.fb == null) {
                    return EnumC0068zmn.INVALID_HOST;
                }
                iZmn2 = iZmn;
            } else {
                this.fs = npsVar.fs();
                this.zn = npsVar.zn();
                this.fb = npsVar.fs;
                this.btk = npsVar.zn;
                this.hhw.clear();
                this.hhw.addAll(npsVar.fb());
                if (iZmn2 == iFs || str.charAt(iZmn2) == '#') {
                    fb(npsVar.btk());
                }
            }
            int iZmn4 = com.bytedance.sdk.component.fs.zmn.fs.bvs.zmn(str, iZmn2, iFs, "?#");
            zmn(str, iZmn2, iZmn4);
            if (iZmn4 < iFs && str.charAt(iZmn4) == '?') {
                int iZmn5 = com.bytedance.sdk.component.fs.zmn.fs.bvs.zmn(str, iZmn4, iFs, '#');
                this.nps = nps.fs(nps.zmn(str, iZmn4 + 1, iZmn5, " \"'<>#", true, false, true, true, null));
                iZmn4 = iZmn5;
            }
            if (iZmn4 < iFs && str.charAt(iZmn4) == '#') {
                this.zg = nps.zmn(str, 1 + iZmn4, iFs, "", true, false, false, false, null);
            }
            return EnumC0068zmn.SUCCESS;
        }

        private void zmn(String str, int i, int i2) {
            if (i == i2) {
                return;
            }
            char cCharAt = str.charAt(i);
            if (cCharAt == '/' || cCharAt == '\\') {
                this.hhw.clear();
                this.hhw.add("");
                i++;
            } else {
                List<String> list = this.hhw;
                list.set(list.size() - 1, "");
            }
            while (true) {
                int i3 = i;
                if (i3 >= i2) {
                    return;
                }
                i = com.bytedance.sdk.component.fs.zmn.fs.bvs.zmn(str, i3, i2, "/\\");
                boolean z = i < i2;
                zmn(str, i3, i, z, true);
                if (z) {
                    i++;
                }
            }
        }

        private void zmn(String str, int i, int i2, boolean z, boolean z2) {
            String strZmn = nps.zmn(str, i, i2, " \"<>^`{}|/\\?#", z2, false, false, true, null);
            if (btk(strZmn)) {
                return;
            }
            if (hhw(strZmn)) {
                zn();
                return;
            }
            List<String> list = this.hhw;
            if (list.get(list.size() - 1).isEmpty()) {
                List<String> list2 = this.hhw;
                list2.set(list2.size() - 1, strZmn);
            } else {
                this.hhw.add(strZmn);
            }
            if (z) {
                this.hhw.add("");
            }
        }

        private boolean btk(String str) {
            return str.equals(".") || str.equalsIgnoreCase("%2e");
        }

        private boolean hhw(String str) {
            return str.equals("..") || str.equalsIgnoreCase("%2e.") || str.equalsIgnoreCase(".%2e") || str.equalsIgnoreCase("%2e%2e");
        }

        private void zn() {
            List<String> list = this.hhw;
            if (list.remove(list.size() - 1).isEmpty() && !this.hhw.isEmpty()) {
                List<String> list2 = this.hhw;
                list2.set(list2.size() - 1, "");
            } else {
                this.hhw.add("");
            }
        }

        private static int fs(String str, int i, int i2) {
            if (i2 - i < 2) {
                return -1;
            }
            char cCharAt = str.charAt(i);
            if ((cCharAt >= 'a' && cCharAt <= 'z') || (cCharAt >= 'A' && cCharAt <= 'Z')) {
                while (true) {
                    i++;
                    if (i >= i2) {
                        break;
                    }
                    char cCharAt2 = str.charAt(i);
                    if (cCharAt2 < 'a' || cCharAt2 > 'z') {
                        if (cCharAt2 < 'A' || cCharAt2 > 'Z') {
                            if (cCharAt2 < '0' || cCharAt2 > '9') {
                                if (cCharAt2 != '+' && cCharAt2 != '-' && cCharAt2 != '.') {
                                    if (cCharAt2 == ':') {
                                        return i;
                                    }
                                }
                            }
                        }
                    }
                }
            }
            return -1;
        }

        private static int zn(String str, int i, int i2) {
            int i3 = 0;
            while (i < i2) {
                char cCharAt = str.charAt(i);
                if (cCharAt != '\\' && cCharAt != '/') {
                    break;
                }
                i3++;
                i++;
            }
            return i3;
        }

        private static int fb(String str, int i, int i2) {
            while (i < i2) {
                char cCharAt = str.charAt(i);
                if (cCharAt == ':') {
                    return i;
                }
                if (cCharAt == '[') {
                    do {
                        i++;
                        if (i >= i2) {
                            break;
                        }
                    } while (str.charAt(i) != ']');
                }
                i++;
            }
            return i2;
        }

        private static String btk(String str, int i, int i2) {
            return com.bytedance.sdk.component.fs.zmn.fs.bvs.zmn(nps.zmn(str, i, i2, false));
        }

        private static int hhw(String str, int i, int i2) {
            try {
                int i3 = Integer.parseInt(nps.zmn(str, i, i2, "", false, false, false, true, null));
                if (i3 <= 0 || i3 > 65535) {
                    return -1;
                }
                return i3;
            } catch (NumberFormatException unused) {
            }
        }
    }

    static String zmn(String str, boolean z) {
        return zmn(str, 0, str.length(), z);
    }

    private List<String> zmn(List<String> list, boolean z) {
        int size = list.size();
        ArrayList arrayList = new ArrayList(size);
        for (int i = 0; i < size; i++) {
            String str = list.get(i);
            arrayList.add(str != null ? zmn(str, z) : null);
        }
        return Collections.unmodifiableList(arrayList);
    }

    static String zmn(String str, int i, int i2, boolean z) {
        for (int i3 = i; i3 < i2; i3++) {
            char cCharAt = str.charAt(i3);
            if (cCharAt == '%' || (cCharAt == '+' && z)) {
                com.bytedance.sdk.component.fs.zmn.fs.zmn zmnVar = new com.bytedance.sdk.component.fs.zmn.fs.zmn();
                zmnVar.zmn(str, i, i3);
                zmn(zmnVar, str, i3, i2, z);
                return zmnVar.zn();
            }
        }
        return str.substring(i, i2);
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0039  */
    static void zmn(com.bytedance.sdk.component.fs.zmn.fs.zmn zmnVar, String str, int i, int i2, boolean z) {
        int i3;
        while (i < i2) {
            int iCodePointAt = str.codePointAt(i);
            if (iCodePointAt == 37 && (i3 = i + 2) < i2) {
                int iZmn = com.bytedance.sdk.component.fs.zmn.fs.bvs.zmn(str.charAt(i + 1));
                int iZmn2 = com.bytedance.sdk.component.fs.zmn.fs.bvs.zmn(str.charAt(i3));
                if (iZmn != -1 && iZmn2 != -1) {
                    zmnVar.fs((iZmn << 4) + iZmn2);
                    i = i3;
                } else {
                    zmnVar.zmn(iCodePointAt);
                }
            } else if (iCodePointAt == 43 && z) {
                zmnVar.fs(32);
            } else {
                zmnVar.zmn(iCodePointAt);
            }
            i += Character.charCount(iCodePointAt);
        }
    }

    static boolean zmn(String str, int i, int i2) {
        int i3 = i + 2;
        return i3 < i2 && str.charAt(i) == '%' && com.bytedance.sdk.component.fs.zmn.fs.bvs.zmn(str.charAt(i + 1)) != -1 && com.bytedance.sdk.component.fs.zmn.fs.bvs.zmn(str.charAt(i3)) != -1;
    }

    static String zmn(String str, int i, int i2, String str2, boolean z, boolean z2, boolean z3, boolean z4, Charset charset) {
        int iCharCount = i;
        while (iCharCount < i2) {
            int iCodePointAt = str.codePointAt(iCharCount);
            if (iCodePointAt >= 32 && iCodePointAt != 127 && (iCodePointAt < 128 || !z4)) {
                if (str2.indexOf(iCodePointAt) == -1 && ((iCodePointAt != 37 || (z && (!z2 || zmn(str, iCharCount, i2)))) && (iCodePointAt != 43 || !z3))) {
                    iCharCount += Character.charCount(iCodePointAt);
                }
            }
            com.bytedance.sdk.component.fs.zmn.fs.zmn zmnVar = new com.bytedance.sdk.component.fs.zmn.fs.zmn();
            zmnVar.zmn(str, i, iCharCount);
            zmn(zmnVar, str, iCharCount, i2, str2, z, z2, z3, z4, charset);
            return zmnVar.zn();
        }
        return str.substring(i, i2);
    }

    static void zmn(com.bytedance.sdk.component.fs.zmn.fs.zmn zmnVar, String str, int i, int i2, String str2, boolean z, boolean z2, boolean z3, boolean z4, Charset charset) {
        com.bytedance.sdk.component.fs.zmn.fs.zmn zmnVar2 = null;
        while (i < i2) {
            int iCodePointAt = str.codePointAt(i);
            if (!z || (iCodePointAt != 9 && iCodePointAt != 10 && iCodePointAt != 12 && iCodePointAt != 13)) {
                if (iCodePointAt == 43 && z3) {
                    zmnVar.zmn(z ? "+" : "%2B");
                } else if (iCodePointAt < 32 || iCodePointAt == 127 || ((iCodePointAt >= 128 && z4) || str2.indexOf(iCodePointAt) != -1 || (iCodePointAt == 37 && (!z || (z2 && !zmn(str, i, i2)))))) {
                    if (zmnVar2 == null) {
                        zmnVar2 = new com.bytedance.sdk.component.fs.zmn.fs.zmn();
                    }
                    if (charset == null || charset.equals(com.bytedance.sdk.component.fs.zmn.fs.bvs.zmn)) {
                        zmnVar2.zmn(iCodePointAt);
                    } else {
                        zmnVar2.zmn(str, i, Character.charCount(iCodePointAt) + i, charset);
                    }
                    while (!zmnVar2.zmn()) {
                        int iFs = zmnVar2.fs() & 255;
                        zmnVar.fs(37);
                        char[] cArr = fb;
                        zmnVar.fs((int) cArr[(iFs >> 4) & 15]);
                        zmnVar.fs((int) cArr[iFs & 15]);
                    }
                } else {
                    zmnVar.zmn(iCodePointAt);
                }
            }
            i += Character.charCount(iCodePointAt);
        }
    }

    static String zmn(String str, String str2, boolean z, boolean z2, boolean z3, boolean z4) {
        return zmn(str, 0, str.length(), str2, z, z2, z3, z4, null);
    }
}
