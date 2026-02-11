package o;

import java.util.concurrent.Executor;

/* renamed from: o.a  reason: case insensitive filesystem */
public final /* synthetic */ class C2498a implements Executor {

    /* renamed from: r  reason: collision with root package name */
    public final /* synthetic */ int f20842r;

    public /* synthetic */ C2498a(int i6) {
        this.f20842r = i6;
    }

    public final void execute(Runnable runnable) {
        switch (this.f20842r) {
            case 0:
                C2499b.F().f20845f.f20849g.execute(runnable);
                return;
            default:
                runnable.run();
                return;
        }
    }
}
