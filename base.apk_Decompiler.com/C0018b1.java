package B2;

import N0.h;
import android.os.Bundle;
import i2.y;
import io.flutter.plugins.firebase.analytics.Constants;
import java.util.Iterator;
import java.util.Objects;
import java.util.TreeSet;

/* renamed from: B2.b1  reason: case insensitive filesystem */
public final class C0018b1 implements Runnable {

    /* renamed from: r  reason: collision with root package name */
    public final /* synthetic */ int f977r;

    /* renamed from: s  reason: collision with root package name */
    public final /* synthetic */ Bundle f978s;

    /* renamed from: t  reason: collision with root package name */
    public final /* synthetic */ C0033g1 f979t;

    public C0018b1(C0033g1 g1Var, Bundle bundle, int i6) {
        this.f977r = i6;
        switch (i6) {
            case 1:
                this.f978s = bundle;
                Objects.requireNonNull(g1Var);
                this.f979t = g1Var;
                return;
            case 2:
                this.f979t = g1Var;
                this.f978s = bundle;
                return;
            default:
                this.f978s = bundle;
                Objects.requireNonNull(g1Var);
                this.f979t = g1Var;
                return;
        }
    }

    public final void run() {
        Bundle bundle;
        int i6;
        switch (this.f977r) {
            case 0:
                C0033g1 g1Var = this.f979t;
                g1Var.r();
                g1Var.s();
                Bundle bundle2 = this.f978s;
                String string = bundle2.getString(Constants.NAME);
                String string2 = bundle2.getString("origin");
                y.e(string);
                y.e(string2);
                y.h(bundle2.get("value"));
                C0088z0 z0Var = (C0088z0) g1Var.f768s;
                if (!z0Var.b()) {
                    Z z3 = z0Var.f1414w;
                    C0088z0.l(z3);
                    z3.f906F.f("Conditional property not set since app measurement is disabled");
                    return;
                }
                c2 c2Var = new c2(bundle2.getLong("triggered_timestamp"), bundle2.get("value"), string, string2);
                try {
                    f2 f2Var = z0Var.f1417z;
                    C0088z0.j(f2Var);
                    bundle2.getString("app_id");
                    C0081x S5 = f2Var.S(bundle2.getString("triggered_event_name"), bundle2.getBundle("triggered_event_params"), string2, 0, true);
                    C0088z0.j(f2Var);
                    bundle2.getString("app_id");
                    C0081x S6 = f2Var.S(bundle2.getString("timed_out_event_name"), bundle2.getBundle("timed_out_event_params"), string2, 0, true);
                    bundle2.getString("app_id");
                    C0081x S7 = f2Var.S(bundle2.getString("expired_event_name"), bundle2.getBundle("expired_event_params"), string2, 0, true);
                    z0Var.o().K(new C0028f(bundle2.getString("app_id"), string2, c2Var, bundle2.getLong("creation_timestamp"), false, bundle2.getString("trigger_event_name"), S6, bundle2.getLong("trigger_timeout"), S5, bundle2.getLong("time_to_live"), S7));
                    return;
                } catch (IllegalArgumentException unused) {
                    return;
                }
            case 1:
                C0033g1 g1Var2 = this.f979t;
                g1Var2.r();
                g1Var2.s();
                Bundle bundle3 = this.f978s;
                String string3 = bundle3.getString(Constants.NAME);
                y.e(string3);
                C0088z0 z0Var2 = (C0088z0) g1Var2.f768s;
                if (!z0Var2.b()) {
                    Z z6 = z0Var2.f1414w;
                    C0088z0.l(z6);
                    z6.f906F.f("Conditional property not cleared since app measurement is disabled");
                    return;
                }
                c2 c2Var2 = new c2(0, (Object) null, string3, "");
                try {
                    f2 f2Var2 = z0Var2.f1417z;
                    C0088z0.j(f2Var2);
                    bundle3.getString("app_id");
                    C0081x S8 = f2Var2.S(bundle3.getString("expired_event_name"), bundle3.getBundle("expired_event_params"), "", bundle3.getLong("creation_timestamp"), true);
                    String string4 = bundle3.getString("app_id");
                    z0Var2.o().K(new C0028f(string4, "", c2Var2, bundle3.getLong("creation_timestamp"), bundle3.getBoolean("active"), bundle3.getString("trigger_event_name"), (C0081x) null, bundle3.getLong("trigger_timeout"), (C0081x) null, bundle3.getLong("time_to_live"), S8));
                    return;
                } catch (IllegalArgumentException unused2) {
                    return;
                }
            default:
                C0033g1 g1Var3 = this.f979t;
                g1Var3.getClass();
                Bundle bundle4 = this.f978s;
                boolean isEmpty = bundle4.isEmpty();
                C0088z0 z0Var3 = (C0088z0) g1Var3.f768s;
                if (isEmpty) {
                    bundle = bundle4;
                } else {
                    C0047l0 l0Var = z0Var3.f1413v;
                    C0088z0.j(l0Var);
                    bundle = new Bundle(l0Var.f1220Q.D());
                    Iterator<String> it = bundle4.keySet().iterator();
                    while (true) {
                        boolean hasNext = it.hasNext();
                        h hVar = g1Var3.f1105O;
                        C0034h hVar2 = z0Var3.f1412u;
                        Z z7 = z0Var3.f1414w;
                        f2 f2Var3 = z0Var3.f1417z;
                        if (hasNext) {
                            String next = it.next();
                            Object obj = bundle4.get(next);
                            if (obj != null && !(obj instanceof String) && !(obj instanceof Long) && !(obj instanceof Double)) {
                                C0088z0.j(f2Var3);
                                if (f2.y0(obj)) {
                                    f2.H(hVar, (String) null, 27, (String) null, (String) null, 0);
                                }
                                C0088z0.l(z7);
                                z7.f904C.h(next, obj, "Invalid default event parameter type. Name, value");
                            } else if (f2.O(next)) {
                                C0088z0.l(z7);
                                z7.f904C.g("Invalid default event parameter name. Name", next);
                            } else if (obj == null) {
                                bundle.remove(next);
                            } else {
                                C0088z0.j(f2Var3);
                                hVar2.getClass();
                                if (f2Var3.z0("param", next, 500, obj)) {
                                    f2Var3.G(bundle, next, obj);
                                }
                            }
                        } else {
                            C0088z0.j(f2Var3);
                            f2 f2Var4 = ((C0088z0) hVar2.f768s).f1417z;
                            C0088z0.j(f2Var4);
                            if (f2Var4.V(201500000)) {
                                i6 = 100;
                            } else {
                                i6 = 25;
                            }
                            if (bundle.size() > i6) {
                                Iterator it2 = new TreeSet(bundle.keySet()).iterator();
                                int i7 = 0;
                                while (it2.hasNext()) {
                                    String str = (String) it2.next();
                                    i7++;
                                    if (i7 > i6) {
                                        bundle.remove(str);
                                    }
                                }
                                C0088z0.j(f2Var3);
                                f2.H(hVar, (String) null, 26, (String) null, (String) null, 0);
                                C0088z0.l(z7);
                                z7.f904C.f("Too many default event parameters set. Discarding beyond event parameter limit");
                            }
                        }
                    }
                }
                C0047l0 l0Var2 = z0Var3.f1413v;
                C0088z0.j(l0Var2);
                l0Var2.f1220Q.J(bundle);
                if (bundle4.isEmpty()) {
                    if (!z0Var3.f1412u.B((String) null, H.f688W0)) {
                        return;
                    }
                }
                z0Var3.o().w(bundle);
                return;
        }
    }
}
