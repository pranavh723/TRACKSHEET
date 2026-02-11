package androidx.fragment.app;

import android.animation.AnimatorSet;
import n5.h;

/* renamed from: androidx.fragment.app.j  reason: case insensitive filesystem */
public final class C0552j {

    /* renamed from: a  reason: collision with root package name */
    public static final C0552j f7955a = new Object();

    public final void a(AnimatorSet animatorSet) {
        h.e("animatorSet", animatorSet);
        animatorSet.reverse();
    }

    public final void b(AnimatorSet animatorSet, long j) {
        h.e("animatorSet", animatorSet);
        animatorSet.setCurrentPlayTime(j);
    }
}
