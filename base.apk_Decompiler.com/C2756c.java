package v3;

import W5.b;
import android.util.Log;
import java.util.concurrent.ExecutorService;
import n5.h;
import v5.e;

/* renamed from: v3.c  reason: case insensitive filesystem */
public final class C2756c {

    /* renamed from: a  reason: collision with root package name */
    public final C2755b f22114a;

    /* renamed from: b  reason: collision with root package name */
    public final C2755b f22115b;

    /* renamed from: c  reason: collision with root package name */
    public final C2755b f22116c;

    public C2756c(ExecutorService executorService, ExecutorService executorService2) {
        h.e("backgroundExecutorService", executorService);
        h.e("blockingExecutorService", executorService2);
        this.f22114a = new C2755b(executorService);
        this.f22115b = new C2755b(executorService);
        b.p((Object) null);
        this.f22116c = new C2755b(executorService2);
    }

    public static final void a() {
        String name = Thread.currentThread().getName();
        h.d("threadName", name);
        if (!e.V(name, "Firebase Background Thread #")) {
            String str = "Must be called on a background thread, was called on " + Thread.currentThread().getName() + '.';
            if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                Log.d("FirebaseCrashlytics", str, (Throwable) null);
            }
        }
    }

    public static final void b() {
        String name = Thread.currentThread().getName();
        h.d("threadName", name);
        if (!e.V(name, "Firebase Blocking Thread #")) {
            String str = "Must be called on a blocking thread, was called on " + Thread.currentThread().getName() + '.';
            if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                Log.d("FirebaseCrashlytics", str, (Throwable) null);
            }
        }
    }
}
