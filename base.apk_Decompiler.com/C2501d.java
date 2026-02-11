package o;

import C.K;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import java.lang.reflect.InvocationTargetException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import w4.C2801C;

/* renamed from: o.d  reason: case insensitive filesystem */
public final class C2501d extends C2801C {

    /* renamed from: f  reason: collision with root package name */
    public final Object f20848f = new Object();

    /* renamed from: g  reason: collision with root package name */
    public final ExecutorService f20849g = Executors.newFixedThreadPool(4, new C2500c());

    /* renamed from: h  reason: collision with root package name */
    public volatile Handler f20850h;

    public static Handler F(Looper looper) {
        if (Build.VERSION.SDK_INT >= 28) {
            return K.c(looper);
        }
        try {
            return Handler.class.getDeclaredConstructor(new Class[]{Looper.class, Handler.Callback.class, Boolean.TYPE}).newInstance(new Object[]{looper, null, Boolean.TRUE});
        } catch (IllegalAccessException | InstantiationException | NoSuchMethodException unused) {
            return new Handler(looper);
        } catch (InvocationTargetException unused2) {
            return new Handler(looper);
        }
    }
}
