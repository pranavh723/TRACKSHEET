package r;

import android.os.Bundle;

/* renamed from: r.c  reason: case insensitive filesystem */
public final class C2616c implements Runnable {

    /* renamed from: r  reason: collision with root package name */
    public final /* synthetic */ int f21220r;

    /* renamed from: s  reason: collision with root package name */
    public final /* synthetic */ String f21221s;

    /* renamed from: t  reason: collision with root package name */
    public final /* synthetic */ Bundle f21222t;

    /* renamed from: u  reason: collision with root package name */
    public final /* synthetic */ f f21223u;

    public /* synthetic */ C2616c(f fVar, String str, Bundle bundle, int i6) {
        this.f21220r = i6;
        this.f21223u = fVar;
        this.f21221s = str;
        this.f21222t = bundle;
    }

    public final void run() {
        switch (this.f21220r) {
            case 0:
                this.f21223u.f21234s.a(this.f21222t, this.f21221s);
                return;
            default:
                this.f21223u.f21234s.f(this.f21222t, this.f21221s);
                return;
        }
    }
}
