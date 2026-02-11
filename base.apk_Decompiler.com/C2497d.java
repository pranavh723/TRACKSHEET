package n5;

import Y4.g;
import Z4.x;
import android.support.v4.media.session.b;
import com.google.android.gms.internal.measurement.C2051g2;
import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import m5.C2402a;
import m5.C2403b;
import m5.C2404c;
import m5.C2405d;
import m5.C2406e;
import m5.C2407f;
import m5.C2408g;
import m5.C2409h;
import m5.i;
import m5.j;
import m5.k;
import m5.l;
import m5.m;
import m5.n;
import m5.o;
import m5.p;
import m5.q;
import m5.r;
import m5.s;
import m5.t;
import m5.u;
import m5.v;
import m5.w;
import t5.C2667b;
import v5.e;

/* renamed from: n5.d  reason: case insensitive filesystem */
public final class C2497d implements C2667b, C2496c {

    /* renamed from: b  reason: collision with root package name */
    public static final Map f20830b;

    /* renamed from: a  reason: collision with root package name */
    public final Class f20831a;

    static {
        List z3 = b.z(C2402a.class, l.class, p.class, q.class, r.class, s.class, t.class, u.class, v.class, w.class, C2403b.class, C2404c.class, C2405d.class, C2406e.class, C2407f.class, C2408g.class, C2409h.class, i.class, j.class, k.class, m.class, n.class, o.class);
        ArrayList arrayList = new ArrayList(Z4.m.T(z3));
        int i6 = 0;
        for (Object next : z3) {
            int i7 = i6 + 1;
            if (i6 >= 0) {
                arrayList.add(new g((Class) next, Integer.valueOf(i6)));
                i6 = i7;
            } else {
                throw new ArithmeticException("Index overflow has happened.");
            }
        }
        f20830b = x.c0(arrayList);
    }

    public C2497d(Class cls) {
        h.e("jClass", cls);
        this.f20831a = cls;
    }

    public final Class a() {
        return this.f20831a;
    }

    public final String b() {
        String c2;
        Class cls = this.f20831a;
        h.e("jClass", cls);
        String str = null;
        if (cls.isAnonymousClass() || cls.isLocalClass()) {
            return null;
        }
        if (cls.isArray()) {
            Class<?> componentType = cls.getComponentType();
            if (componentType.isPrimitive() && (c2 = s.c(componentType.getName())) != null) {
                str = c2.concat("Array");
            }
            if (str == null) {
                return "kotlin.Array";
            }
            return str;
        }
        String c6 = s.c(cls.getName());
        if (c6 == null) {
            return cls.getCanonicalName();
        }
        return c6;
    }

    public final String c() {
        String e4;
        Class cls = this.f20831a;
        h.e("jClass", cls);
        String str = null;
        if (cls.isAnonymousClass()) {
            return null;
        }
        if (cls.isLocalClass()) {
            String simpleName = cls.getSimpleName();
            Method enclosingMethod = cls.getEnclosingMethod();
            if (enclosingMethod != null) {
                return e.h0(simpleName, enclosingMethod.getName() + '$');
            }
            Constructor<?> enclosingConstructor = cls.getEnclosingConstructor();
            if (enclosingConstructor != null) {
                return e.h0(simpleName, enclosingConstructor.getName() + '$');
            }
            int Y5 = e.Y(simpleName, '$', 0, 6);
            if (Y5 == -1) {
                return simpleName;
            }
            String substring = simpleName.substring(Y5 + 1, simpleName.length());
            h.d("substring(...)", substring);
            return substring;
        } else if (cls.isArray()) {
            Class<?> componentType = cls.getComponentType();
            if (componentType.isPrimitive() && (e4 = s.e(componentType.getName())) != null) {
                str = e4.concat("Array");
            }
            if (str == null) {
                return "Array";
            }
            return str;
        } else {
            String e6 = s.e(cls.getName());
            if (e6 == null) {
                return cls.getSimpleName();
            }
            return e6;
        }
    }

    public final boolean d(Object obj) {
        Class cls = this.f20831a;
        h.e("jClass", cls);
        Map map = f20830b;
        h.c("null cannot be cast to non-null type kotlin.collections.Map<K of kotlin.collections.MapsKt__MapsKt.get, V of kotlin.collections.MapsKt__MapsKt.get>", map);
        Integer num = (Integer) map.get(cls);
        if (num != null) {
            return s.d(num.intValue(), obj);
        }
        if (cls.isPrimitive()) {
            cls = C2051g2.k(q.a(cls));
        }
        return cls.isInstance(obj);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C2497d) || !C2051g2.k(this).equals(C2051g2.k((C2667b) obj))) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return C2051g2.k(this).hashCode();
    }

    public final String toString() {
        return this.f20831a + " (Kotlin reflection is not available)";
    }
}
