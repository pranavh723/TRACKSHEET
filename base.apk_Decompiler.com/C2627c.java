package r4;

import q4.C2609a;

/* renamed from: r4.c  reason: case insensitive filesystem */
public final class C2627c implements C2626b, C2609a {

    /* renamed from: r  reason: collision with root package name */
    public final Object f21274r;

    public C2627c(Object obj) {
        this.f21274r = obj;
    }

    public static C2627c a(Object obj) {
        if (obj != null) {
            return new C2627c(obj);
        }
        throw new NullPointerException("instance cannot be null");
    }

    public final Object get() {
        return this.f21274r;
    }
}
