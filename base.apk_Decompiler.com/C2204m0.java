package com.google.protobuf;

import java.util.concurrent.ConcurrentHashMap;
import v.C2717e;

/* renamed from: com.google.protobuf.m0  reason: case insensitive filesystem */
public final class C2204m0 {

    /* renamed from: c  reason: collision with root package name */
    public static final C2204m0 f19069c = new C2204m0();

    /* renamed from: a  reason: collision with root package name */
    public final X f19070a = new X(0);

    /* renamed from: b  reason: collision with root package name */
    public final ConcurrentHashMap f19071b = new ConcurrentHashMap();

    public final C2213r0 a(Class cls) {
        C2213r0 r0Var;
        Class cls2;
        L.a("messageType", cls);
        ConcurrentHashMap concurrentHashMap = this.f19071b;
        C2213r0 r0Var2 = (C2213r0) concurrentHashMap.get(cls);
        if (r0Var2 != null) {
            return r0Var2;
        }
        X x6 = this.f19070a;
        x6.getClass();
        Class cls3 = C2215s0.f19115a;
        Class<D> cls4 = D.class;
        if (cls4.isAssignableFrom(cls) || (cls2 = C2215s0.f19115a) == null || cls2.isAssignableFrom(cls)) {
            C2208o0 a6 = ((W) x6.f19015a).a(cls);
            if ((a6.f19096d & 2) == 2) {
                boolean isAssignableFrom = cls4.isAssignableFrom(cls);
                C2179a aVar = a6.f19093a;
                if (isAssignableFrom) {
                    r0Var = new C2192g0(C2215s0.f19117c, C2220w.f19128a, aVar);
                } else {
                    C0 c02 = C2215s0.f19116b;
                    C2219v vVar = C2220w.f19129b;
                    if (vVar != null) {
                        r0Var = new C2192g0(c02, vVar, aVar);
                    } else {
                        throw new IllegalStateException("Protobuf runtime is not correctly loaded.");
                    }
                }
            } else if (cls4.isAssignableFrom(cls)) {
                if (C2717e.d(a6.a()) != 1) {
                    r0Var = C2190f0.B(a6, C2196i0.f19051b, U.f19012b, C2215s0.f19117c, C2220w.f19128a, C2184c0.f19027b);
                } else {
                    r0Var = C2190f0.B(a6, C2196i0.f19051b, U.f19012b, C2215s0.f19117c, (C2219v) null, C2184c0.f19027b);
                }
            } else if (C2717e.d(a6.a()) != 1) {
                C2194h0 h0Var = C2196i0.f19050a;
                String str = "Protobuf runtime is not correctly loaded.";
                S s6 = U.f19011a;
                C0 c03 = C2215s0.f19116b;
                C2219v vVar2 = C2220w.f19129b;
                if (vVar2 != null) {
                    r0Var = C2190f0.B(a6, h0Var, s6, c03, vVar2, C2184c0.f19026a);
                } else {
                    throw new IllegalStateException(str);
                }
            } else {
                r0Var = C2190f0.B(a6, C2196i0.f19050a, U.f19011a, C2215s0.f19116b, (C2219v) null, C2184c0.f19026a);
            }
            C2213r0 r0Var3 = (C2213r0) concurrentHashMap.putIfAbsent(cls, r0Var);
            if (r0Var3 != null) {
                return r0Var3;
            }
            return r0Var;
        }
        throw new IllegalArgumentException("Message classes must extend GeneratedMessageV3 or GeneratedMessageLite");
    }
}
