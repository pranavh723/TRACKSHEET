package com.google.android.gms.internal.ads;

import java.nio.charset.Charset;
import java.util.concurrent.ConcurrentHashMap;

public final class YB {

    /* renamed from: c  reason: collision with root package name */
    public static final YB f12805c = new YB();

    /* renamed from: a  reason: collision with root package name */
    public final C1528ot f12806a = new C1528ot(1);

    /* renamed from: b  reason: collision with root package name */
    public final ConcurrentHashMap f12807b = new ConcurrentHashMap();

    public final C1066eC a(Class cls) {
        C1066eC eCVar;
        C1578pz pzVar;
        Charset charset = GB.f9722a;
        if (cls != null) {
            ConcurrentHashMap concurrentHashMap = this.f12807b;
            C1066eC eCVar2 = (C1066eC) concurrentHashMap.get(cls);
            if (eCVar2 != null) {
                return eCVar2;
            }
            C1528ot otVar = this.f12806a;
            otVar.getClass();
            C1712t1 t1Var = C1110fC.f14118a;
            C1942yB.class.isAssignableFrom(cls);
            C0888aC c2 = ((C1262iq) otVar.f15724s).c(cls);
            if ((c2.f13207d & 2) == 2) {
                C1712t1 t1Var2 = C1110fC.f14118a;
                C1578pz pzVar2 = C1678sB.f16434a;
                eCVar = new TB(t1Var2, c2.f13204a);
            } else {
                int i6 = UB.f12115a;
                int i7 = MB.f10800a;
                C1712t1 t1Var3 = C1110fC.f14118a;
                if (c2.a() - 1 != 1) {
                    pzVar = C1678sB.f16434a;
                } else {
                    pzVar = null;
                }
                int i8 = PB.f11311a;
                eCVar = SB.B(c2, t1Var3, pzVar);
            }
            C1066eC eCVar3 = (C1066eC) concurrentHashMap.putIfAbsent(cls, eCVar);
            if (eCVar3 == null) {
                return eCVar;
            }
            return eCVar3;
        }
        throw new NullPointerException("messageType");
    }
}
