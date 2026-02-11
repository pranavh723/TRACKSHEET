package com.google.android.gms.internal.ads;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* renamed from: com.google.android.gms.internal.ads.fw  reason: case insensitive filesystem */
public final class C1137fw extends Zv {

    /* renamed from: G  reason: collision with root package name */
    public List f14219G;

    public C1137fw(Mu mu, boolean z3) {
        super(mu, z3, true);
        List list;
        if (mu.isEmpty()) {
            list = Collections.EMPTY_LIST;
        } else {
            int size = mu.size();
            I7.j(size, "initialArraySize");
            list = new ArrayList(size);
        }
        for (int i6 = 0; i6 < mu.size(); i6++) {
            list.add((Object) null);
        }
        this.f14219G = list;
        w();
    }

    public final void u(int i6, Object obj) {
        List list = this.f14219G;
        if (list != null) {
            list.set(i6, new C1181gw(obj));
        }
    }

    public final void v() {
        Object obj;
        List<C1181gw> list = this.f14219G;
        if (list != null) {
            int size = list.size();
            I7.j(size, "initialArraySize");
            ArrayList arrayList = new ArrayList(size);
            for (C1181gw gwVar : list) {
                if (gwVar != null) {
                    obj = gwVar.f14337a;
                } else {
                    obj = null;
                }
                arrayList.add(obj);
            }
            f(Collections.unmodifiableList(arrayList));
        }
    }

    public final void x(int i6) {
        this.f13121C = null;
        this.f14219G = null;
    }
}
