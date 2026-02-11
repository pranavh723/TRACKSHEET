package androidx.emoji2.text;

import H0.a;
import H0.b;
import X.g;
import X.j;
import X.k;
import X.m;
import android.content.Context;
import androidx.lifecycle.C0608p;
import androidx.lifecycle.C0612u;
import androidx.lifecycle.ProcessLifecycleInitializer;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;

public class EmojiCompatInitializer implements b {
    public final List a() {
        return Collections.singletonList(ProcessLifecycleInitializer.class);
    }

    /* JADX WARNING: type inference failed for: r0v0, types: [X.g, X.q] */
    public final Object b(Context context) {
        Object obj;
        ? gVar = new g(new m(context, 0));
        gVar.f6576a = 1;
        if (j.j == null) {
            synchronized (j.f6579i) {
                try {
                    if (j.j == null) {
                        j.j = new j(gVar);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        a c2 = a.c(context);
        Class<ProcessLifecycleInitializer> cls = ProcessLifecycleInitializer.class;
        c2.getClass();
        synchronized (a.f2146e) {
            try {
                obj = c2.f2147a.get(cls);
                if (obj == null) {
                    obj = c2.b(cls, new HashSet());
                }
            } catch (Throwable th2) {
                while (true) {
                    throw th2;
                }
            }
        }
        C0608p lifecycle = ((C0612u) obj).getLifecycle();
        lifecycle.a(new k(this, lifecycle));
        return Boolean.TRUE;
    }
}
