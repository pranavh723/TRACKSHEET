package d2;

import android.content.Context;
import android.content.SharedPreferences;
import java.util.concurrent.locks.ReentrantLock;

/* renamed from: d2.a  reason: case insensitive filesystem */
public final class C2231a {

    /* renamed from: c  reason: collision with root package name */
    public static final ReentrantLock f19163c = new ReentrantLock();

    /* renamed from: d  reason: collision with root package name */
    public static C2231a f19164d;

    /* renamed from: a  reason: collision with root package name */
    public final ReentrantLock f19165a = new ReentrantLock();

    /* renamed from: b  reason: collision with root package name */
    public final SharedPreferences f19166b;

    public C2231a(Context context) {
        this.f19166b = context.getSharedPreferences("com.google.android.gms.signin", 0);
    }

    public final String a(String str) {
        ReentrantLock reentrantLock = this.f19165a;
        reentrantLock.lock();
        try {
            return this.f19166b.getString(str, (String) null);
        } finally {
            reentrantLock.unlock();
        }
    }
}
