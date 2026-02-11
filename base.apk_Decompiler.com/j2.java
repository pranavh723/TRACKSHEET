package B2;

import com.google.android.gms.internal.measurement.C2035d1;
import com.google.android.gms.internal.measurement.C2040e1;
import com.google.android.gms.internal.measurement.C2100q1;
import com.google.android.gms.internal.measurement.C2104r1;
import com.google.android.gms.internal.measurement.C2108s0;
import com.google.android.gms.internal.measurement.C2109s1;
import com.google.android.gms.internal.measurement.C2114t1;
import com.google.android.gms.internal.measurement.C2116t3;
import com.google.android.gms.internal.measurement.C2143z0;
import com.google.android.gms.internal.measurement.X0;
import com.google.android.gms.internal.measurement.Y0;
import java.util.ArrayList;
import java.util.BitSet;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import s.C2630b;
import s.e;
import s.j;

public final class j2 {

    /* renamed from: a  reason: collision with root package name */
    public final String f1180a;

    /* renamed from: b  reason: collision with root package name */
    public final boolean f1181b;

    /* renamed from: c  reason: collision with root package name */
    public final C2104r1 f1182c;

    /* renamed from: d  reason: collision with root package name */
    public final BitSet f1183d;

    /* renamed from: e  reason: collision with root package name */
    public final BitSet f1184e;

    /* renamed from: f  reason: collision with root package name */
    public final e f1185f;

    /* renamed from: g  reason: collision with root package name */
    public final e f1186g;

    /* renamed from: h  reason: collision with root package name */
    public final /* synthetic */ C0019c f1187h;

    /* JADX WARNING: type inference failed for: r1v1, types: [s.e, s.j] */
    public j2(C0019c cVar, String str, C2104r1 r1Var, BitSet bitSet, BitSet bitSet2, e eVar, e eVar2) {
        Objects.requireNonNull(cVar);
        this.f1187h = cVar;
        this.f1180a = str;
        this.f1183d = bitSet;
        this.f1184e = bitSet2;
        this.f1185f = eVar;
        this.f1186g = new j(0);
        Iterator it = ((C2630b) eVar2.keySet()).iterator();
        while (it.hasNext()) {
            Integer num = (Integer) it.next();
            ArrayList arrayList = new ArrayList();
            arrayList.add((Long) eVar2.get(num));
            this.f1186g.put(num, arrayList);
        }
        this.f1181b = false;
        this.f1182c = r1Var;
    }

    public final void a(C0016b bVar) {
        int i6;
        boolean z3;
        boolean z6;
        switch (bVar.f974g) {
            case 0:
                i6 = ((C2108s0) bVar.f976i).q();
                break;
            default:
                i6 = ((C2143z0) bVar.f976i).q();
                break;
        }
        if (bVar.f970c != null) {
            this.f1184e.set(i6, true);
        }
        Boolean bool = bVar.f971d;
        if (bool != null) {
            this.f1183d.set(i6, bool.booleanValue());
        }
        if (bVar.f972e != null) {
            Integer valueOf = Integer.valueOf(i6);
            e eVar = this.f1185f;
            Long l5 = (Long) eVar.get(valueOf);
            long longValue = bVar.f972e.longValue() / 1000;
            if (l5 == null || longValue > l5.longValue()) {
                eVar.put(valueOf, Long.valueOf(longValue));
            }
        }
        if (bVar.f973f != null) {
            e eVar2 = this.f1186g;
            Integer valueOf2 = Integer.valueOf(i6);
            List list = (List) eVar2.get(valueOf2);
            if (list == null) {
                list = new ArrayList();
                eVar2.put(valueOf2, list);
            }
            switch (bVar.f974g) {
                case 0:
                    z3 = false;
                    break;
                default:
                    z3 = true;
                    break;
            }
            if (z3) {
                list.clear();
            }
            C2116t3.a();
            C0088z0 z0Var = (C0088z0) this.f1187h.f768s;
            C0034h hVar = z0Var.f1412u;
            G g6 = H.f657F0;
            String str = this.f1180a;
            if (hVar.B(str, g6)) {
                switch (bVar.f974g) {
                    case 0:
                        z6 = ((C2108s0) bVar.f976i).v();
                        break;
                    default:
                        z6 = false;
                        break;
                }
                if (z6) {
                    list.clear();
                }
            }
            C2116t3.a();
            if (z0Var.f1412u.B(str, g6)) {
                Long valueOf3 = Long.valueOf(bVar.f973f.longValue() / 1000);
                if (!list.contains(valueOf3)) {
                    list.add(valueOf3);
                    return;
                }
                return;
            }
            list.add(Long.valueOf(bVar.f973f.longValue() / 1000));
        }
    }

    public final Y0 b(int i6) {
        ArrayList arrayList;
        List list;
        X0 w6 = Y0.w();
        w6.b();
        ((Y0) w6.f18457s).x(i6);
        w6.b();
        ((Y0) w6.f18457s).A(this.f1181b);
        C2104r1 r1Var = this.f1182c;
        if (r1Var != null) {
            w6.b();
            ((Y0) w6.f18457s).z(r1Var);
        }
        C2100q1 x6 = C2104r1.x();
        ArrayList Z5 = C0023d0.Z(this.f1183d);
        x6.b();
        ((C2104r1) x6.f18457s).B(Z5);
        ArrayList Z6 = C0023d0.Z(this.f1184e);
        x6.b();
        ((C2104r1) x6.f18457s).z(Z6);
        e eVar = this.f1185f;
        if (eVar == null) {
            arrayList = null;
        } else {
            ArrayList arrayList2 = new ArrayList(eVar.f21306t);
            Iterator it = ((C2630b) eVar.keySet()).iterator();
            while (it.hasNext()) {
                Integer num = (Integer) it.next();
                int intValue = num.intValue();
                Long l5 = (Long) eVar.get(num);
                if (l5 != null) {
                    C2035d1 t4 = C2040e1.t();
                    t4.b();
                    ((C2040e1) t4.f18457s).u(intValue);
                    long longValue = l5.longValue();
                    t4.b();
                    ((C2040e1) t4.f18457s).v(longValue);
                    arrayList2.add((C2040e1) t4.e());
                }
            }
            arrayList = arrayList2;
        }
        if (arrayList != null) {
            x6.b();
            ((C2104r1) x6.f18457s).D(arrayList);
        }
        e eVar2 = this.f1186g;
        if (eVar2 == null) {
            list = Collections.EMPTY_LIST;
        } else {
            ArrayList arrayList3 = new ArrayList(eVar2.f21306t);
            Iterator it2 = ((C2630b) eVar2.keySet()).iterator();
            while (it2.hasNext()) {
                Integer num2 = (Integer) it2.next();
                C2109s1 u6 = C2114t1.u();
                int intValue2 = num2.intValue();
                u6.b();
                ((C2114t1) u6.f18457s).v(intValue2);
                List list2 = (List) eVar2.get(num2);
                if (list2 != null) {
                    Collections.sort(list2);
                    u6.b();
                    ((C2114t1) u6.f18457s).w(list2);
                }
                arrayList3.add((C2114t1) u6.e());
            }
            list = arrayList3;
        }
        x6.b();
        ((C2104r1) x6.f18457s).F(list);
        w6.b();
        ((Y0) w6.f18457s).y((C2104r1) x6.e());
        return (Y0) w6.e();
    }

    /* JADX WARNING: type inference failed for: r1v4, types: [s.e, s.j] */
    /* JADX WARNING: type inference failed for: r1v5, types: [s.e, s.j] */
    public j2(C0019c cVar, String str) {
        Objects.requireNonNull(cVar);
        this.f1187h = cVar;
        this.f1180a = str;
        this.f1181b = true;
        this.f1183d = new BitSet();
        this.f1184e = new BitSet();
        this.f1185f = new j(0);
        this.f1186g = new j(0);
    }
}
