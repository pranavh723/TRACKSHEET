package com.google.android.gms.internal.ads;

import v.C2717e;

public final class Jz extends C1942yB {
    private static final Jz zza;
    private static volatile VB zzb;
    private int zzc;
    private Lz zzd;
    /* access modifiers changed from: private */
    public int zze;

    /* JADX WARNING: type inference failed for: r0v0, types: [com.google.android.gms.internal.ads.Jz, com.google.android.gms.internal.ads.yB] */
    static {
        ? yBVar = new C1942yB();
        zza = yBVar;
        C1942yB.k(Jz.class, yBVar);
    }

    public static /* synthetic */ void B(Jz jz, Lz lz) {
        jz.zzd = lz;
        jz.zzc |= 1;
    }

    public static Iz x() {
        return (Iz) zza.g();
    }

    public static Jz y() {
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
            return new C0888aC(zza, "\u0000\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဉ\u0000\u0002\u000b", new Object[]{"zzc", "zzd", "zze"});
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
                synchronized (Jz.class) {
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
        return this.zze;
    }

    public final Lz z() {
        Lz lz = this.zzd;
        if (lz == null) {
            return Lz.y();
        }
        return lz;
    }
}
