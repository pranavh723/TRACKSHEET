package com.google.android.gms.internal.ads;

import P1.F;
import Q2.m;

/* renamed from: com.google.android.gms.internal.ads.pa  reason: case insensitive filesystem */
public final class C1553pa extends m {

    /* renamed from: c  reason: collision with root package name */
    public final Object f15787c = new Object();

    /* renamed from: d  reason: collision with root package name */
    public final C1640ra f15788d;

    /* renamed from: e  reason: collision with root package name */
    public boolean f15789e;

    public C1553pa(C1640ra raVar) {
        this.f15788d = raVar;
    }

    public final void l() {
        F.m("release: Trying to acquire lock");
        synchronized (this.f15787c) {
            try {
                F.m("release: Lock acquired");
                if (this.f15789e) {
                    F.m("release: Lock already released");
                    return;
                }
                this.f15789e = true;
                k(new C1509oa(0), new C1509oa(15));
                k(new X4(7, (Object) this), new Sn(8, this));
                F.m("release: Lock released");
            } catch (Throwable th) {
                while (true) {
                    throw th;
                }
            }
        }
    }
}
