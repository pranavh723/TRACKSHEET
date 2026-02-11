package P2;

import A1.l;
import A4.b;
import O2.a;
import O2.c;
import O2.f;
import P5.d;
import X2.A;
import X2.B;
import X2.C0452j;
import X2.C0454l;
import X2.C0457o;
import X2.F;
import X2.p;
import e3.C2247a;
import java.security.GeneralSecurityException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import s2.e;

/* renamed from: P2.f  reason: case insensitive filesystem */
public final class C0353f implements F {

    /* renamed from: a  reason: collision with root package name */
    public static final C0353f f4656a = new Object();

    /* renamed from: b  reason: collision with root package name */
    public static final B f4657b = new B(C0452j.class, a.class, new b(19));

    public final Class a() {
        return a.class;
    }

    public final Object b(e eVar, C0454l lVar, l lVar2) {
        C2247a aVar;
        List list;
        HashMap hashMap = new HashMap();
        for (int i6 = 0; i6 < ((List) eVar.f21360s).size(); i6++) {
            f X5 = eVar.X(i6);
            if (X5.f3646c.equals(c.f3634c)) {
                d a6 = X5.a();
                if (a6 instanceof C0349b) {
                    aVar = ((C0349b) a6).L();
                } else if (a6 instanceof C0452j) {
                    aVar = ((C0452j) a6).L();
                } else {
                    throw new GeneralSecurityException("Cannot get output prefix for key of class " + a6.getClass().getName() + " with parameters " + a6.q());
                }
                C0351d dVar = new C0351d((a) lVar2.c(X5), X5.f3647d);
                byte[] bArr = aVar.f19373a;
                if (bArr.length == 0 || bArr.length == 5) {
                    if (hashMap.containsKey(aVar)) {
                        list = (List) hashMap.get(aVar);
                    } else {
                        list = new ArrayList();
                        hashMap.put(aVar, list);
                    }
                    list.add(dVar);
                } else {
                    throw new GeneralSecurityException("PrefixMap only supports 0 and 5 byte prefixes");
                }
            }
        }
        if (!lVar.f6672a.isEmpty()) {
            C0457o oVar = (C0457o) p.f6677b.f6679a.get();
            if (oVar == null) {
                oVar = p.f6678c;
            }
            oVar.getClass();
        }
        return new C0352e(new C0351d((a) lVar2.c(eVar.a0()), eVar.a0().f3647d), new A(hashMap));
    }

    public final Class c() {
        return a.class;
    }
}
