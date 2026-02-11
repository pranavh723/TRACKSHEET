package com.google.android.gms.internal.ads;

import v.C2717e;

public final class DC extends C1942yB {
    private static final DC zza;
    private static volatile VB zzb;
    private int zzc;
    private C1283jB zzd;
    private C1283jB zze;
    private byte zzf = 2;

    static {
        DC dc = new DC();
        zza = dc;
        C1942yB.k(DC.class, dc);
    }

    public DC() {
        C1197hB hBVar = C1283jB.f14671s;
        this.zzd = hBVar;
        this.zze = hBVar;
    }

    public static CC w() {
        return (CC) zza.g();
    }

    public static /* synthetic */ void x(DC dc, C1197hB hBVar) {
        dc.zzc |= 1;
        dc.zzd = hBVar;
    }

    public static /* synthetic */ void y(DC dc, C1197hB hBVar) {
        dc.zzc |= 2;
        dc.zze = hBVar;
    }

    /* JADX WARNING: type inference failed for: r3v16, types: [java.lang.Object, com.google.android.gms.internal.ads.VB] */
    public final Object s(int i6, C1942yB yBVar) {
        byte b6;
        VB vb;
        switch (C2717e.d(i6)) {
            case 0:
                return Byte.valueOf(this.zzf);
            case 1:
                if (yBVar == null) {
                    b6 = 0;
                } else {
                    b6 = 1;
                }
                this.zzf = b6;
                return null;
            case 2:
                return new C0888aC(zza, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0001\u0001ᔊ\u0000\u0002ည\u0001", new Object[]{"zzc", "zzd", "zze"});
            case 3:
                return new DC();
            case 4:
                return new C1854wB(zza);
            case 5:
                return zza;
            case 6:
                VB vb2 = zzb;
                if (vb2 != null) {
                    return vb2;
                }
                synchronized (DC.class) {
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
            default:
                throw null;
        }
    }
}
