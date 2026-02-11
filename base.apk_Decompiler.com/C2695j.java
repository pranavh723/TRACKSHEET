package u3;

import A3.e;
import C3.f;
import G2.j;
import W5.b;
import Z4.u;
import android.util.Log;
import java.io.File;
import java.io.IOException;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicReference;
import w3.C2787c;

/* renamed from: u3.j  reason: case insensitive filesystem */
public final class C2695j implements Callable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ long f21746a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Throwable f21747b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ Thread f21748c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ f f21749d;

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ boolean f21750e;

    /* renamed from: f  reason: collision with root package name */
    public final /* synthetic */ C2697l f21751f;

    public C2695j(C2697l lVar, long j, Throwable th, Thread thread, f fVar, boolean z3) {
        this.f21751f = lVar;
        this.f21746a = j;
        this.f21747b = th;
        this.f21748c = thread;
        this.f21749d = fVar;
        this.f21750e = z3;
    }

    public final Object call() {
        long j = this.f21746a;
        long j5 = j / 1000;
        C2697l lVar = this.f21751f;
        String e4 = lVar.e();
        if (e4 == null) {
            Log.e("FirebaseCrashlytics", "Tried to write a fatal exception while no session was open.", (Throwable) null);
            return b.p((Object) null);
        }
        lVar.f21758c.f();
        e eVar = lVar.f21767m;
        eVar.getClass();
        String concat = "Persisting fatal event for session ".concat(e4);
        if (Log.isLoggable("FirebaseCrashlytics", 2)) {
            Log.v("FirebaseCrashlytics", concat, (Throwable) null);
        }
        eVar.i(this.f21747b, this.f21748c, "crash", new C2787c(e4, j5, u.f7151r), true);
        try {
            e eVar2 = lVar.f21762g;
            String str = ".ae" + j;
            eVar2.getClass();
            if (new File((File) eVar2.f291t, str).createNewFile()) {
                f fVar = this.f21749d;
                lVar.b(false, fVar, false);
                lVar.c(new C2689d().f21731a, Boolean.valueOf(this.f21750e));
                if (!lVar.f21757b.g()) {
                    return b.p((Object) null);
                }
                return ((j) ((AtomicReference) fVar.f1688i).get()).f2110a.n(lVar.f21760e.f22114a, new C2694i(0, this, e4));
            }
            throw new IOException("Create new file failed.");
        } catch (IOException e6) {
            Log.w("FirebaseCrashlytics", "Could not create app exception marker file.", e6);
        }
    }
}
