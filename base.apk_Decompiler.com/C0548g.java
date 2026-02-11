package androidx.fragment.app;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import n5.h;

/* renamed from: androidx.fragment.app.g  reason: case insensitive filesystem */
public final class C0548g extends AnimatorListenerAdapter {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ ViewGroup f7908a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ View f7909b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ boolean f7910c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ E0 f7911d;

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ C0550h f7912e;

    public C0548g(ViewGroup viewGroup, View view, boolean z3, E0 e02, C0550h hVar) {
        this.f7908a = viewGroup;
        this.f7909b = view;
        this.f7910c = z3;
        this.f7911d = e02;
        this.f7912e = hVar;
    }

    public final void onAnimationEnd(Animator animator) {
        h.e("anim", animator);
        ViewGroup viewGroup = this.f7908a;
        View view = this.f7909b;
        viewGroup.endViewTransition(view);
        boolean z3 = this.f7910c;
        E0 e02 = this.f7911d;
        if (z3) {
            int i6 = e02.f7816a;
            h.d("viewToAnimate", view);
            C0564w.a(i6, view, viewGroup);
        }
        C0550h hVar = this.f7912e;
        hVar.f7914c.f7964a.c(hVar);
        if (h0.J(2)) {
            Log.v("FragmentManager", "Animator from operation " + e02 + " has ended.");
        }
    }
}
