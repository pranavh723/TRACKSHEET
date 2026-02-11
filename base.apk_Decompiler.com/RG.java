package com.google.android.gms.internal.ads;

import java.util.NoSuchElementException;

public final /* synthetic */ class RG implements Runnable {

    /* renamed from: r  reason: collision with root package name */
    public final /* synthetic */ SG f11630r;

    /* renamed from: s  reason: collision with root package name */
    public final /* synthetic */ int f11631s;

    /* renamed from: t  reason: collision with root package name */
    public final /* synthetic */ long f11632t;

    /* renamed from: u  reason: collision with root package name */
    public final /* synthetic */ long f11633u;

    public /* synthetic */ RG(SG sg, int i6, long j, long j5) {
        this.f11630r = sg;
        this.f11631s = i6;
        this.f11632t = j;
        this.f11633u = j5;
    }

    public final void run() {
        WF wf;
        Object obj;
        Object next;
        AE ae = this.f11630r.f11830b;
        C1498o6 o6Var = ae.f8739d;
        if (((Mu) o6Var.f15507s).isEmpty()) {
            wf = null;
        } else {
            Mu mu = (Mu) o6Var.f15507s;
            if (mu == null) {
                Ku v6 = mu.listIterator(0);
                do {
                    next = v6.next();
                } while (v6.hasNext());
                obj = next;
            } else if (!mu.isEmpty()) {
                obj = mu.get(mu.size() - 1);
            } else {
                throw new NoSuchElementException();
            }
            wf = (WF) obj;
        }
        C1813vE j = ae.j(wf);
        ae.i(j, 1006, new S1(j, this.f11631s, this.f11632t, this.f11633u));
    }
}
