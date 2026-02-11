package androidx.lifecycle;

/* renamed from: androidx.lifecycle.z  reason: case insensitive filesystem */
public final class C0617z implements Runnable {

    /* renamed from: r  reason: collision with root package name */
    public final /* synthetic */ D f8271r;

    public C0617z(D d6) {
        this.f8271r = d6;
    }

    public final void run() {
        Object obj;
        synchronized (this.f8271r.mDataLock) {
            obj = this.f8271r.mPendingData;
            this.f8271r.mPendingData = D.NOT_SET;
        }
        this.f8271r.setValue(obj);
    }
}
