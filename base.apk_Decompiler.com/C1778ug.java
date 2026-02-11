package com.google.android.gms.internal.ads;

import L1.m;
import P1.C0344m;
import Q1.a;
import android.content.Context;
import org.json.JSONObject;

/* renamed from: com.google.android.gms.internal.ads.ug  reason: case insensitive filesystem */
public final /* synthetic */ class C1778ug implements Lh {

    /* renamed from: r  reason: collision with root package name */
    public final /* synthetic */ int f17052r;

    /* renamed from: s  reason: collision with root package name */
    public final /* synthetic */ Context f17053s;

    /* renamed from: t  reason: collision with root package name */
    public final /* synthetic */ a f17054t;

    /* renamed from: u  reason: collision with root package name */
    public final /* synthetic */ C1700sq f17055u;

    /* renamed from: v  reason: collision with root package name */
    public final /* synthetic */ Dq f17056v;

    public /* synthetic */ C1778ug(Context context, a aVar, C1700sq sqVar, Dq dq, int i6) {
        this.f17052r = i6;
        this.f17053s = context;
        this.f17054t = aVar;
        this.f17055u = sqVar;
        this.f17056v = dq;
    }

    public final void j0() {
        switch (this.f17052r) {
            case 0:
                C0344m mVar = m.f2706B.f2720n;
                JSONObject jSONObject = this.f17055u.f16574C;
                mVar.p(this.f17053s, this.f17054t.f5011r, jSONObject.toString(), this.f17056v.f9376f);
                return;
            default:
                C0344m mVar2 = m.f2706B.f2720n;
                JSONObject jSONObject2 = this.f17055u.f16574C;
                mVar2.p(this.f17053s, this.f17054t.f5011r, jSONObject2.toString(), this.f17056v.f9376f);
                return;
        }
    }
}
