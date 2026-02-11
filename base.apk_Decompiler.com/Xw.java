package com.google.android.gms.internal.ads;

import com.google.firebase.messaging.u;
import java.security.GeneralSecurityException;
import java.security.NoSuchAlgorithmException;
import java.util.Collections;
import java.util.HashMap;
import javax.crypto.Cipher;
import javax.crypto.NoSuchPaddingException;

public abstract class Xw {
    static {
        int i6 = IA.zza;
        try {
            a();
        } catch (GeneralSecurityException e4) {
            throw new ExceptionInInitializerError(e4);
        }
    }

    public static void a() {
        Cy cy = Cy.f9244b;
        cy.b(C1138fx.f14220b);
        cy.a(C1138fx.f14221c);
        C1446mz.a();
        int i6 = C1312jx.f14745e;
        if (I7.q(i6)) {
            Iy iy = Rx.f11689a;
            Dy dy = Dy.f9403b;
            dy.h(Rx.f11689a);
            dy.g(Rx.f11690b);
            dy.f(Rx.f11691c);
            dy.e(Rx.f11692d);
            cy.a(C1312jx.f14741a);
            By by = By.f9053b;
            HashMap hashMap = new HashMap();
            hashMap.put("AES128_CTR_HMAC_SHA256", Kx.f10615e);
            C1498o6 o6Var = new C1498o6(6);
            o6Var.c(16);
            o6Var.i(32);
            o6Var.n(16);
            o6Var.k(16);
            C1356kx kxVar = C1356kx.f14917v;
            o6Var.f15510v = kxVar;
            C1400lx lxVar = C1400lx.f15140e;
            o6Var.f15511w = lxVar;
            hashMap.put("AES128_CTR_HMAC_SHA256_RAW", o6Var.q());
            hashMap.put("AES256_CTR_HMAC_SHA256", Kx.f10616f);
            C1498o6 o6Var2 = new C1498o6(6);
            o6Var2.c(32);
            o6Var2.i(32);
            o6Var2.n(32);
            o6Var2.k(16);
            o6Var2.f15510v = kxVar;
            o6Var2.f15511w = lxVar;
            hashMap.put("AES256_CTR_HMAC_SHA256_RAW", o6Var2.q());
            by.b(Collections.unmodifiableMap(hashMap));
            C1972yy yyVar = C1972yy.f17914b;
            Class<C1444mx> cls = C1444mx.class;
            yyVar.a(C1312jx.f14743c, cls);
            C1928xy xyVar = C1928xy.f17670b;
            xyVar.b(C1312jx.f14744d, cls);
            C1357ky kyVar = C1357ky.f14925d;
            kyVar.b(C1312jx.f14742b, i6);
            int i7 = C1751tx.f16826e;
            if (I7.q(i7)) {
                dy.h(Vx.f12486a);
                dy.g(Vx.f12487b);
                dy.f(Vx.f12488c);
                dy.e(Vx.f12489d);
                cy.a(C1751tx.f16822a);
                HashMap hashMap2 = new HashMap();
                hashMap2.put("AES128_GCM", Kx.f10611a);
                C0986cd cdVar = new C0986cd(26);
                cdVar.s();
                cdVar.x(16);
                cdVar.y();
                Mw mw = Mw.f10889y;
                cdVar.f13674v = mw;
                hashMap2.put("AES128_GCM_RAW", cdVar.C());
                hashMap2.put("AES256_GCM", Kx.f10612b);
                C0986cd cdVar2 = new C0986cd(26);
                cdVar2.s();
                cdVar2.x(32);
                cdVar2.y();
                cdVar2.f13674v = mw;
                hashMap2.put("AES256_GCM_RAW", cdVar2.C());
                by.b(Collections.unmodifiableMap(hashMap2));
                Class<C1795ux> cls2 = C1795ux.class;
                yyVar.a(C1751tx.f16824c, cls2);
                xyVar.b(C1751tx.f16825d, cls2);
                kyVar.b(C1751tx.f16823b, i7);
                if (!C1269iy.a()) {
                    Ny ny = C1532ox.f15726a;
                    if (I7.q(1)) {
                        dy.h(Tx.f12052a);
                        dy.g(Tx.f12053b);
                        dy.f(Tx.f12054c);
                        dy.e(Tx.f12055d);
                        cy.a(C1532ox.f15726a);
                        HashMap hashMap3 = new HashMap();
                        hashMap3.put("AES128_EAX", Kx.f10613c);
                        u uVar = new u(26);
                        uVar.F(16);
                        uVar.I(16);
                        uVar.K();
                        C1576px pxVar = C1576px.f16006v;
                        uVar.f18911v = pxVar;
                        hashMap3.put("AES128_EAX_RAW", uVar.P());
                        hashMap3.put("AES256_EAX", Kx.f10614d);
                        u uVar2 = new u(26);
                        uVar2.F(16);
                        uVar2.I(32);
                        uVar2.K();
                        uVar2.f18911v = pxVar;
                        hashMap3.put("AES256_EAX_RAW", uVar2.P());
                        by.b(Collections.unmodifiableMap(hashMap3));
                        xyVar.b(C1532ox.f15728c, C1620qx.class);
                        kyVar.a(C1532ox.f15727b);
                        Ny ny2 = C1883wx.f17442a;
                        if (I7.q(1)) {
                            dy.h(Wx.f12655a);
                            dy.g(Wx.f12656b);
                            dy.f(Wx.f12657c);
                            dy.e(Wx.f12658d);
                            try {
                                Cipher.getInstance("AES/GCM-SIV/NoPadding");
                                cy.a(C1883wx.f17442a);
                                HashMap hashMap4 = new HashMap();
                                C1356kx kxVar2 = C1356kx.f14912A;
                                C1356kx kxVar3 = C1356kx.f14920y;
                                hashMap4.put("AES128_GCM_SIV", new C1927xx(16, kxVar3));
                                hashMap4.put("AES128_GCM_SIV_RAW", new C1927xx(16, kxVar2));
                                hashMap4.put("AES256_GCM_SIV", new C1927xx(32, kxVar3));
                                hashMap4.put("AES256_GCM_SIV_RAW", new C1927xx(32, kxVar2));
                                by.b(Collections.unmodifiableMap(hashMap4));
                                Class<C1927xx> cls3 = C1927xx.class;
                                yyVar.a(C1883wx.f17444c, cls3);
                                xyVar.b(C1883wx.f17443b, cls3);
                                kyVar.a(C1883wx.f17445d);
                            } catch (NoSuchAlgorithmException | NoSuchPaddingException unused) {
                            }
                            Ny ny3 = C2015zx.f18093a;
                            if (I7.q(1)) {
                                Iy iy2 = Yx.f12983a;
                                Dy dy2 = Dy.f9403b;
                                dy2.h(Yx.f12983a);
                                dy2.g(Yx.f12984b);
                                dy2.f(Yx.f12985c);
                                dy2.e(Yx.f12986d);
                                Cy cy2 = Cy.f9244b;
                                cy2.a(C2015zx.f18093a);
                                C1928xy xyVar2 = C1928xy.f17670b;
                                xyVar2.b(C2015zx.f18094b, Bx.class);
                                By by2 = By.f9053b;
                                HashMap hashMap5 = new HashMap();
                                hashMap5.put("CHACHA20_POLY1305", new Bx(C1400lx.f15141f));
                                hashMap5.put("CHACHA20_POLY1305_RAW", new Bx(C1400lx.f15143h));
                                by2.b(Collections.unmodifiableMap(hashMap5));
                                C1357ky kyVar2 = C1357ky.f14925d;
                                kyVar2.a(C2015zx.f18095c);
                                Ny ny4 = Cx.f9241a;
                                if (I7.q(1)) {
                                    dy2.h(Gx.f9809a);
                                    dy2.g(Gx.f9810b);
                                    dy2.f(Gx.f9811c);
                                    dy2.e(Gx.f9812d);
                                    cy2.a(Cx.f9241a);
                                    xyVar2.b(Cx.f9243c, Fx.class);
                                    kyVar2.a(Cx.f9242b);
                                    C1577py pyVar = Dx.f9400a;
                                    if (I7.q(1)) {
                                        dy2.h(Jx.f10470a);
                                        dy2.g(Jx.f10471b);
                                        dy2.f(Jx.f10472c);
                                        dy2.e(Jx.f10473d);
                                        xyVar2.b(Dx.f9401b, Ix.class);
                                        cy2.a(Dx.f9402c);
                                        kyVar2.a(Dx.f9400a);
                                        Ny ny5 = Ox.f11269a;
                                        if (I7.q(1)) {
                                            dy2.h(C1183gy.f14343a);
                                            dy2.g(C1183gy.f14344b);
                                            dy2.f(C1183gy.f14345c);
                                            dy2.e(C1183gy.f14346d);
                                            cy2.a(Ox.f11269a);
                                            HashMap hashMap6 = new HashMap();
                                            hashMap6.put("XCHACHA20_POLY1305", new Px(C1576px.f16009y));
                                            hashMap6.put("XCHACHA20_POLY1305_RAW", new Px(C1576px.f16003A));
                                            by2.b(Collections.unmodifiableMap(hashMap6));
                                            Class<Px> cls4 = Px.class;
                                            xyVar2.b(Ox.f11272d, cls4);
                                            C1972yy.f17914b.a(Ox.f11271c, cls4);
                                            kyVar2.a(Ox.f11270b);
                                            dy2.h(C1139fy.f14226a);
                                            dy2.g(C1139fy.f14227b);
                                            dy2.f(C1139fy.f14228c);
                                            dy2.e(C1139fy.f14229d);
                                            HashMap hashMap7 = new HashMap();
                                            hashMap7.put("XAES_256_GCM_192_BIT_NONCE", Kx.f10617g);
                                            hashMap7.put("XAES_256_GCM_192_BIT_NONCE_NO_PREFIX", Kx.f10618h);
                                            hashMap7.put("XAES_256_GCM_160_BIT_NONCE_NO_PREFIX", Kx.f10619i);
                                            hashMap7.put("X_AES_GCM_8_BYTE_SALT_NO_PREFIX", Kx.j);
                                            by2.b(Collections.unmodifiableMap(hashMap7));
                                            cy2.a(Ih.f10321e0);
                                            xyVar2.b(Ih.f10319d0, Mx.class);
                                            return;
                                        }
                                        throw new GeneralSecurityException("Registering XChaCha20Poly1305 is not supported in FIPS mode");
                                    }
                                    throw new GeneralSecurityException("Registering KMS Envelope AEAD is not supported in FIPS mode");
                                }
                                throw new GeneralSecurityException("Registering KMS AEAD is not supported in FIPS mode");
                            }
                            throw new GeneralSecurityException("Registering ChaCha20Poly1305 is not supported in FIPS mode");
                        }
                        throw new GeneralSecurityException("Registering AES GCM SIV is not supported in FIPS mode");
                    }
                    throw new GeneralSecurityException("Registering AES EAX is not supported in FIPS mode");
                }
                return;
            }
            throw new GeneralSecurityException("Can not use AES-GCM in FIPS-mode, as BoringCrypto module is not available.");
        }
        throw new GeneralSecurityException("Can not use AES-CTR-HMAC in FIPS-mode, as BoringCrypto module is not available.");
    }
}
