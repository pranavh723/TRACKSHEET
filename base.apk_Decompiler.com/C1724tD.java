package com.google.android.gms.internal.ads;

/* renamed from: com.google.android.gms.internal.ads.tD  reason: case insensitive filesystem */
public final class C1724tD implements C1636rD {

    /* renamed from: c  reason: collision with root package name */
    public static final Object f16706c = new Object();

    /* renamed from: a  reason: collision with root package name */
    public volatile C1461nD f16707a;

    /* renamed from: b  reason: collision with root package name */
    public volatile Object f16708b;

    /* JADX WARNING: type inference failed for: r0v2, types: [com.google.android.gms.internal.ads.rD, com.google.android.gms.internal.ads.tD, java.lang.Object] */
    public static C1636rD a(C1461nD nDVar) {
        if ((nDVar instanceof C1724tD) || (nDVar instanceof C1417mD)) {
            return nDVar;
        }
        ? obj = new Object();
        obj.f16708b = f16706c;
        obj.f16707a = nDVar;
        return obj;
    }

    public final Object e() {
        Object obj = this.f16708b;
        if (obj != f16706c) {
            return obj;
        }
        C1461nD nDVar = this.f16707a;
        if (nDVar == null) {
            return this.f16708b;
        }
        Object e4 = nDVar.e();
        this.f16708b = e4;
        this.f16707a = null;
        return e4;
    }
}
