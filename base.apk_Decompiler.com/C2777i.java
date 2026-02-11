package w2;

import H.a;
import H2.c;
import H2.d;
import H2.k;
import H2.l;
import L1.h;
import P4.f;
import android.app.Activity;
import android.app.Application;
import android.app.Dialog;
import android.graphics.drawable.ColorDrawable;
import android.os.Build;
import android.os.Handler;
import android.view.View;
import android.view.Window;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import u3.C2694i;

/* renamed from: w2.i  reason: case insensitive filesystem */
public final class C2777i implements d {

    /* renamed from: a  reason: collision with root package name */
    public final Application f22207a;

    /* renamed from: b  reason: collision with root package name */
    public final C2783o f22208b;

    /* renamed from: c  reason: collision with root package name */
    public final C2773e f22209c;

    /* renamed from: d  reason: collision with root package name */
    public final C2780l f22210d;

    /* renamed from: e  reason: collision with root package name */
    public final C2694i f22211e;

    /* renamed from: f  reason: collision with root package name */
    public Dialog f22212f;

    /* renamed from: g  reason: collision with root package name */
    public C2782n f22213g;

    /* renamed from: h  reason: collision with root package name */
    public final AtomicBoolean f22214h = new AtomicBoolean();

    /* renamed from: i  reason: collision with root package name */
    public final AtomicReference f22215i = new AtomicReference();
    public final AtomicReference j = new AtomicReference();

    /* renamed from: k  reason: collision with root package name */
    public final AtomicReference f22216k = new AtomicReference();

    /* renamed from: l  reason: collision with root package name */
    public boolean f22217l = false;

    public C2777i(Application application, C2783o oVar, C2773e eVar, C2780l lVar, C2694i iVar) {
        this.f22207a = application;
        this.f22208b = oVar;
        this.f22209c = eVar;
        this.f22210d = lVar;
        this.f22211e = iVar;
    }

    public final void a(Activity activity, c cVar) {
        String str;
        u.a();
        if (!this.f22214h.compareAndSet(false, true)) {
            if (true != this.f22217l) {
                str = "ConsentForm#show can only be invoked once.";
            } else {
                str = "Privacy options form is being loading. Please try again later.";
            }
            cVar.onConsentFormDismissed(new L(3, str).a());
            return;
        }
        C2782n nVar = this.f22213g;
        C2770b bVar = nVar.f22230s;
        Objects.requireNonNull(bVar);
        nVar.f22229r.post(new C2781m(bVar, 0));
        C2775g gVar = new C2775g(this, activity);
        this.f22207a.registerActivityLifecycleCallbacks(gVar);
        this.f22216k.set(gVar);
        this.f22208b.f22232a = activity;
        Dialog dialog = new Dialog(activity, 16973840);
        dialog.setContentView(this.f22213g);
        dialog.setCancelable(false);
        Window window = dialog.getWindow();
        if (window == null) {
            cVar.onConsentFormDismissed(new L(3, "Activity with null windows is passed in.").a());
            return;
        }
        window.setLayout(-1, -1);
        window.setBackgroundDrawable(new ColorDrawable(0));
        window.setFlags(16777216, 16777216);
        int i6 = Build.VERSION.SDK_INT;
        if (i6 >= 35) {
            a.e(window);
        } else if (i6 >= 30) {
            a.d(window);
        } else {
            View decorView = window.getDecorView();
            decorView.setSystemUiVisibility(decorView.getSystemUiVisibility() | 1792);
        }
        this.j.set(cVar);
        dialog.show();
        this.f22212f = dialog;
        this.f22213g.a("UMP_messagePresented", "");
    }

    public final void b(l lVar, k kVar) {
        C2694i iVar = this.f22211e;
        Handler handler = u.f22251a;
        v.c(handler);
        C2782n nVar = new C2782n((C2783o) ((H) iVar.f21744s).a(), handler, ((L1.k) iVar.f21745t).t());
        this.f22213g = nVar;
        nVar.setBackgroundColor(0);
        nVar.getSettings().setJavaScriptEnabled(true);
        nVar.getSettings().setAllowFileAccess(false);
        nVar.getSettings().setAllowContentAccess(false);
        nVar.setWebViewClient(new h(2, nVar));
        this.f22215i.set(new C2776h(lVar, kVar));
        C2782n nVar2 = this.f22213g;
        C2780l lVar2 = this.f22210d;
        nVar2.loadDataWithBaseURL(lVar2.f22224a, lVar2.f22225b, "text/html", "UTF-8", (String) null);
        handler.postDelayed(new f(16, (Object) this), 10000);
    }
}
