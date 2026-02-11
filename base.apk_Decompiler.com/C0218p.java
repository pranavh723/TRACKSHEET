package N;

import android.view.View;
import android.view.ViewTreeObserver;

/* renamed from: N.p  reason: case insensitive filesystem */
public final class C0218p implements ViewTreeObserver.OnPreDrawListener, View.OnAttachStateChangeListener {

    /* renamed from: r  reason: collision with root package name */
    public final View f3329r;

    /* renamed from: s  reason: collision with root package name */
    public ViewTreeObserver f3330s;

    /* renamed from: t  reason: collision with root package name */
    public final Runnable f3331t;

    public C0218p(View view, Runnable runnable) {
        this.f3329r = view;
        this.f3330s = view.getViewTreeObserver();
        this.f3331t = runnable;
    }

    public static void a(View view, Runnable runnable) {
        if (view != null) {
            C0218p pVar = new C0218p(view, runnable);
            view.getViewTreeObserver().addOnPreDrawListener(pVar);
            view.addOnAttachStateChangeListener(pVar);
            return;
        }
        throw new NullPointerException("view == null");
    }

    public final boolean onPreDraw() {
        boolean isAlive = this.f3330s.isAlive();
        View view = this.f3329r;
        if (isAlive) {
            this.f3330s.removeOnPreDrawListener(this);
        } else {
            view.getViewTreeObserver().removeOnPreDrawListener(this);
        }
        view.removeOnAttachStateChangeListener(this);
        this.f3331t.run();
        return true;
    }

    public final void onViewAttachedToWindow(View view) {
        this.f3330s = view.getViewTreeObserver();
    }

    public final void onViewDetachedFromWindow(View view) {
        boolean isAlive = this.f3330s.isAlive();
        View view2 = this.f3329r;
        if (isAlive) {
            this.f3330s.removeOnPreDrawListener(this);
        } else {
            view2.getViewTreeObserver().removeOnPreDrawListener(this);
        }
        view2.removeOnAttachStateChangeListener(this);
    }
}
