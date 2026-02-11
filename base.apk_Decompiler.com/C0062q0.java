package B2;

import L1.l;
import L1.m;
import P1.G;
import P1.K;
import W1.C0427a;
import android.net.Uri;
import com.google.android.gms.internal.ads.C1102f4;
import com.google.android.gms.internal.ads.C1146g4;
import com.google.android.gms.internal.ads.S4;
import com.google.android.gms.internal.ads.T4;
import com.google.android.gms.internal.measurement.O1;
import java.util.Objects;
import java.util.concurrent.Callable;

/* renamed from: B2.q0  reason: case insensitive filesystem */
public final /* synthetic */ class C0062q0 implements Callable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f1285a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Object f1286b;

    public /* synthetic */ C0062q0(int i6, Object obj) {
        this.f1285a = i6;
        this.f1286b = obj;
    }

    /* JADX WARNING: type inference failed for: r2v0, types: [java.lang.Object, com.google.android.gms.internal.measurement.L1] */
    public final Object call() {
        Object obj = this.f1286b;
        switch (this.f1285a) {
            case 0:
                return new O1(((C0064r0) obj).f1297C);
            case 1:
                I0 i02 = (I0) obj;
                i02.f761r.A();
                C0023d0 d0Var = i02.f761r.f953y;
                Z1.S(d0Var);
                d0Var.r();
                throw new IllegalStateException("Unexpected call on client side");
            case 2:
                l lVar = (l) obj;
                String str = lVar.f2697r.f5011r;
                ? obj2 = new Object();
                obj2.f18173s = str;
                obj2.f18172r = false;
                obj2.f18174t = C1102f4.x();
                int i6 = C1146g4.zza;
                return new T4(S4.u(lVar.f2700u, obj2));
            case 3:
                G g6 = K.f4520l;
                K k5 = m.f2706B.f2710c;
                return K.l((Uri) obj);
            default:
                return ((C0427a) obj).getViewSignals();
        }
    }

    public C0062q0(I0 i02, C0081x xVar, String str) {
        this.f1285a = 1;
        Objects.requireNonNull(i02);
        this.f1286b = i02;
    }
}
