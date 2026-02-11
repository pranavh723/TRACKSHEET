package androidx.fragment.app;

import android.content.Context;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import n5.h;

/* renamed from: androidx.fragment.app.e  reason: case insensitive filesystem */
public final class C0544e extends D0 {

    /* renamed from: c  reason: collision with root package name */
    public final C0546f f7902c;

    public C0544e(C0546f fVar) {
        this.f7902c = fVar;
    }

    public final void b(ViewGroup viewGroup) {
        h.e("container", viewGroup);
        C0546f fVar = this.f7902c;
        E0 e02 = fVar.f7964a;
        View view = e02.f7818c.mView;
        view.clearAnimation();
        viewGroup.endViewTransition(view);
        fVar.f7964a.c(this);
        if (h0.J(2)) {
            Log.v("FragmentManager", "Animation from operation " + e02 + " has been cancelled.");
        }
    }

    public final void c(ViewGroup viewGroup) {
        h.e("container", viewGroup);
        C0546f fVar = this.f7902c;
        boolean a6 = fVar.a();
        E0 e02 = fVar.f7964a;
        if (a6) {
            e02.c(this);
            return;
        }
        Context context = viewGroup.getContext();
        View view = e02.f7818c.mView;
        h.d("context", context);
        N b6 = fVar.b(context);
        if (b6 != null) {
            Animation animation = (Animation) b6.f7835a;
            if (animation == null) {
                throw new IllegalStateException("Required value was null.");
            } else if (e02.f7816a != 1) {
                view.startAnimation(animation);
                e02.c(this);
            } else {
                viewGroup.startViewTransition(view);
                O o6 = new O(animation, viewGroup, view);
                o6.setAnimationListener(new C0542d(e02, viewGroup, view, this));
                view.startAnimation(o6);
                if (h0.J(2)) {
                    Log.v("FragmentManager", "Animation from operation " + e02 + " has started.");
                }
            }
        } else {
            throw new IllegalStateException("Required value was null.");
        }
    }
}
