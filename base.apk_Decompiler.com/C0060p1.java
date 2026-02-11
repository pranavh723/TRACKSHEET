package B2;

import android.os.Bundle;
import java.util.Objects;

/* renamed from: B2.p1  reason: case insensitive filesystem */
public final class C0060p1 implements Runnable {

    /* renamed from: r  reason: collision with root package name */
    public final /* synthetic */ C0057o1 f1276r;

    /* renamed from: s  reason: collision with root package name */
    public final /* synthetic */ C0057o1 f1277s;

    /* renamed from: t  reason: collision with root package name */
    public final /* synthetic */ long f1278t;

    /* renamed from: u  reason: collision with root package name */
    public final /* synthetic */ boolean f1279u;

    /* renamed from: v  reason: collision with root package name */
    public final /* synthetic */ C0068s1 f1280v;

    public C0060p1(C0068s1 s1Var, C0057o1 o1Var, C0057o1 o1Var2, long j, boolean z3) {
        this.f1276r = o1Var;
        this.f1277s = o1Var2;
        this.f1278t = j;
        this.f1279u = z3;
        Objects.requireNonNull(s1Var);
        this.f1280v = s1Var;
    }

    public final void run() {
        this.f1280v.B(this.f1276r, this.f1277s, this.f1278t, this.f1279u, (Bundle) null);
    }
}
