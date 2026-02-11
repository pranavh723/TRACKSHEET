package p3;

import G2.e;
import android.util.Log;
import com.google.firebase.concurrent.ExecutorsRegistrar;
import o3.d;
import o3.l;
import o3.r;
import r1.g;

/* renamed from: p3.h  reason: case insensitive filesystem */
public final /* synthetic */ class C2584h implements d, e, g {

    /* renamed from: r  reason: collision with root package name */
    public final /* synthetic */ int f21148r;

    public /* synthetic */ C2584h(int i6) {
        this.f21148r = i6;
    }

    public void a(Exception exc) {
    }

    public Object g(r rVar) {
        l lVar = ExecutorsRegistrar.f18774a;
        return k.f21157r;
    }

    public void l(Exception exc) {
        Log.e("FirebaseCrashlytics", "Error fetching settings.", exc);
    }
}
