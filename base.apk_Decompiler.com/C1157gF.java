package com.google.android.gms.internal.ads;

import android.os.Handler;
import android.os.Looper;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;

/* renamed from: com.google.android.gms.internal.ads.gF  reason: case insensitive filesystem */
public final class C1157gF {

    /* renamed from: a  reason: collision with root package name */
    public final WF f14274a;

    /* renamed from: b  reason: collision with root package name */
    public final CopyOnWriteArrayList f14275b;

    public /* synthetic */ C1157gF(CopyOnWriteArrayList copyOnWriteArrayList, WF wf) {
        this.f14275b = copyOnWriteArrayList;
        this.f14274a = wf;
    }

    public void a(Hi hi) {
        Iterator it = this.f14275b.iterator();
        while (it.hasNext()) {
            ZF zf = (ZF) it.next();
            Km km = new Km(22, hi, zf.f13059b);
            int i6 = So.f11890a;
            Handler handler = zf.f13058a;
            if (handler.getLooper().getThread().isAlive()) {
                if (handler.getLooper() == Looper.myLooper()) {
                    km.run();
                } else {
                    handler.post(km);
                }
            }
        }
    }
}
