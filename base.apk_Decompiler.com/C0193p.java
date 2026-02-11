package M4;

import java.util.Arrays;
import java.util.Locale;
import java.util.concurrent.TimeUnit;

/* renamed from: M4.p  reason: case insensitive filesystem */
public final class C0193p implements Comparable {

    /* renamed from: u  reason: collision with root package name */
    public static final C0185h f3203u = new C0185h(3);

    /* renamed from: v  reason: collision with root package name */
    public static final long f3204v;

    /* renamed from: w  reason: collision with root package name */
    public static final long f3205w;

    /* renamed from: x  reason: collision with root package name */
    public static final long f3206x = TimeUnit.SECONDS.toNanos(1);

    /* renamed from: r  reason: collision with root package name */
    public final C0185h f3207r;

    /* renamed from: s  reason: collision with root package name */
    public final long f3208s;

    /* renamed from: t  reason: collision with root package name */
    public volatile boolean f3209t;

    static {
        long nanos = TimeUnit.DAYS.toNanos(36500);
        f3204v = nanos;
        f3205w = -nanos;
    }

    public C0193p(long j) {
        boolean z3;
        C0185h hVar = f3203u;
        long nanoTime = System.nanoTime();
        this.f3207r = hVar;
        long min = Math.min(f3204v, Math.max(f3205w, j));
        this.f3208s = nanoTime + min;
        if (min <= 0) {
            z3 = true;
        } else {
            z3 = false;
        }
        this.f3209t = z3;
    }

    public final boolean a() {
        if (!this.f3209t) {
            long j = this.f3208s;
            this.f3207r.getClass();
            if (j - System.nanoTime() > 0) {
                return false;
            }
            this.f3209t = true;
        }
        return true;
    }

    public final long b() {
        TimeUnit timeUnit = TimeUnit.NANOSECONDS;
        this.f3207r.getClass();
        long nanoTime = System.nanoTime();
        if (!this.f3209t && this.f3208s - nanoTime <= 0) {
            this.f3209t = true;
        }
        return timeUnit.convert(this.f3208s - nanoTime, timeUnit);
    }

    public final int compareTo(Object obj) {
        C0193p pVar = (C0193p) obj;
        C0185h hVar = pVar.f3207r;
        C0185h hVar2 = this.f3207r;
        if (hVar2 == hVar) {
            int i6 = ((this.f3208s - pVar.f3208s) > 0 ? 1 : ((this.f3208s - pVar.f3208s) == 0 ? 0 : -1));
            if (i6 < 0) {
                return -1;
            }
            if (i6 > 0) {
                return 1;
            }
            return 0;
        }
        throw new AssertionError("Tickers (" + hVar2 + " and " + pVar.f3207r + ") don't match. Custom Ticker should only be used in tests!");
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C0193p)) {
            return false;
        }
        C0193p pVar = (C0193p) obj;
        C0185h hVar = this.f3207r;
        if (hVar != null ? hVar != pVar.f3207r : pVar.f3207r != null) {
            return false;
        }
        if (this.f3208s != pVar.f3208s) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return Arrays.asList(new Object[]{this.f3207r, Long.valueOf(this.f3208s)}).hashCode();
    }

    public final String toString() {
        TimeUnit timeUnit = TimeUnit.NANOSECONDS;
        long b6 = b();
        long abs = Math.abs(b6);
        long j = f3206x;
        long j5 = abs / j;
        long abs2 = Math.abs(b6) % j;
        StringBuilder sb = new StringBuilder();
        if (b6 < 0) {
            sb.append('-');
        }
        sb.append(j5);
        if (abs2 > 0) {
            sb.append(String.format(Locale.US, ".%09d", new Object[]{Long.valueOf(abs2)}));
        }
        sb.append("s from now");
        C0185h hVar = f3203u;
        C0185h hVar2 = this.f3207r;
        if (hVar2 != hVar) {
            sb.append(" (ticker=" + hVar2 + ")");
        }
        return sb.toString();
    }
}
