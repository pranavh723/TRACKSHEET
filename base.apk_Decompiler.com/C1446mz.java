package com.google.android.gms.internal.ads;

import com.google.firebase.messaging.u;
import java.security.GeneralSecurityException;
import java.util.Collections;
import java.util.HashMap;

/* renamed from: com.google.android.gms.internal.ads.mz  reason: case insensitive filesystem */
public abstract class C1446mz {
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
        cy.b(C1138fx.f14223e);
        cy.a(C1138fx.f14224f);
        cy.b(C1138fx.f14222d);
        int i6 = C1270iz.f14622f;
        if (I7.q(i6)) {
            C0956br brVar = C1753tz.f16828a;
            Dy dy = Dy.f9403b;
            dy.h(C1753tz.f16830c);
            dy.g(C1753tz.f16831d);
            dy.f(C1753tz.f16832e);
            dy.e(C1753tz.f16833f);
            cy.a(C1270iz.f14617a);
            cy.a(C1270iz.f14618b);
            By by = By.f9053b;
            HashMap hashMap = new HashMap();
            hashMap.put("HMAC_SHA256_128BITTAG", C1665rz.f16347a);
            u uVar = new u(28);
            uVar.I(32);
            uVar.L(16);
            C1358kz kzVar = C1358kz.f14931e;
            uVar.f18911v = kzVar;
            C1314jz jzVar = C1314jz.f14760d;
            uVar.f18910u = jzVar;
            hashMap.put("HMAC_SHA256_128BITTAG_RAW", uVar.Q());
            u uVar2 = new u(28);
            uVar2.I(32);
            uVar2.L(32);
            C1358kz kzVar2 = C1358kz.f14928b;
            uVar2.f18911v = kzVar2;
            uVar2.f18910u = jzVar;
            hashMap.put("HMAC_SHA256_256BITTAG", uVar2.Q());
            u uVar3 = new u(28);
            uVar3.I(32);
            uVar3.L(32);
            uVar3.f18911v = kzVar;
            uVar3.f18910u = jzVar;
            hashMap.put("HMAC_SHA256_256BITTAG_RAW", uVar3.Q());
            u uVar4 = new u(28);
            uVar4.I(64);
            uVar4.L(16);
            uVar4.f18911v = kzVar2;
            C1314jz jzVar2 = C1314jz.f14762f;
            uVar4.f18910u = jzVar2;
            hashMap.put("HMAC_SHA512_128BITTAG", uVar4.Q());
            u uVar5 = new u(28);
            uVar5.I(64);
            uVar5.L(16);
            uVar5.f18911v = kzVar;
            uVar5.f18910u = jzVar2;
            hashMap.put("HMAC_SHA512_128BITTAG_RAW", uVar5.Q());
            u uVar6 = new u(28);
            uVar6.I(64);
            uVar6.L(32);
            uVar6.f18911v = kzVar2;
            uVar6.f18910u = jzVar2;
            hashMap.put("HMAC_SHA512_256BITTAG", uVar6.Q());
            u uVar7 = new u(28);
            uVar7.I(64);
            uVar7.L(32);
            uVar7.f18911v = kzVar;
            uVar7.f18910u = jzVar2;
            hashMap.put("HMAC_SHA512_256BITTAG_RAW", uVar7.Q());
            hashMap.put("HMAC_SHA512_512BITTAG", C1665rz.f16348b);
            u uVar8 = new u(28);
            uVar8.I(64);
            uVar8.L(64);
            uVar8.f18911v = kzVar;
            uVar8.f18910u = jzVar2;
            hashMap.put("HMAC_SHA512_512BITTAG_RAW", uVar8.Q());
            by.b(Collections.unmodifiableMap(hashMap));
            C1928xy xyVar = C1928xy.f17670b;
            Class<C1402lz> cls = C1402lz.class;
            xyVar.b(C1270iz.f14621e, cls);
            C1972yy.f17914b.a(C1270iz.f14620d, cls);
            C1357ky kyVar = C1357ky.f14925d;
            kyVar.b(C1270iz.f14619c, i6);
            if (!C1269iy.a()) {
                C1268ix ixVar = C1052dz.f13965a;
                if (I7.q(1)) {
                    dy.h(C1709sz.f16666a);
                    dy.g(C1709sz.f16667b);
                    dy.f(C1709sz.f16668c);
                    dy.e(C1709sz.f16669d);
                    xyVar.b(C1052dz.f13965a, C1096ez.class);
                    cy.a(C1052dz.f13966b);
                    cy.a(C1052dz.f13967c);
                    HashMap hashMap2 = new HashMap();
                    C1096ez ezVar = C1665rz.f16349c;
                    hashMap2.put("AES_CMAC", ezVar);
                    hashMap2.put("AES256_CMAC", ezVar);
                    C1663rx rxVar = new C1663rx();
                    rxVar.a(32);
                    rxVar.d(16);
                    rxVar.f16342r = Mw.I;
                    hashMap2.put("AES256_CMAC_RAW", rxVar.h());
                    by.b(Collections.unmodifiableMap(hashMap2));
                    kyVar.a(C1052dz.f13968d);
                    return;
                }
                throw new GeneralSecurityException("Registering AES CMAC is not supported in FIPS mode");
            }
            return;
        }
        throw new GeneralSecurityException("Can not use HMAC in FIPS-mode, as BoringCrypto module is not available.");
    }
}
