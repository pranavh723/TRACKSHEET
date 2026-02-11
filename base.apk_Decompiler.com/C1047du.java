package com.google.android.gms.internal.ads;

import A.d;
import java.io.Serializable;

/* renamed from: com.google.android.gms.internal.ads.du  reason: case insensitive filesystem */
public final class C1047du implements Serializable, C0959bu {

    /* renamed from: r  reason: collision with root package name */
    public final transient C1179gu f13944r = new Object();

    /* renamed from: s  reason: collision with root package name */
    public final C0959bu f13945s;

    /* renamed from: t  reason: collision with root package name */
    public volatile transient boolean f13946t;

    /* renamed from: u  reason: collision with root package name */
    public transient Object f13947u;

    /* JADX WARNING: type inference failed for: r0v0, types: [java.lang.Object, com.google.android.gms.internal.ads.gu] */
    public C1047du(C0959bu buVar) {
        this.f13945s = buVar;
    }

    public final Object a() {
        if (!this.f13946t) {
            synchronized (this.f13944r) {
                try {
                    if (!this.f13946t) {
                        Object a6 = this.f13945s.a();
                        this.f13947u = a6;
                        this.f13946t = true;
                        return a6;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return this.f13947u;
    }

    public final String toString() {
        Object obj;
        if (this.f13946t) {
            obj = d.k("<supplier that returned ", String.valueOf(this.f13947u), ">");
        } else {
            obj = this.f13945s;
        }
        return d.k("Suppliers.memoize(", obj.toString(), ")");
    }
}
