package B2;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import i2.y;

/* renamed from: B2.g0  reason: case insensitive filesystem */
public final class C0032g0 extends BroadcastReceiver {

    /* renamed from: a  reason: collision with root package name */
    public final Z1 f1090a;

    /* renamed from: b  reason: collision with root package name */
    public boolean f1091b;

    /* renamed from: c  reason: collision with root package name */
    public boolean f1092c;

    public C0032g0(Z1 z12) {
        y.h(z12);
        this.f1090a = z12;
    }

    public final void a() {
        Z1 z12 = this.f1090a;
        z12.k0();
        z12.c().r();
        z12.c().r();
        if (this.f1091b) {
            z12.a().f906F.f("Unregistering connectivity change receiver");
            this.f1091b = false;
            this.f1092c = false;
            try {
                z12.f924C.f1409r.unregisterReceiver(this);
            } catch (IllegalArgumentException e4) {
                z12.a().f910x.g("Failed to unregister the network broadcast receiver", e4);
            }
        }
    }

    public final void onReceive(Context context, Intent intent) {
        Z1 z12 = this.f1090a;
        z12.k0();
        String action = intent.getAction();
        z12.a().f906F.g("NetworkBroadcastReceiver received action", action);
        if ("android.net.conn.CONNECTIVITY_CHANGE".equals(action)) {
            C0023d0 d0Var = z12.f947s;
            Z1.S(d0Var);
            boolean L6 = d0Var.L();
            if (this.f1092c != L6) {
                this.f1092c = L6;
                z12.c().A(new C0026e0(this, L6));
                return;
            }
            return;
        }
        z12.a().f902A.g("NetworkBroadcastReceiver received unknown action", action);
    }
}
