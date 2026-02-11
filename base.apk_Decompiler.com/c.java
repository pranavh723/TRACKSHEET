package P0;

import U0.b;
import Y4.l;
import io.flutter.plugins.firebase.crashlytics.Constants;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import n5.C2497d;
import n5.h;

public final class c implements InvocationHandler {

    /* renamed from: a  reason: collision with root package name */
    public final C2497d f4453a;

    /* renamed from: b  reason: collision with root package name */
    public final b f4454b;

    public c(C2497d dVar, b bVar) {
        this.f4453a = dVar;
        this.f4454b = bVar;
    }

    public final Object invoke(Object obj, Method method, Object[] objArr) {
        h.e("obj", obj);
        h.e(Constants.METHOD, method);
        boolean a6 = h.a(method.getName(), "accept");
        b bVar = this.f4454b;
        boolean z3 = false;
        if (a6 && objArr != null && objArr.length == 1) {
            Object obj2 = objArr[0];
            C2497d dVar = this.f4453a;
            if (dVar.d(obj2)) {
                h.c("null cannot be cast to non-null type T of kotlin.reflect.KClasses.cast", obj2);
                bVar.d(obj2);
                return l.f6971a;
            }
            throw new ClassCastException("Value cannot be cast to " + dVar.b());
        } else if (h.a(method.getName(), "equals") && method.getReturnType().equals(Boolean.TYPE) && objArr != null && objArr.length == 1) {
            if (obj == objArr[0]) {
                z3 = true;
            }
            return Boolean.valueOf(z3);
        } else if (h.a(method.getName(), "hashCode") && method.getReturnType().equals(Integer.TYPE) && objArr == null) {
            return Integer.valueOf(bVar.hashCode());
        } else {
            if (h.a(method.getName(), "toString") && method.getReturnType().equals(String.class) && objArr == null) {
                return bVar.toString();
            }
            throw new UnsupportedOperationException("Unexpected method call object:" + obj + ", method: " + method + ", args: " + objArr);
        }
    }
}
