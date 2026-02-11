package com.google.android.gms.internal.ads;

import L1.e;
import L1.m;
import Q1.a;
import android.content.Context;
import java.lang.ref.WeakReference;

/* renamed from: com.google.android.gms.internal.ads.kf  reason: case insensitive filesystem */
public final class C1338kf implements C1461nD {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f14829a;

    /* renamed from: b  reason: collision with root package name */
    public final C1208hf f14830b;

    public /* synthetic */ C1338kf(C1208hf hfVar, int i6) {
        this.f14829a = i6;
        this.f14830b = hfVar;
    }

    public a a() {
        a aVar = this.f14830b.f14413a;
        I7.A(aVar);
        return aVar;
    }

    public Context b() {
        Context context = this.f14830b.f14414b;
        I7.A(context);
        return context;
    }

    public final Object e() {
        switch (this.f14829a) {
            case 0:
                Context context = this.f14830b.f14414b;
                I7.A(context);
                return context;
            case 1:
                WeakReference weakReference = this.f14830b.f14416d;
                I7.A(weakReference);
                return weakReference;
            case 2:
                return new C1895x8(this.f14830b.f14414b);
            case 3:
                C1208hf hfVar = this.f14830b;
                return new e(hfVar.f14414b, hfVar.f14413a);
            case 4:
                C1208hf hfVar2 = this.f14830b;
                String x6 = m.f2706B.f2710c.x(hfVar2.f14414b, hfVar2.f14413a.f5011r);
                I7.A(x6);
                return x6;
            case 5:
                a aVar = this.f14830b.f14413a;
                I7.A(aVar);
                return aVar;
            default:
                return Long.valueOf(this.f14830b.f14415c);
        }
    }
}
