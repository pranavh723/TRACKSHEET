package r3;

import A.d;
import A1.m;
import android.util.Log;
import java.util.concurrent.atomic.AtomicReference;
import o3.C2504a;
import o3.n;
import x3.C2893l0;

/* renamed from: r3.a  reason: case insensitive filesystem */
public final class C2622a {

    /* renamed from: c  reason: collision with root package name */
    public static final C2624c f21265c = new Object();

    /* renamed from: a  reason: collision with root package name */
    public final n f21266a;

    /* renamed from: b  reason: collision with root package name */
    public final AtomicReference f21267b = new AtomicReference((Object) null);

    public C2622a(n nVar) {
        this.f21266a = nVar;
        nVar.a(new C2504a(3, this));
    }

    public final C2624c a(String str) {
        C2622a aVar = (C2622a) this.f21267b.get();
        if (aVar == null) {
            return f21265c;
        }
        return aVar.a(str);
    }

    public final boolean b() {
        C2622a aVar = (C2622a) this.f21267b.get();
        if (aVar == null || !aVar.b()) {
            return false;
        }
        return true;
    }

    public final boolean c(String str) {
        C2622a aVar = (C2622a) this.f21267b.get();
        if (aVar == null || !aVar.c(str)) {
            return false;
        }
        return true;
    }

    public final void d(String str, long j, C2893l0 l0Var) {
        String j5 = d.j("Deferring native open session: ", str);
        if (Log.isLoggable("FirebaseCrashlytics", 2)) {
            Log.v("FirebaseCrashlytics", j5, (Throwable) null);
        }
        this.f21266a.a(new m((Object) str, j, (Object) l0Var));
    }
}
