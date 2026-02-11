package M4;

import java.util.logging.Level;
import java.util.logging.Logger;

/* renamed from: M4.o  reason: case insensitive filesystem */
public class C0192o {

    /* renamed from: a  reason: collision with root package name */
    public static final Logger f3197a = Logger.getLogger(C0192o.class.getName());

    /* renamed from: b  reason: collision with root package name */
    public static final C0192o f3198b = new Object();

    public static C0192o b() {
        ((q0) C0190m.f3189a).getClass();
        C0192o oVar = (C0192o) q0.f3217b.get();
        C0192o oVar2 = f3198b;
        if (oVar == null) {
            oVar = oVar2;
        }
        if (oVar == null) {
            return oVar2;
        }
        return oVar;
    }

    public final C0192o a() {
        ((q0) C0190m.f3189a).getClass();
        ThreadLocal threadLocal = q0.f3217b;
        C0192o oVar = (C0192o) threadLocal.get();
        C0192o oVar2 = f3198b;
        if (oVar == null) {
            oVar = oVar2;
        }
        threadLocal.set(this);
        if (oVar == null) {
            return oVar2;
        }
        return oVar;
    }

    public final void c(C0192o oVar) {
        if (oVar != null) {
            ((q0) C0190m.f3189a).getClass();
            ThreadLocal threadLocal = q0.f3217b;
            C0192o oVar2 = (C0192o) threadLocal.get();
            C0192o oVar3 = f3198b;
            if (oVar2 == null) {
                oVar2 = oVar3;
            }
            if (oVar2 != this) {
                q0.f3216a.log(Level.SEVERE, "Context was not attached when detaching", new Throwable().fillInStackTrace());
            }
            if (oVar != oVar3) {
                threadLocal.set(oVar);
            } else {
                threadLocal.set((Object) null);
            }
        } else {
            throw new NullPointerException("toAttach");
        }
    }
}
