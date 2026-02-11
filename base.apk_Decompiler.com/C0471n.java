package Y0;

import java.util.concurrent.Executor;
import n5.h;
import o2.C2502a;

/* renamed from: Y0.n  reason: case insensitive filesystem */
public enum C0471n implements Executor {
    ;

    /* JADX WARNING: type inference failed for: r0v0, types: [java.lang.Enum, Y0.n] */
    static {
        C0471n[] nVarArr;
        C2502a.d(nVarArr);
    }

    public final void execute(Runnable runnable) {
        h.e("command", runnable);
        runnable.run();
    }

    public final String toString() {
        return "DirectExecutor";
    }
}
