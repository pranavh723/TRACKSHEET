package f3;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicReference;
import s.d;

/* renamed from: f3.f  reason: case insensitive filesystem */
public final class C2273f extends BroadcastReceiver {

    /* renamed from: b  reason: collision with root package name */
    public static final AtomicReference f19459b = new AtomicReference();

    /* renamed from: a  reason: collision with root package name */
    public final Context f19460a;

    public C2273f(Context context) {
        this.f19460a = context;
    }

    public final void onReceive(Context context, Intent intent) {
        synchronized (C2274g.f19461k) {
            try {
                Iterator it = ((d) C2274g.f19462l.values()).iterator();
                while (it.hasNext()) {
                    ((C2274g) it.next()).h();
                }
            } catch (Throwable th) {
                while (true) {
                    throw th;
                }
            }
        }
        this.f19460a.unregisterReceiver(this);
    }
}
