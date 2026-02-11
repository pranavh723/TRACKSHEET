package com.google.android.gms.internal.ads;

import M1.C0165t0;
import java.util.Comparator;
import java.util.HashMap;

/* renamed from: com.google.android.gms.internal.ads.bs  reason: case insensitive filesystem */
public final class C0957bs implements Comparator {

    /* renamed from: r  reason: collision with root package name */
    public final /* synthetic */ int f13570r;

    /* renamed from: s  reason: collision with root package name */
    public final /* synthetic */ Object f13571s;

    public /* synthetic */ C0957bs(int i6, Object obj) {
        this.f13570r = i6;
        this.f13571s = obj;
    }

    public final int compare(Object obj, Object obj2) {
        double d6;
        Object obj3 = this.f13571s;
        switch (this.f13570r) {
            case 0:
                Zr zr = (Zr) obj;
                Zr zr2 = (Zr) obj2;
                Tr tr = (Tr) obj3;
                C0165t0 d7 = tr.d(zr2.f13105a);
                double d8 = 0.0d;
                if (!(d7 instanceof C1647rh)) {
                    d6 = 0.0d;
                } else {
                    d6 = ((C1647rh) d7).f16263A;
                }
                C0165t0 d9 = tr.d(zr.f13105a);
                if (d9 instanceof C1647rh) {
                    d8 = ((C1647rh) d9).f16263A;
                }
                int compare = Double.compare(d6, d8);
                if (compare == 0) {
                    return Long.compare(zr.f13106b, zr2.f13106b);
                }
                return compare;
            default:
                HashMap hashMap = CF.f9109a;
                BF bf = (BF) obj3;
                return bf.k(obj2) - bf.k(obj);
        }
    }
}
