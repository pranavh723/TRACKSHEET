package androidx.fragment.app;

import android.animation.AnimatorSet;
import android.content.Context;
import android.os.Build;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import e.a;
import n5.h;

/* renamed from: androidx.fragment.app.h  reason: case insensitive filesystem */
public final class C0550h extends D0 {

    /* renamed from: c  reason: collision with root package name */
    public final C0546f f7914c;

    /* renamed from: d  reason: collision with root package name */
    public AnimatorSet f7915d;

    public C0550h(C0546f fVar) {
        this.f7914c = fVar;
    }

    public final void b(ViewGroup viewGroup) {
        String str;
        h.e("container", viewGroup);
        AnimatorSet animatorSet = this.f7915d;
        E0 e02 = this.f7914c.f7964a;
        if (animatorSet == null) {
            e02.c(this);
            return;
        }
        if (!e02.f7822g) {
            animatorSet.end();
        } else if (Build.VERSION.SDK_INT >= 26) {
            C0552j.f7955a.a(animatorSet);
        }
        if (h0.J(2)) {
            StringBuilder sb = new StringBuilder("Animator from operation ");
            sb.append(e02);
            sb.append(" has been canceled");
            if (e02.f7822g) {
                str = " with seeking.";
            } else {
                str = ".";
            }
            sb.append(str);
            sb.append(' ');
            Log.v("FragmentManager", sb.toString());
        }
    }

    public final void c(ViewGroup viewGroup) {
        h.e("container", viewGroup);
        E0 e02 = this.f7914c.f7964a;
        AnimatorSet animatorSet = this.f7915d;
        if (animatorSet == null) {
            e02.c(this);
            return;
        }
        animatorSet.start();
        if (h0.J(2)) {
            Log.v("FragmentManager", "Animator from operation " + e02 + " has started.");
        }
    }

    public final void d(a aVar, ViewGroup viewGroup) {
        h.e("container", viewGroup);
        C0546f fVar = this.f7914c;
        AnimatorSet animatorSet = this.f7915d;
        E0 e02 = fVar.f7964a;
        if (animatorSet == null) {
            e02.c(this);
        } else if (Build.VERSION.SDK_INT >= 34 && e02.f7818c.mTransitioning) {
            if (h0.J(2)) {
                Log.v("FragmentManager", "Adding BackProgressCallbacks for Animators to operation " + e02);
            }
            long a6 = C0551i.f7954a.a(animatorSet);
            long j = (long) (aVar.f19233c * ((float) a6));
            if (j == 0) {
                j = 1;
            }
            if (j == a6) {
                j = a6 - 1;
            }
            if (h0.J(2)) {
                Log.v("FragmentManager", "Setting currentPlayTime to " + j + " for Animator " + animatorSet + " on operation " + e02);
            }
            C0552j.f7955a.b(animatorSet, j);
        }
    }

    public final void e(ViewGroup viewGroup) {
        AnimatorSet animatorSet;
        boolean z3;
        C0550h hVar;
        h.e("container", viewGroup);
        C0546f fVar = this.f7914c;
        if (fVar.a()) {
            return;
        }
        Context context = viewGroup.getContext();
        h.d("context", context);
        N b6 = fVar.b(context);
        if (b6 != null) {
            animatorSet = (AnimatorSet) b6.f7836b;
        } else {
            animatorSet = null;
        }
        this.f7915d = animatorSet;
        E0 e02 = fVar.f7964a;
        H h6 = e02.f7818c;
        if (e02.f7816a == 3) {
            z3 = true;
        } else {
            z3 = false;
        }
        boolean z6 = z3;
        View view = h6.mView;
        viewGroup.startViewTransition(view);
        AnimatorSet animatorSet2 = this.f7915d;
        if (animatorSet2 != null) {
            hVar = this;
            animatorSet2.addListener(new C0548g(viewGroup, view, z6, e02, hVar));
        } else {
            hVar = this;
        }
        AnimatorSet animatorSet3 = hVar.f7915d;
        if (animatorSet3 != null) {
            animatorSet3.setTarget(view);
        }
    }
}
