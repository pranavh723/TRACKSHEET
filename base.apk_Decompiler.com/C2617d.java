package r;

import android.net.Uri;
import android.os.Bundle;

/* renamed from: r.d  reason: case insensitive filesystem */
public final class C2617d implements Runnable {

    /* renamed from: r  reason: collision with root package name */
    public final /* synthetic */ int f21224r;

    /* renamed from: s  reason: collision with root package name */
    public final /* synthetic */ Uri f21225s;

    /* renamed from: t  reason: collision with root package name */
    public final /* synthetic */ boolean f21226t;

    /* renamed from: u  reason: collision with root package name */
    public final /* synthetic */ Bundle f21227u;

    /* renamed from: v  reason: collision with root package name */
    public final /* synthetic */ f f21228v;

    public C2617d(f fVar, int i6, Uri uri, boolean z3, Bundle bundle) {
        this.f21228v = fVar;
        this.f21224r = i6;
        this.f21225s = uri;
        this.f21226t = z3;
        this.f21227u = bundle;
    }

    public final void run() {
        this.f21228v.f21234s.g(this.f21224r, this.f21225s, this.f21226t, this.f21227u);
    }
}
