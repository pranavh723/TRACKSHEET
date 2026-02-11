package com.google.android.gms.internal.ads;

import L1.m;
import M1.r;
import N2.c;
import android.os.Bundle;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.Callable;

/* renamed from: com.google.android.gms.internal.ads.sp  reason: case insensitive filesystem */
public final /* synthetic */ class C1699sp implements Callable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ ArrayList f16567a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Object f16568b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ boolean f16569c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ Bundle f16570d;

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ Bundle f16571e;

    public /* synthetic */ C1699sp(ArrayList arrayList, Object obj, boolean z3, Bundle bundle, Bundle bundle2) {
        this.f16567a = arrayList;
        this.f16568b = obj;
        this.f16569c = z3;
        this.f16570d = bundle;
        this.f16571e = bundle2;
    }

    public final Object call() {
        Object obj;
        Bundle bundle;
        Iterator it = this.f16567a.iterator();
        while (true) {
            boolean hasNext = it.hasNext();
            obj = this.f16568b;
            if (!hasNext) {
                break;
            }
            C1612qp qpVar = (C1612qp) ((c) it.next()).get();
            if (qpVar != null) {
                qpVar.p(obj);
                if (this.f16569c) {
                    qpVar.k(obj);
                }
            }
        }
        if (((Boolean) r.f3035d.f3038c.a(H7.f10026f2)).booleanValue() && (bundle = this.f16570d) != null) {
            m.f2706B.j.getClass();
            long currentTimeMillis = System.currentTimeMillis();
            boolean z3 = obj instanceof C1384lh;
            Bundle bundle2 = this.f16571e;
            if (z3) {
                bundle.putLong("client-signals-end", currentTimeMillis);
                bundle.putBundle("client_sig_latency_key", bundle2);
                return obj;
            }
            bundle.putLong("gms-signals-end", currentTimeMillis);
            bundle.putBundle("gms_sig_latency_key", bundle2);
        }
        return obj;
    }
}
