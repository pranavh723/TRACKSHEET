package S3;

import Q3.A;
import T3.m;
import java.util.HashMap;
import java.util.HashSet;
import x3.u0;

/* renamed from: S3.u  reason: case insensitive filesystem */
public final class C0398u {

    /* renamed from: a  reason: collision with root package name */
    public final HashMap f5629a;

    public C0398u(A a6) {
        this.f5629a = (HashMap) a6.f5106s;
    }

    public boolean a(m mVar) {
        boolean z3 = true;
        if (mVar.f5899r.size() % 2 != 1) {
            z3 = false;
        }
        u0.l("Expected a collection path.", z3, new Object[0]);
        String f6 = mVar.f();
        m mVar2 = (m) mVar.k();
        HashMap hashMap = this.f5629a;
        HashSet hashSet = (HashSet) hashMap.get(f6);
        if (hashSet == null) {
            hashSet = new HashSet();
            hashMap.put(f6, hashSet);
        }
        return hashSet.add(mVar2);
    }

    public C0398u() {
        this.f5629a = new HashMap();
    }
}
