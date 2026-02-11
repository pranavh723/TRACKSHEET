package S3;

import T3.h;
import T3.m;
import U3.d;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;
import java.util.TreeSet;

/* renamed from: S3.t  reason: case insensitive filesystem */
public final class C0397t implements C0380b {

    /* renamed from: r  reason: collision with root package name */
    public final TreeMap f5627r = new TreeMap();

    /* renamed from: s  reason: collision with root package name */
    public final HashMap f5628s = new HashMap();

    public final d E(h hVar) {
        return (d) this.f5627r.get(hVar);
    }

    public final HashMap a(int i6, String str, int i7) {
        int i8;
        TreeMap treeMap = new TreeMap();
        for (d dVar : this.f5627r.values()) {
            m mVar = dVar.f5983b.f5988a.f5905r;
            if (mVar.g(mVar.f5899r.size() - 2).equals(str) && (i8 = dVar.f5982a) > i6) {
                Map map = (Map) treeMap.get(Integer.valueOf(i8));
                if (map == null) {
                    map = new HashMap();
                    treeMap.put(Integer.valueOf(i8), map);
                }
                map.put(dVar.f5983b.f5988a, dVar);
            }
        }
        HashMap hashMap = new HashMap();
        for (Map putAll : treeMap.values()) {
            hashMap.putAll(putAll);
            if (hashMap.size() >= i7) {
                break;
            }
        }
        return hashMap;
    }

    public final void d(int i6, HashMap hashMap) {
        for (Map.Entry entry : hashMap.entrySet()) {
            U3.h hVar = (U3.h) entry.getValue();
            Object[] objArr = {entry.getKey()};
            if (hVar != null) {
                TreeMap treeMap = this.f5627r;
                h hVar2 = hVar.f5988a;
                d dVar = (d) treeMap.get(hVar2);
                HashMap hashMap2 = this.f5628s;
                if (dVar != null) {
                    ((Set) hashMap2.get(Integer.valueOf(dVar.f5982a))).remove(hVar2);
                }
                treeMap.put(hVar2, new d(i6, hVar));
                if (hashMap2.get(Integer.valueOf(i6)) == null) {
                    hashMap2.put(Integer.valueOf(i6), new HashSet());
                }
                ((Set) hashMap2.get(Integer.valueOf(i6))).add(hVar2);
            } else {
                throw new NullPointerException(String.format(Locale.US, "null value for key: %s", objArr));
            }
        }
    }

    public final HashMap n(TreeSet treeSet) {
        HashMap hashMap = new HashMap();
        Iterator it = treeSet.iterator();
        while (it.hasNext()) {
            h hVar = (h) it.next();
            d dVar = (d) this.f5627r.get(hVar);
            if (dVar != null) {
                hashMap.put(hVar, dVar);
            }
        }
        return hashMap;
    }

    public final void y(int i6) {
        HashMap hashMap = this.f5628s;
        if (hashMap.containsKey(Integer.valueOf(i6))) {
            hashMap.remove(Integer.valueOf(i6));
            for (h remove : (Set) hashMap.get(Integer.valueOf(i6))) {
                this.f5627r.remove(remove);
            }
        }
    }

    public final HashMap z(m mVar, int i6) {
        HashMap hashMap = new HashMap();
        int size = mVar.f5899r.size() + 1;
        for (d dVar : this.f5627r.tailMap(new h((m) mVar.b(""))).values()) {
            h hVar = dVar.f5983b.f5988a;
            if (!mVar.i(hVar.f5905r)) {
                break;
            } else if (hVar.f5905r.f5899r.size() == size && dVar.f5982a > i6) {
                hashMap.put(dVar.f5983b.f5988a, dVar);
            }
        }
        return hashMap;
    }
}
