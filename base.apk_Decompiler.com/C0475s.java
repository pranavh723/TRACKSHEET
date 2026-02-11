package Y0;

import java.util.concurrent.atomic.AtomicBoolean;

/* renamed from: Y0.s  reason: case insensitive filesystem */
public final /* synthetic */ class C0475s implements Runnable {

    /* renamed from: r  reason: collision with root package name */
    public final /* synthetic */ int f6854r;

    /* renamed from: s  reason: collision with root package name */
    public final /* synthetic */ AtomicBoolean f6855s;

    public /* synthetic */ C0475s(AtomicBoolean atomicBoolean, int i6) {
        this.f6854r = i6;
        this.f6855s = atomicBoolean;
    }

    public final void run() {
        switch (this.f6854r) {
            case 0:
                this.f6855s.set(true);
                return;
            default:
                this.f6855s.set(true);
                return;
        }
    }
}
