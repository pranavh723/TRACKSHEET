package O4;

import java.util.concurrent.atomic.AtomicLong;
import java.util.logging.Logger;
import w4.C2801C;

/* renamed from: O4.e  reason: case insensitive filesystem */
public final class C0265e {

    /* renamed from: c  reason: collision with root package name */
    public static final Logger f4099c = Logger.getLogger(C0265e.class.getName());

    /* renamed from: a  reason: collision with root package name */
    public final String f4100a;

    /* renamed from: b  reason: collision with root package name */
    public final AtomicLong f4101b;

    public C0265e(long j) {
        boolean z3;
        AtomicLong atomicLong = new AtomicLong();
        this.f4101b = atomicLong;
        if (j > 0) {
            z3 = true;
        } else {
            z3 = false;
        }
        C2801C.f("value must be positive", z3);
        this.f4100a = "keepalive time nanos";
        atomicLong.set(j);
    }
}
