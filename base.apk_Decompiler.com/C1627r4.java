package com.google.android.gms.internal.ads;

import v.C2717e;

/* renamed from: com.google.android.gms.internal.ads.r4  reason: case insensitive filesystem */
public final class C1627r4 extends C1942yB {
    private static final C1627r4 zza;
    private static volatile VB zzb;
    private long zzA;
    private long zzB;
    private long zzC;
    private long zzD;
    private long zzE;
    private String zzF = "";
    private String zzG = "D";
    private String zzH = "";
    private long zzI;
    private long zzJ;
    private long zzK;
    private String zzL = "";
    private long zzM;
    private long zzN = -1;
    private long zzO = -1;
    private C1671s4 zzP;
    private long zzQ = -1;
    private long zzR = -1;
    private long zzS = -1;
    private long zzT = -1;
    private long zzU = -1;
    private long zzV = -1;
    private String zzW = "D";
    private String zzX = "D";
    private long zzY = -1;
    private int zzZ = 1000;
    private int zzaA;
    private int zzaB;
    private String zzaC;
    private FB zzaD;
    private int zzaE;
    private FB zzaF;
    private C1408m4 zzaG;
    private String zzaH;
    private long zzaI;
    private long zzaJ;
    private long zzaK;
    private long zzaL;
    private long zzaM;
    private long zzaN;
    private long zzaO;
    private String zzaP;
    private C1276j4 zzaQ;
    private C1320k4 zzaR;
    private long zzaS;
    private long zzaT;
    private int zzaU;
    private long zzaV;
    private String zzaW;
    private int zzaX;
    private boolean zzaY;
    private String zzaZ;
    private int zzaa = 1000;
    private long zzab = -1;
    private long zzac = -1;
    private long zzad = -1;
    private long zzae = -1;
    private long zzaf = -1;
    private int zzag = 1000;
    private C1496o4 zzah;
    private FB zzai;
    private C1584q4 zzaj;
    private long zzak;
    private long zzal;
    private long zzam;
    private long zzan;
    private long zzao;
    private long zzap;
    private long zzaq;
    private long zzar;
    private String zzas;
    private long zzat;
    private int zzau;
    private int zzav;
    private int zzaw;
    private int zzax;
    private C1935y4 zzay;
    private long zzaz;
    private long zzba;
    private C1891x4 zzbb;
    private long zzbc;
    private String zzbd;
    private int zzc;
    private int zzd;
    private int zze;
    private String zzf = "";
    private String zzg = "";
    private long zzh;
    private long zzi;
    private long zzj;
    private long zzk;
    private long zzl;
    private long zzm;
    private long zzn;
    private long zzo;
    private long zzp;
    private long zzu;
    private String zzv = "";
    private long zzw;
    private long zzx;
    private long zzy;
    private long zzz;

    static {
        C1627r4 r4Var = new C1627r4();
        zza = r4Var;
        C1942yB.k(C1627r4.class, r4Var);
    }

    public C1627r4() {
        ZB zb = ZB.f13050v;
        this.zzai = zb;
        this.zzak = -1;
        this.zzal = -1;
        this.zzam = -1;
        this.zzan = -1;
        this.zzao = -1;
        this.zzap = -1;
        this.zzaq = -1;
        this.zzar = -1;
        this.zzas = "D";
        this.zzat = -1;
        this.zzaz = -1;
        this.zzaA = 1000;
        this.zzaB = 1000;
        this.zzaC = "D";
        this.zzaD = zb;
        this.zzaE = 1000;
        this.zzaF = zb;
        this.zzaH = "";
        this.zzaI = -1;
        this.zzaJ = -1;
        this.zzaK = -1;
        this.zzaL = -1;
        this.zzaO = -1;
        this.zzaP = "";
        this.zzaS = -1;
        this.zzaT = -1;
        this.zzaW = "";
        this.zzaX = 2;
        this.zzaZ = "";
        this.zzbc = -1;
        this.zzbd = "";
    }

    public static /* synthetic */ void A(C1627r4 r4Var, long j) {
        r4Var.zzc |= 1024;
        r4Var.zzp = j;
    }

    public static /* synthetic */ void A0(C1627r4 r4Var, long j) {
        r4Var.zzc |= 16;
        r4Var.zzj = j;
    }

    public static /* synthetic */ void B(C1627r4 r4Var, long j) {
        r4Var.zzc |= 2048;
        r4Var.zzu = j;
    }

    public static /* synthetic */ void B0(C1627r4 r4Var, String str) {
        str.getClass();
        r4Var.zzc |= 16777216;
        r4Var.zzH = str;
    }

    public static /* synthetic */ void C(C1627r4 r4Var, String str) {
        str.getClass();
        r4Var.zzc |= 1;
        r4Var.zzf = str;
    }

    public static /* synthetic */ void C0(C1627r4 r4Var, long j) {
        r4Var.zzd |= 32;
        r4Var.zzU = j;
    }

    public static /* synthetic */ void D(C1627r4 r4Var, long j) {
        r4Var.zzd |= 4194304;
        r4Var.zzam = j;
    }

    public static /* synthetic */ void D0(C1627r4 r4Var, long j) {
        r4Var.zzd |= 4096;
        r4Var.zzab = j;
    }

    public static /* synthetic */ void E(C1627r4 r4Var, long j) {
        r4Var.zzc |= 524288;
        r4Var.zzC = j;
    }

    public static /* synthetic */ void E0(C1627r4 r4Var, long j) {
        r4Var.zzd |= 8192;
        r4Var.zzac = j;
    }

    public static /* synthetic */ void F(C1627r4 r4Var, long j) {
        r4Var.zzd |= 8388608;
        r4Var.zzan = j;
    }

    public static /* synthetic */ void F0(C1627r4 r4Var, long j) {
        r4Var.zze |= 268435456;
        r4Var.zzba = j;
    }

    public static /* synthetic */ void G(C1627r4 r4Var, long j) {
        r4Var.zzd |= 64;
        r4Var.zzV = j;
    }

    public static /* synthetic */ void G0(C1627r4 r4Var, long j) {
        r4Var.zze |= 8192;
        r4Var.zzaL = j;
    }

    public static /* synthetic */ void H(C1627r4 r4Var, long j) {
        r4Var.zzd |= 16;
        r4Var.zzT = j;
    }

    public static /* synthetic */ void I(C1627r4 r4Var, long j) {
        r4Var.zzc |= Integer.MIN_VALUE;
        r4Var.zzO = j;
    }

    public static /* synthetic */ void J(C1627r4 r4Var, long j) {
        r4Var.zzd |= 8;
        r4Var.zzS = j;
    }

    public static /* synthetic */ void K(C1627r4 r4Var, long j) {
        r4Var.zzd |= 4;
        r4Var.zzR = j;
    }

    public static /* synthetic */ void L(C1627r4 r4Var, long j) {
        r4Var.zzc |= 1073741824;
        r4Var.zzN = j;
    }

    public static /* synthetic */ void M(C1627r4 r4Var, long j) {
        r4Var.zzc |= 32768;
        r4Var.zzy = j;
    }

    public static /* synthetic */ void N(C1627r4 r4Var, long j) {
        r4Var.zzd |= 2;
        r4Var.zzQ = j;
    }

    public static /* synthetic */ void O(C1627r4 r4Var, long j) {
        r4Var.zzc |= 8192;
        r4Var.zzw = j;
    }

    public static /* synthetic */ void P(C1627r4 r4Var, long j) {
        r4Var.zzc |= 16384;
        r4Var.zzx = j;
    }

    public static /* synthetic */ void Q(C1627r4 r4Var, long j) {
        r4Var.zzd |= 16384;
        r4Var.zzad = j;
    }

    public static /* synthetic */ void R(C1627r4 r4Var, long j) {
        r4Var.zze |= 1024;
        r4Var.zzaI = j;
    }

    public static /* synthetic */ void S(C1627r4 r4Var, C1496o4 o4Var) {
        r4Var.zzah = o4Var;
        r4Var.zzd |= 262144;
    }

    public static /* synthetic */ void T(C1627r4 r4Var, long j) {
        r4Var.zzc |= 67108864;
        r4Var.zzJ = j;
    }

    public static /* synthetic */ void U(C1627r4 r4Var, long j) {
        r4Var.zzc |= 65536;
        r4Var.zzz = j;
    }

    public static /* synthetic */ void V(C1627r4 r4Var, long j) {
        r4Var.zzc |= 2097152;
        r4Var.zzE = j;
    }

    public static C1190h4 W() {
        return (C1190h4) zza.g();
    }

    public static /* synthetic */ void X(C1627r4 r4Var, long j) {
        r4Var.zzc |= 134217728;
        r4Var.zzK = j;
    }

    public static /* synthetic */ void Y(C1627r4 r4Var, long j) {
        r4Var.zzc |= 33554432;
        r4Var.zzI = j;
    }

    public static /* synthetic */ void Z(C1627r4 r4Var, long j) {
        r4Var.zzc |= 536870912;
        r4Var.zzM = j;
    }

    public static /* synthetic */ void a0(C1627r4 r4Var, C1584q4 q4Var) {
        r4Var.zzaj = q4Var;
        r4Var.zzd |= 524288;
    }

    public static /* synthetic */ void b0(C1627r4 r4Var, String str) {
        str.getClass();
        r4Var.zzc |= 268435456;
        r4Var.zzL = str;
    }

    public static /* synthetic */ void e0(C1627r4 r4Var, int i6) {
        r4Var.zzaa = i6 - 1;
        r4Var.zzd |= 2048;
    }

    public static /* synthetic */ void f0(C1627r4 r4Var, int i6) {
        r4Var.zzag = i6 - 1;
        r4Var.zzd |= 131072;
    }

    public static /* synthetic */ void g0(C1627r4 r4Var, int i6) {
        r4Var.zzaB = i6 - 1;
        r4Var.zze |= 32;
    }

    public static /* synthetic */ void h0(C1627r4 r4Var, int i6) {
        r4Var.zzaU = i6 - 1;
        r4Var.zze |= 4194304;
    }

    public static /* synthetic */ void i0(C1627r4 r4Var, int i6) {
        r4Var.zzaA = i6 - 1;
        r4Var.zze |= 16;
    }

    public static /* synthetic */ void j0(C1627r4 r4Var, int i6) {
        r4Var.zzZ = i6 - 1;
        r4Var.zzd |= 1024;
    }

    public static C1627r4 k0() {
        return zza;
    }

    public static C1627r4 l0(byte[] bArr, C1634rB rBVar) {
        C1942yB u6 = C1942yB.u(zza, bArr, bArr.length, rBVar);
        C1942yB.t(u6);
        return (C1627r4) u6;
    }

    public static void o0(C1627r4 r4Var, C1496o4 o4Var) {
        FB fb = r4Var.zzai;
        if (!((C1021dB) fb).f13856r) {
            int size = fb.size();
            r4Var.zzai = fb.e(size + size);
        }
        r4Var.zzai.add(o4Var);
    }

    public static void p0(C1627r4 r4Var) {
        r4Var.zzai = ZB.f13050v;
    }

    public static /* synthetic */ void q0(C1627r4 r4Var, long j) {
        r4Var.zzd |= 67108864;
        r4Var.zzaq = j;
    }

    public static /* synthetic */ void r0(C1627r4 r4Var, String str) {
        str.getClass();
        r4Var.zzd |= 268435456;
        r4Var.zzas = str;
    }

    public static /* synthetic */ void s0(C1627r4 r4Var, long j) {
        r4Var.zzd |= 134217728;
        r4Var.zzar = j;
    }

    public static /* synthetic */ void t0(C1627r4 r4Var, long j) {
        r4Var.zze |= 2048;
        r4Var.zzaJ = j;
    }

    public static /* synthetic */ void u0(C1627r4 r4Var, String str) {
        str.getClass();
        r4Var.zze |= 131072;
        r4Var.zzaP = str;
    }

    public static /* synthetic */ void v0(C1627r4 r4Var, String str) {
        str.getClass();
        r4Var.zzc |= 2;
        r4Var.zzg = str;
    }

    public static /* synthetic */ void w(C1627r4 r4Var, long j) {
        r4Var.zze |= 4096;
        r4Var.zzaK = j;
    }

    public static /* synthetic */ void w0(C1627r4 r4Var, String str) {
        str.getClass();
        r4Var.zzd |= 128;
        r4Var.zzW = str;
    }

    public static /* synthetic */ void x(C1627r4 r4Var, String str) {
        str.getClass();
        r4Var.zzd |= 256;
        r4Var.zzX = str;
    }

    public static /* synthetic */ void x0(C1627r4 r4Var, long j) {
        r4Var.zzc |= 4;
        r4Var.zzh = j;
    }

    public static /* synthetic */ void y(C1627r4 r4Var, String str) {
        str.getClass();
        r4Var.zzc |= 4194304;
        r4Var.zzF = str;
    }

    public static /* synthetic */ void y0(C1627r4 r4Var, long j) {
        r4Var.zzd |= 2097152;
        r4Var.zzal = j;
    }

    public static /* synthetic */ void z(C1627r4 r4Var, long j) {
        r4Var.zzc |= 1048576;
        r4Var.zzD = j;
    }

    public static /* synthetic */ void z0(C1627r4 r4Var, long j) {
        r4Var.zzc |= 32;
        r4Var.zzk = j;
    }

    public final boolean c0() {
        return (this.zzc & 4194304) != 0;
    }

    public final boolean d0() {
        return (this.zze & 536870912) != 0;
    }

    public final C1891x4 m0() {
        C1891x4 x4Var = this.zzbb;
        if (x4Var == null) {
            return C1891x4.x();
        }
        return x4Var;
    }

    public final String n0() {
        return this.zzF;
    }

    /* JADX WARNING: type inference failed for: r0v12, types: [java.lang.Object, com.google.android.gms.internal.ads.VB] */
    public final Object s(int i6, C1942yB yBVar) {
        VB vb;
        int d6 = C2717e.d(i6);
        if (d6 == 0) {
            return (byte) 1;
        }
        if (d6 == 2) {
            Z3 z3 = Z3.j;
            Z3 z32 = z3;
            Z3 z33 = z3;
            Z3 z34 = z3;
            Z3 z35 = z3;
            Z3 z36 = z3;
            return new C0888aC(zza, "\u0001c\u0000\u0003\u0001Įc\u0000\u0003\u0000\u0001ဈ\u0000\u0002ဈ\u0001\u0003ဂ\u0002\u0004ဂ\u0003\u0005ဂ\u0004\u0006ဂ\u0005\u0007ဂ\u0006\bဂ\u0007\tဂ\b\nဂ\t\u000bဂ\n\fဂ\u000b\rဈ\f\u000eဂ\r\u000fဂ\u000e\u0010ဂ\u000f\u0011ဂ\u0010\u0012ဂ\u0011\u0013ဂ\u0012\u0014ဂ\u0013\u0015ဂW\u0016ဂ\u0014\u0017ဂ\u0015\u0018ဈX\u0019ဂ\\\u001a᠌Y\u001bဈ\u0016\u001cဇZ\u001dဈ\u0018\u001eဈ[\u001fဂ\u0019 ဂ\u001a!ဂ\u001b\"ဈ\u001c#ဂ\u001d$ဂ\u001e%ဂ\u001f&ဉ 'ဂ!(ဂ\")ဂ#*ဂ$+\u001b,ဂ%-ဂ&.ဈ'/ဈ(0᠌*1᠌+2ဉ23ဂ,4ဂ-5ဂ.6ဂ/7ဂ08᠌19ဉ3:ဂ4;ဂ5<ဂ6=ဂ7>ဂ:?ဂ;@ဂ=A᠌>B᠌?Cဈ<D᠌AEဉBFဂCGဂ8Hဂ9I᠌DJဂ)Kဈ\u0017L᠌EMဈFN\u001bO᠌GP\u001bQဉHRဈISဂJTဂKUဂLVဂMWဂNXဂPYဈQZဉR[ဉS\\ဂT]ဂU^᠌V_᠌@aဂOÉဉ]ĭဂ^Įဈ_", new Object[]{"zzc", "zzd", "zze", "zzf", "zzg", "zzh", "zzi", "zzj", "zzk", "zzl", "zzm", "zzn", "zzo", "zzp", "zzu", "zzv", "zzw", "zzx", "zzy", "zzz", "zzA", "zzB", "zzC", "zzaV", "zzD", "zzE", "zzaW", "zzba", "zzaX", Z3.f13018e, "zzF", "zzaY", "zzH", "zzaZ", "zzI", "zzJ", "zzK", "zzL", "zzM", "zzN", "zzO", "zzP", "zzQ", "zzR", "zzS", "zzT", "zzai", C1496o4.class, "zzU", "zzV", "zzW", "zzX", "zzZ", z3, "zzaa", z32, "zzah", "zzab", "zzac", "zzad", "zzae", "zzaf", "zzag", z33, "zzaj", "zzak", "zzal", "zzam", "zzan", "zzaq", "zzar", "zzat", "zzau", Z3.f13022i, "zzav", Z3.f13023k, "zzas", "zzax", Z3.f13017d, "zzay", "zzaz", "zzao", "zzap", "zzaA", z34, "zzY", "zzG", "zzaB", z35, "zzaC", "zzaD", C1364l4.class, "zzaE", z36, "zzaF", C1234i4.class, "zzaG", "zzaH", "zzaI", "zzaJ", "zzaK", "zzaL", "zzaM", "zzaO", "zzaP", "zzaQ", "zzaR", "zzaS", "zzaT", "zzaU", Z3.f13021h, "zzaw", Z3.f13019f, "zzaN", "zzbb", "zzbc", "zzbd"});
        } else if (d6 == 3) {
            return new C1627r4();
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
                synchronized (C1627r4.class) {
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
