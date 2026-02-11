package androidx.lifecycle;

import H0.a;
import H0.b;
import Z4.t;
import android.app.Application;
import android.content.Context;
import android.os.Handler;
import java.util.List;
import n5.h;

public final class ProcessLifecycleInitializer implements b {
    public final List a() {
        return t.f7150r;
    }

    public final Object b(Context context) {
        h.e("context", context);
        a c2 = a.c(context);
        h.d("getInstance(context)", c2);
        if (c2.f2148b.contains(ProcessLifecycleInitializer.class)) {
            if (!r.f8256a.getAndSet(true)) {
                Context applicationContext = context.getApplicationContext();
                h.c("null cannot be cast to non-null type android.app.Application", applicationContext);
                ((Application) applicationContext).registerActivityLifecycleCallbacks(new C0609q());
            }
            K k5 = K.f8190z;
            k5.getClass();
            k5.f8195v = new Handler();
            k5.f8196w.e(C0606n.ON_CREATE);
            Context applicationContext2 = context.getApplicationContext();
            h.c("null cannot be cast to non-null type android.app.Application", applicationContext2);
            ((Application) applicationContext2).registerActivityLifecycleCallbacks(new I(k5));
            return k5;
        }
        throw new IllegalStateException("ProcessLifecycleInitializer cannot be initialized lazily.\n               Please ensure that you have:\n               <meta-data\n                   android:name='androidx.lifecycle.ProcessLifecycleInitializer'\n                   android:value='androidx.startup' />\n               under InitializationProvider in your AndroidManifest.xml");
    }
}
