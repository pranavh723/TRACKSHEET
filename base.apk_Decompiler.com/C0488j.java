package Z0;

import Z4.l;
import g1.k;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import n5.h;

/* renamed from: Z0.j  reason: case insensitive filesystem */
public final class C0488j {

    /* renamed from: a  reason: collision with root package name */
    public final LinkedHashMap f7060a;

    public C0488j(int i6) {
        switch (i6) {
            case 1:
                this.f7060a = new LinkedHashMap();
                return;
            case 2:
                this.f7060a = new LinkedHashMap(0, 0.75f, true);
                return;
            default:
                this.f7060a = new LinkedHashMap();
                return;
        }
    }

    public C0487i a(k kVar) {
        h.e("id", kVar);
        return (C0487i) this.f7060a.remove(kVar);
    }

    public List b(String str) {
        h.e("workSpecId", str);
        LinkedHashMap linkedHashMap = this.f7060a;
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            if (h.a(((k) entry.getKey()).f19539a, str)) {
                linkedHashMap2.put(entry.getKey(), entry.getValue());
            }
        }
        for (k remove : linkedHashMap2.keySet()) {
            linkedHashMap.remove(remove);
        }
        return l.k0(linkedHashMap2.values());
    }

    public C0487i c(k kVar) {
        LinkedHashMap linkedHashMap = this.f7060a;
        Object obj = linkedHashMap.get(kVar);
        if (obj == null) {
            obj = new C0487i(kVar);
            linkedHashMap.put(kVar, obj);
        }
        return (C0487i) obj;
    }
}
