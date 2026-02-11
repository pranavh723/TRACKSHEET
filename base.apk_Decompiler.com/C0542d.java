package androidx.fragment.app;

import Q3.C0364b;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import n5.h;

/* renamed from: androidx.fragment.app.d  reason: case insensitive filesystem */
public final class C0542d implements Animation.AnimationListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ E0 f7896a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ ViewGroup f7897b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ View f7898c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ C0544e f7899d;

    public C0542d(E0 e02, ViewGroup viewGroup, View view, C0544e eVar) {
        this.f7896a = e02;
        this.f7897b = viewGroup;
        this.f7898c = view;
        this.f7899d = eVar;
    }

    public final void onAnimationEnd(Animation animation) {
        h.e("animation", animation);
        View view = this.f7898c;
        C0544e eVar = this.f7899d;
        ViewGroup viewGroup = this.f7897b;
        viewGroup.post(new C0364b(viewGroup, view, eVar, 9));
        if (h0.J(2)) {
            Log.v("FragmentManager", "Animation from operation " + this.f7896a + " has ended.");
        }
    }

    public final void onAnimationRepeat(Animation animation) {
        h.e("animation", animation);
    }

    public final void onAnimationStart(Animation animation) {
        h.e("animation", animation);
        if (h0.J(2)) {
            Log.v("FragmentManager", "Animation from operation " + this.f7896a + " has reached onAnimationStart.");
        }
    }
}
