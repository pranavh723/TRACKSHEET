package O4;

import J2.o;
import java.util.logging.Level;
import java.util.logging.Logger;

/* renamed from: O4.z0  reason: case insensitive filesystem */
public final class C0328z0 implements Runnable {

    /* renamed from: s  reason: collision with root package name */
    public static final Logger f4315s = Logger.getLogger(C0328z0.class.getName());

    /* renamed from: r  reason: collision with root package name */
    public final Runnable f4316r;

    public C0328z0(Runnable runnable) {
        this.f4316r = runnable;
    }

    public final void run() {
        Runnable runnable = this.f4316r;
        try {
            runnable.run();
        } catch (Throwable th) {
            Level level = Level.SEVERE;
            f4315s.log(level, "Exception while executing runnable " + runnable, th);
            Object obj = o.f2519a;
            if (th instanceof RuntimeException) {
                throw ((RuntimeException) th);
            } else if (!(th instanceof Error)) {
                throw new AssertionError(th);
            } else {
                throw th;
            }
        }
    }

    public final String toString() {
        return "LogExceptionRunnable(" + this.f4316r + ")";
    }
}
