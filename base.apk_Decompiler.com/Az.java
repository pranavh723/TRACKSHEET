package com.google.android.gms.internal.ads;

import v.C2717e;

public final class Az extends C1942yB {
    private static final Az zza;
    private static volatile VB zzb;
    /* access modifiers changed from: private */
    public int zzc;

    /* JADX WARNING: type inference failed for: r0v0, types: [com.google.android.gms.internal.ads.yB, com.google.android.gms.internal.ads.Az] */
    static {
        ? yBVar = new C1942yB();
        zza = yBVar;
        C1942yB.k(Az.class, yBVar);
    }

    public static C2017zz x() {
        return (C2017zz) zza.g();
    }

    public static Az y() {
        return zza;
    }

    /* JADX WARNING: type inference failed for: r3v14, types: [java.lang.Object, com.google.android.gms.internal.ads.VB] */
    public final Object s(int i6, C1942yB yBVar) {
        VB vb;
        int d6 = C2717e.d(i6);
        if (d6 == 0) {
            return (byte) 1;
        }
        if (d6 == 2) {
            return new C0888aC(zza, "\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0000\u0000\u0001\u000b", new Object[]{"zzc"});
        } else if (d6 == 3) {
            return new C1942yB();
        } else {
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
                synchronized (Az.class) {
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

    public final int w() {
        return this.zzc;
    }
}
