package f3;

import V4.i;
import Y3.c;
import a4.C0501b;
import android.app.Application;
import android.content.ComponentName;
import android.content.Context;
import android.content.IntentFilter;
import android.content.pm.PackageManager;
import android.content.pm.ServiceInfo;
import android.os.Bundle;
import android.os.Trace;
import android.text.TextUtils;
import android.util.Base64;
import android.util.Log;
import b4.C0629b;
import com.google.android.gms.internal.measurement.E1;
import com.google.firebase.FirebaseCommonRegistrar;
import com.google.firebase.components.ComponentDiscoveryService;
import com.google.firebase.concurrent.ExecutorsRegistrar;
import com.google.firebase.provider.FirebaseInitProvider;
import f4.C2279a;
import h2.C2323c;
import i2.y;
import io.flutter.plugins.firebase.analytics.Constants;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import m2.b;
import o3.C2505b;
import o3.l;
import p1.C2570a;
import p3.k;
import s.d;
import s.e;
import s.j;

/* renamed from: f3.g  reason: case insensitive filesystem */
public final class C2274g {

    /* renamed from: k  reason: collision with root package name */
    public static final Object f19461k = new Object();

    /* renamed from: l  reason: collision with root package name */
    public static final e f19462l = new j(0);

    /* renamed from: a  reason: collision with root package name */
    public final Context f19463a;

    /* renamed from: b  reason: collision with root package name */
    public final String f19464b;

    /* renamed from: c  reason: collision with root package name */
    public final C2277j f19465c;

    /* renamed from: d  reason: collision with root package name */
    public final o3.e f19466d;

    /* renamed from: e  reason: collision with root package name */
    public final AtomicBoolean f19467e = new AtomicBoolean(false);

    /* renamed from: f  reason: collision with root package name */
    public final AtomicBoolean f19468f = new AtomicBoolean();

    /* renamed from: g  reason: collision with root package name */
    public final l f19469g;

    /* renamed from: h  reason: collision with root package name */
    public final C0501b f19470h;

    /* renamed from: i  reason: collision with root package name */
    public final CopyOnWriteArrayList f19471i = new CopyOnWriteArrayList();
    public final CopyOnWriteArrayList j = new CopyOnWriteArrayList();

    public C2274g(Context context, C2277j jVar, String str) {
        List<String> list;
        this.f19463a = context;
        y.e(str);
        this.f19464b = str;
        this.f19465c = jVar;
        C2268a aVar = FirebaseInitProvider.f18931r;
        Trace.beginSection("Firebase");
        Trace.beginSection("ComponentDiscovery");
        Class<ComponentDiscoveryService> cls = ComponentDiscoveryService.class;
        ArrayList arrayList = new ArrayList();
        Bundle bundle = null;
        try {
            PackageManager packageManager = context.getPackageManager();
            if (packageManager == null) {
                Log.w("ComponentDiscovery", "Context has no PackageManager.");
            } else {
                ServiceInfo serviceInfo = packageManager.getServiceInfo(new ComponentName(context, cls), 128);
                if (serviceInfo == null) {
                    Log.w("ComponentDiscovery", cls + " has no service info.");
                } else {
                    bundle = serviceInfo.metaData;
                }
            }
        } catch (PackageManager.NameNotFoundException unused) {
            Log.w("ComponentDiscovery", "Application info not found.");
        }
        if (bundle == null) {
            Log.w("ComponentDiscovery", "Could not retrieve metadata, returning empty list of registrars.");
            list = Collections.EMPTY_LIST;
        } else {
            ArrayList arrayList2 = new ArrayList();
            for (String next : bundle.keySet()) {
                if ("com.google.firebase.components.ComponentRegistrar".equals(bundle.get(next)) && next.startsWith("com.google.firebase.components:")) {
                    arrayList2.add(next.substring(31));
                }
            }
            list = arrayList2;
        }
        for (String bVar : list) {
            arrayList.add(new C0629b(1, bVar));
        }
        Trace.endSection();
        Trace.beginSection("Runtime");
        k kVar = k.f21157r;
        ArrayList arrayList3 = new ArrayList();
        ArrayList arrayList4 = new ArrayList();
        arrayList3.addAll(arrayList);
        arrayList3.add(new C0629b(2, new FirebaseCommonRegistrar()));
        arrayList3.add(new C0629b(2, new ExecutorsRegistrar()));
        arrayList4.add(C2505b.c(context, Context.class, new Class[0]));
        arrayList4.add(C2505b.c(this, C2274g.class, new Class[0]));
        arrayList4.add(C2505b.c(jVar, C2277j.class, new Class[0]));
        C2570a aVar2 = new C2570a(5);
        if (E1.w(context) && FirebaseInitProvider.f18932s.get()) {
            arrayList4.add(C2505b.c(aVar, C2268a.class, new Class[0]));
        }
        o3.e eVar = new o3.e(arrayList3, arrayList4, aVar2);
        this.f19466d = eVar;
        Trace.endSection();
        this.f19469g = new l(new c(this, context));
        this.f19470h = eVar.c(Y3.e.class);
        C2271d dVar = new C2271d(this);
        a();
        if (this.f19467e.get()) {
            C2323c.f19693v.f19694r.get();
        }
        this.f19471i.add(dVar);
        Trace.endSection();
    }

    public static ArrayList d() {
        ArrayList arrayList = new ArrayList();
        synchronized (f19461k) {
            try {
                Iterator it = ((d) f19462l.values()).iterator();
                while (it.hasNext()) {
                    C2274g gVar = (C2274g) it.next();
                    gVar.a();
                    arrayList.add(gVar.f19464b);
                }
            } catch (Throwable th) {
                while (true) {
                    throw th;
                }
            }
        }
        Collections.sort(arrayList);
        return arrayList;
    }

    public static C2274g e() {
        C2274g gVar;
        synchronized (f19461k) {
            try {
                gVar = (C2274g) f19462l.get("[DEFAULT]");
                if (gVar != null) {
                    ((Y3.e) gVar.f19470h.get()).c();
                } else {
                    throw new IllegalStateException("Default FirebaseApp is not initialized in this process " + b.f() + ". Make sure to call FirebaseApp.initializeApp(Context) first.");
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return gVar;
    }

    public static C2274g f(String str) {
        C2274g gVar;
        String str2;
        synchronized (f19461k) {
            try {
                gVar = (C2274g) f19462l.get(str.trim());
                if (gVar != null) {
                    ((Y3.e) gVar.f19470h.get()).c();
                } else {
                    ArrayList d6 = d();
                    if (d6.isEmpty()) {
                        str2 = "";
                    } else {
                        str2 = "Available app names: " + TextUtils.join(", ", d6);
                    }
                    throw new IllegalStateException("FirebaseApp with name " + str + " doesn't exist. " + str2);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return gVar;
    }

    public static C2274g i(Context context) {
        synchronized (f19461k) {
            try {
                if (f19462l.containsKey("[DEFAULT]")) {
                    C2274g e4 = e();
                    return e4;
                }
                C2277j a6 = C2277j.a(context);
                if (a6 == null) {
                    Log.w("FirebaseApp", "Default FirebaseApp failed to initialize because no default options were found. This usually means that com.google.gms:google-services was not applied to your gradle project.");
                    return null;
                }
                C2274g j5 = j(context, a6, "[DEFAULT]");
                return j5;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX WARNING: type inference failed for: r2v5, types: [java.lang.Object, h2.b] */
    public static C2274g j(Context context, C2277j jVar, String str) {
        C2274g gVar;
        AtomicReference atomicReference = C2272e.f19458a;
        if (context.getApplicationContext() instanceof Application) {
            Application application = (Application) context.getApplicationContext();
            AtomicReference atomicReference2 = C2272e.f19458a;
            if (atomicReference2.get() == null) {
                ? obj = new Object();
                while (true) {
                    if (!atomicReference2.compareAndSet((Object) null, obj)) {
                        if (atomicReference2.get() != null) {
                            break;
                        }
                    } else {
                        C2323c.b(application);
                        C2323c.f19693v.a(obj);
                        break;
                    }
                }
            }
        }
        String trim = str.trim();
        if (context.getApplicationContext() != null) {
            context = context.getApplicationContext();
        }
        synchronized (f19461k) {
            e eVar = f19462l;
            y.j("FirebaseApp name " + trim + " already exists!", !eVar.containsKey(trim));
            y.i("Application context cannot be null.", context);
            gVar = new C2274g(context, jVar, trim);
            eVar.put(trim, gVar);
        }
        gVar.h();
        return gVar;
    }

    public final void a() {
        y.j("FirebaseApp was deleted", !this.f19468f.get());
    }

    public final void b() {
        if (this.f19468f.compareAndSet(false, true)) {
            synchronized (f19461k) {
                f19462l.remove(this.f19464b);
            }
            Iterator it = this.j.iterator();
            while (it.hasNext()) {
                ((C2275h) it.next()).a();
            }
        }
    }

    public final Object c(Class cls) {
        a();
        return this.f19466d.get(cls);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C2274g)) {
            return false;
        }
        C2274g gVar = (C2274g) obj;
        gVar.a();
        return this.f19464b.equals(gVar.f19464b);
    }

    public final String g() {
        String str;
        StringBuilder sb = new StringBuilder();
        a();
        byte[] bytes = this.f19464b.getBytes(Charset.defaultCharset());
        String str2 = null;
        if (bytes == null) {
            str = null;
        } else {
            str = Base64.encodeToString(bytes, 11);
        }
        sb.append(str);
        sb.append("+");
        a();
        byte[] bytes2 = this.f19465c.f19478b.getBytes(Charset.defaultCharset());
        if (bytes2 != null) {
            str2 = Base64.encodeToString(bytes2, 11);
        }
        sb.append(str2);
        return sb.toString();
    }

    public final void h() {
        HashMap hashMap;
        if (!E1.w(this.f19463a)) {
            StringBuilder sb = new StringBuilder("Device in Direct Boot Mode: postponing initialization of Firebase APIs for app ");
            a();
            sb.append(this.f19464b);
            Log.i("FirebaseApp", sb.toString());
            Context context = this.f19463a;
            AtomicReference atomicReference = C2273f.f19459b;
            if (atomicReference.get() == null) {
                C2273f fVar = new C2273f(context);
                while (!atomicReference.compareAndSet((Object) null, fVar)) {
                    if (atomicReference.get() != null) {
                        return;
                    }
                }
                context.registerReceiver(fVar, new IntentFilter("android.intent.action.USER_UNLOCKED"));
                return;
            }
            return;
        }
        StringBuilder sb2 = new StringBuilder("Device unlocked: initializing all Firebase APIs for app ");
        a();
        sb2.append(this.f19464b);
        Log.i("FirebaseApp", sb2.toString());
        o3.e eVar = this.f19466d;
        a();
        boolean equals = "[DEFAULT]".equals(this.f19464b);
        AtomicReference atomicReference2 = eVar.f20880f;
        Boolean valueOf = Boolean.valueOf(equals);
        while (true) {
            if (!atomicReference2.compareAndSet((Object) null, valueOf)) {
                if (atomicReference2.get() != null) {
                    break;
                }
            } else {
                synchronized (eVar) {
                    hashMap = new HashMap(eVar.f20875a);
                }
                eVar.h(hashMap, equals);
                break;
            }
        }
        ((Y3.e) this.f19470h.get()).c();
    }

    public final int hashCode() {
        return this.f19464b.hashCode();
    }

    public final boolean k() {
        boolean z3;
        a();
        C2279a aVar = (C2279a) this.f19469g.get();
        synchronized (aVar) {
            z3 = aVar.f19491d;
        }
        return z3;
    }

    public final void l(boolean z3) {
        Log.d("FirebaseApp", "Notifying background state change listeners.");
        Iterator it = this.f19471i.iterator();
        while (it.hasNext()) {
            C2274g gVar = ((C2271d) it.next()).f19457a;
            if (!z3) {
                ((Y3.e) gVar.f19470h.get()).c();
            } else {
                gVar.getClass();
            }
        }
    }

    public final void m(Boolean bool) {
        a();
        C2279a aVar = (C2279a) this.f19469g.get();
        synchronized (aVar) {
            if (bool == null) {
                try {
                    aVar.f19489b.edit().remove("firebase_data_collection_default_enabled").apply();
                    aVar.b(aVar.a());
                } catch (Throwable th) {
                    while (true) {
                        throw th;
                    }
                }
            } else {
                boolean equals = Boolean.TRUE.equals(bool);
                aVar.f19489b.edit().putBoolean("firebase_data_collection_default_enabled", equals).apply();
                aVar.b(equals);
            }
        }
    }

    public final String toString() {
        i iVar = new i((Object) this);
        iVar.c(Constants.NAME, this.f19464b);
        iVar.c("options", this.f19465c);
        return iVar.toString();
    }
}
