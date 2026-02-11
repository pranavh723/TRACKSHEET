package com.google.android.gms.internal.ads;

import java.lang.ref.WeakReference;

public final class Vh implements Runnable {

    /* renamed from: r  reason: collision with root package name */
    public final /* synthetic */ int f12448r;

    /* renamed from: s  reason: collision with root package name */
    public final WeakReference f12449s;

    public /* synthetic */ Vh(Wh wh, int i6) {
        this.f12448r = i6;
        switch (i6) {
            case 1:
                this.f12449s = new WeakReference(wh);
                return;
            default:
                this.f12449s = new WeakReference(wh);
                return;
        }
    }

    public final void run() {
        switch (this.f12448r) {
            case 0:
                Wh wh = (Wh) this.f12449s.get();
                if (wh != null) {
                    wh.l1(new Gh(11));
                    return;
                }
                return;
            default:
                Wh wh2 = (Wh) this.f12449s.get();
                if (wh2 != null) {
                    wh2.l1(new Gh(12));
                    return;
                }
                return;
        }
    }
}
