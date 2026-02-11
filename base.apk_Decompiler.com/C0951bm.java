package com.google.android.gms.internal.ads;

import M1.r;
import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;

/* renamed from: com.google.android.gms.internal.ads.bm  reason: case insensitive filesystem */
public final class C0951bm implements Yh {

    /* renamed from: r  reason: collision with root package name */
    public final Context f13554r;

    /* renamed from: s  reason: collision with root package name */
    public final C1118fd f13555s;

    public C0951bm(Context context, C1118fd fdVar) {
        this.f13554r = context;
        this.f13555s = fdVar;
    }

    public final void E(C1964yq yqVar) {
        if (!TextUtils.isEmpty(((C1788uq) yqVar.f17901b.f13672t).f17080e)) {
            C1118fd fdVar = this.f13555s;
            Context context = this.f13554r;
            fdVar.getClass();
            if (((Boolean) r.f3035d.f3038c.a(H7.f10120u0)).booleanValue() && fdVar.e(context) && C1118fd.g(context)) {
                synchronized (fdVar.f14161i) {
                }
            }
            this.f13555s.k(this.f13554r, "_aq", ((C1788uq) yqVar.f17901b.f13672t).f17080e, (Bundle) null);
        }
    }

    public final void E0(C1423mc mcVar) {
    }
}
