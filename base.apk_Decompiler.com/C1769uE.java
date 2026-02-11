package com.google.android.gms.internal.ads;

import android.os.SystemClock;

/* renamed from: com.google.android.gms.internal.ads.uE  reason: case insensitive filesystem */
public final class C1769uE implements ZD {

    /* renamed from: r  reason: collision with root package name */
    public boolean f16905r;

    /* renamed from: s  reason: collision with root package name */
    public long f16906s;

    /* renamed from: t  reason: collision with root package name */
    public long f16907t;

    /* renamed from: u  reason: collision with root package name */
    public C1981z6 f16908u;

    public final long a() {
        long j = this.f16906s;
        if (!this.f16905r) {
            return j;
        }
        long elapsedRealtime = SystemClock.elapsedRealtime() - this.f16907t;
        C1981z6 z6Var = this.f16908u;
        if (z6Var.f17974a == 1.0f) {
            return So.t(elapsedRealtime) + j;
        }
        return (elapsedRealtime * ((long) z6Var.f17976c)) + j;
    }

    public final void b(long j) {
        this.f16906s = j;
        if (this.f16905r) {
            this.f16907t = SystemClock.elapsedRealtime();
        }
    }

    public final void c(C1981z6 z6Var) {
        if (this.f16905r) {
            b(a());
        }
        this.f16908u = z6Var;
    }

    public final /* synthetic */ boolean i() {
        return false;
    }

    public final C1981z6 j() {
        return this.f16908u;
    }
}
