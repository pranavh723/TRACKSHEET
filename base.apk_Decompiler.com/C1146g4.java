package com.google.android.gms.internal.ads;

import v.C2717e;

/* renamed from: com.google.android.gms.internal.ads.g4  reason: case insensitive filesystem */
public final class C1146g4 extends C1942yB {
    public static final /* synthetic */ int zza = 0;
    private static final C1146g4 zzb;
    private static volatile VB zzc;
    private int zzd;
    private long zze = 100;
    private boolean zzf;
    private boolean zzg;
    private long zzh = 300;
    private long zzi = 1000;

    static {
        C1146g4 g4Var = new C1146g4();
        zzb = g4Var;
        C1942yB.k(C1146g4.class, g4Var);
    }

    /* JADX WARNING: type inference failed for: r7v13, types: [java.lang.Object, com.google.android.gms.internal.ads.VB] */
    public final Object s(int i6, C1942yB yBVar) {
        VB vb;
        int d6 = C2717e.d(i6);
        if (d6 == 0) {
            return (byte) 1;
        }
        if (d6 == 2) {
            return new C0888aC(zzb, "\u0004\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0000\u0000\u0001ဂ\u0000\u0002ဇ\u0001\u0003ဇ\u0002\u0004ဂ\u0003\u0005ဂ\u0004", new Object[]{"zzd", "zze", "zzf", "zzg", "zzh", "zzi"});
        } else if (d6 == 3) {
            return new C1146g4();
        } else {
            if (d6 == 4) {
                return new C1854wB(zzb);
            }
            if (d6 == 5) {
                return zzb;
            }
            if (d6 == 6) {
                VB vb2 = zzc;
                if (vb2 != null) {
                    return vb2;
                }
                synchronized (C1146g4.class) {
                    try {
                        VB vb3 = zzc;
                        vb = vb3;
                        if (vb3 == null) {
                            ? obj = new Object();
                            zzc = obj;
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
}
