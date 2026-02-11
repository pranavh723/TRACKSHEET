package com.google.android.gms.internal.ads;

import M1.r;
import P1.y;
import android.content.Context;
import android.view.View;
import java.util.Set;
import java.util.WeakHashMap;

public final class Ai extends C1416mC implements L5 {

    /* renamed from: t  reason: collision with root package name */
    public final WeakHashMap f8879t = new WeakHashMap(1);

    /* renamed from: u  reason: collision with root package name */
    public final Context f8880u;

    /* renamed from: v  reason: collision with root package name */
    public final C1700sq f8881v;

    public Ai(Context context, Set set, C1700sq sqVar) {
        super(set);
        this.f8880u = context;
        this.f8881v = sqVar;
    }

    public final synchronized void m0(K5 k5) {
        l1(new C1528ot(16, (Object) k5));
    }

    public final synchronized void m1(View view) {
        try {
            M5 m52 = (M5) this.f8879t.get(view);
            if (m52 == null) {
                M5 m53 = new M5(this.f8880u, view);
                m53.f10779C.add(this);
                m53.c(3);
                this.f8879t.put(view, m53);
                m52 = m53;
            }
            if (this.f8881v.f16592X) {
                D7 d7 = H7.f10101r1;
                r rVar = r.f3035d;
                if (((Boolean) rVar.f3038c.a(d7)).booleanValue()) {
                    long longValue = ((Long) rVar.f3038c.a(H7.f10094q1)).longValue();
                    y yVar = m52.f10789z;
                    synchronized (yVar.f4600t) {
                        yVar.f4598r = longValue;
                    }
                    return;
                }
            }
            y yVar2 = m52.f10789z;
            long j = M5.f10776F;
            synchronized (yVar2.f4600t) {
                yVar2.f4598r = j;
            }
        } catch (Throwable th) {
            throw th;
        }
    }
}
