package e5;

import Q5.i;
import c5.C0686c;
import d5.a;
import io.flutter.plugins.firebase.analytics.Constants;
import java.io.Serializable;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import n5.h;
import w4.C2801C;

/* renamed from: e5.a  reason: case insensitive filesystem */
public abstract class C2248a implements C0686c, C2251d, Serializable {
    private final C0686c completion;

    public C2248a(C0686c cVar) {
        this.completion = cVar;
    }

    public C0686c create(C0686c cVar) {
        h.e("completion", cVar);
        throw new UnsupportedOperationException("create(Continuation) has not been overridden");
    }

    public C2251d getCallerFrame() {
        C0686c cVar = this.completion;
        if (cVar instanceof C2251d) {
            return (C2251d) cVar;
        }
        return null;
    }

    public final C0686c getCompletion() {
        return this.completion;
    }

    public StackTraceElement getStackTraceElement() {
        int i6;
        String str;
        Method method;
        Object invoke;
        Method method2;
        Object invoke2;
        Object obj;
        Integer num;
        int i7;
        C2252e eVar = (C2252e) getClass().getAnnotation(C2252e.class);
        String str2 = null;
        if (eVar == null) {
            return null;
        }
        int v6 = eVar.v();
        if (v6 <= 1) {
            int i8 = -1;
            try {
                Field declaredField = getClass().getDeclaredField("label");
                declaredField.setAccessible(true);
                Object obj2 = declaredField.get(this);
                if (obj2 instanceof Integer) {
                    num = (Integer) obj2;
                } else {
                    num = null;
                }
                if (num != null) {
                    i7 = num.intValue();
                } else {
                    i7 = 0;
                }
                i6 = i7 - 1;
            } catch (Exception unused) {
                i6 = -1;
            }
            if (i6 >= 0) {
                i8 = eVar.l()[i6];
            }
            i iVar = C2253f.f19376b;
            i iVar2 = C2253f.f19375a;
            if (iVar == null) {
                try {
                    i iVar3 = new i(Class.class.getDeclaredMethod("getModule", new Class[0]), getClass().getClassLoader().loadClass("java.lang.Module").getDeclaredMethod("getDescriptor", new Class[0]), getClass().getClassLoader().loadClass("java.lang.module.ModuleDescriptor").getDeclaredMethod(Constants.NAME, new Class[0]));
                    C2253f.f19376b = iVar3;
                    iVar = iVar3;
                } catch (Exception unused2) {
                    C2253f.f19376b = iVar2;
                    iVar = iVar2;
                }
            }
            if (!(iVar == iVar2 || (method = iVar.f5358a) == null || (invoke = method.invoke(getClass(), new Object[0])) == null || (method2 = iVar.f5359b) == null || (invoke2 = method2.invoke(invoke, new Object[0])) == null)) {
                Method method3 = iVar.f5360c;
                if (method3 != null) {
                    obj = method3.invoke(invoke2, new Object[0]);
                } else {
                    obj = null;
                }
                if (obj instanceof String) {
                    str2 = (String) obj;
                }
            }
            if (str2 == null) {
                str = eVar.c();
            } else {
                str = str2 + '/' + eVar.c();
            }
            return new StackTraceElement(str, eVar.m(), eVar.f(), i8);
        }
        throw new IllegalStateException(("Debug metadata version mismatch. Expected: 1, got " + v6 + ". Please update the Kotlin standard library.").toString());
    }

    public abstract Object invokeSuspend(Object obj);

    public final void resumeWith(Object obj) {
        C0686c cVar = this;
        while (true) {
            C2248a aVar = (C2248a) cVar;
            C0686c cVar2 = aVar.completion;
            h.b(cVar2);
            try {
                obj = aVar.invokeSuspend(obj);
                if (obj == a.f19221r) {
                    return;
                }
            } catch (Throwable th) {
                obj = C2801C.o(th);
            }
            aVar.releaseIntercepted();
            if (cVar2 instanceof C2248a) {
                cVar = cVar2;
            } else {
                cVar2.resumeWith(obj);
                return;
            }
        }
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("Continuation at ");
        Object stackTraceElement = getStackTraceElement();
        if (stackTraceElement == null) {
            stackTraceElement = getClass().getName();
        }
        sb.append(stackTraceElement);
        return sb.toString();
    }

    public C0686c create(Object obj, C0686c cVar) {
        h.e("completion", cVar);
        throw new UnsupportedOperationException("create(Any?;Continuation) has not been overridden");
    }

    public void releaseIntercepted() {
    }
}
