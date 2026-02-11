package w1;

import X4.a;

/* renamed from: w1.a  reason: case insensitive filesystem */
public final class C2764a implements a {

    /* renamed from: t  reason: collision with root package name */
    public static final Object f22141t = new Object();

    /* renamed from: r  reason: collision with root package name */
    public volatile C2765b f22142r;

    /* renamed from: s  reason: collision with root package name */
    public volatile Object f22143s;

    /* JADX WARNING: type inference failed for: r0v1, types: [X4.a, java.lang.Object, w1.a] */
    public static a a(C2765b bVar) {
        if (bVar instanceof C2764a) {
            return bVar;
        }
        ? obj = new Object();
        obj.f22143s = f22141t;
        obj.f22142r = bVar;
        return obj;
    }

    public final Object get() {
        Object obj;
        Object obj2 = this.f22143s;
        Object obj3 = f22141t;
        if (obj2 != obj3) {
            return obj2;
        }
        synchronized (this) {
            try {
                obj = this.f22143s;
                if (obj == obj3) {
                    obj = this.f22142r.get();
                    Object obj4 = this.f22143s;
                    if (obj4 != obj3) {
                        if (obj4 != obj) {
                            throw new IllegalStateException("Scoped provider was invoked recursively returning different results: " + obj4 + " & " + obj + ". This is likely due to a circular dependency.");
                        }
                    }
                    this.f22143s = obj;
                    this.f22142r = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return obj;
    }
}
