package n2;

import android.os.Process;
import android.support.v4.media.session.b;

/* renamed from: n2.a  reason: case insensitive filesystem */
public final class C2488a implements Runnable {

    /* renamed from: r  reason: collision with root package name */
    public final /* synthetic */ int f20802r;

    /* renamed from: s  reason: collision with root package name */
    public final Runnable f20803s;

    public /* synthetic */ C2488a(Runnable runnable, int i6) {
        this.f20802r = i6;
        this.f20803s = runnable;
    }

    public final void run() {
        switch (this.f20802r) {
            case 0:
                Process.setThreadPriority(0);
                this.f20803s.run();
                return;
            case 1:
                this.f20803s.run();
                return;
            default:
                try {
                    this.f20803s.run();
                    return;
                } catch (Exception e4) {
                    b.o("Executor", "Background execution failure.", e4);
                    return;
                }
        }
    }

    public String toString() {
        switch (this.f20802r) {
            case 1:
                return this.f20803s.toString();
            default:
                return super.toString();
        }
    }
}
