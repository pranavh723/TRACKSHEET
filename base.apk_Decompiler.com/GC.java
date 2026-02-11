package com.google.android.gms.internal.ads;

import v.C2717e;

public final class GC extends C1942yB {
    private static final GC zza;
    private static volatile VB zzb;
    private int zzc;
    private FC zzd;
    private FB zze = ZB.f13050v;
    private C1283jB zzf;
    private C1283jB zzg;
    private int zzh;
    private byte zzi = 2;

    static {
        GC gc = new GC();
        zza = gc;
        C1942yB.k(GC.class, gc);
    }

    public GC() {
        C1197hB hBVar = C1283jB.f14671s;
        this.zzf = hBVar;
        this.zzg = hBVar;
    }

    public static EC w() {
        return (EC) zza.g();
    }

    public static void x(GC gc, DC dc) {
        FB fb = gc.zze;
        if (!((C1021dB) fb).f13856r) {
            int size = fb.size();
            gc.zze = fb.e(size + size);
        }
        gc.zze.add(dc);
    }

    /* JADX WARNING: type inference failed for: r8v15, types: [java.lang.Object, com.google.android.gms.internal.ads.VB] */
    public final Object s(int i6, C1942yB yBVar) {
        byte b6;
        VB vb;
        switch (C2717e.d(i6)) {
            case 0:
                return Byte.valueOf(this.zzi);
            case 1:
                if (yBVar == null) {
                    b6 = 0;
                } else {
                    b6 = 1;
                }
                this.zzi = b6;
                return null;
            case 2:
                return new C0888aC(zza, "\u0001\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0001\u0001\u0001ဉ\u0000\u0002Л\u0003ည\u0001\u0004ည\u0002\u0005င\u0003", new Object[]{"zzc", "zzd", "zze", DC.class, "zzf", "zzg", "zzh"});
            case 3:
                return new GC();
            case 4:
                return new C1854wB(zza);
            case 5:
                return zza;
            case 6:
                VB vb2 = zzb;
                if (vb2 != null) {
                    return vb2;
                }
                synchronized (GC.class) {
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
