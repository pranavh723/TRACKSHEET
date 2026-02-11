package o3;

import a4.C0501b;

public final class l implements C0501b {

    /* renamed from: c  reason: collision with root package name */
    public static final Object f20893c = new Object();

    /* renamed from: a  reason: collision with root package name */
    public volatile Object f20894a = f20893c;

    /* renamed from: b  reason: collision with root package name */
    public volatile C0501b f20895b;

    public l(C0501b bVar) {
        this.f20895b = bVar;
    }

    public final Object get() {
        Object obj;
        Object obj2 = this.f20894a;
        Object obj3 = f20893c;
        if (obj2 != obj3) {
            return obj2;
        }
        synchronized (this) {
            try {
                obj = this.f20894a;
                if (obj == obj3) {
                    obj = this.f20895b.get();
                    this.f20894a = obj;
                    this.f20895b = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return obj;
    }
}
