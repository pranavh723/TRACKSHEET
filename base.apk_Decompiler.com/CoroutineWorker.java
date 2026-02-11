package androidx.work;

import N2.c;
import Y0.C0463f;
import Y0.C0464g;
import Y0.C0465h;
import Y0.z;
import android.content.Context;
import c5.C0686c;
import com.google.android.gms.internal.measurement.E1;
import n5.h;
import o2.C2502a;
import x5.C2927q;
import x5.C2931v;
import x5.Y;

public abstract class CoroutineWorker extends z {

    /* renamed from: v  reason: collision with root package name */
    public final WorkerParameters f8380v;

    /* renamed from: w  reason: collision with root package name */
    public final C0463f f8381w = C0463f.f6828t;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public CoroutineWorker(Context context, WorkerParameters workerParameters) {
        super(context, workerParameters);
        h.e("appContext", context);
        h.e("params", workerParameters);
        this.f8380v = workerParameters;
    }

    public abstract Object a(C0465h hVar);

    public C2927q b() {
        return this.f8381w;
    }

    public final c getForegroundInfoAsync() {
        C2927q b6 = b();
        Y c2 = C2931v.c();
        b6.getClass();
        return E1.x(C2502a.n(b6, c2), new C0464g(this, (C0686c) null));
    }

    public final c startWork() {
        C2927q qVar;
        if (!h.a(b(), C0463f.f6828t)) {
            qVar = b();
        } else {
            qVar = this.f8380v.f8389g;
        }
        h.b(qVar);
        return E1.x(C2502a.n(qVar, C2931v.c()), new C0465h(this, (C0686c) null));
    }
}
