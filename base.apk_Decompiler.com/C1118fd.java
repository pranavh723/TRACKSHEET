package com.google.android.gms.internal.ads;

import M1.C0159q;
import M1.r;
import P1.F;
import Q1.e;
import Q1.j;
import android.content.Context;
import android.os.Bundle;
import com.google.android.gms.dynamite.descriptors.com.google.android.gms.ads.dynamite.ModuleDescriptor;
import f2.f;
import java.lang.reflect.Method;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import q2.C2599d;

/* renamed from: com.google.android.gms.internal.ads.fd  reason: case insensitive filesystem */
public final class C1118fd {

    /* renamed from: a  reason: collision with root package name */
    public final AtomicReference f14153a = new AtomicReference((Object) null);

    /* renamed from: b  reason: collision with root package name */
    public final Object f14154b = new Object();

    /* renamed from: c  reason: collision with root package name */
    public String f14155c = null;

    /* renamed from: d  reason: collision with root package name */
    public final AtomicBoolean f14156d = new AtomicBoolean(false);

    /* renamed from: e  reason: collision with root package name */
    public final AtomicInteger f14157e = new AtomicInteger(-1);

    /* renamed from: f  reason: collision with root package name */
    public final AtomicReference f14158f = new AtomicReference((Object) null);

    /* renamed from: g  reason: collision with root package name */
    public final AtomicReference f14159g = new AtomicReference((Object) null);

    /* renamed from: h  reason: collision with root package name */
    public final ConcurrentHashMap f14160h = new ConcurrentHashMap(9);

    /* renamed from: i  reason: collision with root package name */
    public final Object f14161i;

    public C1118fd() {
        new AtomicReference((Object) null);
        new ArrayBlockingQueue(20);
        this.f14161i = new Object();
    }

    public static final Bundle f(Map map) {
        Bundle bundle = new Bundle();
        if (map != null) {
            for (String str : map.keySet()) {
                try {
                    if (Objects.equals(str, "value")) {
                        bundle.putDouble(str, Double.parseDouble((String) map.get(str)));
                    } else {
                        bundle.putString(str, (String) map.get(str));
                    }
                } catch (NullPointerException | NumberFormatException unused) {
                }
            }
        }
        return bundle;
    }

    public static final boolean g(Context context) {
        D7 d7 = H7.f10086p0;
        r rVar = r.f3035d;
        if (((Boolean) rVar.f3038c.a(d7)).booleanValue()) {
            int a6 = C2599d.a(context, ModuleDescriptor.MODULE_ID);
            D7 d72 = H7.f10093q0;
            F7 f7 = rVar.f3038c;
            if (a6 >= ((Integer) f7.a(d72)).intValue()) {
                if (!((Boolean) f7.a(H7.f10100r0)).booleanValue()) {
                    return true;
                }
                try {
                    context.getClassLoader().loadClass("com.google.firebase.analytics.FirebaseAnalytics");
                    return false;
                } catch (ClassNotFoundException unused) {
                    return true;
                }
            }
        }
        return false;
    }

    public final String a(Context context) {
        Object h6;
        if (e(context) && (h6 = h(context, "generateEventId")) != null) {
            return h6.toString();
        }
        return null;
    }

    public final String b(Context context) {
        if (e(context)) {
            D7 d7 = H7.n0;
            r rVar = r.f3035d;
            long longValue = ((Long) rVar.f3038c.a(d7)).longValue();
            if (longValue < 0) {
                return (String) h(context, "getAppInstanceId");
            }
            AtomicReference atomicReference = this.f14153a;
            if (atomicReference.get() == null) {
                D7 d72 = H7.f10080o0;
                F7 f7 = rVar.f3038c;
                ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(((Integer) f7.a(d72)).intValue(), ((Integer) f7.a(d72)).intValue(), 1, TimeUnit.MINUTES, new LinkedBlockingQueue(), new C1074ed(0));
                while (!atomicReference.compareAndSet((Object) null, threadPoolExecutor) && (atomicReference.get() == null || atomicReference.get() == null)) {
                }
            }
            try {
                return (String) ((ExecutorService) atomicReference.get()).submit(new E4(3, this, context)).get(longValue, TimeUnit.MILLISECONDS);
            } catch (TimeoutException unused) {
                return "TIME_OUT";
            } catch (Exception unused2) {
            }
        }
        return null;
    }

    public final String c(Context context) {
        if (!e(context)) {
            return null;
        }
        synchronized (this.f14154b) {
            try {
                String str = this.f14155c;
                if (str != null) {
                    return str;
                }
                String str2 = (String) h(context, "getGmpAppId");
                this.f14155c = str2;
                return str2;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void d(Context context, String str, String str2, String str3, int i6) {
        if (e(context)) {
            Bundle bundle = new Bundle();
            bundle.putString("_ai", str2);
            bundle.putString("reward_type", str3);
            bundle.putInt("reward_value", i6);
            k(context, "_ar", str, bundle);
            F.m("Log a Firebase reward video event, reward type: " + str3 + ", reward value: " + i6);
        }
    }

    public final boolean e(Context context) {
        int c2;
        D7 d7 = H7.f10038h0;
        r rVar = r.f3035d;
        if (((Boolean) rVar.f3038c.a(d7)).booleanValue() && !this.f14156d.get()) {
            if (!((Boolean) rVar.f3038c.a(H7.f10107s0)).booleanValue()) {
                AtomicInteger atomicInteger = this.f14157e;
                if (atomicInteger.get() == -1) {
                    e eVar = C0159q.f3029f.f3030a;
                    f fVar = f.f19415b;
                    if (fVar.c(context, 12451000) != 0 && ((c2 = fVar.c(context, 12451000)) == 0 || c2 == 2)) {
                        j.i("Google Play Service is out of date, the Google Mobile Ads SDK will not integrate with Firebase. Admob/Firebase integration requires updated Google Play Service.");
                        atomicInteger.set(0);
                    } else {
                        atomicInteger.set(1);
                    }
                }
                if (atomicInteger.get() == 1) {
                    return true;
                }
            }
            return true;
        }
        return false;
    }

    public final Object h(Context context, String str) {
        AtomicReference atomicReference = this.f14158f;
        if (!m(context, "com.google.android.gms.measurement.AppMeasurement", atomicReference, true)) {
            return null;
        }
        try {
            return i(context, str).invoke(atomicReference.get(), new Object[0]);
        } catch (Exception unused) {
            l(str, true);
            return null;
        }
    }

    public final Method i(Context context, String str) {
        ConcurrentHashMap concurrentHashMap = this.f14160h;
        Method method = (Method) concurrentHashMap.get(str);
        if (method != null) {
            return method;
        }
        try {
            Method declaredMethod = context.getClassLoader().loadClass("com.google.android.gms.measurement.AppMeasurement").getDeclaredMethod(str, new Class[0]);
            concurrentHashMap.put(str, declaredMethod);
            return declaredMethod;
        } catch (Exception unused) {
            l(str, false);
            return null;
        }
    }

    public final void j(Context context, String str, String str2) {
        AtomicReference atomicReference = this.f14158f;
        if (m(context, "com.google.android.gms.measurement.AppMeasurement", atomicReference, true)) {
            ConcurrentHashMap concurrentHashMap = this.f14160h;
            Method method = (Method) concurrentHashMap.get(str2);
            if (method == null) {
                try {
                    method = context.getClassLoader().loadClass("com.google.android.gms.measurement.AppMeasurement").getDeclaredMethod(str2, new Class[]{String.class});
                    concurrentHashMap.put(str2, method);
                } catch (Exception unused) {
                    l(str2, false);
                    method = null;
                }
            }
            try {
                method.invoke(atomicReference.get(), new Object[]{str});
                F.m("Invoke Firebase method " + str2 + ", Ad Unit Id: " + str);
            } catch (Exception unused2) {
                l(str2, false);
            }
        }
    }

    public final void k(Context context, String str, String str2, Bundle bundle) {
        Class<String> cls = String.class;
        if (e(context)) {
            Bundle bundle2 = new Bundle();
            try {
                bundle2.putLong("_aeid", Long.parseLong(str2));
            } catch (NullPointerException | NumberFormatException e4) {
                j.g("Invalid event ID: ".concat(String.valueOf(str2)), e4);
            }
            if ("_ac".equals(str)) {
                bundle2.putInt("_r", 1);
            }
            if (bundle != null) {
                bundle2.putAll(bundle);
            }
            AtomicReference atomicReference = this.f14158f;
            if (m(context, "com.google.android.gms.measurement.AppMeasurement", atomicReference, true)) {
                ConcurrentHashMap concurrentHashMap = this.f14160h;
                Method method = (Method) concurrentHashMap.get("logEventInternal");
                if (method == null) {
                    try {
                        method = context.getClassLoader().loadClass("com.google.android.gms.measurement.AppMeasurement").getDeclaredMethod("logEventInternal", new Class[]{cls, cls, Bundle.class});
                        concurrentHashMap.put("logEventInternal", method);
                    } catch (Exception unused) {
                        l("logEventInternal", true);
                        method = null;
                    }
                }
                try {
                    method.invoke(atomicReference.get(), new Object[]{"am", str, bundle2});
                } catch (Exception unused2) {
                    l("logEventInternal", true);
                }
            }
        }
    }

    public final void l(String str, boolean z3) {
        AtomicBoolean atomicBoolean = this.f14156d;
        if (!atomicBoolean.get()) {
            j.i("Invoke Firebase method " + str + " error.");
            if (z3) {
                j.i("The Google Mobile Ads SDK will not integrate with Firebase. Admob/Firebase integration requires the latest Firebase SDK jar, but Firebase SDK is either missing or out of date");
                atomicBoolean.set(true);
            }
        }
    }

    public final boolean m(Context context, String str, AtomicReference atomicReference, boolean z3) {
        if (atomicReference.get() != null) {
            return true;
        }
        try {
            Object invoke = context.getClassLoader().loadClass(str).getDeclaredMethod("getInstance", new Class[]{Context.class}).invoke((Object) null, new Object[]{context});
            while (!atomicReference.compareAndSet((Object) null, invoke)) {
                if (atomicReference.get() != null && atomicReference.get() != null) {
                    return true;
                }
            }
            return true;
        } catch (Exception unused) {
            l("getInstance", z3);
            return false;
        }
    }
}
