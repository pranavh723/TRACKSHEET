package com.google.android.gms.internal.ads;

import L1.a;
import M1.C0159q;
import M1.e1;
import Q1.e;
import android.content.Context;
import android.view.View;
import android.view.WindowManager;
import android.widget.FrameLayout;
import java.lang.ref.WeakReference;

public final class Hj {

    /* renamed from: a  reason: collision with root package name */
    public final Dk f10192a;

    /* renamed from: b  reason: collision with root package name */
    public final C1563pk f10193b;

    /* renamed from: c  reason: collision with root package name */
    public Gj f10194c = null;

    public Hj(Dk dk, C1563pk pkVar) {
        this.f10192a = dk;
        this.f10193b = pkVar;
    }

    public static final int b(int i6, Context context, String str) {
        try {
            i6 = Integer.parseInt(str);
        } catch (NumberFormatException unused) {
        }
        e eVar = C0159q.f3029f.f3030a;
        return e.o(context, i6);
    }

    public final View a(FrameLayout frameLayout, WindowManager windowManager) {
        C0767Ke a6 = this.f10192a.a(e1.c(), (C1700sq) null, (C1788uq) null);
        a6.L().setVisibility(4);
        a6.L().setContentDescription("policy_validator");
        a6.l0("/sendMessageToSdk", new C1457n9(8, this));
        a6.l0("/hideValidatorOverlay", new Fj(this, windowManager, frameLayout));
        a6.l0("/open", new C9((a) null, (C1905xb) null, (C2004zm) null, (Yk) null, (C0852Wf) null));
        WeakReference weakReference = new WeakReference(a6);
        Fj fj = new Fj(this, frameLayout, windowManager);
        C1563pk pkVar = this.f10193b;
        pkVar.c("/loadNativeAdPolicyViolations", new C1519ok(pkVar, weakReference, "/loadNativeAdPolicyViolations", (C1852w9) fj));
        pkVar.c("/showValidatorOverlay", new C1519ok(pkVar, new WeakReference(a6), "/showValidatorOverlay", (C1852w9) new C1676s9(27)));
        return a6.L();
    }
}
