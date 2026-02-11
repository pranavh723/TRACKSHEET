package com.google.android.gms.internal.ads;

import java.util.Objects;

/* renamed from: com.google.android.gms.internal.ads.bE  reason: case insensitive filesystem */
public final class C0935bE {

    /* renamed from: a  reason: collision with root package name */
    public final WF f13422a;

    /* renamed from: b  reason: collision with root package name */
    public final long f13423b;

    /* renamed from: c  reason: collision with root package name */
    public final long f13424c;

    /* renamed from: d  reason: collision with root package name */
    public final long f13425d;

    /* renamed from: e  reason: collision with root package name */
    public final long f13426e;

    /* renamed from: f  reason: collision with root package name */
    public final boolean f13427f;

    /* renamed from: g  reason: collision with root package name */
    public final boolean f13428g;

    /* renamed from: h  reason: collision with root package name */
    public final boolean f13429h;

    public C0935bE(WF wf, long j, long j5, long j6, long j7, boolean z3, boolean z6, boolean z7) {
        boolean z8;
        boolean z9 = false;
        if (!z7 || z3) {
            z8 = true;
        } else {
            z8 = false;
        }
        C7.V(z8);
        C7.V((!z6 || z3) ? true : z9);
        this.f13422a = wf;
        this.f13423b = j;
        this.f13424c = j5;
        this.f13425d = j6;
        this.f13426e = j7;
        this.f13427f = z3;
        this.f13428g = z6;
        this.f13429h = z7;
    }

    public final C0935bE a(long j) {
        if (j == this.f13424c) {
            return this;
        }
        return new C0935bE(this.f13422a, this.f13423b, j, this.f13425d, this.f13426e, this.f13427f, this.f13428g, this.f13429h);
    }

    public final C0935bE b(long j) {
        if (j == this.f13423b) {
            return this;
        }
        return new C0935bE(this.f13422a, j, this.f13424c, this.f13425d, this.f13426e, this.f13427f, this.f13428g, this.f13429h);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && C0935bE.class == obj.getClass()) {
            C0935bE bEVar = (C0935bE) obj;
            if (this.f13423b == bEVar.f13423b && this.f13424c == bEVar.f13424c && this.f13425d == bEVar.f13425d && this.f13426e == bEVar.f13426e && this.f13427f == bEVar.f13427f && this.f13428g == bEVar.f13428g && this.f13429h == bEVar.f13429h) {
                int i6 = So.f11890a;
                if (Objects.equals(this.f13422a, bEVar.f13422a)) {
                    return true;
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((((((((((((((this.f13422a.hashCode() + 527) * 31) + ((int) this.f13423b)) * 31) + ((int) this.f13424c)) * 31) + ((int) this.f13425d)) * 31) + ((int) this.f13426e)) * 29791) + (this.f13427f ? 1 : 0)) * 31) + (this.f13428g ? 1 : 0)) * 31) + (this.f13429h ? 1 : 0);
    }
}
