package com.google.android.gms.internal.ads;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;

public final class Lt implements ServiceConnection {

    /* renamed from: r  reason: collision with root package name */
    public final /* synthetic */ C0862Yb f10745r;

    public /* synthetic */ Lt(C0862Yb yb) {
        this.f10745r = yb;
    }

    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        C0862Yb yb = this.f10745r;
        ((C1400lx) yb.f12876v).d("LmdServiceConnectionManager.onServiceConnected(%s)", componentName);
        yb.l(new Km(12, this, iBinder));
    }

    public final void onServiceDisconnected(ComponentName componentName) {
        C0862Yb yb = this.f10745r;
        ((C1400lx) yb.f12876v).d("LmdServiceConnectionManager.onServiceDisconnected(%s)", componentName);
        yb.l(new Tl(17, (Object) this));
    }
}
