package q3;

import B2.C;
import Q3.A;
import V4.i;
import W1.l;
import X.f;
import Y0.V;
import a4.C0500a;
import a4.C0501b;
import android.os.Bundle;
import android.util.Log;
import j3.b;
import j3.c;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.TimeUnit;
import r3.C2624c;
import s3.C2644a;
import t3.C2664a;
import t3.C2665b;
import u3.C2702q;

/* renamed from: q3.a  reason: case insensitive filesystem */
public final /* synthetic */ class C2606a implements C2664a, C2644a, C0500a {

    /* renamed from: r  reason: collision with root package name */
    public final /* synthetic */ f f21214r;

    public /* synthetic */ C2606a(f fVar) {
        this.f21214r = fVar;
    }

    public void b(C0501b bVar) {
        f fVar = this.f21214r;
        fVar.getClass();
        C2624c cVar = C2624c.f21269a;
        cVar.c("AnalyticsConnector now available.");
        b bVar2 = (b) bVar.get();
        A a6 = new A(20, (Object) bVar2);
        i iVar = new i(25, false);
        c cVar2 = (c) bVar2;
        C b6 = cVar2.b("clx", iVar);
        if (b6 == null) {
            if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                Log.d("FirebaseCrashlytics", "Could not register AnalyticsConnectorListener with Crashlytics origin.", (Throwable) null);
            }
            C b7 = cVar2.b("crash", iVar);
            if (b7 != null) {
                Log.w("FirebaseCrashlytics", "A new version of the Google Analytics for Firebase SDK is now available. For improved performance and compatibility with Crashlytics, please update to the latest version.", (Throwable) null);
            }
            b6 = b7;
        }
        if (b6 != null) {
            cVar.c("Registered Firebase Analytics listener.");
            l lVar = new l();
            TimeUnit timeUnit = TimeUnit.MILLISECONDS;
            V v6 = new V(a6);
            synchronized (fVar) {
                try {
                    Iterator it = ((ArrayList) fVar.f6575c).iterator();
                    while (it.hasNext()) {
                        lVar.f((C2702q) it.next());
                    }
                    iVar.f6148t = lVar;
                    iVar.f6147s = v6;
                    fVar.f6574b = lVar;
                    fVar.f6573a = v6;
                } catch (Throwable th) {
                    throw th;
                }
            }
            return;
        }
        cVar.g("Could not register Firebase Analytics listener; a listener is already registered.", (Exception) null);
    }

    public void f(C2702q qVar) {
        f fVar = this.f21214r;
        synchronized (fVar) {
            if (((C2664a) fVar.f6574b) instanceof C2665b) {
                ((ArrayList) fVar.f6575c).add(qVar);
            }
            ((C2664a) fVar.f6574b).f(qVar);
        }
    }

    public void w(Bundle bundle) {
        ((C2644a) this.f21214r.f6573a).w(bundle);
    }
}
