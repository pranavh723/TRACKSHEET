package com.google.android.gms.internal.ads;

import java.lang.ref.WeakReference;

/* renamed from: com.google.android.gms.internal.ads.ze  reason: case insensitive filesystem */
public final /* synthetic */ class C1996ze implements Fu {

    /* renamed from: r  reason: collision with root package name */
    public final /* synthetic */ int f18020r;

    /* renamed from: s  reason: collision with root package name */
    public final /* synthetic */ C0697Ae f18021s;

    /* renamed from: t  reason: collision with root package name */
    public final /* synthetic */ String f18022t;

    /* renamed from: u  reason: collision with root package name */
    public final /* synthetic */ boolean f18023u;

    public /* synthetic */ C1996ze(C0697Ae ae, String str, boolean z3, int i6) {
        this.f18020r = i6;
        this.f18021s = ae;
        this.f18022t = str;
        this.f18023u = z3;
    }

    public final Xu a() {
        C0697Ae ae;
        C0697Ae ae2;
        C0697Ae ae3;
        switch (this.f18020r) {
            case 0:
                boolean z3 = this.f18023u;
                C0697Ae ae4 = this.f18021s;
                if (true != z3) {
                    ae = null;
                } else {
                    ae = ae4;
                }
                C0843Vd vd = ae4.f8781u;
                return new C0711Ce(this.f18022t, ae, vd.f12418d, vd.f12419e, vd.f12426m, vd.f12427n);
            case 1:
                boolean z6 = this.f18023u;
                C0697Ae ae5 = this.f18021s;
                if (true != z6) {
                    ae2 = null;
                } else {
                    ae2 = ae5;
                }
                C0843Vd vd2 = ae5.f8781u;
                C1776ue ueVar = new C1776ue(this.f18022t, ae2, vd2.f12418d, vd2.f12419e, vd2.f12422h);
                ae5.f8777K.add(new WeakReference(ueVar));
                return ueVar;
            default:
                C0956br brVar = new C0956br(6);
                boolean z7 = this.f18023u;
                C0697Ae ae6 = this.f18021s;
                if (true != z7) {
                    ae3 = null;
                } else {
                    ae3 = ae6;
                }
                C0843Vd vd3 = ae6.f8781u;
                C1313jy jyVar = new C1313jy(this.f18022t, vd3.f12418d, vd3.f12419e, true, brVar);
                if (ae3 != null) {
                    jyVar.d(ae3);
                }
                return jyVar;
        }
    }
}
