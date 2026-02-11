package e5;

import c5.C0686c;
import n5.f;
import n5.h;
import n5.q;

/* renamed from: e5.g  reason: case insensitive filesystem */
public abstract class C2254g extends C2250c implements f {
    private final int arity;

    public C2254g(int i6, C0686c cVar) {
        super(cVar);
        this.arity = i6;
    }

    public int getArity() {
        return this.arity;
    }

    public String toString() {
        if (getCompletion() != null) {
            return super.toString();
        }
        q.f20841a.getClass();
        String obj = getClass().getGenericInterfaces()[0].toString();
        if (obj.startsWith("kotlin.jvm.functions.")) {
            obj = obj.substring(21);
        }
        h.d("renderLambdaToString(...)", obj);
        return obj;
    }
}
