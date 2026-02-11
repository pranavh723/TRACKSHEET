package com.google.android.gms.internal.ads;

import v.C2717e;

/* renamed from: com.google.android.gms.internal.ads.mA  reason: case insensitive filesystem */
public final class C1414mA extends C1942yB {
    private static final C1414mA zza;
    private static volatile VB zzb;
    private String zzc = "";
    private C1283jB zzd = C1283jB.f14671s;
    private int zze;

    static {
        C1414mA mAVar = new C1414mA();
        zza = mAVar;
        C1942yB.k(C1414mA.class, mAVar);
    }

    public static void B(C1414mA mAVar, int i6) {
        int i7;
        if (i6 != 6) {
            switch (i6) {
                case 1:
                    i7 = 0;
                    break;
                case 2:
                    i7 = 1;
                    break;
                case 3:
                    i7 = 2;
                    break;
                case 4:
                    i7 = 3;
                    break;
                case 5:
                    i7 = 4;
                    break;
                case 6:
                    i7 = -1;
                    break;
                default:
                    throw null;
            }
            mAVar.zze = i7;
            return;
        }
        throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
    }

    public static /* synthetic */ void C(C1414mA mAVar, String str) {
        str.getClass();
        mAVar.zzc = str;
    }

    public static /* synthetic */ void D(C1414mA mAVar, C1283jB jBVar) {
        jBVar.getClass();
        mAVar.zzd = jBVar;
    }

    public static C1326kA w() {
        return (C1326kA) zza.g();
    }

    public static C1414mA y() {
        return zza;
    }

    public final String A() {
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
            return new C1414mA();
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
                synchronized (C1414mA.class) {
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

    public final int x() {
        int i6 = this.zze;
        int i7 = 1;
        if (i6 != 0) {
            int i8 = 2;
            if (i6 != 1) {
                i7 = 3;
                if (i6 != 2) {
                    i8 = 4;
                    if (i6 != 3) {
                        if (i6 != 4) {
                            i7 = 0;
                        } else {
                            i7 = 5;
                        }
                    }
                }
            }
            i7 = i8;
        }
        if (i7 == 0) {
            return 6;
        }
        return i7;
    }

    public final C1283jB z() {
        return this.zzd;
    }
}
