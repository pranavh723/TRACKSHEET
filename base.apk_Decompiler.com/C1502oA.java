package com.google.android.gms.internal.ads;

import v.C2717e;

/* renamed from: com.google.android.gms.internal.ads.oA  reason: case insensitive filesystem */
public final class C1502oA extends C1942yB {
    private static final C1502oA zza;
    private static volatile VB zzb;
    private String zzc = "";
    private C1283jB zzd = C1283jB.f14671s;
    /* access modifiers changed from: private */
    public int zze;

    static {
        C1502oA oAVar = new C1502oA();
        zza = oAVar;
        C1942yB.k(C1502oA.class, oAVar);
    }

    public static /* synthetic */ void D(C1502oA oAVar, String str) {
        str.getClass();
        oAVar.zzc = str;
    }

    public static /* synthetic */ void E(C1502oA oAVar, C1283jB jBVar) {
        jBVar.getClass();
        oAVar.zzd = jBVar;
    }

    public static C1458nA w() {
        return (C1458nA) zza.g();
    }

    public static C1502oA x() {
        return zza;
    }

    public static C1502oA y(byte[] bArr, C1634rB rBVar) {
        C1942yB u6 = C1942yB.u(zza, bArr, bArr.length, rBVar);
        C1942yB.t(u6);
        return (C1502oA) u6;
    }

    public final C1283jB A() {
        return this.zzd;
    }

    public final String B() {
        return this.zzc;
    }

    /* JADX WARNING: type inference failed for: r3v14, types: [java.lang.Object, com.google.android.gms.internal.ads.VB] */
    public final Object s(int i6, C1942yB yBVar) {
        VB vb;
        int d6 = C2717e.d(i6);
        if (d6 == 0) {
            return (byte) 1;
        }
        if (d6 == 2) {
            return new C0888aC(zza, "\u0000\u0003\u0000\u0000\u0001\u0003\u0003\u0000\u0000\u0000\u0001Ȉ\u0002\n\u0003\f", new Object[]{"zzc", "zzd", "zze"});
        } else if (d6 == 3) {
            return new C1502oA();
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
                synchronized (C1502oA.class) {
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

    public final HA z() {
        HA b6 = HA.b(this.zze);
        return b6 == null ? HA.UNRECOGNIZED : b6;
    }
}
