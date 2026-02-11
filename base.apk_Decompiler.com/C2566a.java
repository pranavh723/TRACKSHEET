package p;

import java.util.HashMap;

/* renamed from: p.a  reason: case insensitive filesystem */
public final class C2566a extends f {

    /* renamed from: v  reason: collision with root package name */
    public final HashMap f21105v = new HashMap();

    public final c b(Object obj) {
        return (c) this.f21105v.get(obj);
    }

    public final Object c(Object obj, Object obj2) {
        c b6 = b(obj);
        if (b6 != null) {
            return b6.f21110s;
        }
        HashMap hashMap = this.f21105v;
        c cVar = new c(obj, obj2);
        this.f21119u++;
        c cVar2 = this.f21117s;
        if (cVar2 == null) {
            this.f21116r = cVar;
            this.f21117s = cVar;
        } else {
            cVar2.f21111t = cVar;
            cVar.f21112u = cVar2;
            this.f21117s = cVar;
        }
        hashMap.put(obj, cVar);
        return null;
    }

    public final Object f(Object obj) {
        Object f6 = super.f(obj);
        this.f21105v.remove(obj);
        return f6;
    }
}
