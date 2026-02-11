package B2;

import android.os.Handler;
import android.os.Looper;
import com.google.android.gms.internal.ads.C0986cd;
import com.google.android.gms.internal.ads.C1440mt;
import java.util.Objects;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import n2.C2488a;

public final class V0 implements Executor {

    /* renamed from: r  reason: collision with root package name */
    public final /* synthetic */ int f867r;

    /* renamed from: s  reason: collision with root package name */
    public final Object f868s;

    public /* synthetic */ V0(int i6, Object obj) {
        this.f867r = i6;
        this.f868s = obj;
    }

    public final void execute(Runnable runnable) {
        switch (this.f867r) {
            case 0:
                C0076v0 v0Var = ((C0088z0) ((C0033g1) this.f868s).f768s).f1415x;
                C0088z0.l(v0Var);
                v0Var.A(runnable);
                return;
            case 1:
                ((C1440mt) this.f868s).post(runnable);
                return;
            case 2:
                ((C1440mt) this.f868s).post(runnable);
                return;
            case 3:
                ((Handler) ((C0986cd) this.f868s).f13673u).post(runnable);
                return;
            default:
                ((ExecutorService) this.f868s).execute(new C2488a(runnable, 2));
                return;
        }
    }

    public V0() {
        this.f867r = 1;
        C1440mt mtVar = new C1440mt(Looper.getMainLooper(), 5, false);
        Looper.getMainLooper();
        this.f868s = mtVar;
    }

    public V0(C0033g1 g1Var) {
        this.f867r = 0;
        Objects.requireNonNull(g1Var);
        this.f868s = g1Var;
    }
}
