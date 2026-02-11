package com.google.android.gms.internal.ads;

import F3.a;
import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.NoSuchElementException;

/* renamed from: com.google.android.gms.internal.ads.hD  reason: case insensitive filesystem */
public final class C1199hD extends AbstractList {

    /* renamed from: t  reason: collision with root package name */
    public static final J7 f14399t = J7.x(C1199hD.class);

    /* renamed from: r  reason: collision with root package name */
    public final ArrayList f14400r;

    /* renamed from: s  reason: collision with root package name */
    public final C1111fD f14401s;

    public C1199hD(ArrayList arrayList, C1111fD fDVar) {
        this.f14400r = arrayList;
        this.f14401s = fDVar;
    }

    public final Object get(int i6) {
        ArrayList arrayList = this.f14400r;
        if (arrayList.size() > i6) {
            return arrayList.get(i6);
        }
        C1111fD fDVar = this.f14401s;
        if (fDVar.hasNext()) {
            arrayList.add(fDVar.next());
            return get(i6);
        }
        throw new NoSuchElementException();
    }

    public final Iterator iterator() {
        return new a(this);
    }

    public final int size() {
        J7 j7 = f14399t;
        j7.p("potentially expensive size() call");
        j7.p("blowup running");
        while (true) {
            C1111fD fDVar = this.f14401s;
            boolean hasNext = fDVar.hasNext();
            ArrayList arrayList = this.f14400r;
            if (!hasNext) {
                return arrayList.size();
            }
            arrayList.add(fDVar.next());
        }
    }
}
