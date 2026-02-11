package com.google.android.gms.internal.ads;

import v.C2717e;

public final class SC extends C1942yB {
    private static final SC zza;
    private static volatile VB zzb;
    private int zzc;
    private int zzd;
    private String zze = "";
    private GC zzf;
    private IC zzg;
    private int zzh;
    private CB zzi = C1986zB.f17992v;
    private String zzj = "";
    private int zzk;
    private FB zzl = ZB.f13050v;
    private byte zzm = 2;

    static {
        SC sc = new SC();
        zza = sc;
        C1942yB.k(SC.class, sc);
    }

    public static /* synthetic */ void A(SC sc, int i6) {
        sc.zzc |= 1;
        sc.zzd = i6;
    }

    public static /* synthetic */ void B(SC sc, GC gc) {
        sc.zzf = gc;
        sc.zzc |= 4;
    }

    public static /* synthetic */ void C(SC sc, String str) {
        str.getClass();
        sc.zzc |= 2;
        sc.zze = str;
    }

    public static /* synthetic */ void D(SC sc, int i6) {
        sc.zzk = i6 - 1;
        sc.zzc |= 64;
    }

    public static RC x() {
        return (RC) zza.g();
    }

    public static void z(SC sc, String str) {
        str.getClass();
        FB fb = sc.zzl;
        if (!((C1021dB) fb).f13856r) {
            int size = fb.size();
            sc.zzl = fb.e(size + size);
        }
        sc.zzl.add(str);
    }

    /* JADX WARNING: type inference failed for: r12v15, types: [java.lang.Object, com.google.android.gms.internal.ads.VB] */
    public final Object s(int i6, C1942yB yBVar) {
        byte b6;
        VB vb;
        switch (C2717e.d(i6)) {
            case 0:
                return Byte.valueOf(this.zzm);
            case 1:
                if (yBVar == null) {
                    b6 = 0;
                } else {
                    b6 = 1;
                }
                this.zzm = b6;
                return null;
            case 2:
                return new C0888aC(zza, "\u0001\t\u0000\u0001\u0001\t\t\u0000\u0002\u0003\u0001ᔄ\u0000\u0002ဈ\u0001\u0003ᐉ\u0002\u0004ᐉ\u0003\u0005င\u0004\u0006\u0016\u0007ဈ\u0005\b᠌\u0006\t\u001a", new Object[]{"zzc", "zzd", "zze", "zzf", "zzg", "zzh", "zzi", "zzj", "zzk", LC.f10657f, "zzl"});
            case 3:
                return new SC();
            case 4:
                return new C1854wB(zza);
            case 5:
                return zza;
            case 6:
                VB vb2 = zzb;
                if (vb2 != null) {
                    return vb2;
                }
                synchronized (SC.class) {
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

    public final int w() {
        return this.zzl.size();
    }

    public final String y() {
        return this.zze;
    }
}
