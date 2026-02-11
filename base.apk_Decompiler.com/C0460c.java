package Y0;

import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;
import n5.h;
import v.C2717e;

/* renamed from: Y0.c  reason: case insensitive filesystem */
public final class C0460c implements ThreadFactory {

    /* renamed from: r  reason: collision with root package name */
    public final AtomicInteger f6815r = new AtomicInteger(0);

    /* renamed from: s  reason: collision with root package name */
    public final /* synthetic */ boolean f6816s;

    public C0460c(boolean z3) {
        this.f6816s = z3;
    }

    public final Thread newThread(Runnable runnable) {
        String str;
        h.e("runnable", runnable);
        if (this.f6816s) {
            str = "WM.task-";
        } else {
            str = "androidx.work-";
        }
        StringBuilder c2 = C2717e.c(str);
        c2.append(this.f6815r.incrementAndGet());
        return new Thread(runnable, c2.toString());
    }
}
