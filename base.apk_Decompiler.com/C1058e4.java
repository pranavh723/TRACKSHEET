package com.google.android.gms.internal.ads;

import v.C2717e;

/* renamed from: com.google.android.gms.internal.ads.e4  reason: case insensitive filesystem */
public final class C1058e4 extends C1942yB {
    private static final C1058e4 zza;
    private static volatile VB zzb;
    private int zzc;
    private String zzd = "";
    private long zze;
    private String zzf = "";
    private String zzg = "";
    private String zzh = "";
    private long zzi;
    private long zzj;
    private String zzk = "";
    private long zzl;
    private String zzm = "";
    private String zzn = "";
    private FB zzo = ZB.f13050v;
    private int zzp;

    static {
        C1058e4 e4Var = new C1058e4();
        zza = e4Var;
        C1942yB.k(C1058e4.class, e4Var);
    }

    public static /* synthetic */ void A(C1058e4 e4Var, String str) {
        e4Var.zzc |= 8;
        e4Var.zzg = str;
    }

    public static /* synthetic */ void B(C1058e4 e4Var, long j) {
        e4Var.zzc |= 2;
        e4Var.zze = j;
    }

    public static /* synthetic */ void C(C1058e4 e4Var, String str) {
        str.getClass();
        e4Var.zzc |= 4;
        e4Var.zzf = str;
    }

    public static /* synthetic */ void D(C1058e4 e4Var, int i6) {
        e4Var.zzp = i6 - 1;
        e4Var.zzc |= 2048;
    }

    public static C0880a4 w() {
        return (C0880a4) zza.g();
    }

    public static /* synthetic */ void x(C1058e4 e4Var, String str) {
        str.getClass();
        e4Var.zzc |= 1;
        e4Var.zzd = str;
    }

    public static /* synthetic */ void y(C1058e4 e4Var, String str) {
        e4Var.zzc |= 16;
        e4Var.zzh = str;
    }

    public static /* synthetic */ void z(C1058e4 e4Var, String str) {
        e4Var.zzc |= 1024;
        e4Var.zzn = str;
    }

    /* JADX WARNING: type inference failed for: r0v12, types: [java.lang.Object, com.google.android.gms.internal.ads.VB] */
    public final Object s(int i6, C1942yB yBVar) {
        VB vb;
        int d6 = C2717e.d(i6);
        if (d6 == 0) {
            return (byte) 1;
        }
        if (d6 == 2) {
            return new C0888aC(zza, "\u0004\r\u0000\u0001\u0001\r\r\u0000\u0001\u0000\u0001ဈ\u0000\u0002ဂ\u0001\u0003ဈ\u0002\u0004ဈ\u0003\u0005ဈ\u0004\u0006ဂ\u0005\u0007ဂ\u0006\bဈ\u0007\tဂ\b\nဈ\t\u000bဈ\n\f\u001b\r᠌\u000b", new Object[]{"zzc", "zzd", "zze", "zzf", "zzg", "zzh", "zzi", "zzj", "zzk", "zzl", "zzm", "zzn", "zzo", C0969c4.class, "zzp", Z3.f13016c});
        } else if (d6 == 3) {
            return new C1058e4();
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
                synchronized (C1058e4.class) {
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
