package com.google.android.gms.internal.ads;

import d3.i;
import d3.k;
import java.security.GeneralSecurityException;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;

public final class ZA extends ThreadLocal {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f13047a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Object f13048b;

    public /* synthetic */ ZA(int i6, Object obj) {
        this.f13047a = i6;
        this.f13048b = obj;
    }

    public final Object initialValue() {
        switch (this.f13047a) {
            case 0:
                Xs xs = (Xs) this.f13048b;
                try {
                    Mac mac = (Mac) XA.f12686c.f12687a.e((String) xs.f12767t);
                    mac.init((SecretKeySpec) xs.f12768u);
                    return mac;
                } catch (GeneralSecurityException e4) {
                    throw new IllegalStateException(e4);
                }
            default:
                k kVar = (k) this.f13048b;
                try {
                    i iVar = i.f19192c;
                    Mac mac2 = (Mac) iVar.f19193a.j(kVar.f19195s);
                    mac2.init(kVar.f19196t);
                    return mac2;
                } catch (GeneralSecurityException e6) {
                    throw new IllegalStateException(e6);
                }
        }
    }
}
