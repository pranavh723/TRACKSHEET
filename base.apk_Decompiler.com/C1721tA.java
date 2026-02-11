package com.google.android.gms.internal.ads;

import java.io.ByteArrayInputStream;
import v.C2717e;

/* renamed from: com.google.android.gms.internal.ads.tA  reason: case insensitive filesystem */
public final class C1721tA extends C1942yB {
    private static final C1721tA zza;
    private static volatile VB zzb;
    /* access modifiers changed from: private */
    public int zzc;
    private FB zzd = ZB.f13050v;

    static {
        C1721tA tAVar = new C1721tA();
        zza = tAVar;
        C1942yB.k(C1721tA.class, tAVar);
    }

    public static C1721tA A(ByteArrayInputStream byteArrayInputStream, C1634rB rBVar) {
        C1942yB p6 = C1942yB.p(zza, new C1459nB(byteArrayInputStream), rBVar);
        C1942yB.t(p6);
        return (C1721tA) p6;
    }

    public static void C(C1721tA tAVar, C1677sA sAVar) {
        FB fb = tAVar.zzd;
        if (!((C1021dB) fb).f13856r) {
            int size = fb.size();
            tAVar.zzd = fb.e(size + size);
        }
        tAVar.zzd.add(sAVar);
    }

    public static C1590qA y() {
        return (C1590qA) zza.g();
    }

    public final FB B() {
        return this.zzd;
    }

    /* JADX WARNING: type inference failed for: r3v14, types: [java.lang.Object, com.google.android.gms.internal.ads.VB] */
    public final Object s(int i6, C1942yB yBVar) {
        VB vb;
        int d6 = C2717e.d(i6);
        if (d6 == 0) {
            return (byte) 1;
        }
        if (d6 == 2) {
            return new C0888aC(zza, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0001\u0000\u0001\u000b\u0002\u001b", new Object[]{"zzc", "zzd", C1677sA.class});
        } else if (d6 == 3) {
            return new C1721tA();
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
                synchronized (C1721tA.class) {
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
        return this.zzd.size();
    }

    public final int x() {
        return this.zzc;
    }

    public final C1677sA z(int i6) {
        return (C1677sA) this.zzd.get(i6);
    }
}
