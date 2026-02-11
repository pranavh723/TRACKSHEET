package Y0;

import Z4.j;
import Z4.l;
import android.support.v4.media.session.b;
import java.util.Arrays;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import n.C2477s;
import n5.h;

/* renamed from: Y0.k  reason: case insensitive filesystem */
public final class C0468k {

    /* renamed from: b  reason: collision with root package name */
    public static final C0468k f6836b;

    /* renamed from: a  reason: collision with root package name */
    public final HashMap f6837a;

    static {
        C0468k kVar = new C0468k(new LinkedHashMap());
        b.L(kVar);
        f6836b = kVar;
    }

    public C0468k(C0468k kVar) {
        h.e("other", kVar);
        this.f6837a = new HashMap(kVar.f6837a);
    }

    public final String a(String str) {
        Object obj = this.f6837a.get(str);
        if (obj instanceof String) {
            return (String) obj;
        }
        return null;
    }

    public final boolean b(String str) {
        Object obj = this.f6837a.get(str);
        if (obj == null) {
            return false;
        }
        if (String.class.isAssignableFrom(obj.getClass())) {
            return true;
        }
        return false;
    }

    public final boolean equals(Object obj) {
        boolean z3;
        if (this != obj) {
            if (obj != null) {
                if (C0468k.class.equals(obj.getClass())) {
                    HashMap hashMap = this.f6837a;
                    Set<String> keySet = hashMap.keySet();
                    HashMap hashMap2 = ((C0468k) obj).f6837a;
                    if (h.a(keySet, hashMap2.keySet())) {
                        for (String str : keySet) {
                            Object obj2 = hashMap.get(str);
                            Object obj3 = hashMap2.get(str);
                            if (obj2 != null && obj3 != null) {
                                if (obj2 instanceof Object[]) {
                                    Object[] objArr = (Object[]) obj2;
                                    if (obj3 instanceof Object[]) {
                                        z3 = j.y(objArr, (Object[]) obj3);
                                        continue;
                                    }
                                }
                                z3 = obj2.equals(obj3);
                                continue;
                            } else if (obj2 == obj3) {
                                z3 = true;
                                continue;
                            } else {
                                z3 = false;
                                continue;
                            }
                            if (!z3) {
                            }
                        }
                    }
                }
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        int i6;
        int i7 = 0;
        for (Map.Entry entry : this.f6837a.entrySet()) {
            Object value = entry.getValue();
            if (value instanceof Object[]) {
                i6 = Objects.hashCode(entry.getKey()) ^ Arrays.deepHashCode((Object[]) value);
            } else {
                i6 = entry.hashCode();
            }
            i7 += i6;
        }
        return i7 * 31;
    }

    public final String toString() {
        return C2477s.h(new StringBuilder("Data {"), l.c0(this.f6837a.entrySet(), (String) null, (String) null, (String) null, new C0466i(0), 31), "}");
    }

    public C0468k(LinkedHashMap linkedHashMap) {
        h.e("values", linkedHashMap);
        this.f6837a = new HashMap(linkedHashMap);
    }
}
