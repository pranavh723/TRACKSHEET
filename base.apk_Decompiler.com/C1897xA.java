package com.google.android.gms.internal.ads;

import v.C2717e;

/* renamed from: com.google.android.gms.internal.ads.xA  reason: case insensitive filesystem */
public final class C1897xA extends C1942yB {
    private static final C1897xA zza;
    private static volatile VB zzb;
    /* access modifiers changed from: private */
    public int zzc;
    private FB zzd = ZB.f13050v;

    static {
        C1897xA xAVar = new C1897xA();
        zza = xAVar;
        C1942yB.k(C1897xA.class, xAVar);
    }

    public static C1765uA w() {
        return (C1765uA) zza.g();
    }

    public static void x(C1897xA xAVar, C1853wA wAVar) {
        FB fb = xAVar.zzd;
        if (!((C1021dB) fb).f13856r) {
            int size = fb.size();
            xAVar.zzd = fb.e(size + size);
        }
        xAVar.zzd.add(wAVar);
    }

    /* JADX WARNING: type inference failed for: r3v14, types: [java.lang.Object, com.google.android.gms.internal.ads.VB] */
    public final Object s(int i6, C1942yB yBVar) {
        VB vb;
        int d6 = C2717e.d(i6);
        if (d6 == 0) {
            return (byte) 1;
        }
        if (d6 == 2) {
            return new C0888aC(zza, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0001\u0000\u0001\u000b\u0002\u001b", new Object[]{"zzc", "zzd", C1853wA.class});
        } else if (d6 == 3) {
            return new C1897xA();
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
                synchronized (C1897xA.class) {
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
