package B2;

import android.os.Bundle;
import java.util.Objects;

public final class Z0 implements Runnable {

    /* renamed from: r  reason: collision with root package name */
    public final /* synthetic */ String f913r;

    /* renamed from: s  reason: collision with root package name */
    public final /* synthetic */ String f914s;

    /* renamed from: t  reason: collision with root package name */
    public final /* synthetic */ long f915t;

    /* renamed from: u  reason: collision with root package name */
    public final /* synthetic */ Bundle f916u;

    /* renamed from: v  reason: collision with root package name */
    public final /* synthetic */ boolean f917v;

    /* renamed from: w  reason: collision with root package name */
    public final /* synthetic */ boolean f918w;

    /* renamed from: x  reason: collision with root package name */
    public final /* synthetic */ boolean f919x;

    /* renamed from: y  reason: collision with root package name */
    public final /* synthetic */ C0033g1 f920y;

    public Z0(C0033g1 g1Var, String str, String str2, long j, Bundle bundle, boolean z3, boolean z6, boolean z7) {
        this.f913r = str;
        this.f914s = str2;
        this.f915t = j;
        this.f916u = bundle;
        this.f917v = z3;
        this.f918w = z6;
        this.f919x = z7;
        Objects.requireNonNull(g1Var);
        this.f920y = g1Var;
    }

    public final void run() {
        this.f920y.A(this.f913r, this.f914s, this.f915t, this.f916u, this.f917v, this.f918w, this.f919x);
    }
}
