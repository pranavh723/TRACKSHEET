package com.google.android.gms.internal.ads;

import C3.b;

public final class LE {

    /* renamed from: d  reason: collision with root package name */
    public static final LE f10665d = new Object().a();

    /* renamed from: a  reason: collision with root package name */
    public final boolean f10666a;

    /* renamed from: b  reason: collision with root package name */
    public final boolean f10667b;

    /* renamed from: c  reason: collision with root package name */
    public final boolean f10668c;

    public /* synthetic */ LE(b bVar) {
        this.f10666a = bVar.f1667a;
        this.f10667b = bVar.f1668b;
        this.f10668c = bVar.f1669c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || LE.class != obj.getClass()) {
            return false;
        }
        LE le = (LE) obj;
        if (this.f10666a == le.f10666a && this.f10667b == le.f10667b && this.f10668c == le.f10668c) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        boolean z3 = this.f10667b;
        return (z3 ? 1 : 0) + z3 + ((this.f10666a ? 1 : 0) << true) + (this.f10668c ? 1 : 0);
    }
}
