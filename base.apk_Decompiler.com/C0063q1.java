package B2;

import java.util.Objects;

/* renamed from: B2.q1  reason: case insensitive filesystem */
public final class C0063q1 implements Runnable {

    /* renamed from: r  reason: collision with root package name */
    public final /* synthetic */ int f1287r;

    /* renamed from: s  reason: collision with root package name */
    public final /* synthetic */ C0068s1 f1288s;

    public C0063q1(C0068s1 s1Var, int i6) {
        this.f1287r = i6;
        switch (i6) {
            case 1:
                Objects.requireNonNull(s1Var);
                this.f1288s = s1Var;
                return;
            default:
                Objects.requireNonNull(s1Var);
                this.f1288s = s1Var;
                return;
        }
    }

    public final void run() {
        switch (this.f1287r) {
            case 0:
                C0068s1 s1Var = this.f1288s;
                s1Var.f1319w = s1Var.f1314B;
                return;
            default:
                this.f1288s.f1314B = null;
                return;
        }
    }
}
