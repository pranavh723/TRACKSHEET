package com.google.android.gms.internal.ads;

import Q1.j;
import Y0.A;
import Z0.C0482d;
import Z0.C0487i;
import Z0.J;
import android.view.View;
import java.util.Set;
import n5.h;

/* renamed from: com.google.android.gms.internal.ads.jj  reason: case insensitive filesystem */
public final /* synthetic */ class C1298jj implements Runnable {

    /* renamed from: r  reason: collision with root package name */
    public final /* synthetic */ int f14701r = 1;

    /* renamed from: s  reason: collision with root package name */
    public final boolean f14702s;

    /* renamed from: t  reason: collision with root package name */
    public final int f14703t;

    /* renamed from: u  reason: collision with root package name */
    public final Object f14704u;

    /* renamed from: v  reason: collision with root package name */
    public final Object f14705v;

    public /* synthetic */ C1298jj(C1386lj ljVar, View view, boolean z3, int i6) {
        this.f14704u = ljVar;
        this.f14705v = view;
        this.f14702s = z3;
        this.f14703t = i6;
    }

    /* JADX WARNING: type inference failed for: r1v0, types: [com.google.android.gms.internal.ads.Ij, com.google.android.gms.internal.ads.E5] */
    /* JADX WARNING: type inference failed for: r1v1, types: [com.google.android.gms.internal.ads.Ij, com.google.android.gms.internal.ads.E5] */
    /* JADX WARNING: type inference failed for: r1v2, types: [com.google.android.gms.internal.ads.Ij, com.google.android.gms.internal.ads.E5] */
    public final void run() {
        boolean z3;
        J b6;
        switch (this.f14701r) {
            case 0:
                C1386lj ljVar = (C1386lj) this.f14704u;
                ? r12 = ljVar.f15095u;
                if (r12 == 0) {
                    j.d("Ad should be associated with an ad view before calling performClickForCustomGesture()");
                    return;
                }
                ljVar.f15086l.t((View) this.f14705v, r12.c(), ljVar.f15095u.l(), ljVar.f15095u.m(), this.f14702s, ljVar.j(), this.f14703t);
                return;
            default:
                if (!this.f14702s) {
                    C0482d dVar = (C0482d) this.f14704u;
                    C0487i iVar = (C0487i) this.f14705v;
                    int i6 = this.f14703t;
                    dVar.getClass();
                    String str = iVar.f7059a.f19539a;
                    synchronized (dVar.f7051k) {
                        try {
                            if (dVar.f7047f.get(str) != null) {
                                A.e().a(C0482d.f7041l, "Ignored stopWork. WorkerWrapper " + str + " is in foreground");
                            } else {
                                Set set = (Set) dVar.f7049h.get(str);
                                if (set != null) {
                                    if (set.contains(iVar)) {
                                        J b7 = dVar.b(str);
                                        z3 = C0482d.d(str, b7, i6);
                                    }
                                }
                            }
                            z3 = false;
                        } catch (Throwable th) {
                            while (true) {
                                throw th;
                                break;
                            }
                        }
                    }
                } else {
                    C0482d dVar2 = (C0482d) this.f14704u;
                    int i7 = this.f14703t;
                    dVar2.getClass();
                    String str2 = ((C0487i) this.f14705v).f7059a.f19539a;
                    synchronized (dVar2.f7051k) {
                        b6 = dVar2.b(str2);
                    }
                    z3 = C0482d.d(str2, b6, i7);
                }
                A.e().a(A.g("StopWorkRunnable"), "StopWorkRunnable for " + ((C0487i) this.f14705v).f7059a.f19539a + "; Processor.stopWork = " + z3);
                return;
        }
    }

    public C1298jj(C0482d dVar, C0487i iVar, boolean z3, int i6) {
        h.e("processor", dVar);
        h.e("token", iVar);
        this.f14704u = dVar;
        this.f14705v = iVar;
        this.f14702s = z3;
        this.f14703t = i6;
    }
}
