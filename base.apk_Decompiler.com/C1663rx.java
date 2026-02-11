package com.google.android.gms.internal.ads;

import A.d;
import android.net.Uri;
import java.io.EOFException;
import java.security.GeneralSecurityException;
import java.security.InvalidAlgorithmParameterException;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Map;
import n.C2477s;

/* renamed from: com.google.android.gms.internal.ads.rx  reason: case insensitive filesystem */
public final class C1663rx implements JG {

    /* renamed from: r  reason: collision with root package name */
    public Object f16342r;

    /* renamed from: s  reason: collision with root package name */
    public Object f16343s;

    /* renamed from: t  reason: collision with root package name */
    public Object f16344t;

    public /* synthetic */ C1663rx() {
        this.f16343s = null;
        this.f16344t = null;
        this.f16342r = Mw.I;
    }

    public void a(int i6) {
        if (i6 == 16 || i6 == 32) {
            this.f16343s = Integer.valueOf(i6);
            return;
        }
        throw new InvalidAlgorithmParameterException(String.format("Invalid key size %d; only 128-bit and 256-bit AES keys are supported", new Object[]{Integer.valueOf(i6 * 8)}));
    }

    public C0960bv b(int i6, C0707Ca ca, int[] iArr) {
        Ku ku = Mu.f10874s;
        I7.j(4, "initialCapacity");
        Object[] objArr = new Object[4];
        int i7 = 0;
        int i8 = 0;
        while (i7 < ca.f9127a) {
            int i9 = i6;
            C0707Ca ca2 = ca;
            IG ig = new IG(i9, ca2, i7, (GG) this.f16344t, iArr[i7], (String) this.f16342r, (String) this.f16343s);
            int length = objArr.length;
            int i10 = i8 + 1;
            int d6 = Gu.d(length, i10);
            if (d6 > length) {
                objArr = Arrays.copyOf(objArr, d6);
            }
            objArr[i8] = ig;
            i7++;
            i8 = i10;
            i6 = i9;
            ca = ca2;
        }
        return Mu.n(i8, objArr);
    }

    public long c() {
        E e4 = (E) this.f16343s;
        if (e4 != null) {
            return e4.f9409u;
        }
        return -1;
    }

    public void d(int i6) {
        if (i6 < 10 || i6 > 16) {
            throw new GeneralSecurityException(C2477s.c(i6, "Invalid tag size for AesCmacParameters: "));
        }
        this.f16344t = Integer.valueOf(i6);
    }

    public C1707sx e() {
        C1701sr srVar;
        C0932bB bBVar;
        C1795ux uxVar = (C1795ux) this.f16344t;
        if (uxVar == null || (srVar = (C1701sr) this.f16342r) == null) {
            throw new GeneralSecurityException("Cannot build without parameters and/or key material");
        }
        if (uxVar.f17115a != ((C0932bB) srVar.f16645s).f13419a.length) {
            throw new GeneralSecurityException("Key size mismatch");
        } else if (uxVar.a() && ((Integer) this.f16343s) == null) {
            throw new GeneralSecurityException("Cannot create key without ID requirement with parameters with ID requirement");
        } else if (((C1795ux) this.f16344t).a() || ((Integer) this.f16343s) == null) {
            Mw mw = ((C1795ux) this.f16344t).f17116b;
            if (mw == Mw.f10889y) {
                bBVar = Ey.f9554a;
            } else if (mw == Mw.f10888x) {
                bBVar = Ey.a(((Integer) this.f16343s).intValue());
            } else if (mw == Mw.f10887w) {
                bBVar = Ey.b(((Integer) this.f16343s).intValue());
            } else {
                throw new IllegalStateException("Unknown AesGcmParameters.Variant: ".concat(String.valueOf(((C1795ux) this.f16344t).f17116b)));
            }
            return new C1707sx((C1795ux) this.f16344t, (C1701sr) this.f16342r, bBVar, (Integer) this.f16343s);
        } else {
            throw new GeneralSecurityException("Cannot create key with ID requirement with parameters without ID requirement");
        }
    }

    public C1839vx f() {
        C1701sr srVar;
        C0932bB bBVar;
        C1927xx xxVar = (C1927xx) this.f16344t;
        if (xxVar == null || (srVar = (C1701sr) this.f16342r) == null) {
            throw new GeneralSecurityException("Cannot build without parameters and/or key material");
        }
        if (xxVar.f17668a != ((C0932bB) srVar.f16645s).f13419a.length) {
            throw new GeneralSecurityException("Key size mismatch");
        } else if (xxVar.a() && ((Integer) this.f16343s) == null) {
            throw new GeneralSecurityException("Cannot create key without ID requirement with parameters with ID requirement");
        } else if (((C1927xx) this.f16344t).a() || ((Integer) this.f16343s) == null) {
            C1356kx kxVar = ((C1927xx) this.f16344t).f17669b;
            if (kxVar == C1356kx.f14912A) {
                bBVar = Ey.f9554a;
            } else if (kxVar == C1356kx.f14921z) {
                bBVar = Ey.a(((Integer) this.f16343s).intValue());
            } else if (kxVar == C1356kx.f14920y) {
                bBVar = Ey.b(((Integer) this.f16343s).intValue());
            } else {
                throw new IllegalStateException("Unknown AesGcmSivParameters.Variant: ".concat(String.valueOf(((C1927xx) this.f16344t).f17669b)));
            }
            return new C1839vx((C1927xx) this.f16344t, (C1701sr) this.f16342r, bBVar, (Integer) this.f16343s);
        } else {
            throw new GeneralSecurityException("Cannot create key with ID requirement with parameters without ID requirement");
        }
    }

    public C1008cz g() {
        C1701sr srVar;
        C0932bB bBVar;
        C1096ez ezVar = (C1096ez) this.f16344t;
        if (ezVar == null || (srVar = (C1701sr) this.f16342r) == null) {
            throw new GeneralSecurityException("Cannot build without parameters and/or key material");
        }
        if (ezVar.f14069a != ((C0932bB) srVar.f16645s).f13419a.length) {
            throw new GeneralSecurityException("Key size mismatch");
        } else if (ezVar.a() && ((Integer) this.f16343s) == null) {
            throw new GeneralSecurityException("Cannot create key without ID requirement with parameters with ID requirement");
        } else if (((C1096ez) this.f16344t).a() || ((Integer) this.f16343s) == null) {
            Mw mw = ((C1096ez) this.f16344t).f14071c;
            if (mw == Mw.I) {
                bBVar = Ey.f9554a;
            } else if (mw == Mw.f10883H || mw == Mw.f10882G) {
                bBVar = Ey.a(((Integer) this.f16343s).intValue());
            } else if (mw == Mw.f10881F) {
                bBVar = Ey.b(((Integer) this.f16343s).intValue());
            } else {
                throw new IllegalStateException("Unknown AesCmacParametersParameters.Variant: ".concat(String.valueOf(((C1096ez) this.f16344t).f14071c)));
            }
            return new C1008cz((C1096ez) this.f16344t, (C1701sr) this.f16342r, bBVar, (Integer) this.f16343s);
        } else {
            throw new GeneralSecurityException("Cannot create key with ID requirement with parameters without ID requirement");
        }
    }

    public C1096ez h() {
        Integer num = (Integer) this.f16343s;
        if (num == null) {
            throw new GeneralSecurityException("key size not set");
        } else if (((Integer) this.f16344t) != null) {
            return new C1096ez(num.intValue(), ((Integer) this.f16344t).intValue(), (Mw) this.f16342r);
        } else {
            throw new GeneralSecurityException("tag size not set");
        }
    }

    public C1228hz i() {
        C1701sr srVar;
        C0932bB bBVar;
        C1402lz lzVar = (C1402lz) this.f16344t;
        if (lzVar == null || (srVar = (C1701sr) this.f16342r) == null) {
            throw new GeneralSecurityException("Cannot build without parameters and/or key material");
        }
        if (lzVar.f15149a != ((C0932bB) srVar.f16645s).f13419a.length) {
            throw new GeneralSecurityException("Key size mismatch");
        } else if (lzVar.a() && ((Integer) this.f16343s) == null) {
            throw new GeneralSecurityException("Cannot create key without ID requirement with parameters with ID requirement");
        } else if (((C1402lz) this.f16344t).a() || ((Integer) this.f16343s) == null) {
            C1358kz kzVar = ((C1402lz) this.f16344t).f15151c;
            if (kzVar == C1358kz.f14931e) {
                bBVar = Ey.f9554a;
            } else if (kzVar == C1358kz.f14930d || kzVar == C1358kz.f14929c) {
                bBVar = Ey.a(((Integer) this.f16343s).intValue());
            } else if (kzVar == C1358kz.f14928b) {
                bBVar = Ey.b(((Integer) this.f16343s).intValue());
            } else {
                throw new IllegalStateException("Unknown HmacParameters.Variant: ".concat(String.valueOf(((C1402lz) this.f16344t).f15151c)));
            }
            return new C1228hz((C1402lz) this.f16344t, (C1701sr) this.f16342r, bBVar, (Integer) this.f16343s);
        } else {
            throw new GeneralSecurityException("Cannot create key with ID requirement with parameters without ID requirement");
        }
    }

    /* JADX WARNING: type inference failed for: r11v3, types: [com.google.android.gms.internal.ads.Gu, com.google.android.gms.internal.ads.Ju] */
    public void j(Xu xu, Uri uri, Map map, long j, long j5, C1376lG lGVar) {
        boolean z3;
        boolean z6 = true;
        E e4 = new E(xu, j, j5);
        this.f16343s = e4;
        if (((I) this.f16342r) == null) {
            I[] e6 = ((L) this.f16344t).e(uri, map);
            int length = e6.length;
            Ku ku = Mu.f10874s;
            I7.j(length, "expectedSize");
            ? gu = new Gu(length);
            if (length == 1) {
                this.f16342r = e6[0];
            } else {
                int i6 = 0;
                while (true) {
                    if (i6 >= length) {
                        break;
                    }
                    I i7 = e6[i6];
                    try {
                        if (i7.c(e4)) {
                            this.f16342r = i7;
                            e4.f9411w = 0;
                            break;
                        }
                        gu.c(i7.h());
                        if (((I) this.f16342r) != null || e4.f9409u == j) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        C7.k0(z3);
                        e4.f9411w = 0;
                        i6++;
                    } catch (EOFException unused) {
                        if (((I) this.f16342r) != null || e4.f9409u == j) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                    } catch (Throwable th) {
                        Throwable th2 = th;
                        if (((I) this.f16342r) == null && e4.f9409u != j) {
                            z6 = false;
                        }
                        C7.k0(z6);
                        e4.f9411w = 0;
                        throw th2;
                    }
                }
                if (((I) this.f16342r) == null) {
                    Iterator it = C7.E(Mu.q(e6), new C1537p1(20)).iterator();
                    StringBuilder sb = new StringBuilder();
                    I7.I(sb, it, ", ");
                    String k5 = d.k("None of the available extractors (", sb.toString(), ") could read the stream.");
                    C0960bv f6 = gu.f();
                    X5 x52 = new X5(k5, (RuntimeException) null, false, 1);
                    Mu.p(f6);
                    throw x52;
                }
            }
            ((I) this.f16342r).f(lGVar);
        }
    }

    public /* synthetic */ C1663rx(boolean z3) {
        this.f16344t = null;
        this.f16342r = null;
        this.f16343s = null;
    }
}
