package com.google.android.gms.internal.ads;

public final class Nu {

    /* renamed from: a  reason: collision with root package name */
    public final Object f11163a;

    /* renamed from: b  reason: collision with root package name */
    public final Object f11164b;

    /* renamed from: c  reason: collision with root package name */
    public final Object f11165c;

    public Nu(Object obj, Object obj2, Object obj3) {
        this.f11163a = obj;
        this.f11164b = obj2;
        this.f11165c = obj3;
    }

    public final IllegalArgumentException a() {
        Object obj = this.f11163a;
        String valueOf = String.valueOf(obj);
        String valueOf2 = String.valueOf(this.f11164b);
        String valueOf3 = String.valueOf(obj);
        String valueOf4 = String.valueOf(this.f11165c);
        return new IllegalArgumentException("Multiple entries with same key: " + valueOf + "=" + valueOf2 + " and " + valueOf3 + "=" + valueOf4);
    }
}
