package o4;

import android.app.Application;
import android.content.Context;
import android.util.Log;
import c5.C0686c;
import c5.C0691h;
import com.google.firebase.sessions.FirebaseSessionsRegistrar;
import f3.C2274g;
import n5.h;
import s4.j;
import x5.C2928s;
import x5.C2930u;
import x5.C2931v;

/* renamed from: o4.q  reason: case insensitive filesystem */
public final class C2554q {

    /* renamed from: a  reason: collision with root package name */
    public final C2274g f21078a;

    /* renamed from: b  reason: collision with root package name */
    public final j f21079b;

    public C2554q(C2274g gVar, j jVar, C0691h hVar, C2537c0 c0Var) {
        h.e("firebaseApp", gVar);
        h.e("settings", jVar);
        h.e("backgroundDispatcher", hVar);
        h.e("lifecycleServiceBinder", c0Var);
        this.f21078a = gVar;
        this.f21079b = jVar;
        Log.d(FirebaseSessionsRegistrar.TAG, "Initializing Firebase Sessions SDK.");
        gVar.a();
        Context applicationContext = gVar.f19463a.getApplicationContext();
        if (applicationContext instanceof Application) {
            ((Application) applicationContext).registerActivityLifecycleCallbacks(C2539d0.f21022r);
            C2931v.p(C2931v.b(hVar), (C2928s) null, (C2930u) null, new C2553p(this, hVar, c0Var, (C0686c) null), 3);
            return;
        }
        Log.e(FirebaseSessionsRegistrar.TAG, "Failed to register lifecycle callbacks, unexpected context " + applicationContext.getClass() + '.');
    }
}
