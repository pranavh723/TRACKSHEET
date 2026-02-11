package androidx.lifecycle;

import android.support.v4.media.session.b;
import io.flutter.plugins.firebase.analytics.Constants;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import n5.h;
import v5.m;

/* renamed from: androidx.lifecycle.y  reason: case insensitive filesystem */
public abstract class C0616y {

    /* renamed from: a  reason: collision with root package name */
    public static final HashMap f8269a = new HashMap();

    /* renamed from: b  reason: collision with root package name */
    public static final HashMap f8270b = new HashMap();

    public static void a(Constructor constructor, C0611t tVar) {
        try {
            h.d("{\n            constructo…tance(`object`)\n        }", constructor.newInstance(new Object[]{tVar}));
            throw new ClassCastException();
        } catch (IllegalAccessException e4) {
            throw new RuntimeException(e4);
        } catch (InstantiationException e6) {
            throw new RuntimeException(e6);
        } catch (InvocationTargetException e7) {
            throw new RuntimeException(e7);
        }
    }

    public static int b(Class cls) {
        Constructor<?> constructor;
        boolean z3;
        boolean z6;
        boolean z7;
        String str;
        HashMap hashMap = f8269a;
        Integer num = (Integer) hashMap.get(cls);
        if (num != null) {
            return num.intValue();
        }
        int i6 = 1;
        if (cls.getCanonicalName() != null) {
            ArrayList arrayList = null;
            try {
                Package packageR = cls.getPackage();
                String canonicalName = cls.getCanonicalName();
                if (packageR != null) {
                    str = packageR.getName();
                } else {
                    str = "";
                }
                h.d("fullPackage", str);
                if (str.length() != 0) {
                    h.d(Constants.NAME, canonicalName);
                    canonicalName = canonicalName.substring(str.length() + 1);
                    h.d("this as java.lang.String).substring(startIndex)", canonicalName);
                }
                h.d("if (fullPackage.isEmpty(…g(fullPackage.length + 1)", canonicalName);
                String concat = m.R(canonicalName, ".", "_").concat("_LifecycleAdapter");
                if (str.length() != 0) {
                    concat = str + '.' + concat;
                }
                constructor = Class.forName(concat).getDeclaredConstructor(new Class[]{cls});
                if (!constructor.isAccessible()) {
                    constructor.setAccessible(true);
                }
            } catch (ClassNotFoundException unused) {
                constructor = null;
            } catch (NoSuchMethodException e4) {
                throw new RuntimeException(e4);
            }
            HashMap hashMap2 = f8270b;
            if (constructor != null) {
                hashMap2.put(cls, b.y(constructor));
            } else {
                C0596d dVar = C0596d.f8239c;
                HashMap hashMap3 = dVar.f8241b;
                Boolean bool = (Boolean) hashMap3.get(cls);
                if (bool != null) {
                    z3 = bool.booleanValue();
                } else {
                    try {
                        Method[] declaredMethods = cls.getDeclaredMethods();
                        int length = declaredMethods.length;
                        int i7 = 0;
                        while (true) {
                            if (i7 >= length) {
                                hashMap3.put(cls, Boolean.FALSE);
                                z3 = false;
                                break;
                            } else if (((G) declaredMethods[i7].getAnnotation(G.class)) != null) {
                                dVar.a(cls, declaredMethods);
                                z3 = true;
                                break;
                            } else {
                                i7++;
                            }
                        }
                    } catch (NoClassDefFoundError e6) {
                        throw new IllegalArgumentException("The observer class has some methods that use newer APIs which are not available in the current OS version. Lifecycles cannot access even other methods so you should make sure that your observer classes only access framework classes that are available in your min API level OR use lifecycle:compiler annotation processor.", e6);
                    }
                }
                if (!z3) {
                    Class superclass = cls.getSuperclass();
                    Class<C0611t> cls2 = C0611t.class;
                    if (superclass == null || !cls2.isAssignableFrom(superclass)) {
                        z6 = false;
                    } else {
                        z6 = true;
                    }
                    if (z6) {
                        h.d("superclass", superclass);
                        if (b(superclass) != 1) {
                            Object obj = hashMap2.get(superclass);
                            h.b(obj);
                            arrayList = new ArrayList((Collection) obj);
                        }
                    }
                    Class[] interfaces = cls.getInterfaces();
                    h.d("klass.interfaces", interfaces);
                    int length2 = interfaces.length;
                    int i8 = 0;
                    while (true) {
                        if (i8 < length2) {
                            Class cls3 = interfaces[i8];
                            if (cls3 == null || !cls2.isAssignableFrom(cls3)) {
                                z7 = false;
                            } else {
                                z7 = true;
                            }
                            if (z7) {
                                h.d("intrface", cls3);
                                if (b(cls3) == 1) {
                                    break;
                                }
                                if (arrayList == null) {
                                    arrayList = new ArrayList();
                                }
                                Object obj2 = hashMap2.get(cls3);
                                h.b(obj2);
                                arrayList.addAll((Collection) obj2);
                            }
                            i8++;
                        } else if (arrayList != null) {
                            hashMap2.put(cls, arrayList);
                        }
                    }
                }
            }
            i6 = 2;
        }
        hashMap.put(cls, Integer.valueOf(i6));
        return i6;
    }
}
