package com.google.android.gms.internal.ads;

import java.util.ArrayList;
import v.C2717e;

public final class ZC extends C1942yB {
    private static final ZC zza;
    private static volatile VB zzb;
    private FB zzA;
    private FB zzB;
    private WC zzC;
    private FB zzD;
    private AC zzE;
    private String zzF;
    private C1811vC zzG;
    private FB zzH;
    private KC zzI;
    private int zzJ;
    private FB zzK;
    private FB zzL;
    private long zzM;
    private YC zzN;
    private NC zzO;
    private String zzP;
    private byte zzQ = 2;
    private int zzc;
    private int zzd;
    private int zze;
    private String zzf = "";
    private String zzg = "";
    private String zzh = "";
    private C1943yC zzi;
    private FB zzj;
    private FB zzk;
    private String zzl;
    private QC zzm;
    private boolean zzn;
    private FB zzo;
    private String zzp;
    private boolean zzu;
    private boolean zzv;
    private C1283jB zzw;
    private UC zzx;
    private boolean zzy;
    private String zzz;

    static {
        ZC zc = new ZC();
        zza = zc;
        C1942yB.k(ZC.class, zc);
    }

    public ZC() {
        ZB zb = ZB.f13050v;
        this.zzj = zb;
        this.zzk = zb;
        this.zzl = "";
        this.zzo = zb;
        this.zzp = "";
        this.zzw = C1283jB.f14671s;
        this.zzz = "";
        this.zzA = zb;
        this.zzB = zb;
        this.zzD = zb;
        this.zzF = "";
        this.zzH = zb;
        this.zzK = zb;
        this.zzL = zb;
        this.zzP = "";
    }

    public static void A(ZC zc, ArrayList arrayList) {
        FB fb = zc.zzA;
        if (!((C1021dB) fb).f13856r) {
            int size = fb.size();
            zc.zzA = fb.e(size + size);
        }
        C0976cB.c(arrayList, zc.zzA);
    }

    public static void B(ZC zc, ArrayList arrayList) {
        FB fb = zc.zzB;
        if (!((C1021dB) fb).f13856r) {
            int size = fb.size();
            zc.zzB = fb.e(size + size);
        }
        C0976cB.c(arrayList, zc.zzB);
    }

    public static void C(ZC zc, SC sc) {
        FB fb = zc.zzj;
        if (!((C1021dB) fb).f13856r) {
            int size = fb.size();
            zc.zzj = fb.e(size + size);
        }
        zc.zzj.add(sc);
    }

    public static /* synthetic */ void D(ZC zc) {
        zc.zzc &= -65;
        zc.zzl = zza.zzl;
    }

    public static /* synthetic */ void E(ZC zc, String str) {
        zc.zzc |= 64;
        zc.zzl = str;
    }

    public static /* synthetic */ void F(ZC zc, UC uc) {
        zc.zzx = uc;
        zc.zzc |= 8192;
    }

    public static /* synthetic */ void G(ZC zc, C1943yC yCVar) {
        zc.zzi = yCVar;
        zc.zzc |= 32;
    }

    public static /* synthetic */ void H(ZC zc, String str) {
        str.getClass();
        zc.zzc |= 8;
        zc.zzg = str;
    }

    public static /* synthetic */ void I(ZC zc, QC qc) {
        zc.zzm = qc;
        zc.zzc |= 128;
    }

    public static /* synthetic */ void J(ZC zc, String str) {
        str.getClass();
        zc.zzc |= 4;
        zc.zzf = str;
    }

    public static /* synthetic */ void K(ZC zc, int i6) {
        zc.zzd = i6 - 1;
        zc.zzc |= 1;
    }

    public static C1855wC w() {
        return (C1855wC) zza.g();
    }

    /* JADX WARNING: type inference failed for: r0v14, types: [java.lang.Object, com.google.android.gms.internal.ads.VB] */
    public final Object s(int i6, C1942yB yBVar) {
        byte b6;
        VB vb;
        switch (C2717e.d(i6)) {
            case 0:
                return Byte.valueOf(this.zzQ);
            case 1:
                if (yBVar == null) {
                    b6 = 0;
                } else {
                    b6 = 1;
                }
                this.zzQ = b6;
                return null;
            case 2:
                return new C0888aC(zza, "\u0001#\u0000\u0001\u0001##\u0000\t\u0001\u0001ဈ\u0002\u0002ဈ\u0003\u0003ဈ\u0004\u0004Л\u0005ဇ\b\u0006\u001a\u0007ဈ\t\bဇ\n\tဇ\u000b\n᠌\u0000\u000b᠌\u0001\fဉ\u0005\rဈ\u0006\u000eဉ\u0007\u000fည\f\u0010\u001b\u0011ဉ\r\u0012ဇ\u000e\u0013ဈ\u000f\u0014\u001a\u0015\u001a\u0016ဉ\u0010\u0017\u001b\u0018ဉ\u0011\u0019ဈ\u0012\u001aဉ\u0013\u001b\u001b\u001cဉ\u0014\u001d᠌\u0015\u001e\u001b\u001f\u001b ဂ\u0016!ဉ\u0017\"ဉ\u0018#ဈ\u0019", new Object[]{"zzc", "zzf", "zzg", "zzh", "zzj", SC.class, "zzn", "zzo", "zzp", "zzu", "zzv", "zzd", LC.f10656e, "zze", Z3.f13012B, "zzi", "zzl", "zzm", "zzw", "zzk", C0934bD.class, "zzx", "zzy", "zzz", "zzA", "zzB", "zzC", "zzD", C1023dD.class, "zzE", "zzF", "zzG", "zzH", BC.class, "zzI", "zzJ", LC.f10659h, "zzK", MC.class, "zzL", OC.class, "zzM", "zzN", "zzO", "zzP"});
            case 3:
                return new ZC();
            case 4:
                return new C1854wB(zza);
            case 5:
                return zza;
            case 6:
                VB vb2 = zzb;
                if (vb2 != null) {
                    return vb2;
                }
                synchronized (ZC.class) {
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
            default:
                throw null;
        }
    }

    public final String x() {
        return this.zzl;
    }

    public final String y() {
        return this.zzf;
    }

    public final FB z() {
        return this.zzj;
    }
}
