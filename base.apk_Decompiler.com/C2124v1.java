package com.google.android.gms.internal.measurement;

import androidx.fragment.app.C0564w;

/* renamed from: com.google.android.gms.internal.measurement.v1  reason: case insensitive filesystem */
public final class C2124v1 extends C2066j2 {
    private static final C2124v1 zzg;
    private int zzb;
    private int zzd;
    private int zze;
    private int zzf;

    /* JADX WARNING: type inference failed for: r0v0, types: [com.google.android.gms.internal.measurement.j2, com.google.android.gms.internal.measurement.v1] */
    static {
        ? j2Var = new C2066j2();
        zzg = j2Var;
        C2066j2.m(C2124v1.class, j2Var);
    }

    public static C2119u1 q() {
        return (C2119u1) zzg.h();
    }

    public static C2124v1 r() {
        return zzg;
    }

    public final Object o(int i6) {
        int i7 = i6 - 1;
        if (i7 == 0) {
            return (byte) 1;
        }
        if (i7 == 2) {
            return new J2(zzg, "\u0004\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001᠌\u0000\u0002᠌\u0001\u0003᠌\u0002", new Object[]{"zzb", "zzd", C2128w0.f18627n, "zze", C2128w0.f18625l, "zzf", C2128w0.f18626m});
        } else if (i7 == 3) {
            return new C2066j2();
        } else {
            if (i7 == 4) {
                return new C2061i2(zzg);
            }
            if (i7 == 5) {
                return zzg;
            }
            throw null;
        }
    }

    public final int p() {
        int b6 = C0564w.b(this.zze);
        if (b6 == 0) {
            return 1;
        }
        return b6;
    }

    public final void s(int i6) {
        this.zze = C0564w.g(i6);
        this.zzb |= 2;
    }

    public final int t() {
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

    public final int u() {
        int i6;
        int i7 = this.zzf;
        if (i7 != 0) {
            i6 = 2;
            if (i7 != 1) {
                int i8 = 3;
                if (i7 != 2) {
                    i6 = 4;
                    if (i7 != 3) {
                        i8 = 5;
                        if (i7 != 4) {
                            i6 = i7 != 5 ? 0 : 6;
                        }
                    }
                }
                i6 = i8;
            }
        } else {
            i6 = 1;
        }
        if (i6 == 0) {
            return 1;
        }
        return i6;
    }

    public final /* synthetic */ void v(int i6) {
        this.zzd = i6 - 1;
        this.zzb |= 1;
    }

    public final /* synthetic */ void w(int i6) {
        this.zzf = i6 - 1;
        this.zzb |= 4;
    }
}
