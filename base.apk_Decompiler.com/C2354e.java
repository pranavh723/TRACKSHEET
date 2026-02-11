package i3;

import B2.C0036h1;
import android.os.Bundle;
import com.google.android.gms.internal.measurement.C2019a0;
import com.google.android.gms.internal.measurement.C2049g0;
import com.google.android.gms.internal.measurement.C2089o0;
import com.google.android.gms.internal.measurement.G;
import com.google.android.gms.internal.measurement.X;
import com.google.android.gms.internal.measurement.Y;
import com.google.android.gms.internal.measurement.Z;
import java.util.List;
import java.util.Map;

/* renamed from: i3.e  reason: case insensitive filesystem */
public final class C2354e implements C0036h1 {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ C2089o0 f19940a;

    public C2354e(C2089o0 o0Var) {
        this.f19940a = o0Var;
    }

    public final List T(String str, String str2) {
        return this.f19940a.f(str, str2);
    }

    public final int W(String str) {
        return this.f19940a.b(str);
    }

    public final void X(String str, String str2, Bundle bundle) {
        C2089o0 o0Var = this.f19940a;
        o0Var.c(new X(o0Var, str, str2, bundle, true));
    }

    public final void Y(String str) {
        C2089o0 o0Var = this.f19940a;
        o0Var.c(new C2019a0(o0Var, str, 1));
    }

    public final void Z(String str, String str2, Bundle bundle) {
        C2089o0 o0Var = this.f19940a;
        o0Var.c(new Z(o0Var, str, str2, bundle));
    }

    public final void a0(Bundle bundle) {
        C2089o0 o0Var = this.f19940a;
        o0Var.c(new Y(o0Var, bundle, 0));
    }

    public final void b0(String str) {
        C2089o0 o0Var = this.f19940a;
        o0Var.c(new C2019a0(o0Var, str, 2));
    }

    public final Map c0(String str, String str2, boolean z3) {
        return this.f19940a.a(str, str2, z3);
    }

    public final String d() {
        C2089o0 o0Var = this.f19940a;
        G g6 = new G();
        o0Var.c(new C2049g0(o0Var, g6, 4));
        return g6.O(500);
    }

    public final String g() {
        C2089o0 o0Var = this.f19940a;
        G g6 = new G();
        o0Var.c(new C2049g0(o0Var, g6, 3));
        return g6.O(500);
    }

    public final String i() {
        C2089o0 o0Var = this.f19940a;
        G g6 = new G();
        o0Var.c(new C2049g0(o0Var, g6, 1));
        return g6.O(50);
    }

    public final String k() {
        C2089o0 o0Var = this.f19940a;
        G g6 = new G();
        o0Var.c(new C2049g0(o0Var, g6, 0));
        return g6.O(500);
    }

    public final long l() {
        return this.f19940a.g();
    }
}
