package B2;

import android.app.BroadcastOptions;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.SystemClock;
import java.util.Objects;

public final class I1 extends C0061q {

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ int f764e = 0;

    /* renamed from: f  reason: collision with root package name */
    public final /* synthetic */ Object f765f;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public I1(J1 j12, L0 l02) {
        super(l02);
        Objects.requireNonNull(j12);
        this.f765f = j12;
    }

    public final void a() {
        switch (this.f764e) {
            case 0:
                J1 j12 = (J1) this.f765f;
                K1 k12 = (K1) j12.f772u;
                k12.r();
                C0088z0 z0Var = (C0088z0) k12.f768s;
                z0Var.f1392B.getClass();
                j12.a(false, false, SystemClock.elapsedRealtime());
                A a6 = z0Var.E;
                C0088z0.i(a6);
                z0Var.f1392B.getClass();
                a6.u(SystemClock.elapsedRealtime());
                return;
            case 1:
                P1 p12 = (P1) this.f765f;
                p12.v();
                Z z3 = ((C0088z0) p12.f768s).f1414w;
                C0088z0.l(z3);
                z3.f906F.f("Starting upload from DelayedRunnable");
                p12.f835t.q();
                return;
            default:
                Z1 z12 = (Z1) this.f765f;
                z12.c().r();
                String str = (String) z12.f928H.pollFirst();
                if (str != null) {
                    z12.e().getClass();
                    z12.f944Z = SystemClock.elapsedRealtime();
                    z12.a().f906F.g("Sending trigger URI notification to app", str);
                    Intent intent = new Intent();
                    intent.setAction("com.google.android.gms.measurement.TRIGGERS_AVAILABLE");
                    intent.setPackage(str);
                    Context context = z12.f924C.f1409r;
                    if (Build.VERSION.SDK_INT < 34) {
                        context.sendBroadcast(intent);
                    } else {
                        context.sendBroadcast(intent, (String) null, BroadcastOptions.makeBasic().setShareIdentityEnabled(true).toBundle());
                    }
                }
                z12.F();
                return;
        }
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public I1(P1 p12, L0 l02) {
        super(l02);
        Objects.requireNonNull(p12);
        this.f765f = p12;
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public I1(Z1 z12, L0 l02) {
        super(l02);
        Objects.requireNonNull(z12);
        this.f765f = z12;
    }
}
