package com.google.android.gms.internal.ads;

import v.C2717e;

/* renamed from: com.google.android.gms.internal.ads.dD  reason: case insensitive filesystem */
public final class C1023dD extends C1942yB {
    private static final C1023dD zza;
    private static volatile VB zzb;
    private int zzc;
    private String zzd = "";
    private String zze = "";
    private int zzf = 4;
    private FB zzg;
    private String zzh;
    private String zzi;
    private boolean zzj;
    private double zzk;
    private FB zzl;
    private int zzm;
    private boolean zzn;
    private boolean zzo;
    private boolean zzp;
    private boolean zzu;

    static {
        C1023dD dDVar = new C1023dD();
        zza = dDVar;
        C1942yB.k(C1023dD.class, dDVar);
    }

    public C1023dD() {
        ZB zb = ZB.f13050v;
        this.zzg = zb;
        this.zzh = "";
        this.zzi = "";
        this.zzl = zb;
    }

    /* JADX WARNING: type inference failed for: r0v12, types: [java.lang.Object, com.google.android.gms.internal.ads.VB] */
    public final Object s(int i6, C1942yB yBVar) {
        VB vb;
        int d6 = C2717e.d(i6);
        if (d6 == 0) {
            return (byte) 1;
        }
        if (d6 == 2) {
            return new C0888aC(zza, "\u0001\u000e\u0000\u0001\u0001\u000e\u000e\u0000\u0002\u0000\u0001ဈ\u0000\u0002᠌\u0002\u0003\u001a\u0004ဈ\u0003\u0005ဈ\u0004\u0006ဇ\u0005\u0007က\u0006\b\u001b\tဈ\u0001\n᠌\u0007\u000bဇ\b\fဇ\t\rဇ\n\u000eဇ\u000b", new Object[]{"zzc", "zzd", "zzf", LC.f10661k, "zzg", "zzh", "zzi", "zzj", "zzk", "zzl", C0978cD.class, "zze", "zzm", LC.j, "zzn", "zzo", "zzp", "zzu"});
        } else if (d6 == 3) {
            return new C1023dD();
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
                synchronized (C1023dD.class) {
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
}
