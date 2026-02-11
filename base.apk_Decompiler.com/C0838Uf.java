package com.google.android.gms.internal.ads;

import M1.r;

/* renamed from: com.google.android.gms.internal.ads.Uf  reason: case insensitive filesystem */
public final /* synthetic */ class C0838Uf implements Runnable {

    /* renamed from: r  reason: collision with root package name */
    public final /* synthetic */ int f12257r;

    /* renamed from: s  reason: collision with root package name */
    public final /* synthetic */ C0852Wf f12258s;

    /* renamed from: t  reason: collision with root package name */
    public final /* synthetic */ Throwable f12259t;

    public /* synthetic */ C0838Uf(C0852Wf wf, Throwable th, int i6) {
        this.f12257r = i6;
        this.f12258s = wf;
        this.f12259t = th;
    }

    public final void run() {
        switch (this.f12257r) {
            case 0:
                boolean booleanValue = ((Boolean) r.f3035d.f3038c.a(H7.Z9)).booleanValue();
                C0852Wf wf = this.f12258s;
                Throwable th = this.f12259t;
                if (booleanValue) {
                    C0869Zb e4 = C0862Yb.e(wf.f12602a);
                    wf.f12610i = e4;
                    e4.b("AttributionReporting", th);
                    return;
                }
                C0869Zb a6 = C0862Yb.a(wf.f12602a);
                wf.f12609h = a6;
                a6.b("AttributionReportingSampled", th);
                return;
            default:
                boolean booleanValue2 = ((Boolean) r.f3035d.f3038c.a(H7.Z9)).booleanValue();
                C0852Wf wf2 = this.f12258s;
                Throwable th2 = this.f12259t;
                if (booleanValue2) {
                    C0869Zb e6 = C0862Yb.e(wf2.f12602a);
                    wf2.f12610i = e6;
                    e6.b("AttributionReporting.getUpdatedUrlAndRegisterSource", th2);
                    return;
                }
                C0869Zb a7 = C0862Yb.a(wf2.f12602a);
                wf2.f12609h = a7;
                a7.b("AttributionReportingSampled.getUpdatedUrlAndRegisterSource", th2);
                return;
        }
    }
}
