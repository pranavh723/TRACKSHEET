package com.google.android.gms.internal.ads;

import java.util.Arrays;

/* renamed from: com.google.android.gms.internal.ads.vE  reason: case insensitive filesystem */
public final class C1813vE {

    /* renamed from: a  reason: collision with root package name */
    public final long f17189a;

    /* renamed from: b  reason: collision with root package name */
    public final C1597qa f17190b;

    /* renamed from: c  reason: collision with root package name */
    public final int f17191c;

    /* renamed from: d  reason: collision with root package name */
    public final WF f17192d;

    /* renamed from: e  reason: collision with root package name */
    public final long f17193e;

    /* renamed from: f  reason: collision with root package name */
    public final C1597qa f17194f;

    /* renamed from: g  reason: collision with root package name */
    public final int f17195g;

    /* renamed from: h  reason: collision with root package name */
    public final WF f17196h;

    /* renamed from: i  reason: collision with root package name */
    public final long f17197i;
    public final long j;

    public C1813vE(long j5, C1597qa qaVar, int i6, WF wf, long j6, C1597qa qaVar2, int i7, WF wf2, long j7, long j8) {
        this.f17189a = j5;
        this.f17190b = qaVar;
        this.f17191c = i6;
        this.f17192d = wf;
        this.f17193e = j6;
        this.f17194f = qaVar2;
        this.f17195g = i7;
        this.f17196h = wf2;
        this.f17197i = j7;
        this.j = j8;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && C1813vE.class == obj.getClass()) {
            C1813vE vEVar = (C1813vE) obj;
            if (this.f17189a == vEVar.f17189a && this.f17191c == vEVar.f17191c && this.f17193e == vEVar.f17193e && this.f17195g == vEVar.f17195g && this.f17197i == vEVar.f17197i && this.j == vEVar.j && J7.r(this.f17190b, vEVar.f17190b) && J7.r(this.f17192d, vEVar.f17192d) && J7.r(this.f17194f, vEVar.f17194f) && J7.r(this.f17196h, vEVar.f17196h)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Long.valueOf(this.f17189a), this.f17190b, Integer.valueOf(this.f17191c), this.f17192d, Long.valueOf(this.f17193e), this.f17194f, Integer.valueOf(this.f17195g), this.f17196h, Long.valueOf(this.f17197i), Long.valueOf(this.j)});
    }
}
