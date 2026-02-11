package o3;

public final class p {

    /* renamed from: a  reason: collision with root package name */
    public final Class f20902a;

    /* renamed from: b  reason: collision with root package name */
    public final Class f20903b;

    public p(Class cls, Class cls2) {
        this.f20902a = cls;
        this.f20903b = cls2;
    }

    public static p a(Class cls) {
        return new p(o.class, cls);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || p.class != obj.getClass()) {
            return false;
        }
        p pVar = (p) obj;
        if (!this.f20903b.equals(pVar.f20903b)) {
            return false;
        }
        return this.f20902a.equals(pVar.f20902a);
    }

    public final int hashCode() {
        return this.f20902a.hashCode() + (this.f20903b.hashCode() * 31);
    }

    public final String toString() {
        Class<o> cls = o.class;
        Class cls2 = this.f20903b;
        Class<o> cls3 = this.f20902a;
        if (cls3 == cls) {
            return cls2.getName();
        }
        return "@" + cls3.getName() + " " + cls2.getName();
    }
}
