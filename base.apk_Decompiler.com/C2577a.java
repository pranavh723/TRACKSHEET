package p3;

import android.os.StrictMode;
import io.flutter.plugins.firebase.firebaseremoteconfig.b;
import java.util.Locale;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicLong;

/* renamed from: p3.a  reason: case insensitive filesystem */
public final class C2577a implements ThreadFactory {

    /* renamed from: v  reason: collision with root package name */
    public static final ThreadFactory f21127v = Executors.defaultThreadFactory();

    /* renamed from: r  reason: collision with root package name */
    public final AtomicLong f21128r = new AtomicLong();

    /* renamed from: s  reason: collision with root package name */
    public final String f21129s;

    /* renamed from: t  reason: collision with root package name */
    public final int f21130t;

    /* renamed from: u  reason: collision with root package name */
    public final StrictMode.ThreadPolicy f21131u;

    public C2577a(String str, int i6, StrictMode.ThreadPolicy threadPolicy) {
        this.f21129s = str;
        this.f21130t = i6;
        this.f21131u = threadPolicy;
    }

    public final Thread newThread(Runnable runnable) {
        Thread newThread = f21127v.newThread(new b(8, this, runnable));
        Locale locale = Locale.ROOT;
        long andIncrement = this.f21128r.getAndIncrement();
        newThread.setName(this.f21129s + " Thread #" + andIncrement);
        return newThread;
    }
}
