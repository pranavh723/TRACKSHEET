package com.google.android.gms.internal.ads;

import io.flutter.plugins.firebase.crashlytics.Constants;

/* renamed from: com.google.android.gms.internal.ads.be  reason: case insensitive filesystem */
public final /* synthetic */ class C0943be implements Runnable {

    /* renamed from: r  reason: collision with root package name */
    public final /* synthetic */ int f13506r;

    /* renamed from: s  reason: collision with root package name */
    public final /* synthetic */ C0987ce f13507s;

    /* renamed from: t  reason: collision with root package name */
    public final /* synthetic */ String f13508t;

    public /* synthetic */ C0943be(C0987ce ceVar, String str, int i6) {
        this.f13506r = i6;
        this.f13507s = ceVar;
        this.f13508t = str;
    }

    public final void run() {
        switch (this.f13506r) {
            case 0:
                C0808Qd qd = this.f13507s.f13688x;
                if (qd != null) {
                    qd.c(Constants.EXCEPTION, "what", "ExoPlayerAdapter exception", "extra", this.f13508t);
                    return;
                }
                return;
            default:
                C0808Qd qd2 = this.f13507s.f13688x;
                if (qd2 != null) {
                    qd2.c("error", "what", "ExoPlayerAdapter error", "extra", this.f13508t);
                    return;
                }
                return;
        }
    }
}
