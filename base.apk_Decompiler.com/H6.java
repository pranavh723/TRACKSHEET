package com.google.android.gms.internal.ads;

import androidx.fragment.app.C0564w;
import java.util.ArrayList;
import java.util.Iterator;
import v.C2717e;

public final class H6 extends C1942yB {
    public static final int zza = 1;
    public static final int zzb = 2;
    public static final int zzc = 3;
    public static final int zzd = 4;
    public static final int zze = 5;
    public static final int zzf = 6;
    public static final int zzg = 7;
    public static final int zzh = 8;
    public static final int zzi = 9;
    public static final int zzj = 10;
    public static final int zzk = 11;
    public static final int zzl = 12;
    public static final int zzm = 13;
    private static final DB zzn = new C1712t1(25);
    private static final H6 zzo;
    private static volatile VB zzp;
    private E6 zzA;
    private int zzB;
    private int zzC;
    private int zzD;
    private int zzE;
    private int zzF;
    private int zzG;
    private long zzH;
    private int zzu;
    private long zzv;
    private int zzw;
    private long zzx;
    private long zzy;
    private CB zzz = C1986zB.f17992v;

    static {
        H6 h6 = new H6();
        zzo = h6;
        C1942yB.k(H6.class, h6);
    }

    public static void A(H6 h6, J6 j6) {
        h6.getClass();
        h6.zzG = j6.f10405r;
        h6.zzu |= 1024;
    }

    public static void B(H6 h6, E6 e6) {
        h6.getClass();
        h6.zzA = e6;
        h6.zzu |= 16;
    }

    public static void C(H6 h6, int i6) {
        h6.getClass();
        h6.zzF = C0564w.f(i6);
        h6.zzu |= 512;
    }

    public static void D(H6 h6, long j) {
        h6.zzu |= 8;
        h6.zzy = j;
    }

    public static void E(H6 h6, long j) {
        h6.zzu |= 4;
        h6.zzx = j;
    }

    public static void F(H6 h6, int i6) {
        h6.getClass();
        h6.zzw = C0564w.f(i6);
        h6.zzu |= 2;
    }

    public static void G(H6 h6, long j) {
        h6.zzu |= 1;
        h6.zzv = j;
    }

    public static void H(H6 h6, long j) {
        h6.zzu |= 2048;
        h6.zzH = j;
    }

    public static void I(H6 h6, int i6) {
        h6.getClass();
        h6.zzB = C0564w.f(i6);
        h6.zzu |= 32;
    }

    public static G6 L() {
        return (G6) zzo.g();
    }

    public static H6 M(byte[] bArr) {
        H6 h6 = zzo;
        int length = bArr.length;
        C1634rB rBVar = C1634rB.f16231a;
        YB yb = YB.f12805c;
        C1942yB u6 = C1942yB.u(h6, bArr, length, C1634rB.f16232b);
        C1942yB.t(u6);
        return (H6) u6;
    }

    public static void w(H6 h6, ArrayList arrayList) {
        CB cb = h6.zzz;
        if (!((C1021dB) cb).f13856r) {
            C1986zB zBVar = (C1986zB) cb;
            int i6 = zBVar.f17994t;
            h6.zzz = zBVar.e(i6 + i6);
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((C1986zB) h6.zzz).g(((C1367l7) it.next()).f14983r);
        }
    }

    public static void x(H6 h6, int i6) {
        h6.getClass();
        h6.zzC = C0564w.f(i6);
        h6.zzu |= 64;
    }

    public static void y(H6 h6, int i6) {
        h6.getClass();
        h6.zzD = C0564w.f(i6);
        h6.zzu |= 128;
    }

    public static void z(H6 h6, int i6) {
        h6.zzu |= 256;
        h6.zzE = i6;
    }

    public final long J() {
        return this.zzv;
    }

    public final int K() {
        int i6;
        int i7 = this.zzw;
        if (i7 == 0) {
            i6 = 1;
        } else if (i7 == 1) {
            i6 = 2;
        } else if (i7 != 1000) {
            i6 = 0;
        } else {
            i6 = 3;
        }
        if (i6 == 0) {
            return 1;
        }
        return i6;
    }

    /* JADX WARNING: type inference failed for: r0v12, types: [java.lang.Object, com.google.android.gms.internal.ads.VB] */
    public final Object s(int i6, C1942yB yBVar) {
        VB vb;
        int d6 = C2717e.d(i6);
        if (d6 == 0) {
            return (byte) 1;
        }
        if (d6 == 2) {
            Z3 z3 = Z3.f13032t;
            Z3 z32 = z3;
            Z3 z33 = z3;
            Z3 z34 = z3;
            Z3 z35 = z3;
            return new C0888aC(zzo, "\u0004\r\u0000\u0001\u0001\r\r\u0000\u0001\u0000\u0001ဂ\u0000\u0002᠌\u0001\u0003ဂ\u0002\u0004ဂ\u0003\u0005ࠞ\u0006ဉ\u0004\u0007᠌\u0005\b᠌\u0006\t᠌\u0007\nင\b\u000b᠌\t\f᠌\n\rဂ\u000b", new Object[]{"zzu", "zzv", "zzw", z3, "zzx", "zzy", "zzz", Z3.f13030r, "zzA", "zzB", z32, "zzC", z33, "zzD", z34, "zzE", "zzF", z35, "zzG", Z3.f13027o, "zzH"});
        } else if (d6 == 3) {
            return new H6();
        } else {
            if (d6 == 4) {
                return new C1854wB(zzo);
            }
            if (d6 == 5) {
                return zzo;
            }
            if (d6 == 6) {
                VB vb2 = zzp;
                if (vb2 != null) {
                    return vb2;
                }
                synchronized (H6.class) {
                    try {
                        VB vb3 = zzp;
                        vb = vb3;
                        if (vb3 == null) {
                            ? obj = new Object();
                            zzp = obj;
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
