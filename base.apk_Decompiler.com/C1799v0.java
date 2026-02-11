package com.google.android.gms.internal.ads;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;

/* renamed from: com.google.android.gms.internal.ads.v0  reason: case insensitive filesystem */
public final class C1799v0 extends C1416mC {

    /* renamed from: t  reason: collision with root package name */
    public long f17122t;

    /* renamed from: u  reason: collision with root package name */
    public long[] f17123u;

    /* renamed from: v  reason: collision with root package name */
    public long[] f17124v;

    public static Serializable m1(int i6, C1128fn fnVar) {
        if (i6 == 0) {
            return Double.valueOf(Double.longBitsToDouble(fnVar.C()));
        }
        boolean z3 = true;
        if (i6 == 1) {
            if (fnVar.v() != 1) {
                z3 = false;
            }
            return Boolean.valueOf(z3);
        } else if (i6 == 2) {
            return n1(fnVar);
        } else {
            if (i6 == 3) {
                HashMap hashMap = new HashMap();
                while (true) {
                    String n12 = n1(fnVar);
                    int v6 = fnVar.v();
                    if (v6 == 9) {
                        return hashMap;
                    }
                    Serializable m1 = m1(v6, fnVar);
                    if (m1 != null) {
                        hashMap.put(n12, m1);
                    }
                }
            } else if (i6 == 8) {
                return o1(fnVar);
            } else {
                if (i6 == 10) {
                    int y2 = fnVar.y();
                    ArrayList arrayList = new ArrayList(y2);
                    for (int i7 = 0; i7 < y2; i7++) {
                        Serializable m12 = m1(fnVar.v(), fnVar);
                        if (m12 != null) {
                            arrayList.add(m12);
                        }
                    }
                    return arrayList;
                } else if (i6 != 11) {
                    return null;
                } else {
                    Date date = new Date((long) Double.longBitsToDouble(fnVar.C()));
                    fnVar.k(2);
                    return date;
                }
            }
        }
    }

    public static String n1(C1128fn fnVar) {
        int z3 = fnVar.z();
        int i6 = fnVar.f14190b;
        fnVar.k(z3);
        return new String(fnVar.f14189a, i6, z3);
    }

    public static HashMap o1(C1128fn fnVar) {
        int y2 = fnVar.y();
        HashMap hashMap = new HashMap(y2);
        for (int i6 = 0; i6 < y2; i6++) {
            String n12 = n1(fnVar);
            Serializable m1 = m1(fnVar.v(), fnVar);
            if (m1 != null) {
                hashMap.put(n12, m1);
            }
        }
        return hashMap;
    }
}
