package com.google.android.gms.internal.ads;

import java.util.ArrayList;
import java.util.Iterator;

/* renamed from: com.google.android.gms.internal.ads.je  reason: case insensitive filesystem */
public final class C1293je implements Iterable {

    /* renamed from: r  reason: collision with root package name */
    public final ArrayList f14685r = new ArrayList();

    public final boolean b(C0767Ke ke) {
        ArrayList arrayList = new ArrayList();
        Iterator it = this.f14685r.iterator();
        while (it.hasNext()) {
            C1251ie ieVar = (C1251ie) it.next();
            if (ieVar.f14565t == ke) {
                arrayList.add(ieVar);
            }
        }
        if (arrayList.isEmpty()) {
            return false;
        }
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            ((C1251ie) it2.next()).f14566u.k();
        }
        return true;
    }

    public final Iterator iterator() {
        return this.f14685r.iterator();
    }
}
