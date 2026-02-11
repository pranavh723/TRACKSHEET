package s4;

import W5.b;
import Y4.l;
import android.content.Context;
import android.os.Bundle;
import c5.C0686c;
import n5.h;
import w5.C2843a;
import w5.c;

/* renamed from: s4.a  reason: case insensitive filesystem */
public final class C2646a implements o {

    /* renamed from: a  reason: collision with root package name */
    public final Bundle f21367a;

    public C2646a(Context context) {
        h.e("appContext", context);
        Bundle bundle = context.getPackageManager().getApplicationInfo(context.getPackageName(), 128).metaData;
        this.f21367a = bundle == null ? Bundle.EMPTY : bundle;
    }

    public final Boolean a() {
        Bundle bundle = this.f21367a;
        if (bundle.containsKey("firebase_sessions_enabled")) {
            return Boolean.valueOf(bundle.getBoolean("firebase_sessions_enabled"));
        }
        return null;
    }

    public final Double b() {
        Bundle bundle = this.f21367a;
        if (bundle.containsKey("firebase_sessions_sampling_rate")) {
            return Double.valueOf(bundle.getDouble("firebase_sessions_sampling_rate"));
        }
        return null;
    }

    public final C2843a c() {
        Bundle bundle = this.f21367a;
        if (bundle.containsKey("firebase_sessions_sessions_restart_timeout")) {
            return new C2843a(b.A(bundle.getInt("firebase_sessions_sessions_restart_timeout"), c.SECONDS));
        }
        return null;
    }

    public final Object d(C0686c cVar) {
        return l.f6971a;
    }
}
