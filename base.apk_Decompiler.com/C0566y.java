package androidx.fragment.app;

/* renamed from: androidx.fragment.app.y  reason: case insensitive filesystem */
public final class C0566y implements Runnable {

    /* renamed from: r  reason: collision with root package name */
    public final /* synthetic */ int f8062r;

    /* renamed from: s  reason: collision with root package name */
    public final /* synthetic */ H f8063s;

    public /* synthetic */ C0566y(H h6, int i6) {
        this.f8062r = i6;
        this.f8063s = h6;
    }

    public final void run() {
        switch (this.f8062r) {
            case 0:
                this.f8063s.startPostponedEnterTransition();
                return;
            default:
                this.f8063s.callStartTransitionListener(false);
                return;
        }
    }
}
