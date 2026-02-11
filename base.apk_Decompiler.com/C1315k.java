package com.google.android.gms.internal.ads;

import k4.e;

/* renamed from: com.google.android.gms.internal.ads.k  reason: case insensitive filesystem */
public final class C1315k {

    /* renamed from: a  reason: collision with root package name */
    public long f14764a;

    /* renamed from: b  reason: collision with root package name */
    public long f14765b;

    public C1315k(int i6) {
        switch (i6) {
            case 1:
                this.f14764a = 60;
                this.f14765b = e.f20291i;
                return;
            default:
                this.f14764a = -9223372036854775807L;
                this.f14765b = -9223372036854775807L;
                return;
        }
    }

    public void a(long j) {
        if (j >= 0) {
            this.f14765b = j;
            return;
        }
        throw new IllegalArgumentException("Minimum interval between fetches has to be a non-negative number. " + j + " is an invalid argument");
    }

    public C1315k(C1315k kVar) {
        this.f14764a = kVar.f14764a;
        this.f14765b = kVar.f14765b;
    }
}
