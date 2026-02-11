package Y0;

import D0.a;
import D0.c;
import a.C0491a;
import a5.C0510i;
import android.support.v4.media.session.b;
import androidx.glance.appwidget.MyPackageReplacedReceiver;
import c5.C0689f;
import com.google.android.gms.internal.measurement.G1;
import d1.e;
import g0.C2293a;
import g0.f;
import g0.k;
import g1.r;
import h1.g;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Map;
import m5.l;
import n5.h;
import v0.C2731a;
import v0.y;
import x3.u0;
import x5.C2927q;

/* renamed from: Y0.i  reason: case insensitive filesystem */
public final /* synthetic */ class C0466i implements l {

    /* renamed from: r  reason: collision with root package name */
    public final /* synthetic */ int f6834r;

    public /* synthetic */ C0466i(int i6) {
        this.f6834r = i6;
    }

    private final Object c(Object obj) {
        boolean z3;
        String j;
        int i6;
        Integer num;
        boolean z6;
        boolean z7;
        boolean z8;
        boolean z9;
        boolean z10;
        a aVar = (a) obj;
        h.e("_connection", aVar);
        c V6 = aVar.V("SELECT * FROM workspec WHERE state=0 ORDER BY last_enqueue_time LIMIT ?");
        try {
            V6.d((long) 200, 1);
            int n6 = C0491a.n(V6, "id");
            int n7 = C0491a.n(V6, "state");
            int n8 = C0491a.n(V6, "worker_class_name");
            int n9 = C0491a.n(V6, "input_merger_class_name");
            int n10 = C0491a.n(V6, "input");
            int n11 = C0491a.n(V6, "output");
            int n12 = C0491a.n(V6, "initial_delay");
            int n13 = C0491a.n(V6, "interval_duration");
            int n14 = C0491a.n(V6, "flex_duration");
            int n15 = C0491a.n(V6, "run_attempt_count");
            int n16 = C0491a.n(V6, "backoff_policy");
            int n17 = C0491a.n(V6, "backoff_delay_duration");
            int n18 = C0491a.n(V6, "last_enqueue_time");
            int n19 = C0491a.n(V6, "minimum_retention_duration");
            int n20 = C0491a.n(V6, "schedule_requested_at");
            int n21 = C0491a.n(V6, "run_in_foreground");
            int n22 = C0491a.n(V6, "out_of_quota_policy");
            int n23 = C0491a.n(V6, "period_count");
            int n24 = C0491a.n(V6, "generation");
            int n25 = C0491a.n(V6, "next_schedule_time_override");
            int n26 = C0491a.n(V6, "next_schedule_time_override_generation");
            int n27 = C0491a.n(V6, "stop_reason");
            int n28 = C0491a.n(V6, "trace_tag");
            int n29 = C0491a.n(V6, "backoff_on_system_interruptions");
            int n30 = C0491a.n(V6, "required_network_type");
            int n31 = C0491a.n(V6, "required_network_request");
            int n32 = C0491a.n(V6, "requires_charging");
            int n33 = C0491a.n(V6, "requires_device_idle");
            int n34 = C0491a.n(V6, "requires_battery_not_low");
            int n35 = C0491a.n(V6, "requires_storage_not_low");
            int n36 = C0491a.n(V6, "trigger_content_update_delay");
            int n37 = C0491a.n(V6, "trigger_max_content_delay");
            int n38 = C0491a.n(V6, "content_uri_triggers");
            ArrayList arrayList = new ArrayList();
            while (V6.O()) {
                String j5 = V6.j(n6);
                int i7 = n18;
                int i8 = n19;
                M r6 = u0.r((int) V6.E(n7));
                String j6 = V6.j(n8);
                String j7 = V6.j(n9);
                byte[] x6 = V6.x(n10);
                C0468k kVar = C0468k.f6836b;
                C0468k r7 = b.r(x6);
                C0468k r8 = b.r(V6.x(n11));
                long E = V6.E(n12);
                long E6 = V6.E(n13);
                long E7 = V6.E(n14);
                int E8 = (int) V6.E(n15);
                int i9 = n6;
                int i10 = n7;
                C0458a o6 = u0.o((int) V6.E(n16));
                long E9 = V6.E(n17);
                int i11 = i7;
                long E10 = V6.E(i11);
                int i12 = i8;
                long E11 = V6.E(i12);
                int i13 = i11;
                int i14 = n20;
                long E12 = V6.E(i14);
                n20 = i14;
                int i15 = i12;
                int i16 = n21;
                int i17 = n8;
                if (((int) V6.E(i16)) != 0) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                int i18 = n22;
                int i19 = n9;
                I q6 = u0.q((int) V6.E(i18));
                int i20 = n23;
                int i21 = i18;
                int i22 = i16;
                int i23 = n24;
                int i24 = i20;
                int i25 = n25;
                long E13 = V6.E(i25);
                int E14 = (int) V6.E(i20);
                int i26 = i23;
                int E15 = (int) V6.E(i23);
                int i27 = n26;
                n26 = i27;
                int E16 = (int) V6.E(i27);
                int i28 = n27;
                int E17 = (int) V6.E(i28);
                int i29 = n28;
                Boolean bool = null;
                if (V6.M(i29)) {
                    j = null;
                } else {
                    j = V6.j(i29);
                }
                int i30 = E17;
                int i31 = n29;
                if (V6.M(i31)) {
                    i6 = i29;
                    n27 = i28;
                    num = null;
                } else {
                    i6 = i29;
                    n27 = i28;
                    num = Integer.valueOf((int) V6.E(i31));
                }
                if (num != null) {
                    if (num.intValue() != 0) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    bool = Boolean.valueOf(z10);
                }
                Boolean bool2 = bool;
                int i32 = n30;
                int i33 = i25;
                B p6 = u0.p((int) V6.E(i32));
                int i34 = n31;
                g D5 = u0.D(V6.x(i34));
                int i35 = i31;
                int i36 = i32;
                int i37 = n32;
                if (((int) V6.E(i37)) != 0) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                int i38 = i34;
                int i39 = n33;
                if (((int) V6.E(i39)) != 0) {
                    z7 = true;
                } else {
                    z7 = false;
                }
                int i40 = i37;
                int i41 = n34;
                if (((int) V6.E(i41)) != 0) {
                    z8 = true;
                } else {
                    z8 = false;
                }
                int i42 = i39;
                n34 = i41;
                int i43 = n35;
                if (((int) V6.E(i43)) != 0) {
                    z9 = true;
                } else {
                    z9 = false;
                }
                int i44 = n36;
                int i45 = n37;
                n36 = i44;
                int i46 = n38;
                arrayList.add(new r(j5, r6, j6, j7, r7, r8, E, E6, E7, new C0462e(D5, p6, z6, z7, z8, z9, V6.E(i44), V6.E(i45), u0.b(V6.x(i46))), E8, o6, E9, E10, E11, E12, z3, q6, E14, E15, E13, E16, i30, j, bool2));
                int i47 = i40;
                n33 = i42;
                n9 = i19;
                n22 = i21;
                n23 = i24;
                n24 = i26;
                n25 = i33;
                n28 = i6;
                n29 = i35;
                n30 = i36;
                n31 = i38;
                n32 = i47;
                n38 = i46;
                n37 = i45;
                n35 = i43;
                n6 = i9;
                n8 = i17;
                n18 = i13;
                n19 = i15;
                n7 = i10;
                n21 = i22;
            }
            V6.close();
            return arrayList;
        } catch (Throwable th) {
            V6.close();
            throw th;
        }
    }

    /* JADX INFO: finally extract failed */
    public final Object d(Object obj) {
        boolean z3;
        String j;
        int i6;
        int i7;
        Integer num;
        Boolean bool;
        boolean z6;
        boolean z7;
        boolean z8;
        boolean z9;
        boolean z10;
        boolean z11;
        String j5;
        int i8;
        Integer num2;
        Boolean bool2;
        boolean z12;
        boolean z13;
        boolean z14;
        boolean z15;
        boolean z16;
        boolean z17;
        String j6;
        int i9;
        Integer num3;
        Boolean bool3;
        boolean z18;
        boolean z19;
        boolean z20;
        boolean z21;
        boolean z22;
        int i10;
        boolean z23;
        String str = "period_count";
        String str2 = "out_of_quota_policy";
        String str3 = "run_in_foreground";
        String str4 = "schedule_requested_at";
        String str5 = "minimum_retention_duration";
        switch (this.f6834r) {
            case 0:
                Map.Entry entry = (Map.Entry) obj;
                h.e("<destruct>", entry);
                Object value = entry.getValue();
                StringBuilder sb = new StringBuilder();
                sb.append((String) entry.getKey());
                sb.append(" : ");
                if (value instanceof Object[]) {
                    value = Arrays.toString((Object[]) value);
                    h.d("toString(...)", value);
                }
                sb.append(value);
                return sb.toString();
            case 1:
                e eVar = (e) obj;
                h.e("it", eVar);
                return eVar.getClass().getSimpleName();
            case 2:
                C2293a aVar = (C2293a) obj;
                int i11 = MyPackageReplacedReceiver.f8073a;
                aVar.c();
                k.l((k) aVar.f8177s, (f) f.k().a());
                return Y4.l.f6971a;
            case 3:
                a aVar2 = (a) obj;
                h.e("_connection", aVar2);
                c V6 = aVar2.V("SELECT DISTINCT work_spec_id FROM SystemIdInfo");
                try {
                    ArrayList arrayList = new ArrayList();
                    while (V6.O()) {
                        arrayList.add(V6.j(0));
                    }
                    return arrayList;
                } finally {
                    V6.close();
                }
            case 4:
                a aVar3 = (a) obj;
                h.e("_connection", aVar3);
                c V7 = aVar3.V("DELETE FROM WorkProgress");
                try {
                    V7.O();
                    V7.close();
                    return Y4.l.f6971a;
                } catch (Throwable th) {
                    V7.close();
                    throw th;
                }
            case 5:
                String str6 = "worker_class_name";
                String str7 = str2;
                String str8 = str3;
                String str9 = str5;
                a aVar4 = (a) obj;
                h.e("_connection", aVar4);
                c V8 = aVar4.V("SELECT * FROM workspec WHERE state=0 AND schedule_requested_at<>-1");
                try {
                    int n6 = C0491a.n(V8, "id");
                    int n7 = C0491a.n(V8, "state");
                    int n8 = C0491a.n(V8, str6);
                    int n9 = C0491a.n(V8, "input_merger_class_name");
                    int n10 = C0491a.n(V8, "input");
                    int n11 = C0491a.n(V8, "output");
                    int n12 = C0491a.n(V8, "initial_delay");
                    int n13 = C0491a.n(V8, "interval_duration");
                    int n14 = C0491a.n(V8, "flex_duration");
                    int n15 = C0491a.n(V8, "run_attempt_count");
                    int n16 = C0491a.n(V8, "backoff_policy");
                    int n17 = C0491a.n(V8, "backoff_delay_duration");
                    int n18 = C0491a.n(V8, "last_enqueue_time");
                    int n19 = C0491a.n(V8, str9);
                    int n20 = C0491a.n(V8, str4);
                    int n21 = C0491a.n(V8, str8);
                    int n22 = C0491a.n(V8, str7);
                    int n23 = C0491a.n(V8, str);
                    int n24 = C0491a.n(V8, "generation");
                    int n25 = C0491a.n(V8, "next_schedule_time_override");
                    int n26 = C0491a.n(V8, "next_schedule_time_override_generation");
                    int n27 = C0491a.n(V8, "stop_reason");
                    int n28 = C0491a.n(V8, "trace_tag");
                    int n29 = C0491a.n(V8, "backoff_on_system_interruptions");
                    int n30 = C0491a.n(V8, "required_network_type");
                    int n31 = C0491a.n(V8, "required_network_request");
                    int n32 = C0491a.n(V8, "requires_charging");
                    int n33 = C0491a.n(V8, "requires_device_idle");
                    int n34 = C0491a.n(V8, "requires_battery_not_low");
                    int n35 = C0491a.n(V8, "requires_storage_not_low");
                    int n36 = C0491a.n(V8, "trigger_content_update_delay");
                    int n37 = C0491a.n(V8, "trigger_max_content_delay");
                    int n38 = C0491a.n(V8, "content_uri_triggers");
                    ArrayList arrayList2 = new ArrayList();
                    while (V8.O()) {
                        String j7 = V8.j(n6);
                        int i12 = n19;
                        int i13 = n18;
                        M r6 = u0.r((int) V8.E(n7));
                        String j8 = V8.j(n8);
                        String j9 = V8.j(n9);
                        byte[] x6 = V8.x(n10);
                        C0468k kVar = C0468k.f6836b;
                        C0468k r7 = b.r(x6);
                        C0468k r8 = b.r(V8.x(n11));
                        long E = V8.E(n12);
                        long E6 = V8.E(n13);
                        long E7 = V8.E(n14);
                        int i14 = n7;
                        int i15 = n6;
                        C0458a o6 = u0.o((int) V8.E(n16));
                        long E8 = V8.E(n17);
                        int i16 = i13;
                        long E9 = V8.E(i16);
                        int i17 = i12;
                        long E10 = V8.E(i17);
                        int i18 = i16;
                        int i19 = n20;
                        long E11 = V8.E(i19);
                        n20 = i19;
                        int E12 = (int) V8.E(n15);
                        int i20 = n21;
                        int i21 = n8;
                        if (((int) V8.E(i20)) != 0) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        int i22 = i20;
                        int i23 = i17;
                        int i24 = n22;
                        I q6 = u0.q((int) V8.E(i24));
                        n22 = i24;
                        int i25 = i22;
                        int i26 = n23;
                        n23 = i26;
                        int i27 = n24;
                        int i28 = i25;
                        int i29 = n25;
                        long E13 = V8.E(i29);
                        int E14 = (int) V8.E(i27);
                        int E15 = (int) V8.E(i26);
                        int i30 = i27;
                        int i31 = n26;
                        int E16 = (int) V8.E(i31);
                        int i32 = i29;
                        int i33 = n27;
                        int i34 = i31;
                        int E17 = (int) V8.E(i33);
                        int i35 = n28;
                        if (V8.M(i35)) {
                            j = null;
                        } else {
                            j = V8.j(i35);
                        }
                        int i36 = E17;
                        int i37 = n29;
                        if (V8.M(i37)) {
                            i6 = E16;
                            i7 = i33;
                            num = null;
                        } else {
                            i6 = E16;
                            i7 = i33;
                            num = Integer.valueOf((int) V8.E(i37));
                        }
                        if (num != null) {
                            if (num.intValue() != 0) {
                                z10 = true;
                            } else {
                                z10 = false;
                            }
                            bool = Boolean.valueOf(z10);
                        } else {
                            bool = null;
                        }
                        n29 = i37;
                        int i38 = i35;
                        int i39 = n30;
                        B p6 = u0.p((int) V8.E(i39));
                        int i40 = n31;
                        g D5 = u0.D(V8.x(i40));
                        n30 = i39;
                        int i41 = i38;
                        int i42 = n32;
                        if (((int) V8.E(i42)) != 0) {
                            z6 = true;
                        } else {
                            z6 = false;
                        }
                        int i43 = i40;
                        n32 = i42;
                        int i44 = n33;
                        if (((int) V8.E(i44)) != 0) {
                            z7 = true;
                        } else {
                            z7 = false;
                        }
                        n33 = i44;
                        int i45 = i43;
                        int i46 = n34;
                        if (((int) V8.E(i46)) != 0) {
                            z8 = true;
                        } else {
                            z8 = false;
                        }
                        n34 = i46;
                        int i47 = i45;
                        int i48 = n35;
                        if (((int) V8.E(i48)) != 0) {
                            z9 = true;
                        } else {
                            z9 = false;
                        }
                        int i49 = n36;
                        int i50 = n37;
                        n36 = i49;
                        int i51 = n38;
                        n38 = i51;
                        arrayList2.add(new r(j7, r6, j8, j9, r7, r8, E, E6, E7, new C0462e(D5, p6, z6, z7, z8, z9, V8.E(i49), V8.E(i50), u0.b(V8.x(i51))), E12, o6, E8, E9, E10, E11, z3, q6, E15, E14, E13, i6, i36, j, bool));
                        n37 = i50;
                        n35 = i48;
                        n6 = i15;
                        n8 = i21;
                        n21 = i28;
                        n24 = i30;
                        n25 = i32;
                        n26 = i34;
                        n27 = i7;
                        n28 = i41;
                        n18 = i18;
                        n7 = i14;
                        n31 = i47;
                        n19 = i23;
                    }
                    V8.close();
                    return arrayList2;
                } catch (Throwable th2) {
                    V8.close();
                    throw th2;
                }
            case 6:
                String str10 = str2;
                String str11 = str3;
                String str12 = str5;
                a aVar5 = (a) obj;
                h.e("_connection", aVar5);
                c V9 = aVar5.V("SELECT * FROM workspec WHERE state=1");
                try {
                    int n39 = C0491a.n(V9, "id");
                    int n40 = C0491a.n(V9, "state");
                    int n41 = C0491a.n(V9, "worker_class_name");
                    int n42 = C0491a.n(V9, "input_merger_class_name");
                    int n43 = C0491a.n(V9, "input");
                    int n44 = C0491a.n(V9, "output");
                    int n45 = C0491a.n(V9, "initial_delay");
                    int n46 = C0491a.n(V9, "interval_duration");
                    int n47 = C0491a.n(V9, "flex_duration");
                    int n48 = C0491a.n(V9, "run_attempt_count");
                    int n49 = C0491a.n(V9, "backoff_policy");
                    int n50 = C0491a.n(V9, "backoff_delay_duration");
                    int n51 = C0491a.n(V9, "last_enqueue_time");
                    int n52 = C0491a.n(V9, str12);
                    int n53 = C0491a.n(V9, str4);
                    int n54 = C0491a.n(V9, str11);
                    int n55 = C0491a.n(V9, str10);
                    int n56 = C0491a.n(V9, str);
                    int n57 = C0491a.n(V9, "generation");
                    int n58 = C0491a.n(V9, "next_schedule_time_override");
                    int n59 = C0491a.n(V9, "next_schedule_time_override_generation");
                    int n60 = C0491a.n(V9, "stop_reason");
                    int n61 = C0491a.n(V9, "trace_tag");
                    int n62 = C0491a.n(V9, "backoff_on_system_interruptions");
                    int n63 = C0491a.n(V9, "required_network_type");
                    int n64 = C0491a.n(V9, "required_network_request");
                    int n65 = C0491a.n(V9, "requires_charging");
                    int n66 = C0491a.n(V9, "requires_device_idle");
                    int n67 = C0491a.n(V9, "requires_battery_not_low");
                    int n68 = C0491a.n(V9, "requires_storage_not_low");
                    int n69 = C0491a.n(V9, "trigger_content_update_delay");
                    int n70 = C0491a.n(V9, "trigger_max_content_delay");
                    int n71 = C0491a.n(V9, "content_uri_triggers");
                    ArrayList arrayList3 = new ArrayList();
                    while (V9.O()) {
                        String j10 = V9.j(n39);
                        int i52 = n52;
                        int i53 = n51;
                        M r9 = u0.r((int) V9.E(n40));
                        String j11 = V9.j(n41);
                        String j12 = V9.j(n42);
                        byte[] x7 = V9.x(n43);
                        C0468k kVar2 = C0468k.f6836b;
                        C0468k r10 = b.r(x7);
                        C0468k r11 = b.r(V9.x(n44));
                        long E18 = V9.E(n45);
                        long E19 = V9.E(n46);
                        long E20 = V9.E(n47);
                        int i54 = n40;
                        int i55 = n39;
                        C0458a o7 = u0.o((int) V9.E(n49));
                        long E21 = V9.E(n50);
                        int i56 = i53;
                        long E22 = V9.E(i56);
                        int i57 = i52;
                        long E23 = V9.E(i57);
                        int i58 = n53;
                        long E24 = V9.E(i58);
                        int i59 = i56;
                        int i60 = n41;
                        int E25 = (int) V9.E(n48);
                        int i61 = n54;
                        if (((int) V9.E(i61)) != 0) {
                            z11 = true;
                        } else {
                            z11 = false;
                        }
                        n54 = i61;
                        int i62 = i57;
                        int i63 = n55;
                        I q7 = u0.q((int) V9.E(i63));
                        n55 = i63;
                        int i64 = n56;
                        n56 = i64;
                        int E26 = (int) V9.E(i64);
                        int i65 = n57;
                        long E27 = V9.E(n58);
                        int E28 = (int) V9.E(i65);
                        int i66 = n59;
                        int E29 = (int) V9.E(i66);
                        n57 = i65;
                        n59 = i66;
                        int i67 = n60;
                        int E30 = (int) V9.E(i67);
                        int i68 = n61;
                        if (V9.M(i68)) {
                            j5 = null;
                        } else {
                            j5 = V9.j(i68);
                        }
                        int i69 = E29;
                        int i70 = n62;
                        if (V9.M(i70)) {
                            i8 = E30;
                            n61 = i68;
                            num2 = null;
                        } else {
                            i8 = E30;
                            n61 = i68;
                            num2 = Integer.valueOf((int) V9.E(i70));
                        }
                        if (num2 != null) {
                            if (num2.intValue() != 0) {
                                z16 = true;
                            } else {
                                z16 = false;
                            }
                            bool2 = Boolean.valueOf(z16);
                        } else {
                            bool2 = null;
                        }
                        n62 = i70;
                        n60 = i67;
                        int i71 = n63;
                        B p7 = u0.p((int) V9.E(i71));
                        int i72 = n64;
                        g D6 = u0.D(V9.x(i72));
                        n63 = i71;
                        int i73 = n65;
                        if (((int) V9.E(i73)) != 0) {
                            z12 = true;
                        } else {
                            z12 = false;
                        }
                        n64 = i72;
                        n65 = i73;
                        int i74 = n66;
                        if (((int) V9.E(i74)) != 0) {
                            z13 = true;
                        } else {
                            z13 = false;
                        }
                        n66 = i74;
                        int i75 = n67;
                        if (((int) V9.E(i75)) != 0) {
                            z14 = true;
                        } else {
                            z14 = false;
                        }
                        int i76 = n68;
                        if (((int) V9.E(i76)) != 0) {
                            z15 = true;
                        } else {
                            z15 = false;
                        }
                        int i77 = n69;
                        int i78 = n70;
                        n67 = i75;
                        int i79 = n71;
                        n71 = i79;
                        arrayList3.add(new r(j10, r9, j11, j12, r10, r11, E18, E19, E20, new C0462e(D6, p7, z12, z13, z14, z15, V9.E(i77), V9.E(i78), u0.b(V9.x(i79))), E25, o7, E21, E22, E23, E24, z11, q7, E26, E28, E27, i69, i8, j5, bool2));
                        n68 = i76;
                        n69 = i77;
                        n70 = i78;
                        n52 = i62;
                        n39 = i55;
                        n40 = i54;
                        n41 = i60;
                        n53 = i58;
                        n51 = i59;
                    }
                    V9.close();
                    return arrayList3;
                } catch (Throwable th3) {
                    V9.close();
                    throw th3;
                }
            case 7:
                a aVar6 = (a) obj;
                h.e("_connection", aVar6);
                c V10 = aVar6.V("SELECT id FROM workspec WHERE state NOT IN (2, 3, 5)");
                try {
                    ArrayList arrayList4 = new ArrayList();
                    while (V10.O()) {
                        arrayList4.add(V10.j(0));
                    }
                    return arrayList4;
                } finally {
                    V10.close();
                }
            case 8:
                a aVar7 = (a) obj;
                h.e("_connection", aVar7);
                c V11 = aVar7.V("SELECT * FROM workspec WHERE state=0 AND schedule_requested_at=-1 AND LENGTH(content_uri_triggers)<>0 ORDER BY last_enqueue_time");
                try {
                    int n72 = C0491a.n(V11, "id");
                    int n73 = C0491a.n(V11, "state");
                    int n74 = C0491a.n(V11, "worker_class_name");
                    int n75 = C0491a.n(V11, "input_merger_class_name");
                    int n76 = C0491a.n(V11, "input");
                    int n77 = C0491a.n(V11, "output");
                    int n78 = C0491a.n(V11, "initial_delay");
                    int n79 = C0491a.n(V11, "interval_duration");
                    int n80 = C0491a.n(V11, "flex_duration");
                    int n81 = C0491a.n(V11, "run_attempt_count");
                    int n82 = C0491a.n(V11, "backoff_policy");
                    int n83 = C0491a.n(V11, "backoff_delay_duration");
                    int n84 = C0491a.n(V11, "last_enqueue_time");
                    int n85 = C0491a.n(V11, str5);
                    int n86 = C0491a.n(V11, str4);
                    int n87 = C0491a.n(V11, str3);
                    int n88 = C0491a.n(V11, str2);
                    int n89 = C0491a.n(V11, str);
                    int n90 = C0491a.n(V11, "generation");
                    int n91 = C0491a.n(V11, "next_schedule_time_override");
                    int n92 = C0491a.n(V11, "next_schedule_time_override_generation");
                    int n93 = C0491a.n(V11, "stop_reason");
                    int n94 = C0491a.n(V11, "trace_tag");
                    int n95 = C0491a.n(V11, "backoff_on_system_interruptions");
                    int n96 = C0491a.n(V11, "required_network_type");
                    int n97 = C0491a.n(V11, "required_network_request");
                    int n98 = C0491a.n(V11, "requires_charging");
                    int n99 = C0491a.n(V11, "requires_device_idle");
                    int n100 = C0491a.n(V11, "requires_battery_not_low");
                    int n101 = C0491a.n(V11, "requires_storage_not_low");
                    int n102 = C0491a.n(V11, "trigger_content_update_delay");
                    int n103 = C0491a.n(V11, "trigger_max_content_delay");
                    int n104 = C0491a.n(V11, "content_uri_triggers");
                    ArrayList arrayList5 = new ArrayList();
                    while (V11.O()) {
                        String j13 = V11.j(n72);
                        int i80 = n84;
                        int i81 = n83;
                        M r12 = u0.r((int) V11.E(n73));
                        String j14 = V11.j(n74);
                        String j15 = V11.j(n75);
                        byte[] x8 = V11.x(n76);
                        C0468k kVar3 = C0468k.f6836b;
                        C0468k r13 = b.r(x8);
                        C0468k r14 = b.r(V11.x(n77));
                        long E31 = V11.E(n78);
                        long E32 = V11.E(n79);
                        long E33 = V11.E(n80);
                        int i82 = n73;
                        int i83 = n72;
                        C0458a o8 = u0.o((int) V11.E(n82));
                        int i84 = i81;
                        long E34 = V11.E(i84);
                        int i85 = i80;
                        long E35 = V11.E(i85);
                        long E36 = V11.E(n85);
                        int i86 = n86;
                        long E37 = V11.E(i86);
                        int i87 = i84;
                        int i88 = n74;
                        int E38 = (int) V11.E(n81);
                        int i89 = n87;
                        if (((int) V11.E(i89)) != 0) {
                            z17 = true;
                        } else {
                            z17 = false;
                        }
                        n87 = i89;
                        int i90 = i85;
                        int i91 = n88;
                        I q8 = u0.q((int) V11.E(i91));
                        n88 = i91;
                        int i92 = n89;
                        n89 = i92;
                        int E39 = (int) V11.E(i92);
                        int i93 = n90;
                        long E40 = V11.E(n91);
                        int E41 = (int) V11.E(i93);
                        int i94 = n92;
                        int E42 = (int) V11.E(i94);
                        n90 = i93;
                        n92 = i94;
                        int i95 = n93;
                        int E43 = (int) V11.E(i95);
                        int i96 = n94;
                        if (V11.M(i96)) {
                            j6 = null;
                        } else {
                            j6 = V11.j(i96);
                        }
                        int i97 = E42;
                        int i98 = n95;
                        if (V11.M(i98)) {
                            i9 = E43;
                            n94 = i96;
                            num3 = null;
                        } else {
                            i9 = E43;
                            n94 = i96;
                            num3 = Integer.valueOf((int) V11.E(i98));
                        }
                        if (num3 != null) {
                            if (num3.intValue() != 0) {
                                z22 = true;
                            } else {
                                z22 = false;
                            }
                            bool3 = Boolean.valueOf(z22);
                        } else {
                            bool3 = null;
                        }
                        n95 = i98;
                        n93 = i95;
                        int i99 = n96;
                        B p8 = u0.p((int) V11.E(i99));
                        int i100 = n97;
                        g D7 = u0.D(V11.x(i100));
                        n96 = i99;
                        int i101 = n98;
                        if (((int) V11.E(i101)) != 0) {
                            z18 = true;
                        } else {
                            z18 = false;
                        }
                        n97 = i100;
                        n98 = i101;
                        int i102 = n99;
                        if (((int) V11.E(i102)) != 0) {
                            z19 = true;
                        } else {
                            z19 = false;
                        }
                        n99 = i102;
                        int i103 = n100;
                        if (((int) V11.E(i103)) != 0) {
                            z20 = true;
                        } else {
                            z20 = false;
                        }
                        int i104 = n101;
                        if (((int) V11.E(i104)) != 0) {
                            z21 = true;
                        } else {
                            z21 = false;
                        }
                        int i105 = n102;
                        int i106 = n103;
                        n100 = i103;
                        int i107 = n104;
                        n104 = i107;
                        arrayList5.add(new r(j13, r12, j14, j15, r13, r14, E31, E32, E33, new C0462e(D7, p8, z18, z19, z20, z21, V11.E(i105), V11.E(i106), u0.b(V11.x(i107))), E38, o8, E34, E35, E36, E37, z17, q8, E39, E41, E40, i97, i9, j6, bool3));
                        n101 = i104;
                        n102 = i105;
                        n103 = i106;
                        n84 = i90;
                        n72 = i83;
                        n73 = i82;
                        n74 = i88;
                        n86 = i86;
                        n83 = i87;
                    }
                    V11.close();
                    return arrayList5;
                } catch (Throwable th4) {
                    V11.close();
                    throw th4;
                }
            case 9:
                a aVar8 = (a) obj;
                h.e("_connection", aVar8);
                c V12 = aVar8.V("Select COUNT(*) FROM workspec WHERE LENGTH(content_uri_triggers)<>0 AND state NOT IN (2, 3, 5)");
                try {
                    if (V12.O()) {
                        i10 = (int) V12.E(0);
                    } else {
                        i10 = 0;
                    }
                    V12.close();
                    return Integer.valueOf(i10);
                } catch (Throwable th5) {
                    V12.close();
                    throw th5;
                }
            case 10:
                a aVar9 = (a) obj;
                h.e("_connection", aVar9);
                c V13 = aVar9.V("SELECT COUNT(*) > 0 FROM workspec WHERE state NOT IN (2, 3, 5) LIMIT 1");
                try {
                    if (!V13.O() || ((int) V13.E(0)) == 0) {
                        z23 = false;
                    } else {
                        z23 = true;
                    }
                    V13.close();
                    return Boolean.valueOf(z23);
                } catch (Throwable th6) {
                    V13.close();
                    throw th6;
                }
            case 11:
                return c(obj);
            case 12:
                a aVar10 = (a) obj;
                h.e("_connection", aVar10);
                c V14 = aVar10.V("UPDATE workspec SET schedule_requested_at=-1 WHERE state NOT IN (2, 3, 5)");
                try {
                    V14.O();
                    int q9 = P.q(aVar10);
                    V14.close();
                    return Integer.valueOf(q9);
                } catch (Throwable th7) {
                    V14.close();
                    throw th7;
                }
            case 13:
                Byte b6 = (Byte) obj;
                b6.byteValue();
                return String.format("%02X", Arrays.copyOf(new Object[]{b6}, 1));
            case 14:
                h.e("config", (C2731a) obj);
                throw new Y4.f(0);
            case 15:
                c cVar = (c) obj;
                h.e("it", cVar);
                return Boolean.valueOf(cVar.O());
            case 16:
                c cVar2 = (c) obj;
                h.e("statement", cVar2);
                C0510i iVar = new C0510i();
                while (cVar2.O()) {
                    iVar.add(Integer.valueOf((int) cVar2.E(0)));
                }
                return G1.c(iVar);
            default:
                C0689f fVar = (C0689f) obj;
                if (fVar instanceof C2927q) {
                    return (C2927q) fVar;
                }
                return null;
        }
    }

    public /* synthetic */ C0466i(y yVar) {
        this.f6834r = 14;
    }
}
