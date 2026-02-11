package androidx.fragment.app;

import A.d;
import s.j;

/* renamed from: androidx.fragment.app.a0  reason: case insensitive filesystem */
public final class C0537a0 {

    /* renamed from: b  reason: collision with root package name */
    public static final j f7877b = new j(0);

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ h0 f7878a;

    public C0537a0(h0 h0Var) {
        this.f7878a = h0Var;
    }

    public static Class a(ClassLoader classLoader, String str) {
        j jVar = f7877b;
        j jVar2 = (j) jVar.get(classLoader);
        if (jVar2 == null) {
            jVar2 = new j(0);
            jVar.put(classLoader, jVar2);
        }
        Class cls = (Class) jVar2.get(str);
        if (cls != null) {
            return cls;
        }
        Class<?> cls2 = Class.forName(str, false, classLoader);
        jVar2.put(str, cls2);
        return cls2;
    }

    public static Class b(ClassLoader classLoader, String str) {
        try {
            return a(classLoader, str);
        } catch (ClassNotFoundException e4) {
            throw new RuntimeException(d.k("Unable to instantiate fragment ", str, ": make sure class name exists"), e4);
        } catch (ClassCastException e6) {
            throw new RuntimeException(d.k("Unable to instantiate fragment ", str, ": make sure class is a valid subclass of Fragment"), e6);
        }
    }
}
