package com.google.android.gms.internal.ads;

import v.C2717e;

/* renamed from: com.google.android.gms.internal.ads.sA  reason: case insensitive filesystem */
public final class C1677sA extends C1942yB {
    private static final C1677sA zza;
    private static volatile VB zzb;
    private int zzc;
    private C1414mA zzd;
    private int zze;
    /* access modifiers changed from: private */
    public int zzf;
    /* access modifiers changed from: private */
    public int zzg;

    /* JADX WARNING: type inference failed for: r0v0, types: [com.google.android.gms.internal.ads.sA, com.google.android.gms.internal.ads.yB] */
    static {
        ? yBVar = new C1942yB();
        zza = yBVar;
        C1942yB.k(C1677sA.class, yBVar);
    }

    public static /* synthetic */ void A(C1677sA sAVar, C1414mA mAVar) {
        sAVar.zzd = mAVar;
        sAVar.zzc |= 1;
    }

    public static void F(C1677sA sAVar, int i6) {
        if (i6 != 1) {
            sAVar.zze = i6 - 2;
            return;
        }
        throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
    }

    public static C1633rA y() {
        return (C1633rA) zza.g();
    }

    public final boolean D() {
        return (this.zzc & 1) != 0;
    }

    public final int E() {
        int i6 = this.zze;
        int i7 = 2;
        if (i6 != 0) {
            i7 = i6 != 1 ? i6 != 2 ? i6 != 3 ? 0 : 5 : 4 : 3;
        }
        if (i7 == 0) {
            return 1;
        }
        return i7;
    }

    /* JADX WARNING: type inference failed for: r4v14, types: [java.lang.Object, com.google.android.gms.internal.ads.VB] */
    public final Object s(int i6, C1942yB yBVar) {
        VB vb;
        int d6 = C2717e.d(i6);
        if (d6 == 0) {
            return (byte) 1;
        }
        if (d6 == 2) {
            return new C0888aC(zza, "\u0000\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001ဉ\u0000\u0002\f\u0003\u000b\u0004\f", new Object[]{"zzc", "zzd", "zze", "zzf", "zzg"});
        } else if (d6 == 3) {
            return new C1942yB();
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
                synchronized (C1677sA.class) {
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
        return this.zzf;
    }

    public final C1414mA x() {
        C1414mA mAVar = this.zzd;
        if (mAVar == null) {
            return C1414mA.y();
        }
        return mAVar;
    }

    public final HA z() {
        HA b6 = HA.b(this.zzg);
        return b6 == null ? HA.UNRECOGNIZED : b6;
    }
}
