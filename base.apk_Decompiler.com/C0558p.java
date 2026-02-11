package androidx.fragment.app;

/* renamed from: androidx.fragment.app.p  reason: case insensitive filesystem */
public final class C0558p implements Runnable {

    /* renamed from: r  reason: collision with root package name */
    public final /* synthetic */ int f8010r;

    /* renamed from: s  reason: collision with root package name */
    public final /* synthetic */ Object f8011s;

    public /* synthetic */ C0558p(int i6, Object obj) {
        this.f8010r = i6;
        this.f8011s = obj;
    }

    public final void run() {
        switch (this.f8010r) {
            case 0:
                C0562u uVar = (C0562u) this.f8011s;
                uVar.f8044s.onDismiss(uVar.f8039A);
                return;
            case 1:
                C0557o oVar = (C0557o) this.f8011s;
                if (!oVar.f8005b.isEmpty()) {
                    oVar.e();
                    return;
                }
                return;
            default:
                ((h0) this.f8011s).z(true);
                return;
        }
    }
}
