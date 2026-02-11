package n;

import androidx.appcompat.widget.ActionBarOverlayLayout;

/* renamed from: n.b  reason: case insensitive filesystem */
public final class C2443b implements Runnable {

    /* renamed from: r  reason: collision with root package name */
    public final /* synthetic */ int f20686r;

    /* renamed from: s  reason: collision with root package name */
    public final /* synthetic */ ActionBarOverlayLayout f20687s;

    public /* synthetic */ C2443b(ActionBarOverlayLayout actionBarOverlayLayout, int i6) {
        this.f20686r = i6;
        this.f20687s = actionBarOverlayLayout;
    }

    public final void run() {
        switch (this.f20686r) {
            case 0:
                ActionBarOverlayLayout actionBarOverlayLayout = this.f20687s;
                actionBarOverlayLayout.h();
                actionBarOverlayLayout.f7382K = actionBarOverlayLayout.f7389t.animate().translationY(0.0f).setListener(actionBarOverlayLayout.f7383L);
                return;
            default:
                ActionBarOverlayLayout actionBarOverlayLayout2 = this.f20687s;
                actionBarOverlayLayout2.h();
                actionBarOverlayLayout2.f7382K = actionBarOverlayLayout2.f7389t.animate().translationY((float) (-actionBarOverlayLayout2.f7389t.getHeight())).setListener(actionBarOverlayLayout2.f7383L);
                return;
        }
    }
}
