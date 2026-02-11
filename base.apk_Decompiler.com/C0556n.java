package androidx.fragment.app;

import android.transition.Transition;

/* renamed from: androidx.fragment.app.n  reason: case insensitive filesystem */
public final class C0556n extends C0553k {

    /* renamed from: b  reason: collision with root package name */
    public final Object f7988b;

    /* renamed from: c  reason: collision with root package name */
    public final boolean f7989c;

    /* renamed from: d  reason: collision with root package name */
    public final Object f7990d;

    public C0556n(E0 e02, boolean z3, boolean z6) {
        super(e02);
        Object obj;
        boolean z7;
        Object obj2;
        int i6 = e02.f7816a;
        H h6 = e02.f7818c;
        if (i6 == 2) {
            if (z3) {
                obj = h6.getReenterTransition();
            } else {
                obj = h6.getEnterTransition();
            }
        } else if (z3) {
            obj = h6.getReturnTransition();
        } else {
            obj = h6.getExitTransition();
        }
        this.f7988b = obj;
        if (e02.f7816a != 2) {
            z7 = true;
        } else if (z3) {
            z7 = h6.getAllowReturnTransitionOverlap();
        } else {
            z7 = h6.getAllowEnterTransitionOverlap();
        }
        this.f7989c = z7;
        if (!z6) {
            obj2 = null;
        } else if (z3) {
            obj2 = h6.getSharedElementReturnTransition();
        } else {
            obj2 = h6.getSharedElementEnterTransition();
        }
        this.f7990d = obj2;
    }

    public final z0 b() {
        Object obj = this.f7988b;
        z0 c2 = c(obj);
        Object obj2 = this.f7990d;
        z0 c6 = c(obj2);
        if (c2 != null && c6 != null && c2 != c6) {
            throw new IllegalArgumentException(("Mixing framework transitions and AndroidX transitions is not allowed. Fragment " + this.f7964a.f7818c + " returned Transition " + obj + " which uses a different Transition  type than its shared element transition " + obj2).toString());
        } else if (c2 == null) {
            return c6;
        } else {
            return c2;
        }
    }

    public final z0 c(Object obj) {
        if (obj == null) {
            return null;
        }
        x0 x0Var = s0.f8033a;
        if (obj instanceof Transition) {
            return x0Var;
        }
        z0 z0Var = s0.f8034b;
        if (z0Var != null && z0Var.e(obj)) {
            return z0Var;
        }
        throw new IllegalArgumentException("Transition " + obj + " for fragment " + this.f7964a.f7818c + " is not a valid framework Transition or AndroidX Transition");
    }
}
