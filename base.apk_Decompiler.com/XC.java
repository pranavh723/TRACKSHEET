package com.google.android.gms.internal.ads;

import android.media.MediaCodec;

public final class XC {

    /* renamed from: a  reason: collision with root package name */
    public byte[] f12688a;

    /* renamed from: b  reason: collision with root package name */
    public byte[] f12689b;

    /* renamed from: c  reason: collision with root package name */
    public int f12690c;

    /* renamed from: d  reason: collision with root package name */
    public int[] f12691d;

    /* renamed from: e  reason: collision with root package name */
    public int[] f12692e;

    /* renamed from: f  reason: collision with root package name */
    public int f12693f;

    /* renamed from: g  reason: collision with root package name */
    public int f12694g;

    /* renamed from: h  reason: collision with root package name */
    public int f12695h;

    /* renamed from: i  reason: collision with root package name */
    public final MediaCodec.CryptoInfo f12696i;
    public final Xr j;

    /* JADX WARNING: type inference failed for: r1v3, types: [java.lang.Object, com.google.android.gms.internal.ads.Xr] */
    public XC() {
        Xr xr;
        MediaCodec.CryptoInfo cryptoInfo = new MediaCodec.CryptoInfo();
        this.f12696i = cryptoInfo;
        if (So.f11890a >= 24) {
            ? obj = new Object();
            obj.f12763r = cryptoInfo;
            obj.f12764s = new MediaCodec.CryptoInfo.Pattern(0, 0);
            xr = obj;
        } else {
            xr = null;
        }
        this.j = xr;
    }

    public final void a(int i6) {
        if (i6 != 0) {
            if (this.f12691d == null) {
                int[] iArr = new int[1];
                this.f12691d = iArr;
                this.f12696i.numBytesOfClearData = iArr;
            }
            int[] iArr2 = this.f12691d;
            iArr2[0] = iArr2[0] + i6;
        }
    }
}
