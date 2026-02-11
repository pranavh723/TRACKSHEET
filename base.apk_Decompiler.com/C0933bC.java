package com.google.android.gms.internal.ads;

import java.util.NoSuchElementException;

/* renamed from: com.google.android.gms.internal.ads.bC  reason: case insensitive filesystem */
public final class C0933bC extends C1618qv {

    /* renamed from: s  reason: collision with root package name */
    public final C0977cC f13420s;

    /* renamed from: t  reason: collision with root package name */
    public C1618qv f13421t = b();

    public C0933bC(C1022dC dCVar) {
        super(1);
        this.f13420s = new C0977cC(dCVar);
    }

    public final byte a() {
        C1618qv qvVar = this.f13421t;
        if (qvVar != null) {
            byte a6 = qvVar.a();
            if (!this.f13421t.hasNext()) {
                this.f13421t = b();
            }
            return a6;
        }
        throw new NoSuchElementException();
    }

    public final C1109fB b() {
        C0977cC cCVar = this.f13420s;
        if (cCVar.hasNext()) {
            return new C1109fB(cCVar.next());
        }
        return null;
    }

    public final boolean hasNext() {
        return this.f13421t != null;
    }
}
