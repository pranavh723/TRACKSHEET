package com.google.android.gms.internal.measurement;

/* renamed from: com.google.android.gms.internal.measurement.b1  reason: case insensitive filesystem */
public final class C2025b1 extends C2066j2 {
    private static final C2025b1 zzf;
    private int zzb;
    private int zzd;
    private int zze;

    /* JADX WARNING: type inference failed for: r0v0, types: [com.google.android.gms.internal.measurement.b1, com.google.android.gms.internal.measurement.j2] */
    static {
        ? j2Var = new C2066j2();
        zzf = j2Var;
        C2066j2.m(C2025b1.class, j2Var);
    }

    public static C2020a1 p() {
        return (C2020a1) zzf.h();
    }

    public final Object o(int i6) {
        int i7 = i6 - 1;
        if (i7 == 0) {
            return (byte) 1;
        }
        if (i7 == 2) {
            return new J2(zzf, "\u0004\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001᠌\u0000\u0002᠌\u0001", new Object[]{"zzb", "zzd", C2128w0.f18622h, "zze", C2128w0.f18623i});
        } else if (i7 == 3) {
            return new C2066j2();
        } else {
            if (i7 == 4) {
                return new C2061i2(zzf);
            }
            if (i7 == 5) {
                return zzf;
            }
            throw null;
        }
    }

    public final int q() {
        int i6;
        int i7 = this.zzd;
        if (i7 != 0) {
            i6 = 2;
            if (i7 != 1) {
                if (i7 != 2) {
                    i6 = 4;
                    if (i7 != 3) {
                        i6 = i7 != 4 ? 0 : 5;
                    }
                } else {
                    i6 = 3;
                }
            }
        } else {
            i6 = 1;
        }
        if (i6 == 0) {
            return 1;
        }
        return i6;
    }

    public final int r() {
        int i6;
        int i7 = this.zze;
        if (i7 != 0) {
            i6 = 2;
            if (i7 != 1) {
                i6 = i7 != 2 ? 0 : 3;
            }
        } else {
            i6 = 1;
        }
        if (i6 == 0) {
            return 1;
        }
        return i6;
    }

    public final /* synthetic */ void s(int i6) {
        this.zzd = i6 - 1;
        this.zzb |= 1;
    }

    public final /* synthetic */ void t(int i6) {
        this.zze = i6 - 1;
        this.zzb |= 2;
    }
}
