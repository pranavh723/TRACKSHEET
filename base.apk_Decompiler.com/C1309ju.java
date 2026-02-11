package com.google.android.gms.internal.ads;

import java.util.Collection;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;

/* renamed from: com.google.android.gms.internal.ads.ju  reason: case insensitive filesystem */
public class C1309ju implements Iterator {

    /* renamed from: r  reason: collision with root package name */
    public final /* synthetic */ int f14735r = 0;

    /* renamed from: s  reason: collision with root package name */
    public final Iterator f14736s;

    /* renamed from: t  reason: collision with root package name */
    public Object f14737t;

    /* renamed from: u  reason: collision with root package name */
    public final /* synthetic */ Object f14738u;

    public C1309ju(C1397lu luVar, Iterator it) {
        this.f14736s = it;
        this.f14738u = luVar;
    }

    public void a() {
        C1704su suVar = (C1704su) this.f14738u;
        suVar.c();
        if (suVar.f16653s != ((Collection) this.f14737t)) {
            throw new ConcurrentModificationException();
        }
    }

    public final boolean hasNext() {
        switch (this.f14735r) {
            case 0:
                return this.f14736s.hasNext();
            case 1:
                return this.f14736s.hasNext();
            default:
                a();
                return this.f14736s.hasNext();
        }
    }

    public final Object next() {
        switch (this.f14735r) {
            case 0:
                Map.Entry entry = (Map.Entry) this.f14736s.next();
                this.f14737t = (Collection) entry.getValue();
                return ((C1353ku) this.f14738u).a(entry);
            case 1:
                Map.Entry entry2 = (Map.Entry) this.f14736s.next();
                this.f14737t = entry2;
                return entry2.getKey();
            default:
                a();
                return this.f14736s.next();
        }
    }

    public final void remove() {
        boolean z3;
        boolean z6;
        switch (this.f14735r) {
            case 0:
                if (((Collection) this.f14737t) != null) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                I7.S("no calls to next() since the last call to remove()", z3);
                this.f14736s.remove();
                ((C1353ku) this.f14738u).f14909u.f12977v -= ((Collection) this.f14737t).size();
                ((Collection) this.f14737t).clear();
                this.f14737t = null;
                return;
            case 1:
                if (((Map.Entry) this.f14737t) != null) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                I7.S("no calls to next() since the last call to remove()", z6);
                Collection collection = (Collection) ((Map.Entry) this.f14737t).getValue();
                this.f14736s.remove();
                ((C1397lu) this.f14738u).f15135s.f12977v -= collection.size();
                collection.clear();
                this.f14737t = null;
                return;
            default:
                this.f14736s.remove();
                C1704su suVar = (C1704su) this.f14738u;
                Yu yu = suVar.f16656v;
                yu.f12977v--;
                suVar.f();
                return;
        }
    }

    public C1309ju(C1704su suVar, ListIterator listIterator) {
        this.f14738u = suVar;
        this.f14737t = suVar.f16653s;
        this.f14736s = listIterator;
    }

    public C1309ju(C1353ku kuVar) {
        this.f14738u = kuVar;
        this.f14736s = kuVar.f14908t.entrySet().iterator();
    }

    public C1309ju(C1704su suVar) {
        Iterator it;
        this.f14738u = suVar;
        Collection collection = suVar.f16653s;
        this.f14737t = collection;
        if (collection instanceof List) {
            it = ((List) collection).listIterator();
        } else {
            it = collection.iterator();
        }
        this.f14736s = it;
    }
}
