package com.google.android.gms.internal.ads;

import v.C2717e;

/* renamed from: com.google.android.gms.internal.ads.cA  reason: case insensitive filesystem */
public final class C0975cA extends C1942yB {
    private static final C0975cA zza;
    private static volatile VB zzb;

    /* JADX WARNING: type inference failed for: r0v0, types: [com.google.android.gms.internal.ads.cA, com.google.android.gms.internal.ads.yB] */
    static {
        ? yBVar = new C1942yB();
        zza = yBVar;
        C1942yB.k(C0975cA.class, yBVar);
    }

    public static C0975cA w() {
        return zza;
    }

    public static void x(C1283jB jBVar, C1634rB rBVar) {
        C0975cA cAVar = (C0975cA) C1942yB.o(zza, jBVar, rBVar);
    }

    /* JADX WARNING: type inference failed for: r3v12, types: [java.lang.Object, com.google.android.gms.internal.ads.VB] */
    public final Object s(int i6, C1942yB yBVar) {
        VB vb;
        int d6 = C2717e.d(i6);
        if (d6 == 0) {
            return (byte) 1;
        }
        if (d6 == 2) {
            return new C0888aC(zza, "\u0000\u0000", (Object[]) null);
        }
        if (d6 == 3) {
            return new C1942yB();
        }
        if (d6 == 4) {
            return new C1854wB(zza);
        }
        if (d6 == 5) {
            return zza;
        }
        if (d6 == 6) {
            VB vb2 = zzb;
            if (vb2 != null) {
                return vb2;
            }
            synchronized (C0975cA.class) {
                try {
                    VB vb3 = zzb;
                    vb = vb3;
                    if (vb3 == null) {
                        ? obj = new Object();
                        zzb = obj;
                        vb = obj;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            return vb;
        }
        throw null;
    }
}
