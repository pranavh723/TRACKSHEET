package androidx.lifecycle;

import Y0.V;
import android.app.Service;
import android.content.Intent;
import android.os.IBinder;
import n5.h;

/* renamed from: androidx.lifecycle.x  reason: case insensitive filesystem */
public abstract class C0615x extends Service implements C0612u {

    /* renamed from: r  reason: collision with root package name */
    public final V f8268r = new V(this);

    public final C0608p getLifecycle() {
        return (C0614w) this.f8268r.f6797s;
    }

    public final IBinder onBind(Intent intent) {
        h.e("intent", intent);
        this.f8268r.y(C0606n.ON_START);
        return null;
    }

    public void onCreate() {
        this.f8268r.y(C0606n.ON_CREATE);
        super.onCreate();
    }

    public void onDestroy() {
        C0606n nVar = C0606n.ON_STOP;
        V v6 = this.f8268r;
        v6.y(nVar);
        v6.y(C0606n.ON_DESTROY);
        super.onDestroy();
    }

    public final void onStart(Intent intent, int i6) {
        this.f8268r.y(C0606n.ON_START);
        super.onStart(intent, i6);
    }
}
