package com.google.android.gms.internal.ads;

import B2.J1;
import android.media.MediaCodec;
import java.nio.ByteBuffer;
import java.util.Arrays;
import java.util.Date;
import k4.c;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: com.google.android.gms.internal.ads.oG  reason: case insensitive filesystem */
public final class C1508oG {

    /* renamed from: a  reason: collision with root package name */
    public long f15538a;

    /* renamed from: b  reason: collision with root package name */
    public Object f15539b;

    /* renamed from: c  reason: collision with root package name */
    public Object f15540c;

    /* renamed from: d  reason: collision with root package name */
    public Object f15541d;

    /* renamed from: e  reason: collision with root package name */
    public Object f15542e;

    /* renamed from: f  reason: collision with root package name */
    public Object f15543f;

    public static J1 d(J1 j12, long j, ByteBuffer byteBuffer, int i6) {
        while (j >= j12.f770s) {
            j12 = (J1) j12.f772u;
        }
        while (i6 > 0) {
            int min = Math.min(i6, (int) (j12.f770s - j));
            QG qg = (QG) j12.f771t;
            byte[] bArr = qg.f11498a;
            qg.getClass();
            byteBuffer.put(bArr, (int) (j - j12.f769r), min);
            i6 -= min;
            j += (long) min;
            if (j == j12.f770s) {
                j12 = (J1) j12.f772u;
            }
        }
        return j12;
    }

    public static J1 e(J1 j12, long j, byte[] bArr, int i6) {
        while (j >= j12.f770s) {
            j12 = (J1) j12.f772u;
        }
        int i7 = i6;
        while (i7 > 0) {
            int min = Math.min(i7, (int) (j12.f770s - j));
            QG qg = (QG) j12.f771t;
            byte[] bArr2 = qg.f11498a;
            qg.getClass();
            System.arraycopy(bArr2, (int) (j - j12.f769r), bArr, i6 - i7, min);
            i7 -= min;
            j += (long) min;
            if (j == j12.f770s) {
                j12 = (J1) j12.f772u;
            }
        }
        return j12;
    }

    public static J1 f(J1 j12, C1856wD wDVar, S1 s12, C1128fn fnVar) {
        boolean z3;
        int i6;
        if (wDVar.a(1073741824)) {
            long j = s12.f11702t;
            fnVar.g(1);
            J1 e4 = e(j12, j, fnVar.f14189a, 1);
            long j5 = j + 1;
            byte b6 = fnVar.f14189a[0];
            byte b7 = b6 & 128;
            byte b8 = b6 & Byte.MAX_VALUE;
            XC xc = wDVar.f17340d;
            byte[] bArr = xc.f12688a;
            if (bArr == null) {
                xc.f12688a = new byte[16];
            } else {
                Arrays.fill(bArr, (byte) 0);
            }
            if (b7 != 0) {
                z3 = true;
            } else {
                z3 = false;
            }
            j12 = e(e4, j5, xc.f12688a, b8);
            long j6 = j5 + ((long) b8);
            if (z3) {
                fnVar.g(2);
                j12 = e(j12, j6, fnVar.f14189a, 2);
                j6 += 2;
                i6 = fnVar.z();
            } else {
                i6 = 1;
            }
            int[] iArr = xc.f12691d;
            if (iArr == null || iArr.length < i6) {
                iArr = new int[i6];
            }
            int[] iArr2 = xc.f12692e;
            if (iArr2 == null || iArr2.length < i6) {
                iArr2 = new int[i6];
            }
            if (z3) {
                int i7 = i6 * 6;
                fnVar.g(i7);
                j12 = e(j12, j6, fnVar.f14189a, i7);
                j6 += (long) i7;
                fnVar.j(0);
                for (int i8 = 0; i8 < i6; i8++) {
                    iArr[i8] = fnVar.z();
                    iArr2[i8] = fnVar.y();
                }
            } else {
                iArr[0] = 0;
                iArr2[0] = s12.f11701s - ((int) (j6 - s12.f11702t));
            }
            C0921b0 b0Var = (C0921b0) s12.f11703u;
            int i9 = So.f11890a;
            byte[] bArr2 = b0Var.f13337b;
            byte[] bArr3 = xc.f12688a;
            xc.f12693f = i6;
            xc.f12691d = iArr;
            xc.f12692e = iArr2;
            xc.f12689b = bArr2;
            xc.f12688a = bArr3;
            int i10 = b0Var.f13336a;
            xc.f12690c = i10;
            int i11 = b0Var.f13338c;
            xc.f12694g = i11;
            int i12 = b0Var.f13339d;
            xc.f12695h = i12;
            MediaCodec.CryptoInfo cryptoInfo = xc.f12696i;
            cryptoInfo.numSubSamples = i6;
            cryptoInfo.numBytesOfClearData = iArr;
            cryptoInfo.numBytesOfEncryptedData = iArr2;
            cryptoInfo.key = bArr2;
            cryptoInfo.iv = bArr3;
            cryptoInfo.mode = i10;
            if (So.f11890a >= 24) {
                Xr xr = xc.j;
                xr.getClass();
                MediaCodec.CryptoInfo.Pattern pattern = (MediaCodec.CryptoInfo.Pattern) xr.f12764s;
                pattern.set(i11, i12);
                ((MediaCodec.CryptoInfo) xr.f12763r).setPattern(pattern);
            }
            long j7 = s12.f11702t;
            int i13 = (int) (j6 - j7);
            s12.f11702t = j7 + ((long) i13);
            s12.f11701s -= i13;
        }
        if (wDVar.a(268435456)) {
            fnVar.g(4);
            J1 e6 = e(j12, s12.f11702t, fnVar.f14189a, 4);
            int y2 = fnVar.y();
            s12.f11702t += 4;
            s12.f11701s -= 4;
            wDVar.e(y2);
            J1 d6 = d(e6, s12.f11702t, wDVar.f17341e, y2);
            s12.f11702t += (long) y2;
            int i14 = s12.f11701s - y2;
            s12.f11701s = i14;
            ByteBuffer byteBuffer = wDVar.f17344h;
            if (byteBuffer == null || byteBuffer.capacity() < i14) {
                wDVar.f17344h = ByteBuffer.allocate(i14);
            } else {
                wDVar.f17344h.clear();
            }
            return d(d6, s12.f11702t, wDVar.f17344h, s12.f11701s);
        }
        wDVar.e(s12.f11701s);
        return d(j12, s12.f11702t, wDVar.f17341e, s12.f11701s);
    }

    public c a() {
        return new c((JSONObject) this.f15539b, (Date) this.f15540c, (JSONArray) this.f15541d, (JSONObject) this.f15542e, this.f15538a, (JSONArray) this.f15543f);
    }

    public void b(long j) {
        if (j != -1) {
            while (true) {
                J1 j12 = (J1) this.f15540c;
                if (j >= j12.f770s) {
                    TG tg = (TG) this.f15543f;
                    QG qg = (QG) j12.f771t;
                    synchronized (tg) {
                        QG[] qgArr = tg.f11966d;
                        int i6 = tg.f11965c;
                        tg.f11965c = i6 + 1;
                        qgArr[i6] = qg;
                        tg.f11964b--;
                        tg.notifyAll();
                    }
                    J1 j13 = (J1) this.f15540c;
                    j13.f771t = null;
                    j13.f772u = null;
                    this.f15540c = (J1) j13.f772u;
                } else if (((J1) this.f15541d).f769r < j12.f769r) {
                    this.f15541d = j12;
                    return;
                } else {
                    return;
                }
            }
        }
    }

    public int c(int i6) {
        QG qg;
        J1 j12 = (J1) this.f15542e;
        if (((QG) j12.f771t) == null) {
            TG tg = (TG) this.f15543f;
            synchronized (tg) {
                try {
                    int i7 = tg.f11964b + 1;
                    tg.f11964b = i7;
                    int i8 = tg.f11965c;
                    if (i8 > 0) {
                        QG[] qgArr = tg.f11966d;
                        int i9 = i8 - 1;
                        tg.f11965c = i9;
                        qg = qgArr[i9];
                        if (qg != null) {
                            qgArr[i9] = null;
                        } else {
                            throw null;
                        }
                    } else {
                        qg = new QG(new byte[65536]);
                        QG[] qgArr2 = tg.f11966d;
                        int length = qgArr2.length;
                        if (i7 > length) {
                            tg.f11966d = (QG[]) Arrays.copyOf(qgArr2, length + length);
                        }
                    }
                } catch (Throwable th) {
                    while (true) {
                        throw th;
                    }
                }
            }
            J1 j13 = new J1(((J1) this.f15542e).f770s);
            j12.f771t = qg;
            j12.f772u = j13;
        }
        return Math.min(i6, (int) (((J1) this.f15542e).f770s - this.f15538a));
    }
}
