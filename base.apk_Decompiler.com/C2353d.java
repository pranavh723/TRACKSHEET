package i3;

import com.google.android.gms.internal.measurement.C2049g0;
import com.google.android.gms.internal.measurement.C2089o0;
import com.google.android.gms.internal.measurement.G;
import com.google.firebase.analytics.FirebaseAnalytics;
import java.util.Objects;
import java.util.concurrent.Callable;

/* renamed from: i3.d  reason: case insensitive filesystem */
public final class C2353d implements Callable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f19938a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ FirebaseAnalytics f19939b;

    public C2353d(FirebaseAnalytics firebaseAnalytics, int i6) {
        this.f19938a = i6;
        switch (i6) {
            case 1:
                Objects.requireNonNull(firebaseAnalytics);
                this.f19939b = firebaseAnalytics;
                return;
            default:
                Objects.requireNonNull(firebaseAnalytics);
                this.f19939b = firebaseAnalytics;
                return;
        }
    }

    public final Object call() {
        switch (this.f19938a) {
            case 0:
                C2089o0 o0Var = this.f19939b.f18772a;
                o0Var.getClass();
                G g6 = new G();
                o0Var.c(new C2049g0(o0Var, g6, 5));
                return g6.O(120000);
            default:
                C2089o0 o0Var2 = this.f19939b.f18772a;
                o0Var2.getClass();
                G g7 = new G();
                o0Var2.c(new C2049g0(o0Var2, g7, 6));
                return (Long) G.q1(g7.R(120000), Long.class);
        }
    }
}
