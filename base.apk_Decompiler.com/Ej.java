package com.google.android.gms.internal.ads;

import M1.e1;
import android.view.View;
import java.lang.ref.WeakReference;

public final class Ej {

    /* renamed from: a  reason: collision with root package name */
    public final Dk f9501a;

    /* renamed from: b  reason: collision with root package name */
    public final C1563pk f9502b;

    /* renamed from: c  reason: collision with root package name */
    public final C1383lg f9503c;

    /* renamed from: d  reason: collision with root package name */
    public final C0903aj f9504d;

    public Ej(Dk dk, C1563pk pkVar, C1383lg lgVar, C0903aj ajVar) {
        this.f9501a = dk;
        this.f9502b = pkVar;
        this.f9503c = lgVar;
        this.f9504d = ajVar;
    }

    public final View a() {
        C0767Ke a6 = this.f9501a.a(e1.c(), (C1700sq) null, (C1788uq) null);
        a6.L().setVisibility(8);
        a6.l0("/sendMessageToSdk", new Dj(this, 0));
        a6.l0("/adMuted", new Dj(this, 1));
        WeakReference weakReference = new WeakReference(a6);
        Dj dj = new Dj(this, 2);
        C1563pk pkVar = this.f9502b;
        pkVar.c("/loadHtml", new C1519ok(pkVar, weakReference, "/loadHtml", (C1852w9) dj));
        pkVar.c("/showOverlay", new C1519ok(pkVar, new WeakReference(a6), "/showOverlay", (C1852w9) new Dj(this, 3)));
        pkVar.c("/hideOverlay", new C1519ok(pkVar, new WeakReference(a6), "/hideOverlay", (C1852w9) new Dj(this, 4)));
        return a6.L();
    }
}
