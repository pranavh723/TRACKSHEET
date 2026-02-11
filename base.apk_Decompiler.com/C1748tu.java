package com.google.android.gms.internal.ads;

import android.net.Uri;
import android.util.Base64;
import java.net.URLDecoder;
import java.nio.charset.StandardCharsets;

/* renamed from: com.google.android.gms.internal.ads.tu  reason: case insensitive filesystem */
public final class C1748tu extends C1703st {

    /* renamed from: v  reason: collision with root package name */
    public Dw f16816v;

    /* renamed from: w  reason: collision with root package name */
    public byte[] f16817w;

    /* renamed from: x  reason: collision with root package name */
    public int f16818x;

    /* renamed from: y  reason: collision with root package name */
    public int f16819y;

    public final long a(Dw dw) {
        g(dw);
        this.f16816v = dw;
        Uri normalizeScheme = dw.f9395a.normalizeScheme();
        String scheme = normalizeScheme.getScheme();
        C7.c0("Unsupported scheme: ".concat(String.valueOf(scheme)), "data".equals(scheme));
        String schemeSpecificPart = normalizeScheme.getSchemeSpecificPart();
        int i6 = So.f11890a;
        String[] split = schemeSpecificPart.split(",", -1);
        if (split.length == 2) {
            String str = split[1];
            if (split[0].contains(";base64")) {
                try {
                    this.f16817w = Base64.decode(str, 0);
                } catch (IllegalArgumentException e4) {
                    throw new X5("Error while parsing Base64 encoded string: ".concat(String.valueOf(str)), e4, true, 0);
                }
            } else {
                this.f16817w = URLDecoder.decode(str, StandardCharsets.US_ASCII.name()).getBytes(StandardCharsets.UTF_8);
            }
            int length = this.f16817w.length;
            long j = dw.f9397c;
            if (j <= ((long) length)) {
                int i7 = (int) j;
                this.f16818x = i7;
                int i8 = length - i7;
                this.f16819y = i8;
                long j5 = dw.f9398d;
                int i9 = (j5 > -1 ? 1 : (j5 == -1 ? 0 : -1));
                if (i9 != 0) {
                    this.f16819y = (int) Math.min((long) i8, j5);
                }
                k(dw);
                if (i9 != 0) {
                    return j5;
                }
                return (long) this.f16819y;
            }
            this.f16817w = null;
            throw new C1266iv();
        }
        throw new X5("Unexpected URI format: ".concat(String.valueOf(normalizeScheme)), (RuntimeException) null, true, 0);
    }

    public final int e(byte[] bArr, int i6, int i7) {
        if (i7 == 0) {
            return 0;
        }
        int i8 = this.f16819y;
        if (i8 == 0) {
            return -1;
        }
        int min = Math.min(i7, i8);
        byte[] bArr2 = this.f16817w;
        int i9 = So.f11890a;
        System.arraycopy(bArr2, this.f16818x, bArr, i6, min);
        this.f16818x += min;
        this.f16819y -= min;
        w(min);
        return min;
    }

    public final void h() {
        if (this.f16817w != null) {
            this.f16817w = null;
            f();
        }
        this.f16816v = null;
    }

    public final Uri j() {
        Dw dw = this.f16816v;
        if (dw != null) {
            return dw.f9395a;
        }
        return null;
    }
}
