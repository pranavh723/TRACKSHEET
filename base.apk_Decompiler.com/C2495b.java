package n5;

import java.io.Serializable;
import t5.C2666a;

/* renamed from: n5.b  reason: case insensitive filesystem */
public abstract class C2495b implements C2666a, Serializable {

    /* renamed from: r  reason: collision with root package name */
    public transient C2666a f20824r;

    /* renamed from: s  reason: collision with root package name */
    public final Object f20825s;

    /* renamed from: t  reason: collision with root package name */
    public final Class f20826t;

    /* renamed from: u  reason: collision with root package name */
    public final String f20827u;

    /* renamed from: v  reason: collision with root package name */
    public final String f20828v;

    /* renamed from: w  reason: collision with root package name */
    public final boolean f20829w;

    public C2495b(Object obj, Class cls, String str, String str2, boolean z3) {
        this.f20825s = obj;
        this.f20826t = cls;
        this.f20827u = str;
        this.f20828v = str2;
        this.f20829w = z3;
    }

    public abstract C2666a c();

    public final C2496c e() {
        Class cls = this.f20826t;
        if (!this.f20829w) {
            return q.a(cls);
        }
        q.f20841a.getClass();
        return new j(cls);
    }
}
