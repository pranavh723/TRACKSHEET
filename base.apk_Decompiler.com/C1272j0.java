package com.google.android.gms.internal.ads;

/* renamed from: com.google.android.gms.internal.ads.j0  reason: case insensitive filesystem */
public final class C1272j0 implements C1142g0 {

    /* renamed from: a  reason: collision with root package name */
    public final int f14635a;

    /* renamed from: b  reason: collision with root package name */
    public final int f14636b;

    /* renamed from: c  reason: collision with root package name */
    public final int f14637c;

    /* renamed from: d  reason: collision with root package name */
    public final int f14638d;

    /* renamed from: e  reason: collision with root package name */
    public final int f14639e;

    /* renamed from: f  reason: collision with root package name */
    public final int f14640f;

    public C1272j0(int i6, int i7, int i8, int i9, int i10, int i11) {
        this.f14635a = i6;
        this.f14636b = i7;
        this.f14637c = i8;
        this.f14638d = i9;
        this.f14639e = i10;
        this.f14640f = i11;
    }

    public final int a() {
        return 1752331379;
    }

    public final int b() {
        int i6 = this.f14635a;
        if (i6 == 1935960438) {
            return 2;
        }
        if (i6 == 1935963489) {
            return 1;
        }
        if (i6 == 1937012852) {
            return 3;
        }
        Ih.M("AviStreamHeaderChunk", "Found unsupported streamType fourCC: ".concat(String.valueOf(Integer.toHexString(i6))));
        return -1;
    }
}
