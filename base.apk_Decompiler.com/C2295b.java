package g1;

import D0.a;
import D0.c;
import P5.d;
import Y0.B;
import Y0.C0458a;
import Y0.C0462e;
import Y0.C0468k;
import Y0.I;
import Y0.M;
import Y0.P;
import a.C0491a;
import android.support.v4.media.session.b;
import androidx.work.impl.WorkDatabase;
import h1.g;
import java.util.ArrayList;
import java.util.List;
import m5.l;
import n.C2477s;
import n5.h;
import v5.e;
import x3.u0;

/* renamed from: g1.b  reason: case insensitive filesystem */
public final /* synthetic */ class C2295b implements l {

    /* renamed from: r  reason: collision with root package name */
    public final /* synthetic */ int f19522r;

    /* renamed from: s  reason: collision with root package name */
    public final /* synthetic */ String f19523s;

    public /* synthetic */ C2295b(String str, int i6) {
        this.f19522r = i6;
        this.f19523s = str;
    }

    /* JADX INFO: finally extract failed */
    /* JADX WARNING: type inference failed for: r8v3, types: [g1.p, java.lang.Object] */
    public final Object d(Object obj) {
        boolean z3;
        boolean z6;
        boolean z7;
        Long l5;
        r rVar;
        boolean z8;
        String j;
        Integer num;
        Boolean bool;
        boolean z9;
        boolean z10;
        boolean z11;
        boolean z12;
        boolean z13;
        M m6;
        Integer num2;
        Y4.l lVar = Y4.l.f6971a;
        String str = this.f19523s;
        switch (this.f19522r) {
            case 0:
                a aVar = (a) obj;
                h.e("_connection", aVar);
                c V6 = aVar.V("SELECT COUNT(*)>0 FROM dependency WHERE prerequisite_id=?");
                try {
                    V6.G(1, str);
                    if (V6.O()) {
                        z6 = false;
                        if (((int) V6.E(0)) != 0) {
                            z3 = true;
                            V6.close();
                            return Boolean.valueOf(z3);
                        }
                    } else {
                        z6 = false;
                    }
                    z3 = z6;
                    V6.close();
                    return Boolean.valueOf(z3);
                } catch (Throwable th) {
                    V6.close();
                    throw th;
                }
            case 1:
                a aVar2 = (a) obj;
                h.e("_connection", aVar2);
                c V7 = aVar2.V("SELECT work_spec_id FROM dependency WHERE prerequisite_id=?");
                try {
                    V7.G(1, str);
                    ArrayList arrayList = new ArrayList();
                    while (V7.O()) {
                        arrayList.add(V7.j(0));
                    }
                    return arrayList;
                } finally {
                    V7.close();
                }
            case 2:
                a aVar3 = (a) obj;
                h.e("_connection", aVar3);
                c V8 = aVar3.V("SELECT COUNT(*)=0 FROM dependency WHERE work_spec_id=? AND prerequisite_id IN (SELECT id FROM workspec WHERE state!=2)");
                try {
                    V8.G(1, str);
                    if (!V8.O() || ((int) V8.E(0)) == 0) {
                        z7 = false;
                    } else {
                        z7 = true;
                    }
                    V8.close();
                    return Boolean.valueOf(z7);
                } catch (Throwable th2) {
                    V8.close();
                    throw th2;
                }
            case 3:
                a aVar4 = (a) obj;
                h.e("_connection", aVar4);
                c V9 = aVar4.V("SELECT long_value FROM Preference where `key`=?");
                try {
                    V9.G(1, str);
                    if (!V9.O() || V9.M(0)) {
                        l5 = null;
                    } else {
                        l5 = Long.valueOf(V9.E(0));
                    }
                    return l5;
                } finally {
                    V9.close();
                }
            case 4:
                a aVar5 = (a) obj;
                h.e("_connection", aVar5);
                c V10 = aVar5.V("DELETE FROM SystemIdInfo where work_spec_id=?");
                try {
                    V10.G(1, str);
                    V10.O();
                    return lVar;
                } finally {
                    V10.close();
                }
            case 5:
                a aVar6 = (a) obj;
                h.e("_connection", aVar6);
                c V11 = aVar6.V("SELECT name FROM workname WHERE work_spec_id=?");
                try {
                    V11.G(1, str);
                    ArrayList arrayList2 = new ArrayList();
                    while (V11.O()) {
                        arrayList2.add(V11.j(0));
                    }
                    return arrayList2;
                } finally {
                    V11.close();
                }
            case 6:
                a aVar7 = (a) obj;
                h.e("_connection", aVar7);
                c V12 = aVar7.V("DELETE from WorkProgress where work_spec_id=?");
                try {
                    V12.G(1, str);
                    V12.O();
                    return lVar;
                } finally {
                    V12.close();
                }
            case 7:
                a aVar8 = (a) obj;
                h.e("_connection", aVar8);
                c V13 = aVar8.V("SELECT * FROM workspec WHERE id=?");
                try {
                    V13.G(1, str);
                    int n6 = C0491a.n(V13, "id");
                    int n7 = C0491a.n(V13, "state");
                    int n8 = C0491a.n(V13, "worker_class_name");
                    int n9 = C0491a.n(V13, "input_merger_class_name");
                    int n10 = C0491a.n(V13, "input");
                    int n11 = C0491a.n(V13, "output");
                    int n12 = C0491a.n(V13, "initial_delay");
                    int n13 = C0491a.n(V13, "interval_duration");
                    int n14 = C0491a.n(V13, "flex_duration");
                    int n15 = C0491a.n(V13, "run_attempt_count");
                    int n16 = C0491a.n(V13, "backoff_policy");
                    int n17 = C0491a.n(V13, "backoff_delay_duration");
                    int n18 = C0491a.n(V13, "last_enqueue_time");
                    int n19 = C0491a.n(V13, "minimum_retention_duration");
                    int n20 = C0491a.n(V13, "schedule_requested_at");
                    int n21 = C0491a.n(V13, "run_in_foreground");
                    int n22 = C0491a.n(V13, "out_of_quota_policy");
                    int n23 = C0491a.n(V13, "period_count");
                    int n24 = C0491a.n(V13, "generation");
                    int n25 = C0491a.n(V13, "next_schedule_time_override");
                    int n26 = C0491a.n(V13, "next_schedule_time_override_generation");
                    int n27 = C0491a.n(V13, "stop_reason");
                    int n28 = C0491a.n(V13, "trace_tag");
                    int n29 = C0491a.n(V13, "backoff_on_system_interruptions");
                    int n30 = C0491a.n(V13, "required_network_type");
                    int n31 = C0491a.n(V13, "required_network_request");
                    int n32 = C0491a.n(V13, "requires_charging");
                    int n33 = C0491a.n(V13, "requires_device_idle");
                    int n34 = C0491a.n(V13, "requires_battery_not_low");
                    int n35 = C0491a.n(V13, "requires_storage_not_low");
                    int n36 = C0491a.n(V13, "trigger_content_update_delay");
                    int n37 = C0491a.n(V13, "trigger_max_content_delay");
                    int n38 = C0491a.n(V13, "content_uri_triggers");
                    if (V13.O()) {
                        String j5 = V13.j(n6);
                        int i6 = n38;
                        M r6 = u0.r((int) V13.E(n7));
                        String j6 = V13.j(n8);
                        String j7 = V13.j(n9);
                        byte[] x6 = V13.x(n10);
                        C0468k kVar = C0468k.f6836b;
                        C0468k r7 = b.r(x6);
                        C0468k r8 = b.r(V13.x(n11));
                        long E = V13.E(n12);
                        long E6 = V13.E(n13);
                        long E7 = V13.E(n14);
                        int E8 = (int) V13.E(n15);
                        C0458a o6 = u0.o((int) V13.E(n16));
                        long E9 = V13.E(n17);
                        long E10 = V13.E(n18);
                        long E11 = V13.E(n19);
                        long E12 = V13.E(n20);
                        if (((int) V13.E(n21)) != 0) {
                            z8 = true;
                        } else {
                            z8 = false;
                        }
                        I q6 = u0.q((int) V13.E(n22));
                        int E13 = (int) V13.E(n23);
                        int E14 = (int) V13.E(n24);
                        long E15 = V13.E(n25);
                        int E16 = (int) V13.E(n26);
                        int E17 = (int) V13.E(n27);
                        int i7 = n28;
                        if (V13.M(i7)) {
                            j = null;
                        } else {
                            j = V13.j(i7);
                        }
                        int i8 = n29;
                        if (V13.M(i8)) {
                            num = null;
                        } else {
                            num = Integer.valueOf((int) V13.E(i8));
                        }
                        if (num != null) {
                            if (num.intValue() != 0) {
                                z13 = true;
                            } else {
                                z13 = false;
                            }
                            bool = Boolean.valueOf(z13);
                        } else {
                            bool = null;
                        }
                        B p6 = u0.p((int) V13.E(n30));
                        g D5 = u0.D(V13.x(n31));
                        if (((int) V13.E(n32)) != 0) {
                            z9 = true;
                        } else {
                            z9 = false;
                        }
                        if (((int) V13.E(n33)) != 0) {
                            z10 = true;
                        } else {
                            z10 = false;
                        }
                        if (((int) V13.E(n34)) != 0) {
                            z11 = true;
                        } else {
                            z11 = false;
                        }
                        if (((int) V13.E(n35)) != 0) {
                            z12 = true;
                        } else {
                            z12 = false;
                        }
                        rVar = new r(j5, r6, j6, j7, r7, r8, E, E6, E7, new C0462e(D5, p6, z9, z10, z11, z12, V13.E(n36), V13.E(n37), u0.b(V13.x(i6))), E8, o6, E9, E10, E11, E12, z8, q6, E13, E14, E15, E16, E17, j, bool);
                    } else {
                        rVar = null;
                    }
                    V13.close();
                    return rVar;
                } catch (Throwable th3) {
                    V13.close();
                    throw th3;
                }
            case 8:
                a aVar9 = (a) obj;
                h.e("_connection", aVar9);
                c V14 = aVar9.V("SELECT state FROM workspec WHERE id=?");
                try {
                    V14.G(1, str);
                    if (V14.O()) {
                        if (V14.M(0)) {
                            num2 = null;
                        } else {
                            num2 = Integer.valueOf((int) V14.E(0));
                        }
                        if (num2 != null) {
                            m6 = u0.r(num2.intValue());
                            return m6;
                        }
                    }
                    m6 = null;
                    return m6;
                } finally {
                    V14.close();
                }
            case 9:
                a aVar10 = (a) obj;
                h.e("_connection", aVar10);
                c V15 = aVar10.V("SELECT id FROM workspec WHERE state NOT IN (2, 3, 5) AND id IN (SELECT work_spec_id FROM workname WHERE name=?)");
                try {
                    V15.G(1, str);
                    ArrayList arrayList3 = new ArrayList();
                    while (V15.O()) {
                        arrayList3.add(V15.j(0));
                    }
                    return arrayList3;
                } finally {
                    V15.close();
                }
            case 10:
                a aVar11 = (a) obj;
                h.e("_connection", aVar11);
                c V16 = aVar11.V("UPDATE workspec SET stop_reason = CASE WHEN state=1 THEN 1 ELSE -256 END, state=5 WHERE id=?");
                try {
                    V16.G(1, str);
                    V16.O();
                    int q7 = P.q(aVar11);
                    V16.close();
                    return Integer.valueOf(q7);
                } catch (Throwable th4) {
                    V16.close();
                    throw th4;
                }
            case 11:
                a aVar12 = (a) obj;
                h.e("_connection", aVar12);
                c V17 = aVar12.V("SELECT id FROM workspec WHERE state NOT IN (2, 3, 5) AND id IN (SELECT work_spec_id FROM worktag WHERE tag=?)");
                try {
                    V17.G(1, str);
                    ArrayList arrayList4 = new ArrayList();
                    while (V17.O()) {
                        arrayList4.add(V17.j(0));
                    }
                    return arrayList4;
                } finally {
                    V17.close();
                }
            case 12:
                a aVar13 = (a) obj;
                h.e("_connection", aVar13);
                c V18 = aVar13.V("UPDATE workspec SET run_attempt_count=0 WHERE id=?");
                try {
                    V18.G(1, str);
                    V18.O();
                    int q8 = P.q(aVar13);
                    V18.close();
                    return Integer.valueOf(q8);
                } catch (Throwable th5) {
                    V18.close();
                    throw th5;
                }
            case 13:
                a aVar14 = (a) obj;
                h.e("_connection", aVar14);
                c V19 = aVar14.V("UPDATE workspec SET period_count=period_count+1 WHERE id=?");
                try {
                    V19.G(1, str);
                    V19.O();
                    return lVar;
                } finally {
                    V19.close();
                }
            case 14:
                a aVar15 = (a) obj;
                h.e("_connection", aVar15);
                c V20 = aVar15.V("SELECT output FROM workspec WHERE id IN\n             (SELECT prerequisite_id FROM dependency WHERE work_spec_id=?)");
                try {
                    V20.G(1, str);
                    ArrayList arrayList5 = new ArrayList();
                    while (V20.O()) {
                        byte[] x7 = V20.x(0);
                        C0468k kVar2 = C0468k.f6836b;
                        arrayList5.add(b.r(x7));
                    }
                    return arrayList5;
                } finally {
                    V20.close();
                }
            case 15:
                a aVar16 = (a) obj;
                h.e("_connection", aVar16);
                c V21 = aVar16.V("UPDATE workspec SET run_attempt_count=run_attempt_count+1 WHERE id=?");
                try {
                    V21.G(1, str);
                    V21.O();
                    int q9 = P.q(aVar16);
                    V21.close();
                    return Integer.valueOf(q9);
                } catch (Throwable th6) {
                    V21.close();
                    throw th6;
                }
            case 16:
                a aVar17 = (a) obj;
                h.e("_connection", aVar17);
                c V22 = aVar17.V("DELETE FROM workspec WHERE id=?");
                try {
                    V22.G(1, str);
                    V22.O();
                    return lVar;
                } finally {
                    V22.close();
                }
            case 17:
                a aVar18 = (a) obj;
                h.e("_connection", aVar18);
                c V23 = aVar18.V("SELECT id, state FROM workspec WHERE id IN (SELECT work_spec_id FROM workname WHERE name=?)");
                try {
                    V23.G(1, str);
                    ArrayList arrayList6 = new ArrayList();
                    while (V23.O()) {
                        String j8 = V23.j(0);
                        M r9 = u0.r((int) V23.E(1));
                        h.e("id", j8);
                        ? obj2 = new Object();
                        obj2.f19549a = j8;
                        obj2.f19550b = r9;
                        arrayList6.add(obj2);
                    }
                    return arrayList6;
                } finally {
                    V23.close();
                }
            case 18:
                a aVar19 = (a) obj;
                h.e("_connection", aVar19);
                c V24 = aVar19.V("SELECT DISTINCT tag FROM worktag WHERE work_spec_id=?");
                try {
                    V24.G(1, str);
                    ArrayList arrayList7 = new ArrayList();
                    while (V24.O()) {
                        arrayList7.add(V24.j(0));
                    }
                    return arrayList7;
                } finally {
                    V24.close();
                }
            case 19:
                a aVar20 = (a) obj;
                h.e("_connection", aVar20);
                c V25 = aVar20.V("DELETE FROM worktag WHERE work_spec_id=?");
                try {
                    V25.G(1, str);
                    V25.O();
                    return lVar;
                } finally {
                    V25.close();
                }
            case 20:
                WorkDatabase workDatabase = (WorkDatabase) obj;
                h.e("db", workDatabase);
                Z2.c cVar = r.f19567A;
                w w6 = workDatabase.w();
                w6.getClass();
                Object apply = cVar.apply((List) d.x(w6.f19602a, true, true, new F5.c(7, str, w6)));
                h.d("apply(...)", apply);
                return (List) apply;
            default:
                String str2 = (String) obj;
                h.e("it", str2);
                if (!e.b0(str2)) {
                    return C2477s.d(str, str2);
                }
                if (str2.length() < str.length()) {
                    return str;
                }
                return str2;
        }
    }
}
