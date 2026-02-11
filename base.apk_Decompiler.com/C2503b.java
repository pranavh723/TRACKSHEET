package o2;

import B2.a2;
import android.content.Context;

/* renamed from: o2.b  reason: case insensitive filesystem */
public final class C2503b {

    /* renamed from: b  reason: collision with root package name */
    public static final C2503b f20863b;

    /* renamed from: a  reason: collision with root package name */
    public a2 f20864a;

    /* JADX WARNING: type inference failed for: r0v0, types: [o2.b, java.lang.Object] */
    static {
        ? obj = new Object();
        obj.f20864a = null;
        f20863b = obj;
    }

    /* JADX WARNING: type inference failed for: r1v2, types: [B2.a2, java.lang.Object] */
    public static a2 a(Context context) {
        a2 a2Var;
        C2503b bVar = f20863b;
        synchronized (bVar) {
            try {
                if (bVar.f20864a == null) {
                    if (context.getApplicationContext() != null) {
                        context = context.getApplicationContext();
                    }
                    ? obj = new Object();
                    obj.f967a = context;
                    bVar.f20864a = obj;
                }
                a2Var = bVar.f20864a;
            } catch (Throwable th) {
                while (true) {
                    throw th;
                }
            }
        }
        return a2Var;
    }
}
