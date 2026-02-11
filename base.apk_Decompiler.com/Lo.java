package com.google.android.gms.internal.ads;

import L1.m;
import M1.r;
import P1.H;
import P1.K;
import android.content.Context;
import android.os.Bundle;
import android.os.RemoteException;

public final class Lo implements C1612qp {

    /* renamed from: a  reason: collision with root package name */
    public final Context f10725a;

    /* renamed from: b  reason: collision with root package name */
    public final Bundle f10726b;

    /* renamed from: c  reason: collision with root package name */
    public final String f10727c;

    /* renamed from: d  reason: collision with root package name */
    public final String f10728d;

    /* renamed from: e  reason: collision with root package name */
    public final H f10729e;

    /* renamed from: f  reason: collision with root package name */
    public final String f10730f;

    /* renamed from: g  reason: collision with root package name */
    public final C0946bh f10731g;

    public Lo(Context context, Bundle bundle, String str, String str2, H h6, String str3, C0946bh bhVar) {
        this.f10725a = context;
        this.f10726b = bundle;
        this.f10727c = str;
        this.f10728d = str2;
        this.f10729e = h6;
        this.f10730f = str3;
        this.f10731g = bhVar;
    }

    public final void a(Bundle bundle) {
        if (((Boolean) r.f3035d.f3038c.a(H7.f10118t5)).booleanValue()) {
            try {
                K k5 = m.f2706B.f2710c;
                bundle.putString("_app_id", K.F(this.f10725a));
            } catch (RemoteException | RuntimeException e4) {
                m.f2706B.f2714g.h("AppStatsSignal_AppId", e4);
            }
        }
    }

    public final /* bridge */ /* synthetic */ void k(Object obj) {
        Bundle bundle = ((C1384lh) obj).f15078b;
        bundle.putBundle("quality_signals", this.f10726b);
        a(bundle);
    }

    public final void p(Object obj) {
        long j;
        int i6;
        Bundle bundle = ((C1384lh) obj).f15077a;
        bundle.putBundle("quality_signals", this.f10726b);
        bundle.putString("seq_num", this.f10727c);
        H h6 = this.f10729e;
        if (!h6.k()) {
            bundle.putString("session_id", this.f10728d);
        }
        bundle.putBoolean("client_purpose_one", !h6.k());
        a(bundle);
        String str = this.f10730f;
        if (str != null) {
            Bundle bundle2 = new Bundle();
            C0946bh bhVar = this.f10731g;
            Long l5 = (Long) bhVar.f13516d.get(str);
            if (l5 == null) {
                j = -1;
            } else {
                j = l5.longValue();
            }
            bundle2.putLong("dload", j);
            Integer num = (Integer) bhVar.f13514b.get(str);
            if (num == null) {
                i6 = 0;
            } else {
                i6 = num.intValue();
            }
            bundle2.putInt("pcc", i6);
            bundle.putBundle("ad_unit_quality_signals", bundle2);
        }
        if (((Boolean) r.f3035d.f3038c.a(H7.w9)).booleanValue()) {
            m mVar = m.f2706B;
            if (mVar.f2714g.f17597k.get() > 0) {
                bundle.putInt("nrwv", mVar.f2714g.f17597k.get());
            }
        }
    }
}
