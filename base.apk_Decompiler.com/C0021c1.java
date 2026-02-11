package B2;

import java.util.Objects;

/* renamed from: B2.c1  reason: case insensitive filesystem */
public final class C0021c1 implements Runnable {

    /* renamed from: r  reason: collision with root package name */
    public final /* synthetic */ int f1001r;

    /* renamed from: s  reason: collision with root package name */
    public final /* synthetic */ P0 f1002s;

    /* renamed from: t  reason: collision with root package name */
    public final /* synthetic */ long f1003t;

    /* renamed from: u  reason: collision with root package name */
    public final /* synthetic */ boolean f1004u;

    /* renamed from: v  reason: collision with root package name */
    public final /* synthetic */ C0033g1 f1005v;

    public C0021c1(C0033g1 g1Var, P0 p02, long j, boolean z3, int i6) {
        this.f1001r = i6;
        switch (i6) {
            case 1:
                this.f1002s = p02;
                this.f1003t = j;
                this.f1004u = z3;
                Objects.requireNonNull(g1Var);
                this.f1005v = g1Var;
                return;
            default:
                this.f1002s = p02;
                this.f1003t = j;
                this.f1004u = z3;
                Objects.requireNonNull(g1Var);
                this.f1005v = g1Var;
                return;
        }
    }

    public final void run() {
        switch (this.f1001r) {
            case 0:
                P0 p02 = this.f1002s;
                C0033g1 g1Var = this.f1005v;
                g1Var.v(p02);
                g1Var.G(p02, this.f1003t, this.f1004u);
                return;
            default:
                P0 p03 = this.f1002s;
                C0033g1 g1Var2 = this.f1005v;
                g1Var2.v(p03);
                g1Var2.G(p03, this.f1003t, this.f1004u);
                return;
        }
    }
}
