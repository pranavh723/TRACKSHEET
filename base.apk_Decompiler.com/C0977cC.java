package com.google.android.gms.internal.ads;

import java.util.ArrayDeque;
import java.util.Iterator;
import java.util.NoSuchElementException;

/* renamed from: com.google.android.gms.internal.ads.cC  reason: case insensitive filesystem */
public final class C0977cC implements Iterator {

    /* renamed from: r  reason: collision with root package name */
    public final ArrayDeque f13641r;

    /* renamed from: s  reason: collision with root package name */
    public C1197hB f13642s;

    public C0977cC(C1283jB jBVar) {
        if (jBVar instanceof C1022dC) {
            C1022dC dCVar = (C1022dC) jBVar;
            ArrayDeque arrayDeque = new ArrayDeque(dCVar.f13862x);
            this.f13641r = arrayDeque;
            arrayDeque.push(dCVar);
            C1283jB jBVar2 = dCVar.f13859u;
            while (jBVar2 instanceof C1022dC) {
                C1022dC dCVar2 = (C1022dC) jBVar2;
                this.f13641r.push(dCVar2);
                jBVar2 = dCVar2.f13859u;
            }
            this.f13642s = (C1197hB) jBVar2;
            return;
        }
        this.f13641r = null;
        this.f13642s = (C1197hB) jBVar;
    }

    /* renamed from: a */
    public final C1197hB next() {
        C1197hB hBVar;
        C1197hB hBVar2 = this.f13642s;
        if (hBVar2 != null) {
            do {
                ArrayDeque arrayDeque = this.f13641r;
                hBVar = null;
                if (arrayDeque == null || arrayDeque.isEmpty()) {
                    this.f13642s = hBVar;
                } else {
                    C1283jB jBVar = ((C1022dC) arrayDeque.pop()).f13860v;
                    while (jBVar instanceof C1022dC) {
                        C1022dC dCVar = (C1022dC) jBVar;
                        arrayDeque.push(dCVar);
                        jBVar = dCVar.f13859u;
                    }
                    hBVar = (C1197hB) jBVar;
                }
            } while (hBVar.h() == 0);
            this.f13642s = hBVar;
            return hBVar2;
        }
        throw new NoSuchElementException();
    }

    public final boolean hasNext() {
        return this.f13642s != null;
    }

    public final void remove() {
        throw new UnsupportedOperationException();
    }
}
