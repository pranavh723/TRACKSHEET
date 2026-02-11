package com.google.android.gms.internal.ads;

import java.util.List;
import java.util.ListIterator;

/* renamed from: com.google.android.gms.internal.ads.ru  reason: case insensitive filesystem */
public final class C1660ru extends C1309ju implements ListIterator {

    /* renamed from: v  reason: collision with root package name */
    public final /* synthetic */ C1704su f16329v;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public C1660ru(C1704su suVar) {
        super(suVar);
        this.f16329v = suVar;
    }

    public final void add(Object obj) {
        C1704su suVar = this.f16329v;
        boolean isEmpty = suVar.isEmpty();
        a();
        ((ListIterator) this.f14736s).add(obj);
        suVar.f16657w.f12977v++;
        if (isEmpty) {
            suVar.b();
        }
    }

    public final boolean hasPrevious() {
        a();
        return ((ListIterator) this.f14736s).hasPrevious();
    }

    public final int nextIndex() {
        a();
        return ((ListIterator) this.f14736s).nextIndex();
    }

    public final Object previous() {
        a();
        return ((ListIterator) this.f14736s).previous();
    }

    public final int previousIndex() {
        a();
        return ((ListIterator) this.f14736s).previousIndex();
    }

    public final void set(Object obj) {
        a();
        ((ListIterator) this.f14736s).set(obj);
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public C1660ru(C1704su suVar, int i6) {
        super(suVar, ((List) suVar.f16653s).listIterator(i6));
        this.f16329v = suVar;
    }
}
