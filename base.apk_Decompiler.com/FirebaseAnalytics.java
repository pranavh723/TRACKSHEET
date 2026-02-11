package com.google.firebase.analytics;

import B2.C0036h1;
import W5.b;
import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import b4.C0631d;
import b4.e;
import com.google.android.gms.internal.measurement.C2089o0;
import com.google.android.gms.internal.measurement.W;
import com.google.android.gms.internal.measurement.Y;
import com.google.android.gms.internal.measurement.Z;
import f3.C2274g;
import i2.y;
import i3.C2350a;
import i3.C2351b;
import i3.C2352c;
import i3.C2354e;
import java.util.HashMap;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

public final class FirebaseAnalytics {

    /* renamed from: c  reason: collision with root package name */
    public static volatile FirebaseAnalytics f18771c;

    /* renamed from: a  reason: collision with root package name */
    public final C2089o0 f18772a;

    /* renamed from: b  reason: collision with root package name */
    public C2352c f18773b;

    public FirebaseAnalytics(C2089o0 o0Var) {
        y.h(o0Var);
        this.f18772a = o0Var;
    }

    public static FirebaseAnalytics getInstance(Context context) {
        if (f18771c == null) {
            synchronized (FirebaseAnalytics.class) {
                try {
                    if (f18771c == null) {
                        f18771c = new FirebaseAnalytics(C2089o0.e(context, (Bundle) null));
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f18771c;
    }

    public static C0036h1 getScionFrontendApiImplementation(Context context, Bundle bundle) {
        C2089o0 e4 = C2089o0.e(context, bundle);
        if (e4 == null) {
            return null;
        }
        return new C2354e(e4);
    }

    public final void a(HashMap hashMap) {
        Bundle bundle = new Bundle();
        C2350a aVar = (C2350a) hashMap.get(C2351b.f19933r);
        if (aVar != null) {
            int ordinal = aVar.ordinal();
            if (ordinal == 0) {
                bundle.putString("ad_storage", "granted");
            } else if (ordinal == 1) {
                bundle.putString("ad_storage", "denied");
            }
        }
        C2350a aVar2 = (C2350a) hashMap.get(C2351b.f19934s);
        if (aVar2 != null) {
            int ordinal2 = aVar2.ordinal();
            if (ordinal2 == 0) {
                bundle.putString("analytics_storage", "granted");
            } else if (ordinal2 == 1) {
                bundle.putString("analytics_storage", "denied");
            }
        }
        C2350a aVar3 = (C2350a) hashMap.get(C2351b.f19935t);
        if (aVar3 != null) {
            int ordinal3 = aVar3.ordinal();
            if (ordinal3 == 0) {
                bundle.putString("ad_user_data", "granted");
            } else if (ordinal3 == 1) {
                bundle.putString("ad_user_data", "denied");
            }
        }
        C2350a aVar4 = (C2350a) hashMap.get(C2351b.f19936u);
        if (aVar4 != null) {
            int ordinal4 = aVar4.ordinal();
            if (ordinal4 == 0) {
                bundle.putString("ad_personalization", "granted");
            } else if (ordinal4 == 1) {
                bundle.putString("ad_personalization", "denied");
            }
        }
        C2089o0 o0Var = this.f18772a;
        o0Var.getClass();
        o0Var.c(new Y(o0Var, bundle, 1));
    }

    /* JADX WARNING: type inference failed for: r2v0, types: [java.util.concurrent.ThreadPoolExecutor, i3.c] */
    public final ExecutorService b() {
        C2352c cVar;
        synchronized (FirebaseAnalytics.class) {
            try {
                if (this.f18773b == null) {
                    this.f18773b = new ThreadPoolExecutor(0, 1, 30, TimeUnit.SECONDS, new ArrayBlockingQueue(100));
                }
                cVar = this.f18773b;
            } catch (Throwable th) {
                throw th;
            }
        }
        return cVar;
    }

    public String getFirebaseInstanceId() {
        try {
            Object obj = C0631d.f8447m;
            return (String) b.f(((C0631d) C2274g.e().c(e.class)).c(), 30000, TimeUnit.MILLISECONDS);
        } catch (ExecutionException e4) {
            throw new IllegalStateException(e4.getCause());
        } catch (TimeoutException unused) {
            throw new IllegalThreadStateException("Firebase Installations getId Task has timed out.");
        } catch (InterruptedException e6) {
            throw new IllegalStateException(e6);
        }
    }

    @Deprecated
    public void setCurrentScreen(Activity activity, String str, String str2) {
        W b6 = W.b(activity);
        C2089o0 o0Var = this.f18772a;
        o0Var.getClass();
        o0Var.c(new Z(o0Var, b6, str, str2));
    }
}
