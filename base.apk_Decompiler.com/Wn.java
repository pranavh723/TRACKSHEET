package com.google.android.gms.internal.ads;

public final /* synthetic */ class Wn implements Runnable {

    /* renamed from: r  reason: collision with root package name */
    public final /* synthetic */ int f12645r;

    /* renamed from: s  reason: collision with root package name */
    public final /* synthetic */ Xn f12646s;

    public /* synthetic */ Wn(Xn xn, int i6) {
        this.f12645r = i6;
        this.f12646s = xn;
    }

    public final void run() {
        switch (this.f12645r) {
            case 0:
                Xn xn = this.f12646s;
                synchronized (xn) {
                    xn.f12751b.clear();
                    xn.f12750a.clear();
                    xn.f12754e.clear();
                    xn.f12753d.clear();
                    xn.g();
                    xn.h();
                    xn.e();
                }
                return;
            default:
                Xn xn2 = this.f12646s;
                xn2.f12755f.execute(new Wn(xn2, 0));
                return;
        }
    }
}
