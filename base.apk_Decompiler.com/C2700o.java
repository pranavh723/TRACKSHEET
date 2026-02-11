package u3;

import A3.e;
import C3.f;
import android.util.Log;
import io.flutter.plugins.firebase.crashlytics.FlutterError;
import java.util.Collections;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;
import w3.C2787c;

/* renamed from: u3.o  reason: case insensitive filesystem */
public final /* synthetic */ class C2700o implements Runnable {

    /* renamed from: r  reason: collision with root package name */
    public final /* synthetic */ int f21781r;

    /* renamed from: s  reason: collision with root package name */
    public final /* synthetic */ r f21782s;

    /* renamed from: t  reason: collision with root package name */
    public final /* synthetic */ FlutterError f21783t;

    public /* synthetic */ C2700o(r rVar, FlutterError flutterError, int i6) {
        this.f21781r = i6;
        switch (i6) {
            case 1:
                Map map = Collections.EMPTY_MAP;
                this.f21782s = rVar;
                this.f21783t = flutterError;
                return;
            default:
                this.f21782s = rVar;
                this.f21783t = flutterError;
                return;
        }
    }

    public final void run() {
        switch (this.f21781r) {
            case 0:
                r rVar = this.f21782s;
                C2697l lVar = rVar.f21796h;
                C2694i iVar = rVar.f21791c;
                lVar.i("com.crashlytics.on-demand.recorded-exceptions", Integer.toString(((AtomicInteger) iVar.f21744s).get()));
                rVar.f21796h.i("com.crashlytics.on-demand.dropped-exceptions", Integer.toString(((AtomicInteger) iVar.f21745t).get()));
                C2697l lVar2 = rVar.f21796h;
                Thread currentThread = Thread.currentThread();
                f fVar = lVar2.f21769o;
                if (fVar == null) {
                    Log.w("FirebaseCrashlytics", "settingsProvider not set", (Throwable) null);
                    return;
                } else {
                    lVar2.g(fVar, currentThread, this.f21783t, true);
                    return;
                }
            default:
                C2697l lVar3 = this.f21782s.f21796h;
                Thread currentThread2 = Thread.currentThread();
                lVar3.getClass();
                long currentTimeMillis = System.currentTimeMillis();
                t tVar = lVar3.f21768n;
                if (tVar == null || !tVar.f21815e.get()) {
                    long j = currentTimeMillis / 1000;
                    String e4 = lVar3.e();
                    if (e4 == null) {
                        Log.w("FirebaseCrashlytics", "Tried to write a non-fatal exception while no session was open.", (Throwable) null);
                        return;
                    }
                    String str = "FirebaseCrashlytics";
                    C2787c cVar = new C2787c(e4, j, Collections.EMPTY_MAP);
                    e eVar = lVar3.f21767m;
                    eVar.getClass();
                    String concat = "Persisting non-fatal event for session ".concat(e4);
                    if (Log.isLoggable(str, 2)) {
                        Log.v(str, concat, (Throwable) null);
                    }
                    eVar.i(this.f21783t, currentThread2, "error", cVar, false);
                    return;
                }
                return;
        }
    }
}
