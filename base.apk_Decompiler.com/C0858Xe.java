package com.google.android.gms.internal.ads;

import P1.F;
import P1.K;
import Q1.j;
import android.text.TextUtils;
import android.webkit.JavascriptInterface;

/* renamed from: com.google.android.gms.internal.ads.Xe  reason: case insensitive filesystem */
public final class C0858Xe {

    /* renamed from: a  reason: collision with root package name */
    public final C0837Ue f12721a;

    /* renamed from: b  reason: collision with root package name */
    public final X4 f12722b;

    public C0858Xe(C0837Ue ue, X4 x42) {
        this.f12722b = x42;
        this.f12721a = ue;
    }

    @JavascriptInterface
    public String getClickSignals(String str) {
        if (TextUtils.isEmpty(str)) {
            F.m("Click string is empty, not proceeding.");
            return "";
        }
        C0837Ue ue = this.f12721a;
        T4 t4 = ue.f12248s;
        if (t4 == null) {
            F.m("Signal utils is empty, ignoring.");
            return "";
        }
        R4 r42 = t4.f11951b;
        if (r42 == null) {
            F.m("Signals object is empty, ignoring.");
            return "";
        } else if (ue.getContext() != null) {
            return r42.h(ue.getContext(), str, ue, ue.f12246r.f13691a);
        } else {
            F.m("Context is null, ignoring.");
            return "";
        }
    }

    @JavascriptInterface
    public String getViewSignals() {
        C0837Ue ue = this.f12721a;
        T4 t4 = ue.f12248s;
        if (t4 == null) {
            F.m("Signal utils is empty, ignoring.");
            return "";
        }
        R4 r42 = t4.f11951b;
        if (r42 == null) {
            F.m("Signals object is empty, ignoring.");
            return "";
        } else if (ue.getContext() != null) {
            return r42.e(ue.getContext(), ue, ue.f12246r.f13691a);
        } else {
            F.m("Context is null, ignoring.");
            return "";
        }
    }

    @JavascriptInterface
    public void notify(String str) {
        if (TextUtils.isEmpty(str)) {
            j.i("URL is empty, ignoring message");
        } else {
            K.f4520l.post(new C1575pw(17, this, str));
        }
    }
}
