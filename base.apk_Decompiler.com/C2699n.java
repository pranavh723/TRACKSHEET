package u3;

import G2.j;
import io.flutter.plugins.firebase.analytics.FlutterFirebaseAnalyticsPlugin;
import w3.C2788d;

/* renamed from: u3.n  reason: case insensitive filesystem */
public final /* synthetic */ class C2699n implements Runnable {

    /* renamed from: r  reason: collision with root package name */
    public final /* synthetic */ int f21777r;

    /* renamed from: s  reason: collision with root package name */
    public final /* synthetic */ Object f21778s;

    /* renamed from: t  reason: collision with root package name */
    public final /* synthetic */ long f21779t;

    /* renamed from: u  reason: collision with root package name */
    public final /* synthetic */ Object f21780u;

    public /* synthetic */ C2699n(Object obj, long j, Object obj2, int i6) {
        this.f21777r = i6;
        this.f21778s = obj;
        this.f21779t = j;
        this.f21780u = obj2;
    }

    public final void run() {
        switch (this.f21777r) {
            case 0:
                C2697l lVar = ((r) this.f21778s).f21796h;
                t tVar = lVar.f21768n;
                if (tVar == null || !tVar.f21815e.get()) {
                    ((C2788d) lVar.f21764i.f22280s).e((String) this.f21780u, this.f21779t);
                    return;
                }
                return;
            case 1:
                r rVar = (r) this.f21778s;
                rVar.f21803p.f22115b.a(new C2699n(rVar, this.f21779t, (String) this.f21780u, 0));
                return;
            default:
                FlutterFirebaseAnalyticsPlugin.handleSetSessionTimeoutDuration$lambda$6((FlutterFirebaseAnalyticsPlugin) this.f21778s, this.f21779t, (j) this.f21780u);
                return;
        }
    }
}
