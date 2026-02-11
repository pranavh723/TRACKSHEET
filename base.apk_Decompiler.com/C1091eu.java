package com.google.android.gms.internal.ads;

import A.d;

/* renamed from: com.google.android.gms.internal.ads.eu  reason: case insensitive filesystem */
public final class C1091eu implements C0959bu {

    /* renamed from: u  reason: collision with root package name */
    public static final Fi f14059u = new Fi(29, (byte) 0);

    /* renamed from: r  reason: collision with root package name */
    public final C1179gu f14060r = new Object();

    /* renamed from: s  reason: collision with root package name */
    public volatile C0959bu f14061s;

    /* renamed from: t  reason: collision with root package name */
    public Object f14062t;

    /* JADX WARNING: type inference failed for: r0v0, types: [java.lang.Object, com.google.android.gms.internal.ads.gu] */
    public C1091eu(C0959bu buVar) {
        this.f14061s = buVar;
    }

    public final Object a() {
        C0959bu buVar = this.f14061s;
        Fi fi = f14059u;
        if (buVar != fi) {
            synchronized (this.f14060r) {
                try {
                    if (this.f14061s != fi) {
                        Object a6 = this.f14061s.a();
                        this.f14062t = a6;
                        this.f14061s = fi;
                        return a6;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return this.f14062t;
    }

    public final String toString() {
        Object obj = this.f14061s;
        if (obj == f14059u) {
            obj = d.k("<supplier that returned ", String.valueOf(this.f14062t), ">");
        }
        return d.k("Suppliers.memoize(", String.valueOf(obj), ")");
    }
}
