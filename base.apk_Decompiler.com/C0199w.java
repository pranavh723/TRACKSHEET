package M4;

import com.google.protobuf.C2179a;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.ServiceConfigurationError;
import java.util.ServiceLoader;

/* renamed from: M4.w  reason: case insensitive filesystem */
public abstract class C0199w {
    public static List f(Class cls, List list, ClassLoader classLoader, i0 i0Var) {
        ArrayList arrayList;
        Object obj;
        try {
            Class.forName("android.app.Application", false, classLoader);
            ArrayList arrayList2 = new ArrayList();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                Class cls2 = (Class) it.next();
                try {
                    obj = cls2.asSubclass(cls).getConstructor(new Class[0]).newInstance(new Object[0]);
                } catch (ClassCastException unused) {
                    obj = null;
                } catch (Throwable th) {
                    throw new ServiceConfigurationError(String.format("Provider %s could not be instantiated %s", new Object[]{cls2.getName(), th}), th);
                }
                if (obj != null) {
                    arrayList2.add(obj);
                }
            }
            arrayList = arrayList2;
        } catch (Exception unused2) {
            ServiceLoader load = ServiceLoader.load(cls, classLoader);
            if (!load.iterator().hasNext()) {
                arrayList = ServiceLoader.load(cls);
            } else {
                arrayList = load;
            }
        }
        ArrayList arrayList3 = new ArrayList();
        for (Object next : arrayList) {
            if (i0Var.d(next)) {
                arrayList3.add(next);
            }
        }
        Collections.sort(arrayList3, Collections.reverseOrder(new h0(i0Var)));
        return Collections.unmodifiableList(arrayList3);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:3:0x000c, code lost:
        if (r0.size() == 1) goto L_0x0010;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public M4.C0195s a() {
        /*
            r4 = this;
            java.util.List r0 = r4.b()
            r1 = 0
            if (r0 == 0) goto L_0x000f
            int r2 = r0.size()
            r3 = 1
            if (r2 != r3) goto L_0x000f
            goto L_0x0010
        L_0x000f:
            r3 = r1
        L_0x0010:
            java.lang.String r2 = "%s does not have exactly one group"
            w4.C2801C.m(r0, r2, r3)
            java.lang.Object r0 = r0.get(r1)
            M4.s r0 = (M4.C0195s) r0
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: M4.C0199w.a():M4.s");
    }

    public abstract List b();

    public abstract C0179b c();

    public abstract C0181d d();

    public abstract Object e();

    public abstract void g(k0 k0Var, Z z3);

    public abstract void h(k0 k0Var);

    public abstract void j(C2179a aVar);

    public abstract void l(d0 d0Var);

    public abstract void m();

    public abstract void n();

    public abstract void o(L l5);

    public abstract void p(List list);

    public void k() {
    }

    public void i(Z z3) {
    }
}
