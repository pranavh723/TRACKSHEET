package l2;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.content.pm.PackageManager;
import android.os.Build;
import android.util.Log;
import i2.H;
import i2.y;
import java.util.NoSuchElementException;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executor;
import o2.C2503b;

/* renamed from: l2.a  reason: case insensitive filesystem */
public final class C2388a {

    /* renamed from: b  reason: collision with root package name */
    public static final Object f20400b = new Object();

    /* renamed from: c  reason: collision with root package name */
    public static volatile C2388a f20401c;

    /* renamed from: a  reason: collision with root package name */
    public final ConcurrentHashMap f20402a = new ConcurrentHashMap();

    public static C2388a b() {
        if (f20401c == null) {
            synchronized (f20400b) {
                try {
                    if (f20401c == null) {
                        f20401c = new C2388a();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        C2388a aVar = f20401c;
        y.h(aVar);
        return aVar;
    }

    public final boolean a(Context context, Intent intent, ServiceConnection serviceConnection, int i6) {
        return d(context, context.getClass().getName(), intent, serviceConnection, i6, (Executor) null);
    }

    public final void c(Context context, ServiceConnection serviceConnection) {
        if (!(serviceConnection instanceof H)) {
            ConcurrentHashMap concurrentHashMap = this.f20402a;
            if (concurrentHashMap.containsKey(serviceConnection)) {
                try {
                    try {
                        context.unbindService((ServiceConnection) concurrentHashMap.get(serviceConnection));
                    } catch (IllegalArgumentException | IllegalStateException | NoSuchElementException unused) {
                    }
                    return;
                } finally {
                    concurrentHashMap.remove(serviceConnection);
                }
            }
        }
        try {
            context.unbindService(serviceConnection);
        } catch (IllegalArgumentException | IllegalStateException | NoSuchElementException unused2) {
        }
    }

    public final boolean d(Context context, String str, Intent intent, ServiceConnection serviceConnection, int i6, Executor executor) {
        boolean z3;
        ComponentName component = intent.getComponent();
        if (component != null) {
            String packageName = component.getPackageName();
            "com.google.android.gms".equals(packageName);
            try {
                if ((C2503b.a(context).b(0, packageName).flags & 2097152) != 0) {
                    Log.w("ConnectionTracker", "Attempted to bind to a service in a STOPPED package.");
                    return false;
                }
            } catch (PackageManager.NameNotFoundException unused) {
            }
        }
        if (!(serviceConnection instanceof H)) {
            ConcurrentHashMap concurrentHashMap = this.f20402a;
            ServiceConnection serviceConnection2 = (ServiceConnection) concurrentHashMap.putIfAbsent(serviceConnection, serviceConnection);
            if (!(serviceConnection2 == null || serviceConnection == serviceConnection2)) {
                Log.w("ConnectionTracker", String.format("Duplicate binding with the same ServiceConnection: %s, %s, %s.", new Object[]{serviceConnection, str, intent.getAction()}));
            }
            if (executor == null) {
                executor = null;
            }
            try {
                if (Build.VERSION.SDK_INT < 29 || executor == null) {
                    z3 = context.bindService(intent, serviceConnection, i6);
                } else {
                    z3 = context.bindService(intent, i6, executor, serviceConnection);
                }
                if (z3) {
                    return z3;
                }
                return false;
            } finally {
                concurrentHashMap.remove(serviceConnection, serviceConnection);
            }
        } else {
            if (executor == null) {
                executor = null;
            }
            if (Build.VERSION.SDK_INT < 29 || executor == null) {
                return context.bindService(intent, serviceConnection, i6);
            }
            return context.bindService(intent, i6, executor, serviceConnection);
        }
    }
}
