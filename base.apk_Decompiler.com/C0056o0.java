package B2;

import com.google.android.gms.internal.measurement.D;
import i2.y;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import n5.h;
import s.i;
import s2.e;

/* renamed from: B2.o0  reason: case insensitive filesystem */
public final class C0056o0 extends i {

    /* renamed from: g  reason: collision with root package name */
    public final /* synthetic */ C0064r0 f1263g;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public C0056o0(C0064r0 r0Var) {
        super(20);
        Objects.requireNonNull(r0Var);
        this.f1263g = r0Var;
    }

    public final Object a(Object obj) {
        LinkedHashMap linkedHashMap;
        String str = (String) obj;
        y.e(str);
        C0064r0 r0Var = this.f1263g;
        r0Var.s();
        y.e(str);
        C0055o oVar = r0Var.f835t.f948t;
        Z1.S(oVar);
        e z02 = oVar.z0(str);
        if (z02 == null) {
            return null;
        }
        Z z3 = ((C0088z0) r0Var.f768s).f1414w;
        C0088z0.l(z3);
        z3.f906F.g("Populate EES config from database on cache miss. appId", str);
        r0Var.z(str, r0Var.A(str, (byte[]) z02.f21360s));
        C0056o0 o0Var = r0Var.f1296B;
        synchronized (o0Var.f21300c) {
            Set entrySet = o0Var.f21299b.f7060a.entrySet();
            h.d("map.entries", entrySet);
            linkedHashMap = new LinkedHashMap(entrySet.size());
            Set<Map.Entry> entrySet2 = o0Var.f21299b.f7060a.entrySet();
            h.d("map.entries", entrySet2);
            for (Map.Entry entry : entrySet2) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        return (D) linkedHashMap.get(str);
    }
}
