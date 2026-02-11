package B2;

import android.os.Handler;
import com.google.android.gms.internal.ads.C1440mt;
import i2.y;

/* renamed from: B2.q  reason: case insensitive filesystem */
public abstract class C0061q {

    /* renamed from: d  reason: collision with root package name */
    public static volatile C1440mt f1281d;

    /* renamed from: a  reason: collision with root package name */
    public final L0 f1282a;

    /* renamed from: b  reason: collision with root package name */
    public final C0058p f1283b;

    /* renamed from: c  reason: collision with root package name */
    public volatile long f1284c;

    public C0061q(L0 l02) {
        y.h(l02);
        this.f1282a = l02;
        this.f1283b = new C0058p(this, l02);
    }

    public abstract void a();

    public final void b(long j) {
        c();
        if (j >= 0) {
            L0 l02 = this.f1282a;
            l02.e().getClass();
            this.f1284c = System.currentTimeMillis();
            if (!d().postDelayed(this.f1283b, j)) {
                l02.a().f910x.g("Failed to schedule delayed post. time", Long.valueOf(j));
            }
        }
    }

    public final void c() {
        this.f1284c = 0;
        d().removeCallbacks(this.f1283b);
    }

    public final Handler d() {
        C1440mt mtVar;
        if (f1281d != null) {
            return f1281d;
        }
        synchronized (C0061q.class) {
            try {
                if (f1281d == null) {
                    f1281d = new C1440mt(this.f1282a.d().getMainLooper(), 1);
                }
                mtVar = f1281d;
            } catch (Throwable th) {
                throw th;
            }
        }
        return mtVar;
    }
}
