package com.bytedance.sdk.component.fs.zmn.fs;

import java.io.EOFException;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.channels.ByteChannel;
import java.nio.charset.Charset;

/* JADX INFO: loaded from: classes2.dex */
public final class zmn implements fs, zn, Cloneable, ByteChannel {
    private static final byte[] zn = {48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 97, 98, 99, 100, 101, 102};
    long fs;
    btk zmn;

    @Override // java.io.Closeable, java.lang.AutoCloseable, java.nio.channels.Channel
    public void close() {
    }

    @Override // java.io.Flushable
    public void flush() {
    }

    @Override // java.nio.channels.Channel
    public boolean isOpen() {
        return true;
    }

    public boolean zmn() {
        return this.fs == 0;
    }

    public byte fs() {
        if (this.fs == 0) {
            throw new IllegalStateException("size == 0");
        }
        btk btkVar = this.zmn;
        int i = btkVar.fs;
        int i2 = btkVar.zn;
        int i3 = i + 1;
        byte b = btkVar.zmn[i];
        this.fs--;
        if (i3 == i2) {
            this.zmn = btkVar.fs();
            hhw.zmn(btkVar);
        } else {
            btkVar.fs = i3;
        }
        return b;
    }

    public String zn() {
        try {
            return zmn(this.fs, bvs.zmn);
        } catch (EOFException e) {
            throw new AssertionError(e);
        }
    }

    public String zmn(long j, Charset charset) throws EOFException {
        bvs.zmn(this.fs, 0L, j);
        if (charset == null) {
            throw new IllegalArgumentException("charset == null");
        }
        if (j > 2147483647L) {
            throw new IllegalArgumentException("byteCount > Integer.MAX_VALUE: ".concat(String.valueOf(j)));
        }
        if (j == 0) {
            return "";
        }
        btk btkVar = this.zmn;
        if (((long) btkVar.fs) + j > btkVar.zn) {
            return new String(zmn(j), charset);
        }
        String str = new String(btkVar.zmn, btkVar.fs, (int) j, charset);
        btkVar.fs = (int) (((long) btkVar.fs) + j);
        this.fs -= j;
        if (btkVar.fs == btkVar.zn) {
            this.zmn = btkVar.fs();
            hhw.zmn(btkVar);
        }
        return str;
    }

    public byte[] zmn(long j) throws EOFException {
        bvs.zmn(this.fs, 0L, j);
        if (j > 2147483647L) {
            throw new IllegalArgumentException("byteCount > Integer.MAX_VALUE: ".concat(String.valueOf(j)));
        }
        byte[] bArr = new byte[(int) j];
        zmn(bArr);
        return bArr;
    }

    public void zmn(byte[] bArr) throws EOFException {
        int i = 0;
        while (i < bArr.length) {
            int iZmn = zmn(bArr, i, bArr.length - i);
            if (iZmn == -1) {
                throw new EOFException();
            }
            i += iZmn;
        }
    }

    public int zmn(byte[] bArr, int i, int i2) {
        bvs.zmn(bArr.length, i, i2);
        btk btkVar = this.zmn;
        if (btkVar == null) {
            return -1;
        }
        int iMin = Math.min(i2, btkVar.zn - btkVar.fs);
        System.arraycopy(btkVar.zmn, btkVar.fs, bArr, i, iMin);
        btkVar.fs += iMin;
        this.fs -= (long) iMin;
        if (btkVar.fs == btkVar.zn) {
            this.zmn = btkVar.fs();
            hhw.zmn(btkVar);
        }
        return iMin;
    }

    @Override // java.nio.channels.ReadableByteChannel
    public int read(ByteBuffer byteBuffer) throws IOException {
        btk btkVar = this.zmn;
        if (btkVar == null) {
            return -1;
        }
        int iMin = Math.min(byteBuffer.remaining(), btkVar.zn - btkVar.fs);
        byteBuffer.put(btkVar.zmn, btkVar.fs, iMin);
        btkVar.fs += iMin;
        this.fs -= (long) iMin;
        if (btkVar.fs == btkVar.zn) {
            this.zmn = btkVar.fs();
            hhw.zmn(btkVar);
        }
        return iMin;
    }

    public zmn zmn(String str) {
        return zmn(str, 0, str.length());
    }

    public zmn zmn(String str, int i, int i2) {
        char cCharAt;
        if (str == null) {
            throw new IllegalArgumentException("string == null");
        }
        if (i < 0) {
            throw new IllegalArgumentException("beginIndex < 0: ".concat(String.valueOf(i)));
        }
        if (i2 < i) {
            throw new IllegalArgumentException("endIndex < beginIndex: " + i2 + " < " + i);
        }
        if (i2 > str.length()) {
            throw new IllegalArgumentException("endIndex > string.length: " + i2 + " > " + str.length());
        }
        while (i < i2) {
            char cCharAt2 = str.charAt(i);
            if (cCharAt2 < 128) {
                btk btkVarZn = zn(1);
                byte[] bArr = btkVarZn.zmn;
                int i3 = btkVarZn.zn - i;
                int iMin = Math.min(i2, 8192 - i3);
                int i4 = i + 1;
                bArr[i + i3] = (byte) cCharAt2;
                while (true) {
                    i = i4;
                    if (i >= iMin || (cCharAt = str.charAt(i)) >= 128) {
                        break;
                    }
                    i4 = i + 1;
                    bArr[i + i3] = (byte) cCharAt;
                }
                int i5 = (i3 + i) - btkVarZn.zn;
                btkVarZn.zn += i5;
                this.fs += (long) i5;
            } else {
                if (cCharAt2 < 2048) {
                    fs((cCharAt2 >> 6) | 192);
                    fs((cCharAt2 & '?') | 128);
                } else if (cCharAt2 < 55296 || cCharAt2 > 57343) {
                    fs((cCharAt2 >> '\f') | 224);
                    fs(((cCharAt2 >> 6) & 63) | 128);
                    fs((cCharAt2 & '?') | 128);
                } else {
                    int i6 = i + 1;
                    char cCharAt3 = i6 < i2 ? str.charAt(i6) : (char) 0;
                    if (cCharAt2 > 56319 || cCharAt3 < 56320 || cCharAt3 > 57343) {
                        fs(63);
                        i = i6;
                    } else {
                        int i7 = (((cCharAt2 & 10239) << 10) | (9215 & cCharAt3)) + 65536;
                        fs((i7 >> 18) | 240);
                        fs(((i7 >> 12) & 63) | 128);
                        fs(((i7 >> 6) & 63) | 128);
                        fs((i7 & 63) | 128);
                        i += 2;
                    }
                }
                i++;
            }
        }
        return this;
    }

    public zmn zmn(int i) {
        if (i < 128) {
            fs(i);
        } else if (i < 2048) {
            fs((i >> 6) | 192);
            fs((i & 63) | 128);
        } else if (i < 65536) {
            if (i >= 55296 && i <= 57343) {
                fs(63);
            } else {
                fs((i >> 12) | 224);
                fs(((i >> 6) & 63) | 128);
                fs((i & 63) | 128);
            }
        } else if (i <= 1114111) {
            fs((i >> 18) | 240);
            fs(((i >> 12) & 63) | 128);
            fs(((i >> 6) & 63) | 128);
            fs((i & 63) | 128);
        } else {
            throw new IllegalArgumentException("Unexpected code point: " + Integer.toHexString(i));
        }
        return this;
    }

    public zmn zmn(String str, int i, int i2, Charset charset) {
        if (str == null) {
            throw new IllegalArgumentException("string == null");
        }
        if (i < 0) {
            throw new IllegalAccessError("beginIndex < 0: ".concat(String.valueOf(i)));
        }
        if (i2 < i) {
            throw new IllegalArgumentException("endIndex < beginIndex: " + i2 + " < " + i);
        }
        if (i2 > str.length()) {
            throw new IllegalArgumentException("endIndex > string.length: " + i2 + " > " + str.length());
        }
        if (charset == null) {
            throw new IllegalArgumentException("charset == null");
        }
        if (charset.equals(bvs.zmn)) {
            return zmn(str, i, i2);
        }
        byte[] bytes = str.substring(i, i2).getBytes(charset);
        return fs(bytes, 0, bytes.length);
    }

    public zmn fs(byte[] bArr, int i, int i2) {
        if (bArr == null) {
            throw new IllegalArgumentException("source == null");
        }
        long j = i2;
        bvs.zmn(bArr.length, i, j);
        int i3 = i2 + i;
        while (i < i3) {
            btk btkVarZn = zn(1);
            int iMin = Math.min(i3 - i, 8192 - btkVarZn.zn);
            System.arraycopy(bArr, i, btkVarZn.zmn, btkVarZn.zn, iMin);
            i += iMin;
            btkVarZn.zn += iMin;
        }
        this.fs += j;
        return this;
    }

    @Override // java.nio.channels.WritableByteChannel
    public int write(ByteBuffer byteBuffer) throws IOException {
        if (byteBuffer == null) {
            throw new IllegalArgumentException("source == null");
        }
        int iRemaining = byteBuffer.remaining();
        int i = iRemaining;
        while (i > 0) {
            btk btkVarZn = zn(1);
            int iMin = Math.min(i, 8192 - btkVarZn.zn);
            byteBuffer.get(btkVarZn.zmn, btkVarZn.zn, iMin);
            i -= iMin;
            btkVarZn.zn += iMin;
        }
        this.fs += (long) iRemaining;
        return iRemaining;
    }

    public zmn fs(int i) {
        btk btkVarZn = zn(1);
        byte[] bArr = btkVarZn.zmn;
        int i2 = btkVarZn.zn;
        btkVarZn.zn = i2 + 1;
        bArr[i2] = (byte) i;
        this.fs++;
        return this;
    }

    public zmn fs(long j) {
        if (j == 0) {
            return fs(48);
        }
        int iNumberOfTrailingZeros = (Long.numberOfTrailingZeros(Long.highestOneBit(j)) / 4) + 1;
        btk btkVarZn = zn(iNumberOfTrailingZeros);
        byte[] bArr = btkVarZn.zmn;
        int i = btkVarZn.zn;
        for (int i2 = (btkVarZn.zn + iNumberOfTrailingZeros) - 1; i2 >= i; i2--) {
            bArr[i2] = zn[(int) (15 & j)];
            j >>>= 4;
        }
        btkVarZn.zn += iNumberOfTrailingZeros;
        this.fs += (long) iNumberOfTrailingZeros;
        return this;
    }

    btk zn(int i) {
        if (i <= 0 || i > 8192) {
            throw new IllegalArgumentException();
        }
        btk btkVar = this.zmn;
        if (btkVar == null) {
            btk btkVarZmn = hhw.zmn();
            this.zmn = btkVarZmn;
            btkVarZmn.nps = btkVarZmn;
            btkVarZmn.hhw = btkVarZmn;
            return btkVarZmn;
        }
        btk btkVar2 = btkVar.nps;
        return (btkVar2.zn + i > 8192 || !btkVar2.btk) ? btkVar2.zmn(hhw.zmn()) : btkVar2;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zmn)) {
            return false;
        }
        zmn zmnVar = (zmn) obj;
        long j = this.fs;
        if (j != zmnVar.fs) {
            return false;
        }
        long j2 = 0;
        if (j == 0) {
            return true;
        }
        btk btkVar = this.zmn;
        btk btkVar2 = zmnVar.zmn;
        int i = btkVar.fs;
        int i2 = btkVar2.fs;
        while (j2 < this.fs) {
            long jMin = Math.min(btkVar.zn - i, btkVar2.zn - i2);
            int i3 = 0;
            while (i3 < jMin) {
                int i4 = i + 1;
                int i5 = i2 + 1;
                if (btkVar.zmn[i] != btkVar2.zmn[i2]) {
                    return false;
                }
                i3++;
                i = i4;
                i2 = i5;
            }
            if (i == btkVar.zn) {
                btkVar = btkVar.hhw;
                i = btkVar.fs;
            }
            if (i2 == btkVar2.zn) {
                btkVar2 = btkVar2.hhw;
                i2 = btkVar2.fs;
            }
            j2 += jMin;
        }
        return true;
    }

    public int hashCode() {
        btk btkVar = this.zmn;
        if (btkVar == null) {
            return 0;
        }
        int i = 1;
        do {
            int i2 = btkVar.zn;
            for (int i3 = btkVar.fs; i3 < i2; i3++) {
                i = (i * 31) + btkVar.zmn[i3];
            }
            btkVar = btkVar.hhw;
        } while (btkVar != this.zmn);
        return i;
    }

    public String toString() {
        return btk().toString();
    }

    /* JADX INFO: renamed from: fb, reason: merged with bridge method [inline-methods] */
    public zmn clone() {
        zmn zmnVar = new zmn();
        if (this.fs == 0) {
            return zmnVar;
        }
        btk btkVarZmn = this.zmn.zmn();
        zmnVar.zmn = btkVarZmn;
        btkVarZmn.nps = btkVarZmn;
        btkVarZmn.hhw = btkVarZmn;
        btk btkVar = this.zmn;
        while (true) {
            btkVar = btkVar.hhw;
            if (btkVar != this.zmn) {
                zmnVar.zmn.nps.zmn(btkVar.zmn());
            } else {
                zmnVar.fs = this.fs;
                return zmnVar;
            }
        }
    }

    public final fb btk() {
        long j = this.fs;
        if (j > 2147483647L) {
            throw new IllegalArgumentException("size > Integer.MAX_VALUE: " + this.fs);
        }
        return fb((int) j);
    }

    public final fb fb(int i) {
        if (i == 0) {
            return fb.zn;
        }
        return new nps(this, i);
    }
}
