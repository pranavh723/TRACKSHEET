package n;

import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewParent;
import m.C2394a;

/* renamed from: n.V  reason: case insensitive filesystem */
public final class C2436V implements Runnable {

    /* renamed from: r  reason: collision with root package name */
    public final /* synthetic */ int f20667r;

    /* renamed from: s  reason: collision with root package name */
    public final /* synthetic */ C2394a f20668s;

    public /* synthetic */ C2436V(C2394a aVar, int i6) {
        this.f20667r = i6;
        this.f20668s = aVar;
    }

    public final void run() {
        switch (this.f20667r) {
            case 0:
                ViewParent parent = this.f20668s.f20411u.getParent();
                if (parent != null) {
                    parent.requestDisallowInterceptTouchEvent(true);
                    return;
                }
                return;
            default:
                C2394a aVar = this.f20668s;
                aVar.b();
                View view = aVar.f20411u;
                if (view.isEnabled() && !view.isLongClickable() && aVar.f()) {
                    view.getParent().requestDisallowInterceptTouchEvent(true);
                    long uptimeMillis = SystemClock.uptimeMillis();
                    MotionEvent obtain = MotionEvent.obtain(uptimeMillis, uptimeMillis, 3, 0.0f, 0.0f, 0);
                    view.onTouchEvent(obtain);
                    obtain.recycle();
                    aVar.f20414x = true;
                    return;
                }
                return;
        }
    }
}
