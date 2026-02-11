package r4;

import X4.a;
import q4.C2609a;

/* renamed from: r4.a  reason: case insensitive filesystem */
public final class C2625a implements a, C2609a {

    /* renamed from: t  reason: collision with root package name */
    public static final Object f21271t = new Object();

    /* renamed from: r  reason: collision with root package name */
    public volatile a f21272r;

    /* renamed from: s  reason: collision with root package name */
    public volatile Object f21273s = f21271t;

    public C2625a(a aVar) {
        this.f21272r = aVar;
    }

    public static a a(C2626b bVar) {
        if (bVar instanceof C2625a) {
            return bVar;
        }
        return new C2625a(bVar);
    }

    public final Object get() {
        Object obj;
        Object obj2 = this.f21273s;
        Object obj3 = f21271t;
        if (obj2 != obj3) {
            return obj2;
        }
        synchronized (this) {
            try {
                obj = this.f21273s;
                if (obj == obj3) {
                    obj = this.f21272r.get();
                    Object obj4 = this.f21273s;
                    if (obj4 != obj3) {
                        if (obj4 != obj) {
                            throw new IllegalStateException("Scoped provider was invoked recursively returning different results: " + obj4 + " & " + obj + ". This is likely due to a circular dependency.");
                        }
                    }
                    this.f21273s = obj;
                    this.f21272r = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return obj;
    }
}
