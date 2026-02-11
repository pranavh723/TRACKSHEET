package w2;

import N2.b;
import android.os.Handler;
import android.webkit.WebView;

/* renamed from: w2.n  reason: case insensitive filesystem */
public final class C2782n extends WebView {

    /* renamed from: u  reason: collision with root package name */
    public static final /* synthetic */ int f22228u = 0;

    /* renamed from: r  reason: collision with root package name */
    public final Handler f22229r;

    /* renamed from: s  reason: collision with root package name */
    public final C2770b f22230s;

    /* renamed from: t  reason: collision with root package name */
    public boolean f22231t = false;

    public C2782n(C2783o oVar, Handler handler, C2770b bVar) {
        super(oVar);
        this.f22229r = handler;
        this.f22230s = bVar;
    }

    public final void a(String str, String str2) {
        this.f22229r.post(new b(20, this, str + "(" + str2 + ");"));
    }
}
