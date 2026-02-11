package B2;

import A.j;
import N0.h;
import android.os.Looper;
import android.os.SystemClock;
import com.google.android.gms.internal.ads.C1440mt;
import java.util.Objects;

public final class K1 extends J {

    /* renamed from: u  reason: collision with root package name */
    public C1440mt f774u;

    /* renamed from: v  reason: collision with root package name */
    public boolean f775v = true;

    /* renamed from: w  reason: collision with root package name */
    public final h f776w;

    /* renamed from: x  reason: collision with root package name */
    public final J1 f777x;

    /* renamed from: y  reason: collision with root package name */
    public final j f778y;

    /* JADX WARNING: type inference failed for: r3v2, types: [N0.h, java.lang.Object] */
    /* JADX WARNING: type inference failed for: r3v3, types: [java.lang.Object, B2.J1] */
    public K1(C0088z0 z0Var) {
        super(z0Var);
        ? obj = new Object();
        Objects.requireNonNull(this);
        obj.f3354r = this;
        this.f776w = obj;
        ? obj2 = new Object();
        Objects.requireNonNull(this);
        obj2.f772u = this;
        C0088z0 z0Var2 = (C0088z0) this.f768s;
        obj2.f771t = new I1((J1) obj2, (L0) z0Var2);
        z0Var2.f1392B.getClass();
        long elapsedRealtime = SystemClock.elapsedRealtime();
        obj2.f769r = elapsedRealtime;
        obj2.f770s = elapsedRealtime;
        this.f777x = obj2;
        this.f778y = new j(this);
    }

    public final boolean u() {
        return false;
    }

    public final void v() {
        r();
        if (this.f774u == null) {
            this.f774u = new C1440mt(Looper.getMainLooper(), 1);
        }
    }
}
