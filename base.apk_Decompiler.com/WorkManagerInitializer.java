package androidx.work;

import H0.b;
import P5.m;
import Y0.A;
import Y0.C0459b;
import Z0.v;
import android.content.Context;
import java.util.Collections;
import java.util.List;
import n5.h;

public final class WorkManagerInitializer implements b {

    /* renamed from: a  reason: collision with root package name */
    public static final String f8382a = A.g("WrkMgrInitializer");

    public final List a() {
        return Collections.EMPTY_LIST;
    }

    /* JADX WARNING: type inference failed for: r0v1, types: [Y0.C, java.lang.Object] */
    public final Object b(Context context) {
        A.e().a(f8382a, "Initializing WorkManager with default configuration.");
        C0459b bVar = new C0459b(new Object());
        h.e("context", context);
        synchronized (v.f7091m) {
            try {
                v vVar = v.f7089k;
                if (vVar != null) {
                    if (v.f7090l != null) {
                        throw new IllegalStateException("WorkManager is already initialized.  Did you try to initialize it manually without disabling WorkManagerInitializer? See WorkManager#initialize(Context, Configuration) or the class level Javadoc for more information.");
                    }
                }
                if (vVar == null) {
                    Context applicationContext = context.getApplicationContext();
                    if (v.f7090l == null) {
                        v.f7090l = m.i(applicationContext, bVar);
                    }
                    v.f7089k = v.f7090l;
                }
            } catch (Throwable th) {
                while (true) {
                    throw th;
                }
            }
        }
        return v.z(context);
    }
}
