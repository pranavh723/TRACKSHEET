package P2;

import A.d;
import A.j;
import L1.k;
import Q2.a;
import Q2.b;
import Q2.f;
import Q2.h;
import Q2.p;
import X2.B;
import X2.C0445c;
import X2.C0450h;
import X2.C0455m;
import X2.C0456n;
import X2.q;
import X2.r;
import X2.s;
import X2.w;
import Y2.m;
import c3.u0;
import com.google.android.gms.internal.ads.C0986cd;
import com.google.firebase.messaging.u;
import java.security.GeneralSecurityException;
import java.util.Collections;
import java.util.HashMap;

/* renamed from: P2.a  reason: case insensitive filesystem */
public abstract class C0348a {
    static {
        int i6 = u0.CONFIG_NAME_FIELD_NUMBER;
        try {
            a();
        } catch (GeneralSecurityException e4) {
            throw new ExceptionInInitializerError(e4);
        }
    }

    public static void a() {
        r rVar = r.f6682b;
        rVar.c(C0353f.f4656a);
        rVar.b(C0353f.f4657b);
        m.a();
        int i6 = C0357j.f4668e;
        if (d.a(i6)) {
            w wVar = a.f5048a;
            s sVar = s.f6684b;
            sVar.f(a.f5048a);
            sVar.e(a.f5049b);
            sVar.d(a.f5050c);
            sVar.c(a.f5051d);
            rVar.b(C0357j.f4664a);
            q qVar = q.f6680b;
            HashMap hashMap = new HashMap();
            hashMap.put("AES128_CTR_HMAC_SHA256", I.f4630e);
            k b6 = C0359l.b();
            b6.m(16);
            b6.o(32);
            b6.r(16);
            b6.p(16);
            C0358k kVar = C0358k.f4680e;
            b6.f2695w = kVar;
            C0358k kVar2 = C0358k.j;
            b6.f2696x = kVar2;
            hashMap.put("AES128_CTR_HMAC_SHA256_RAW", b6.c());
            hashMap.put("AES256_CTR_HMAC_SHA256", I.f4631f);
            k b7 = C0359l.b();
            b7.m(32);
            b7.o(32);
            b7.r(32);
            b7.p(16);
            b7.f2695w = kVar;
            b7.f2696x = kVar2;
            hashMap.put("AES256_CTR_HMAC_SHA256_RAW", b7.c());
            qVar.b(Collections.unmodifiableMap(hashMap));
            C0456n nVar = C0456n.f6675b;
            Class<C0359l> cls = C0359l.class;
            nVar.a(C0357j.f4666c, cls);
            C0455m mVar = C0455m.f6673b;
            mVar.a(C0357j.f4667d, cls);
            C0445c cVar = C0445c.f6657d;
            cVar.e(C0357j.f4665b, i6);
            int i7 = q.f4728e;
            if (d.a(i7)) {
                sVar.f(Q2.d.f5057a);
                sVar.e(Q2.d.f5058b);
                sVar.d(Q2.d.f5059c);
                sVar.c(Q2.d.f5060d);
                rVar.b(q.f4724a);
                HashMap hashMap2 = new HashMap();
                hashMap2.put("AES128_GCM", I.f4626a);
                C0986cd b8 = r.b();
                b8.m();
                b8.n(16);
                b8.o();
                C0358k kVar3 = C0358k.f4690p;
                b8.f13674v = kVar3;
                hashMap2.put("AES128_GCM_RAW", b8.b());
                hashMap2.put("AES256_GCM", I.f4627b);
                C0986cd b9 = r.b();
                b9.m();
                b9.n(32);
                b9.o();
                b9.f13674v = kVar3;
                hashMap2.put("AES256_GCM_RAW", b9.b());
                qVar.b(Collections.unmodifiableMap(hashMap2));
                Class<r> cls2 = r.class;
                nVar.a(q.f4726c, cls2);
                mVar.a(q.f4727d, cls2);
                cVar.e(q.f4725b, i7);
                if (!T2.a.a()) {
                    B b10 = C0361n.f4713a;
                    if (d.b(1)) {
                        sVar.f(b.f5052a);
                        sVar.e(b.f5053b);
                        sVar.d(b.f5054c);
                        sVar.c(b.f5055d);
                        rVar.b(C0361n.f4713a);
                        HashMap hashMap3 = new HashMap();
                        hashMap3.put("AES128_EAX", I.f4628c);
                        u b11 = C0362o.b();
                        b11.z(16);
                        b11.A(16);
                        b11.B();
                        C0358k kVar4 = C0358k.f4687m;
                        b11.f18911v = kVar4;
                        hashMap3.put("AES128_EAX_RAW", b11.g());
                        hashMap3.put("AES256_EAX", I.f4629d);
                        u b12 = C0362o.b();
                        b12.z(16);
                        b12.A(32);
                        b12.B();
                        b12.f18911v = kVar4;
                        hashMap3.put("AES256_EAX_RAW", b12.g());
                        qVar.b(Collections.unmodifiableMap(hashMap3));
                        mVar.a(C0361n.f4715c, C0362o.class);
                        cVar.d(C0361n.f4714b);
                        B b13 = t.f4737a;
                        if (d.b(1)) {
                            sVar.f(f.f5069a);
                            sVar.e(f.f5070b);
                            sVar.d(f.f5071c);
                            sVar.c(f.f5072d);
                            HashMap hashMap4 = new HashMap();
                            j b14 = u.b();
                            b14.S(16);
                            C0358k kVar5 = C0358k.f4691q;
                            b14.f100t = kVar5;
                            hashMap4.put("AES128_GCM_SIV", b14.h());
                            j b15 = u.b();
                            b15.S(16);
                            C0358k kVar6 = C0358k.f4693s;
                            b15.f100t = kVar6;
                            hashMap4.put("AES128_GCM_SIV_RAW", b15.h());
                            j b16 = u.b();
                            b16.S(32);
                            b16.f100t = kVar5;
                            hashMap4.put("AES256_GCM_SIV", b16.h());
                            j b17 = u.b();
                            b17.S(32);
                            b17.f100t = kVar6;
                            hashMap4.put("AES256_GCM_SIV_RAW", b17.h());
                            qVar.b(Collections.unmodifiableMap(hashMap4));
                            Class<u> cls3 = u.class;
                            nVar.a(t.f4739c, cls3);
                            mVar.a(t.f4738b, cls3);
                            rVar.b(t.f4737a);
                            cVar.d(t.f4740d);
                            B b18 = w.f4747a;
                            if (d.b(1)) {
                                sVar.f(h.f5079a);
                                sVar.e(h.f5080b);
                                sVar.d(h.f5081c);
                                sVar.c(h.f5082d);
                                r rVar2 = r.f6682b;
                                rVar2.b(w.f4747a);
                                mVar.a(w.f4748b, x.class);
                                HashMap hashMap5 = new HashMap();
                                hashMap5.put("CHACHA20_POLY1305", new x(C0358k.f4694t));
                                hashMap5.put("CHACHA20_POLY1305_RAW", new x(C0358k.f4696v));
                                qVar.b(Collections.unmodifiableMap(hashMap5));
                                cVar.d(w.f4749c);
                                B b19 = y.f4751a;
                                if (d.b(1)) {
                                    sVar.f(E.f4611a);
                                    sVar.e(E.f4612b);
                                    sVar.d(E.f4613c);
                                    sVar.c(E.f4614d);
                                    rVar2.b(y.f4751a);
                                    mVar.a(y.f4753c, C.class);
                                    cVar.d(y.f4752b);
                                    C0450h hVar = A.f4602a;
                                    if (d.b(1)) {
                                        sVar.f(H.f4622a);
                                        sVar.e(H.f4623b);
                                        sVar.d(H.f4624c);
                                        sVar.c(H.f4625d);
                                        mVar.a(A.f4603b, G.class);
                                        rVar2.b(A.f4604c);
                                        cVar.d(A.f4602a);
                                        B b20 = N.f4647a;
                                        if (d.b(1)) {
                                            sVar.f(Q2.r.f5101a);
                                            sVar.e(Q2.r.f5102b);
                                            sVar.d(Q2.r.f5103c);
                                            sVar.c(Q2.r.f5104d);
                                            rVar2.b(N.f4647a);
                                            HashMap hashMap6 = new HashMap();
                                            hashMap6.put("XCHACHA20_POLY1305", new O(C0358k.I));
                                            hashMap6.put("XCHACHA20_POLY1305_RAW", new O(C0358k.f4677K));
                                            qVar.b(Collections.unmodifiableMap(hashMap6));
                                            Class<O> cls4 = O.class;
                                            mVar.a(N.f4650d, cls4);
                                            nVar.a(N.f4649c, cls4);
                                            cVar.d(N.f4648b);
                                            sVar.f(p.f5094a);
                                            sVar.e(p.f5095b);
                                            sVar.d(p.f5096c);
                                            sVar.c(p.f5097d);
                                            HashMap hashMap7 = new HashMap();
                                            hashMap7.put("XAES_256_GCM_192_BIT_NONCE", I.f4632g);
                                            hashMap7.put("XAES_256_GCM_192_BIT_NONCE_NO_PREFIX", I.f4633h);
                                            hashMap7.put("XAES_256_GCM_160_BIT_NONCE_NO_PREFIX", I.f4634i);
                                            hashMap7.put("X_AES_GCM_8_BYTE_SALT_NO_PREFIX", I.j);
                                            qVar.b(Collections.unmodifiableMap(hashMap7));
                                            rVar2.b(K.f4640b);
                                            mVar.a(K.f4639a, L.class);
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
