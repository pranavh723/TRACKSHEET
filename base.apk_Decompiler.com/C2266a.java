package f2;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import i2.y;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* renamed from: f2.a  reason: case insensitive filesystem */
public final class C2266a implements ServiceConnection {

    /* renamed from: r  reason: collision with root package name */
    public boolean f19399r = false;

    /* renamed from: s  reason: collision with root package name */
    public final LinkedBlockingQueue f19400s = new LinkedBlockingQueue();

    public final IBinder a() {
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        y.g("BlockingServiceConnection.getServiceWithTimeout() called on main thread");
        if (!this.f19399r) {
            this.f19399r = true;
            IBinder iBinder = (IBinder) this.f19400s.poll(10000, timeUnit);
            if (iBinder != null) {
                return iBinder;
            }
            throw new TimeoutException("Timed out waiting for the service connection");
        }
        throw new IllegalStateException("Cannot call get on this connection more than once");
    }

    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        this.f19400s.add(iBinder);
    }

    public final void onServiceDisconnected(ComponentName componentName) {
    }
}
