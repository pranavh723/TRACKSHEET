package com.google.android.gms.internal.ads;

import java.util.AbstractList;
import java.util.ListIterator;

public final class Tu extends C1574pv implements ListIterator {

    /* renamed from: s  reason: collision with root package name */
    public final /* synthetic */ int f12050s;

    /* renamed from: t  reason: collision with root package name */
    public final /* synthetic */ AbstractList f12051t;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public /* synthetic */ Tu(AbstractList abstractList, ListIterator listIterator, int i6) {
        super(listIterator);
        this.f12050s = i6;
        this.f12051t = abstractList;
    }

    public final Object a(Object obj) {
        switch (this.f12050s) {
            case 0:
                return ((Uu) this.f12051t).f12316s.apply(obj);
            default:
                return ((Vu) this.f12051t).f12485s.apply(obj);
        }
    }

    public final void add(Object obj) {
        throw new UnsupportedOperationException();
    }

    public final boolean hasPrevious() {
        return ((ListIterator) this.f15999r).hasPrevious();
    }

    public final int nextIndex() {
        return ((ListIterator) this.f15999r).nextIndex();
    }

    public final Object previous() {
        return a(((ListIterator) this.f15999r).previous());
    }

    public final int previousIndex() {
        return ((ListIterator) this.f15999r).previousIndex();
    }

    public final void set(Object obj) {
        throw new UnsupportedOperationException();
    }
}
