package B2;

import android.content.SharedPreferences;
import i2.y;
import java.util.Objects;

/* renamed from: B2.f1  reason: case insensitive filesystem */
public final /* synthetic */ class C0030f1 implements SharedPreferences.OnSharedPreferenceChangeListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ C0033g1 f1081a;

    public /* synthetic */ C0030f1(C0033g1 g1Var) {
        this.f1081a = g1Var;
    }

    public final void onSharedPreferenceChanged(SharedPreferences sharedPreferences, String str) {
        C0033g1 g1Var = this.f1081a;
        C0088z0 z0Var = (C0088z0) g1Var.f768s;
        boolean B6 = z0Var.f1412u.B((String) null, H.f693Z0);
        Z z3 = z0Var.f1414w;
        if (!B6) {
            if (Objects.equals(str, "IABTCF_TCString")) {
                C0088z0.l(z3);
                z3.f906F.f("IABTCF_TCString change picked up in listener.");
                U0 u02 = g1Var.f1104N;
                y.h(u02);
                u02.b(500);
            }
        } else if (Objects.equals(str, "IABTCF_TCString") || Objects.equals(str, "IABTCF_gdprApplies") || Objects.equals(str, "IABTCF_EnableAdvertiserConsentMode")) {
            C0088z0.l(z3);
            z3.f906F.f("IABTCF_TCString change picked up in listener.");
            U0 u03 = g1Var.f1104N;
            y.h(u03);
            u03.b(500);
        }
    }
}
