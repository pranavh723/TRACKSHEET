package q3;

import G2.j;
import android.content.SharedPreferences;
import f3.C2274g;
import u3.r;
import u3.u;

/* renamed from: q3.b  reason: case insensitive filesystem */
public final class C2607b {

    /* renamed from: a  reason: collision with root package name */
    public final r f21215a;

    public C2607b(r rVar) {
        this.f21215a = rVar;
    }

    public static C2607b a() {
        C2607b bVar = (C2607b) C2274g.e().c(C2607b.class);
        if (bVar != null) {
            return bVar;
        }
        throw new NullPointerException("FirebaseCrashlytics component is not present.");
    }

    public final void b(Boolean bool) {
        Boolean bool2;
        u uVar = this.f21215a.f21790b;
        synchronized (uVar) {
            if (bool != null) {
                try {
                    uVar.f21817b = false;
                } catch (Throwable th) {
                    throw th;
                }
            }
            if (bool != null) {
                bool2 = bool;
            } else {
                C2274g gVar = (C2274g) uVar.f21819d;
                gVar.a();
                bool2 = uVar.f(gVar.f19463a);
            }
            uVar.f21823h = bool2;
            SharedPreferences.Editor edit = ((SharedPreferences) uVar.f21818c).edit();
            if (bool != null) {
                edit.putBoolean("firebase_crashlytics_collection_enabled", bool.booleanValue());
            } else {
                edit.remove("firebase_crashlytics_collection_enabled");
            }
            edit.apply();
            synchronized (uVar.f21820e) {
                if (uVar.g()) {
                    if (!uVar.f21816a) {
                        ((j) uVar.f21821f).d((Object) null);
                        uVar.f21816a = true;
                    }
                } else if (uVar.f21816a) {
                    uVar.f21821f = new j();
                    uVar.f21816a = false;
                }
            }
        }
    }
}
