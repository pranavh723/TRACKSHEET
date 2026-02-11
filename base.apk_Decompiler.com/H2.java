package com.google.android.gms.internal.measurement;

import java.nio.charset.Charset;
import java.util.concurrent.ConcurrentHashMap;

public final class H2 {

    /* renamed from: c  reason: collision with root package name */
    public static final H2 f18146c = new H2();

    /* renamed from: a  reason: collision with root package name */
    public final C2135x2 f18147a = new C2135x2(0);

    /* renamed from: b  reason: collision with root package name */
    public final ConcurrentHashMap f18148b = new ConcurrentHashMap();

    public final K2 a(Class cls) {
        K2 k22;
        C2056h2 h2Var;
        Charset charset = C2101q2.f18518a;
        if (cls != null) {
            ConcurrentHashMap concurrentHashMap = this.f18148b;
            K2 k23 = (K2) concurrentHashMap.get(cls);
            if (k23 != null) {
                return k23;
            }
            C2135x2 x2Var = this.f18147a;
            x2Var.getClass();
            C2056h2 h2Var2 = L2.f18175a;
            C2066j2.class.isAssignableFrom(cls);
            J2 f6 = ((C2135x2) x2Var.f18634r).f(cls);
            if ((f6.f18169d & 2) == 2) {
                C2056h2 h2Var3 = L2.f18175a;
                C2056h2 h2Var4 = C2036d2.f18344a;
                k22 = new E2(h2Var3, f6.f18166a);
            } else {
                int i6 = F2.f18136a;
                int i7 = C2120u2.f18545a;
                C2056h2 h2Var5 = L2.f18175a;
                if (f6.a() - 1 != 1) {
                    h2Var = C2036d2.f18344a;
                } else {
                    h2Var = null;
                }
                int i8 = A2.f18100a;
                k22 = D2.u(f6, h2Var5, h2Var);
            }
            K2 k24 = (K2) concurrentHashMap.putIfAbsent(cls, k22);
            if (k24 != null) {
                return k24;
            }
            return k22;
        }
        throw new NullPointerException("messageType");
    }
}
