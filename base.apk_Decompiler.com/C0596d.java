package androidx.lifecycle;

import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.Map;

/* renamed from: androidx.lifecycle.d  reason: case insensitive filesystem */
public final class C0596d {

    /* renamed from: c  reason: collision with root package name */
    public static final C0596d f8239c = new C0596d();

    /* renamed from: a  reason: collision with root package name */
    public final HashMap f8240a = new HashMap();

    /* renamed from: b  reason: collision with root package name */
    public final HashMap f8241b = new HashMap();

    public static void b(HashMap hashMap, C0595c cVar, C0606n nVar, Class cls) {
        C0606n nVar2 = (C0606n) hashMap.get(cVar);
        if (nVar2 != null && nVar != nVar2) {
            Method method = cVar.f8237b;
            throw new IllegalArgumentException("Method " + method.getName() + " in " + cls.getName() + " already declared with different @OnLifecycleEvent value: previous value " + nVar2 + ", new value " + nVar);
        } else if (nVar2 == null) {
            hashMap.put(cVar, nVar);
        }
    }

    public final C0594b a(Class cls, Method[] methodArr) {
        int i6;
        Class superclass = cls.getSuperclass();
        HashMap hashMap = new HashMap();
        HashMap hashMap2 = this.f8240a;
        if (superclass != null) {
            C0594b bVar = (C0594b) hashMap2.get(superclass);
            if (bVar == null) {
                bVar = a(superclass, (Method[]) null);
            }
            hashMap.putAll(bVar.f8235b);
        }
        for (Class cls2 : cls.getInterfaces()) {
            C0594b bVar2 = (C0594b) hashMap2.get(cls2);
            if (bVar2 == null) {
                bVar2 = a(cls2, (Method[]) null);
            }
            for (Map.Entry entry : bVar2.f8235b.entrySet()) {
                b(hashMap, (C0595c) entry.getKey(), (C0606n) entry.getValue(), cls);
            }
        }
        if (methodArr == null) {
            try {
                methodArr = cls.getDeclaredMethods();
            } catch (NoClassDefFoundError e4) {
                throw new IllegalArgumentException("The observer class has some methods that use newer APIs which are not available in the current OS version. Lifecycles cannot access even other methods so you should make sure that your observer classes only access framework classes that are available in your min API level OR use lifecycle:compiler annotation processor.", e4);
            }
        }
        boolean z3 = false;
        for (Method method : methodArr) {
            G g6 = (G) method.getAnnotation(G.class);
            if (g6 != null) {
                Class[] parameterTypes = method.getParameterTypes();
                if (parameterTypes.length <= 0) {
                    i6 = 0;
                } else if (C0612u.class.isAssignableFrom(parameterTypes[0])) {
                    i6 = 1;
                } else {
                    throw new IllegalArgumentException("invalid parameter type. Must be one and instanceof LifecycleOwner");
                }
                C0606n value = g6.value();
                if (parameterTypes.length > 1) {
                    if (!C0606n.class.isAssignableFrom(parameterTypes[1])) {
                        throw new IllegalArgumentException("invalid parameter type. second arg must be an event");
                    } else if (value == C0606n.ON_ANY) {
                        i6 = 2;
                    } else {
                        throw new IllegalArgumentException("Second arg is supported only for ON_ANY value");
                    }
                }
                if (parameterTypes.length <= 2) {
                    b(hashMap, new C0595c(method, i6), value, cls);
                    z3 = true;
                } else {
                    throw new IllegalArgumentException("cannot have more than 2 params");
                }
            }
        }
        C0594b bVar3 = new C0594b(hashMap);
        hashMap2.put(cls, bVar3);
        this.f8241b.put(cls, Boolean.valueOf(z3));
        return bVar3;
    }
}
