package com.google.android.gms.internal.ads;

import v.C2717e;

/* renamed from: com.google.android.gms.internal.ads.vC  reason: case insensitive filesystem */
public final class C1811vC extends C1942yB {
    private static final C1811vC zza;
    private static volatile VB zzb;
    private int zzc;
    private int zzd;
    private boolean zze;
    private String zzf = "";
    private FB zzg;
    private int zzh;
    private boolean zzi;
    private boolean zzj;
    private boolean zzk;
    private String zzl;
    private int zzm;
    private int zzn;
    private int zzo;
    private boolean zzp;
    private FB zzu;
    private boolean zzv;
    private long zzw;
    private CB zzx;
    private boolean zzy;
    private CB zzz;

    static {
        C1811vC vCVar = new C1811vC();
        zza = vCVar;
        C1942yB.k(C1811vC.class, vCVar);
    }

    public C1811vC() {
        ZB zb = ZB.f13050v;
        this.zzg = zb;
        this.zzl = "";
        this.zzu = zb;
        C1986zB zBVar = C1986zB.f17992v;
        this.zzx = zBVar;
        this.zzz = zBVar;
    }

    /* JADX WARNING: type inference failed for: r0v12, types: [java.lang.Object, com.google.android.gms.internal.ads.VB] */
    public final Object s(int i6, C1942yB yBVar) {
        VB vb;
        int d6 = C2717e.d(i6);
        if (d6 == 0) {
            return (byte) 1;
        }
        if (d6 == 2) {
            return new C0888aC(zza, "\u0001\u0013\u0000\u0001\u0001\u0013\u0013\u0000\u0004\u0000\u0001᠌\u0000\u0002ဇ\u0001\u0003ဈ\u0002\u0004\u001a\u0005᠌\u0003\u0006ဇ\u0004\u0007ဇ\u0005\bဇ\u0006\tဈ\u0007\nင\b\u000bင\t\fင\n\rဇ\u000b\u000e\u001b\u000fဇ\f\u0010ဂ\r\u0011ࠬ\u0012ဇ\u000e\u0013ࠬ", new Object[]{"zzc", "zzd", Z3.f13011A, "zze", "zzf", "zzg", "zzh", Z3.f13037y, "zzi", "zzj", "zzk", "zzl", "zzm", "zzn", "zzo", "zzp", "zzu", C1767uC.class, "zzv", "zzw", "zzx", Z3.f13035w, "zzy", "zzz", Z3.f13038z});
        } else if (d6 == 3) {
            return new C1811vC();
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
                synchronized (C1811vC.class) {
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
