package com.google.android.gms.internal.ads;

import N2.c;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArraySet;

public final /* synthetic */ class Zj implements Runnable {

    /* renamed from: r  reason: collision with root package name */
    public final /* synthetic */ int f13089r;

    /* renamed from: s  reason: collision with root package name */
    public final /* synthetic */ int f13090s;

    /* renamed from: t  reason: collision with root package name */
    public final /* synthetic */ Object f13091t;

    /* renamed from: u  reason: collision with root package name */
    public final /* synthetic */ Object f13092u;

    public /* synthetic */ Zj(int i6, int i7, Object obj, Object obj2) {
        this.f13089r = i7;
        this.f13091t = obj;
        this.f13090s = i6;
        this.f13092u = obj2;
    }

    public final void run() {
        switch (this.f13089r) {
            case 0:
                Iterator it = ((CopyOnWriteArraySet) this.f13091t).iterator();
                while (it.hasNext()) {
                    Hk hk = (Hk) it.next();
                    if (!hk.f10198d) {
                        int i6 = this.f13090s;
                        if (i6 != -1) {
                            hk.f10196b.b(i6);
                        }
                        hk.f10197c = true;
                        ((C1343kk) this.f13092u).k(hk.f10195a);
                    }
                }
                return;
            default:
                ((Zv) this.f13091t).t(this.f13090s, (c) this.f13092u);
                return;
        }
    }
}
