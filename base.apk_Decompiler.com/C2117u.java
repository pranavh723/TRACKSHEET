package com.google.android.gms.internal.measurement;

import java.util.Arrays;
import java.util.Comparator;
import x3.u0;

/* renamed from: com.google.android.gms.internal.measurement.u  reason: case insensitive filesystem */
public final class C2117u implements Comparator {

    /* renamed from: r  reason: collision with root package name */
    public final /* synthetic */ C2053h f18543r;

    /* renamed from: s  reason: collision with root package name */
    public final /* synthetic */ D0 f18544s;

    public C2117u(C2053h hVar, D0 d02) {
        this.f18543r = hVar;
        this.f18544s = d02;
    }

    public final /* bridge */ /* synthetic */ int compare(Object obj, Object obj2) {
        C2083n nVar = (C2083n) obj;
        C2083n nVar2 = (C2083n) obj2;
        if (nVar instanceof r) {
            if (!(nVar2 instanceof r)) {
                return 1;
            }
            return 0;
        } else if (nVar2 instanceof r) {
            return -1;
        } else {
            C2053h hVar = this.f18543r;
            if (hVar == null) {
                return nVar.j().compareTo(nVar2.j());
            }
            return (int) u0.M(hVar.a(this.f18544s, Arrays.asList(new C2083n[]{nVar, nVar2})).h().doubleValue());
        }
    }
}
