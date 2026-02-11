package com.google.android.gms.internal.ads;

import v.C2717e;

/* renamed from: com.google.android.gms.internal.ads.jA  reason: case insensitive filesystem */
public final class C1282jA extends C1942yB {
    private static final C1282jA zza;
    private static volatile VB zzb;
    /* access modifiers changed from: private */
    public int zzc;
    /* access modifiers changed from: private */
    public int zzd;

    /* JADX WARNING: type inference failed for: r0v0, types: [com.google.android.gms.internal.ads.jA, com.google.android.gms.internal.ads.yB] */
    static {
        ? yBVar = new C1942yB();
        zza = yBVar;
        C1942yB.k(C1282jA.class, yBVar);
    }

    public static C1240iA y() {
        return (C1240iA) zza.g();
    }

    public static C1282jA z() {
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
            return new C0888aC(zza, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001\f\u0002\u000b", new Object[]{"zzc", "zzd"});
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
                synchronized (C1282jA.class) {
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
        return this.zzd;
    }

    public final C1020dA x() {
        int i6 = this.zzc;
        C1020dA dAVar = i6 != 0 ? i6 != 1 ? i6 != 2 ? i6 != 3 ? i6 != 4 ? i6 != 5 ? null : C1020dA.SHA224 : C1020dA.SHA512 : C1020dA.SHA256 : C1020dA.SHA384 : C1020dA.SHA1 : C1020dA.UNKNOWN_HASH;
        return dAVar == null ? C1020dA.UNRECOGNIZED : dAVar;
    }
}
