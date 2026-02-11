package com.google.android.gms.internal.ads;

/* renamed from: com.google.android.gms.internal.ads.oD  reason: case insensitive filesystem */
public final class C1505oD implements C1461nD, C1329kD {

    /* renamed from: b  reason: collision with root package name */
    public static final C1505oD f15522b = new C1505oD((Object) null);

    /* renamed from: a  reason: collision with root package name */
    public final Object f15523a;

    public C1505oD(Object obj) {
        this.f15523a = obj;
    }

    public static C1505oD a(Object obj) {
        I7.n("instance cannot be null", obj);
        return new C1505oD(obj);
    }

    public static C1505oD b(Object obj) {
        if (obj == null) {
            return f15522b;
        }
        return new C1505oD(obj);
    }

    public final Object e() {
        return this.f15523a;
    }
}
