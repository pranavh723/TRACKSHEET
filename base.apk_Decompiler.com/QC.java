package com.google.android.gms.internal.ads;

import v.C2717e;

public final class QC extends C1942yB {
    private static final QC zza;
    private static volatile VB zzb;
    private int zzc;
    private int zzd;
    private String zze = "";
    private C1283jB zzf;
    private C1283jB zzg;

    static {
        QC qc = new QC();
        zza = qc;
        C1942yB.k(QC.class, qc);
    }

    public QC() {
        C1197hB hBVar = C1283jB.f14671s;
        this.zzf = hBVar;
        this.zzg = hBVar;
    }

    public static PC w() {
        return (PC) zza.g();
    }

    public static /* synthetic */ void x(QC qc, C1283jB jBVar) {
        jBVar.getClass();
        qc.zzc |= 4;
        qc.zzf = jBVar;
    }

    public static /* synthetic */ void y(QC qc) {
        qc.zzc |= 2;
        qc.zze = "image/png";
    }

    public static /* synthetic */ void z(QC qc) {
        qc.zzd = 1;
        qc.zzc = 1 | qc.zzc;
    }

    /* JADX WARNING: type inference failed for: r7v13, types: [java.lang.Object, com.google.android.gms.internal.ads.VB] */
    public final Object s(int i6, C1942yB yBVar) {
        VB vb;
        int d6 = C2717e.d(i6);
        if (d6 == 0) {
            return (byte) 1;
        }
        if (d6 == 2) {
            return new C0888aC(zza, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001᠌\u0000\u0002ဈ\u0001\u0003ည\u0002\u0004ည\u0003", new Object[]{"zzc", "zzd", LC.f10655d, "zze", "zzf", "zzg"});
        } else if (d6 == 3) {
            return new QC();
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
                synchronized (QC.class) {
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
