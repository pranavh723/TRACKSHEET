package S3;

/* renamed from: S3.j  reason: case insensitive filesystem */
public final /* synthetic */ class C0388j implements Runnable {

    /* renamed from: r  reason: collision with root package name */
    public final /* synthetic */ int f5589r;

    /* renamed from: s  reason: collision with root package name */
    public final /* synthetic */ C0391m f5590s;

    public /* synthetic */ C0388j(C0391m mVar, int i6) {
        this.f5589r = i6;
        this.f5590s = mVar;
    }

    public final void run() {
        switch (this.f5589r) {
            case 0:
                this.f5590s.f5601b.d();
                return;
            case 1:
                this.f5590s.f5601b.b();
                return;
            default:
                this.f5590s.f5602c.b();
                return;
        }
    }
}
