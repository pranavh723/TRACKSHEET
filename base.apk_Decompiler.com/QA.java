package com.google.android.gms.internal.ads;

import v.C2717e;

public final class QA extends C1942yB {
    private static final QA zza;
    private static volatile VB zzb;
    private int zzc;
    /* access modifiers changed from: private */
    public C1283jB zzd = C1283jB.f14671s;

    static {
        QA qa = new QA();
        zza = qa;
        C1942yB.k(QA.class, qa);
    }

    public static VB A() {
        return zza.h();
    }

    public static PA x() {
        return (PA) zza.g();
    }

    public static QA y(C1283jB jBVar, C1634rB rBVar) {
        return (QA) C1942yB.o(zza, jBVar, rBVar);
    }

    /* JADX WARNING: type inference failed for: r3v14, types: [java.lang.Object, com.google.android.gms.internal.ads.VB] */
    public final Object s(int i6, C1942yB yBVar) {
        VB vb;
        int d6 = C2717e.d(i6);
        if (d6 == 0) {
            return (byte) 1;
        }
        if (d6 == 2) {
            return new C0888aC(zza, "\u0000\u0002\u0000\u0000\u0001\u0003\u0002\u0000\u0000\u0000\u0001\u000b\u0003\n", new Object[]{"zzc", "zzd"});
        } else if (d6 == 3) {
            return new QA();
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
                synchronized (QA.class) {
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
        return this.zzc;
    }

    public final C1283jB z() {
        return this.zzd;
    }
}
