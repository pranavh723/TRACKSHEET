package B2;

import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import androidx.fragment.app.C0564w;
import com.google.android.gms.internal.measurement.C2087n3;
import com.google.android.gms.internal.measurement.C2092o3;
import com.google.android.gms.internal.measurement.K0;
import i2.y;
import java.util.ArrayList;
import java.util.Objects;

public final class B0 implements Runnable {

    /* renamed from: r  reason: collision with root package name */
    public final /* synthetic */ int f562r;

    /* renamed from: s  reason: collision with root package name */
    public final /* synthetic */ h2 f563s;

    /* renamed from: t  reason: collision with root package name */
    public final /* synthetic */ I0 f564t;

    public /* synthetic */ B0(I0 i02, h2 h2Var, int i6, boolean z3) {
        this.f562r = i6;
        this.f564t = i02;
        this.f563s = h2Var;
    }

    public final void run() {
        switch (this.f562r) {
            case 0:
                I0 i02 = this.f564t;
                i02.f761r.A();
                i02.f761r.W(this.f563s);
                return;
            case 1:
                I0 i03 = this.f564t;
                i03.f761r.A();
                Z1 z12 = i03.f761r;
                z12.c().r();
                z12.k0();
                h2 h2Var = this.f563s;
                y.h(h2Var);
                String str = h2Var.f1142r;
                y.e(str);
                int i6 = 0;
                if (z12.d0().B((String) null, H.f752z0)) {
                    z12.e().getClass();
                    long currentTimeMillis = System.currentTimeMillis();
                    int z3 = z12.d0().z((String) null, H.f719i0);
                    z12.d0();
                    long longValue = currentTimeMillis - ((Long) H.f706e.a((Object) null)).longValue();
                    while (i6 < z3 && z12.G((String) null, longValue)) {
                        i6++;
                    }
                } else {
                    z12.d0();
                    long intValue = (long) ((Integer) H.f724l.a((Object) null)).intValue();
                    while (((long) i6) < intValue && z12.G(str, 0)) {
                        i6++;
                    }
                }
                if (z12.d0().B((String) null, H.f648A0)) {
                    z12.c().r();
                    z12.F();
                }
                int b6 = C0564w.b(h2Var.f1141V);
                W1 w12 = z12.f922A;
                w12.r();
                if (b6 == 2 && !W1.u(str)) {
                    C0064r0 r0Var = w12.f835t.f946r;
                    Z1.S(r0Var);
                    K0 D5 = r0Var.D(str);
                    if (D5 != null && D5.D() && !D5.E().q().isEmpty()) {
                        z12.a().f906F.g("[sgtm] Going background, trigger client side upload. appId", str);
                        z12.e().getClass();
                        z12.r(str, System.currentTimeMillis());
                        return;
                    }
                    return;
                }
                return;
            case 2:
                I0 i04 = this.f564t;
                i04.f761r.A();
                Z1 z13 = i04.f761r;
                z13.c().r();
                z13.k0();
                h2 h2Var2 = this.f563s;
                y.e(h2Var2.f1142r);
                z13.a0(h2Var2);
                return;
            case 3:
                I0 i05 = this.f564t;
                i05.f761r.A();
                Z1 z14 = i05.f761r;
                if (z14.f935P != null) {
                    ArrayList arrayList = new ArrayList();
                    z14.f936Q = arrayList;
                    arrayList.addAll(z14.f935P);
                }
                C0055o oVar = z14.f948t;
                Z1.S(oVar);
                C0088z0 z0Var = (C0088z0) oVar.f768s;
                h2 h2Var3 = this.f563s;
                String str2 = h2Var3.f1142r;
                y.h(str2);
                y.e(str2);
                oVar.r();
                oVar.s();
                try {
                    SQLiteDatabase i06 = oVar.i0();
                    String[] strArr = {str2};
                    int delete = i06.delete("apps", "app_id=?", strArr) + i06.delete("events", "app_id=?", strArr) + i06.delete("events_snapshot", "app_id=?", strArr) + i06.delete("user_attributes", "app_id=?", strArr) + i06.delete("conditional_properties", "app_id=?", strArr) + i06.delete("raw_events", "app_id=?", strArr) + i06.delete("raw_events_metadata", "app_id=?", strArr) + i06.delete("queue", "app_id=?", strArr) + i06.delete("audience_filter_values", "app_id=?", strArr) + i06.delete("main_event_params", "app_id=?", strArr) + i06.delete("default_event_params", "app_id=?", strArr) + i06.delete("trigger_uris", "app_id=?", strArr) + i06.delete("upload_queue", "app_id=?", strArr);
                    C2092o3 o3Var = (C2092o3) C2087n3.f18497s.f18498r.f2518r;
                    if (z0Var.f1412u.B((String) null, H.f720i1)) {
                        delete += i06.delete("no_data_mode_events", "app_id=?", strArr);
                    }
                    if (delete > 0) {
                        Z z6 = z0Var.f1414w;
                        C0088z0.l(z6);
                        z6.f906F.h(str2, Integer.valueOf(delete), "Reset analytics data. app, records");
                    }
                } catch (SQLiteException e4) {
                    Z z7 = z0Var.f1414w;
                    C0088z0.l(z7);
                    z7.f910x.h(Z.z(str2), e4, "Error resetting analytics data. appId, error");
                }
                if (h2Var3.f1149y) {
                    z14.W(h2Var3);
                    return;
                }
                return;
            case 4:
                I0 i07 = this.f564t;
                i07.f761r.A();
                Z1 z15 = i07.f761r;
                z15.c().r();
                z15.k0();
                h2 h2Var4 = this.f563s;
                y.e(h2Var4.f1142r);
                z15.l0(h2Var4);
                z15.m0(h2Var4);
                return;
            case 5:
                Z1 z16 = this.f564t.f761r;
                z16.A();
                z16.m0(this.f563s);
                return;
            default:
                Z1 z17 = this.f564t.f761r;
                z17.A();
                z17.l0(this.f563s);
                return;
        }
    }

    public B0(I0 i02, h2 h2Var, int i6) {
        this.f562r = i6;
        switch (i6) {
            case 1:
                this.f563s = h2Var;
                Objects.requireNonNull(i02);
                this.f564t = i02;
                return;
            case 2:
                this.f563s = h2Var;
                Objects.requireNonNull(i02);
                this.f564t = i02;
                return;
            case 3:
                this.f563s = h2Var;
                Objects.requireNonNull(i02);
                this.f564t = i02;
                return;
            case 4:
                this.f563s = h2Var;
                Objects.requireNonNull(i02);
                this.f564t = i02;
                return;
            default:
                this.f563s = h2Var;
                Objects.requireNonNull(i02);
                this.f564t = i02;
                return;
        }
    }
}
