package com.google.android.gms.internal.ads;

import A.d;
import B2.B;
import B2.i2;
import L1.f;
import L1.m;
import M1.C0159q;
import M1.r;
import P1.K;
import Q1.a;
import Q1.e;
import Q1.j;
import android.app.ActivityManager;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.media.AudioDeviceInfo;
import android.net.Uri;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.provider.Settings;
import android.text.TextUtils;
import android.webkit.WebView;
import com.google.android.gms.ads.internal.overlay.AdOverlayInfoParcel;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Objects;
import java.util.WeakHashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.atomic.AtomicBoolean;
import n.C2477s;
import o2.C2503b;

/* renamed from: com.google.android.gms.internal.ads.Yb  reason: case insensitive filesystem */
public final class C0862Yb implements C0869Zb, Ri {

    /* renamed from: B  reason: collision with root package name */
    public static final Object f12867B = new Object();

    /* renamed from: C  reason: collision with root package name */
    public static C0869Zb f12868C;

    /* renamed from: D  reason: collision with root package name */
    public static C0869Zb f12869D;
    public static C0869Zb E;

    /* renamed from: F  reason: collision with root package name */
    public static Boolean f12870F;

    /* renamed from: A  reason: collision with root package name */
    public Object f12871A;

    /* renamed from: r  reason: collision with root package name */
    public final Object f12872r;

    /* renamed from: s  reason: collision with root package name */
    public final Object f12873s;

    /* renamed from: t  reason: collision with root package name */
    public boolean f12874t;

    /* renamed from: u  reason: collision with root package name */
    public final Object f12875u;

    /* renamed from: v  reason: collision with root package name */
    public final Object f12876v;

    /* renamed from: w  reason: collision with root package name */
    public final Object f12877w;

    /* renamed from: x  reason: collision with root package name */
    public Object f12878x;

    /* renamed from: y  reason: collision with root package name */
    public Object f12879y;

    /* renamed from: z  reason: collision with root package name */
    public Object f12880z;

    public C0862Yb(Context context, a aVar, C0731Fd fd, C1700sq sqVar, C0767Ke ke, Dq dq, boolean z3, C1940y9 y9Var, Em em, Yk yk) {
        this.f12872r = context;
        this.f12873s = aVar;
        this.f12875u = fd;
        this.f12876v = sqVar;
        this.f12877w = ke;
        this.f12878x = dq;
        this.f12879y = y9Var;
        this.f12874t = z3;
        this.f12880z = em;
        this.f12871A = yk;
    }

    public static C0869Zb a(Context context) {
        synchronized (f12867B) {
            try {
                if (f12868C == null) {
                    if (k(context)) {
                        f12868C = new C0862Yb(context, a.b());
                    } else {
                        f12868C = new C1509oa(10);
                    }
                }
            } catch (Throwable th) {
                while (true) {
                    throw th;
                }
            }
        }
        return f12868C;
    }

    public static C0869Zb d(Context context, a aVar) {
        synchronized (f12867B) {
            try {
                if (E == null) {
                    boolean z3 = false;
                    if (((Boolean) C1018d8.f13840c.p()).booleanValue()) {
                        if (!((Boolean) r.f3035d.f3038c.a(H7.u7)).booleanValue() || ((Boolean) C1018d8.f13838a.p()).booleanValue()) {
                            z3 = true;
                        }
                    }
                    if (k(context)) {
                        C0862Yb yb = new C0862Yb(context, aVar);
                        yb.j();
                        Thread.setDefaultUncaughtExceptionHandler(new C0855Xb(yb, Thread.getDefaultUncaughtExceptionHandler(), 0));
                        E = yb;
                    } else if (!z3 || context == null) {
                        E = new C1509oa(10);
                    } else {
                        C0862Yb yb2 = new C0862Yb(context, aVar);
                        yb2.f12874t = true;
                        yb2.j();
                        Thread.setDefaultUncaughtExceptionHandler(new C0855Xb(yb2, Thread.getDefaultUncaughtExceptionHandler(), 0));
                        E = yb2;
                    }
                }
            } catch (Throwable th) {
                while (true) {
                    throw th;
                }
            }
        }
        return E;
    }

    public static C0869Zb e(Context context) {
        synchronized (f12867B) {
            try {
                if (f12869D == null) {
                    D7 d7 = H7.v7;
                    r rVar = r.f3035d;
                    if (((Boolean) rVar.f3038c.a(d7)).booleanValue()) {
                        if (!((Boolean) rVar.f3038c.a(H7.u7)).booleanValue()) {
                            f12869D = new C0862Yb(context, a.b());
                        }
                    }
                    f12869D = new C1509oa(10);
                }
            } catch (Throwable th) {
                while (true) {
                    throw th;
                }
            }
        }
        return f12869D;
    }

    public static String f(Throwable th) {
        StringWriter stringWriter = new StringWriter();
        th.printStackTrace(new PrintWriter(stringWriter));
        return stringWriter.toString();
    }

    public static boolean k(Context context) {
        boolean z3;
        if (context != null) {
            synchronized (f12867B) {
                try {
                    if (f12870F == null) {
                        if (C0159q.f3029f.f3034e.nextInt(100) < ((Integer) r.f3035d.f3038c.a(H7.sc)).intValue()) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        f12870F = Boolean.valueOf(z3);
                    }
                } catch (Throwable th) {
                    while (true) {
                        throw th;
                    }
                }
            }
            if (f12870F.booleanValue()) {
                if (!((Boolean) r.f3035d.f3038c.a(H7.u7)).booleanValue()) {
                    return true;
                }
            }
        }
        return false;
    }

    public void C(boolean z3, Context context, Ah ah) {
        boolean z6;
        float f6;
        Em em;
        C1909xf xfVar = (C1909xf) C7.H0((C0731Fd) this.f12875u);
        C0767Ke ke = (C0767Ke) this.f12877w;
        ke.p0(true);
        C1940y9 y9Var = (C1940y9) this.f12879y;
        boolean z7 = this.f12874t;
        boolean z8 = false;
        if (z7) {
            z6 = y9Var.a(false);
        } else {
            z6 = false;
        }
        K k5 = m.f2706B.f2710c;
        boolean h6 = K.h((Context) this.f12872r);
        if (z7) {
            synchronized (y9Var) {
                z8 = y9Var.f17712b;
            }
        }
        if (z7) {
            synchronized (y9Var) {
                f6 = y9Var.f17713c;
            }
        } else {
            f6 = 0.0f;
        }
        C1700sq sqVar = (C1700sq) this.f12876v;
        f fVar = new f(z6, h6, z8, f6, z3, sqVar.f16584O, false);
        if (ah != null) {
            ah.c();
        }
        f fVar2 = fVar;
        Pi pi = (Pi) xfVar.f17628y.e();
        int i6 = sqVar.f16586Q;
        C1876wq wqVar = sqVar.f16628s;
        String str = wqVar.f17435b;
        if (sqVar.b()) {
            em = (Em) this.f12880z;
        } else {
            em = null;
        }
        Em em2 = em;
        B.j(context, new AdOverlayInfoParcel(pi, (C0767Ke) this.f12877w, i6, (a) this.f12873s, sqVar.f16573B, fVar2, str, wqVar.f17434a, ((Dq) this.f12878x).f9376f, ah, em2, ke.v()), true, (Yk) this.f12871A);
    }

    public void b(String str, Throwable th) {
        if (!this.f12874t) {
            c(th, str, 1.0f);
        }
    }

    public void c(Throwable th, String str, float f6) {
        Throwable th2;
        boolean z3;
        Throwable th3;
        int i6;
        boolean z6;
        String str2;
        String str3;
        PackageInfo packageInfo;
        ActivityManager.MemoryInfo memoryInfo;
        ActivityManager activityManager;
        String a6;
        float f7 = f6;
        Context context = (Context) this.f12872r;
        if (!this.f12874t) {
            C1440mt mtVar = e.f5021b;
            if (((Boolean) C1675s8.f16431e.p()).booleanValue()) {
                th2 = th;
            } else {
                LinkedList linkedList = new LinkedList();
                for (Throwable th4 = th; th4 != null; th4 = th4.getCause()) {
                    linkedList.push(th4);
                }
                th2 = null;
                while (!linkedList.isEmpty()) {
                    Throwable th5 = (Throwable) linkedList.pop();
                    StackTraceElement[] stackTrace = th5.getStackTrace();
                    if (!((Boolean) r.f3035d.f3038c.a(H7.f10075n2)).booleanValue() || stackTrace == null || stackTrace.length != 0 || !e.k(th5.getClass().getName())) {
                        z3 = false;
                    } else {
                        z3 = true;
                    }
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(new StackTraceElement(th5.getClass().getName(), "<filtered>", "<filtered>", 1));
                    for (StackTraceElement stackTraceElement : stackTrace) {
                        if (e.k(stackTraceElement.getClassName())) {
                            arrayList.add(stackTraceElement);
                            z3 = true;
                        } else {
                            String className = stackTraceElement.getClassName();
                            if (!TextUtils.isEmpty(className) && (className.startsWith("android.") || className.startsWith("java."))) {
                                arrayList.add(stackTraceElement);
                            } else {
                                arrayList.add(new StackTraceElement("<filtered>", "<filtered>", "<filtered>", 1));
                            }
                        }
                    }
                    if (z3) {
                        if (th2 == null) {
                            th3 = new Throwable(th5.getMessage());
                        } else {
                            th3 = new Throwable(th5.getMessage(), th2);
                        }
                        th2 = th3;
                        th2.setStackTrace((StackTraceElement[]) arrayList.toArray(new StackTraceElement[0]));
                    }
                }
            }
            if (th2 != null) {
                String name = th.getClass().getName();
                String f8 = f(th);
                String str4 = "";
                if (((Boolean) r.f3035d.f3038c.a(H7.B8)).booleanValue() && (a6 = e.a(f(th), "SHA-256")) != null) {
                    str4 = a6;
                }
                double d6 = (double) f7;
                int i7 = (f7 > 0.0f ? 1 : (f7 == 0.0f ? 0 : -1));
                double random = Math.random();
                if (i7 > 0) {
                    i6 = (int) (1.0f / f7);
                } else {
                    i6 = 1;
                }
                if (random < d6) {
                    ArrayList arrayList2 = new ArrayList();
                    try {
                        z6 = C2503b.a(context).e();
                    } catch (Throwable th6) {
                        j.g("Error fetching instant app info", th6);
                        z6 = false;
                    }
                    try {
                        str2 = context.getPackageName();
                    } catch (Throwable unused) {
                        j.i("Cannot obtain package name, proceeding.");
                        str2 = "unknown";
                    }
                    Uri.Builder appendQueryParameter = new Uri.Builder().scheme("https").path("//pagead2.googlesyndication.com/pagead/gen_204").appendQueryParameter("is_aia", Boolean.toString(z6)).appendQueryParameter("id", "gmob-apps-report-exception").appendQueryParameter("os", Build.VERSION.RELEASE);
                    int i8 = Build.VERSION.SDK_INT;
                    Uri.Builder appendQueryParameter2 = appendQueryParameter.appendQueryParameter("api", String.valueOf(i8));
                    String str5 = Build.MANUFACTURER;
                    String str6 = Build.MODEL;
                    if (!str6.startsWith(str5)) {
                        str6 = C2477s.e(str5, " ", str6);
                    }
                    Uri.Builder appendQueryParameter3 = appendQueryParameter2.appendQueryParameter("device", str6);
                    a aVar = (a) this.f12873s;
                    Uri.Builder appendQueryParameter4 = appendQueryParameter3.appendQueryParameter("js", aVar.f5011r).appendQueryParameter("appid", str2).appendQueryParameter("exceptiontype", name).appendQueryParameter("stacktrace", f8);
                    r rVar = r.f3035d;
                    Uri.Builder appendQueryParameter5 = appendQueryParameter4.appendQueryParameter("eids", TextUtils.join(",", rVar.f3036a.l())).appendQueryParameter("exceptionkey", str).appendQueryParameter("cl", "730675337").appendQueryParameter("rc", "dev").appendQueryParameter("sampling_rate", Integer.toString(i6)).appendQueryParameter("pb_tm", String.valueOf(C1675s8.f16429c.p()));
                    f2.f.f19415b.getClass();
                    Uri.Builder appendQueryParameter6 = appendQueryParameter5.appendQueryParameter("gmscv", String.valueOf(f2.f.a(context)));
                    String str7 = "1";
                    if (true != aVar.f5015v) {
                        str3 = "0";
                    } else {
                        str3 = str7;
                    }
                    Uri.Builder appendQueryParameter7 = appendQueryParameter6.appendQueryParameter("lite", str3);
                    if (!TextUtils.isEmpty(str4)) {
                        appendQueryParameter7.appendQueryParameter("hash", str4);
                    }
                    D7 d7 = H7.A7;
                    F7 f72 = rVar.f3038c;
                    if (((Boolean) f72.a(d7)).booleanValue()) {
                        if (context == null || (activityManager = (ActivityManager) context.getSystemService("activity")) == null) {
                            memoryInfo = null;
                        } else {
                            memoryInfo = new ActivityManager.MemoryInfo();
                            try {
                                activityManager.getMemoryInfo(memoryInfo);
                            } catch (NullPointerException unused2) {
                                j.i("Error retrieving the memory information.");
                            }
                        }
                        if (memoryInfo != null) {
                            appendQueryParameter7.appendQueryParameter("available_memory", Long.toString(memoryInfo.availMem));
                            appendQueryParameter7.appendQueryParameter("total_memory", Long.toString(memoryInfo.totalMem));
                            if (true != memoryInfo.lowMemory) {
                                str7 = "0";
                            }
                            appendQueryParameter7.appendQueryParameter("is_low_memory", str7);
                        }
                    }
                    if (((Boolean) f72.a(H7.z7)).booleanValue()) {
                        String str8 = (String) this.f12879y;
                        if (!TextUtils.isEmpty(str8)) {
                            appendQueryParameter7.appendQueryParameter("countrycode", str8);
                        }
                        String str9 = (String) this.f12880z;
                        if (!TextUtils.isEmpty(str9)) {
                            appendQueryParameter7.appendQueryParameter("psv", str9);
                        }
                        if (i8 >= 26) {
                            packageInfo = WebView.getCurrentWebViewPackage();
                        } else {
                            if (context != null) {
                                try {
                                    packageInfo = C2503b.a(context).d(128, "com.android.webview");
                                } catch (PackageManager.NameNotFoundException unused3) {
                                }
                            }
                            packageInfo = null;
                        }
                        if (packageInfo != null) {
                            appendQueryParameter7.appendQueryParameter("wvvc", Integer.toString(packageInfo.versionCode));
                            appendQueryParameter7.appendQueryParameter("wvvn", packageInfo.versionName);
                            appendQueryParameter7.appendQueryParameter("wvpn", packageInfo.packageName);
                        }
                    }
                    PackageInfo packageInfo2 = (PackageInfo) this.f12878x;
                    if (packageInfo2 != null) {
                        appendQueryParameter7.appendQueryParameter("appvc", String.valueOf(packageInfo2.versionCode));
                        appendQueryParameter7.appendQueryParameter("appvn", packageInfo2.versionName);
                    }
                    arrayList2.add(appendQueryParameter7.toString());
                    Iterator it = arrayList2.iterator();
                    while (it.hasNext()) {
                        ((ExecutorService) this.f12877w).execute(new C1575pw(9, new Q1.m((String) null), (String) it.next()));
                    }
                }
            }
        }
    }

    public void g(Throwable th) {
        Context context;
        SharedPreferences sharedPreferences;
        if (th != null) {
            boolean z3 = false;
            boolean z6 = false;
            for (Throwable th2 = th; th2 != null; th2 = th2.getCause()) {
                for (StackTraceElement stackTraceElement : th2.getStackTrace()) {
                    z3 |= e.k(stackTraceElement.getClassName());
                    z6 |= C0862Yb.class.getName().equals(stackTraceElement.getClassName());
                }
            }
            if (z3 && !z6) {
                if (!this.f12874t) {
                    b("", th);
                }
                if (!((AtomicBoolean) this.f12871A).getAndSet(true) && ((Boolean) C1018d8.f13840c.p()).booleanValue() && (sharedPreferences = context.getSharedPreferences("admob", 0)) != null) {
                    sharedPreferences.edit().putInt("crash_without_write", C7.g0((context = (Context) this.f12872r), "crash_without_write") + 1).commit();
                }
            }
        }
    }

    public void h(AudioDeviceInfo audioDeviceInfo) {
        AudioDeviceInfo audioDeviceInfo2;
        C1262iq iqVar = (C1262iq) this.f12879y;
        C1262iq iqVar2 = null;
        if (iqVar == null) {
            audioDeviceInfo2 = null;
        } else {
            audioDeviceInfo2 = (AudioDeviceInfo) iqVar.f14604s;
        }
        int i6 = So.f11890a;
        if (!Objects.equals(audioDeviceInfo, audioDeviceInfo2)) {
            if (audioDeviceInfo != null) {
                iqVar2 = new C1262iq(11, audioDeviceInfo);
            }
            this.f12879y = iqVar2;
            i(IE.b((Context) this.f12872r, (C1960ym) this.f12880z, iqVar2));
        }
    }

    public void i(IE ie) {
        MG mg;
        String str;
        String str2;
        if (this.f12874t && !ie.equals((IE) this.f12878x)) {
            this.f12878x = ie;
            YE ye = (YE) ((C1437mq) this.f12871A).f15305s;
            ye.getClass();
            Looper myLooper = Looper.myLooper();
            Looper looper = ye.f12831T;
            if (looper != myLooper) {
                if (looper == null) {
                    str = "null";
                } else {
                    str = looper.getThread().getName();
                }
                if (myLooper == null) {
                    str2 = "null";
                } else {
                    str2 = myLooper.getThread().getName();
                }
                throw new IllegalStateException(d.l("Current looper (", str2, ") is not the playback looper (", str, ")"));
            }
            IE ie2 = ye.f12851q;
            if (ie2 != null && !ie.equals(ie2)) {
                ye.f12851q = ie;
                Wt wt = ye.f12846l;
                if (wt != null) {
                    C0891aF aFVar = (C0891aF) wt.f12653r;
                    synchronized (aFVar.f17548r) {
                        mg = aFVar.I;
                    }
                    if (mg != null) {
                        synchronized (mg.f10808c) {
                            mg.f10810e.getClass();
                        }
                    }
                }
            }
        }
    }

    public void j() {
        Thread thread = Looper.getMainLooper().getThread();
        if (thread != null) {
            synchronized (this.f12875u) {
                ((WeakHashMap) this.f12876v).put(thread, Boolean.TRUE);
            }
            thread.setUncaughtExceptionHandler(new C0855Xb(this, thread.getUncaughtExceptionHandler(), 1));
        }
    }

    public void l(Runnable runnable) {
        ((Handler) ((C0959bu) this.f12875u).a()).post(new Kt(this, runnable, 0));
    }

    public C0862Yb() {
        this.f12875u = new HashMap();
        this.f12872r = new HashMap();
        this.f12877w = new HashMap();
        this.f12873s = new HashSet();
        this.f12878x = new HashSet();
        this.f12879y = new HashSet();
        this.f12880z = new HashMap();
        this.f12871A = new HashSet();
        this.f12876v = new WeakHashMap();
    }

    /* JADX WARNING: Removed duplicated region for block: B:15:0x0074  */
    /* JADX WARNING: Removed duplicated region for block: B:16:0x007f  */
    /* JADX WARNING: Removed duplicated region for block: B:19:0x0090  */
    /* JADX WARNING: Removed duplicated region for block: B:26:0x00af  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public C0862Yb(android.content.Context r4, Q1.a r5) {
        /*
            r3 = this;
            r3.<init>()
            java.lang.Object r0 = new java.lang.Object
            r0.<init>()
            r3.f12875u = r0
            java.util.WeakHashMap r0 = new java.util.WeakHashMap
            r0.<init>()
            r3.f12876v = r0
            java.util.concurrent.ExecutorService r0 = java.util.concurrent.Executors.newCachedThreadPool()
            java.util.concurrent.ExecutorService r0 = java.util.concurrent.Executors.unconfigurableExecutorService(r0)
            r3.f12877w = r0
            java.util.concurrent.atomic.AtomicBoolean r0 = new java.util.concurrent.atomic.AtomicBoolean
            r0.<init>()
            r3.f12871A = r0
            android.content.Context r0 = r4.getApplicationContext()
            if (r0 == 0) goto L_0x002c
            android.content.Context r4 = r4.getApplicationContext()
        L_0x002c:
            r3.f12872r = r4
            r3.f12873s = r5
            com.google.android.gms.internal.ads.D7 r5 = com.google.android.gms.internal.ads.H7.B7
            M1.r r0 = M1.r.f3035d
            com.google.android.gms.internal.ads.F7 r0 = r0.f3038c
            java.lang.Object r5 = r0.a(r5)
            java.lang.Boolean r5 = (java.lang.Boolean) r5
            boolean r5 = r5.booleanValue()
            r0 = 0
            if (r5 == 0) goto L_0x004d
            com.google.android.gms.internal.ads.mt r5 = Q1.e.f5021b
            if (r4 == 0) goto L_0x004d
            android.content.pm.ApplicationInfo r5 = r4.getApplicationInfo()
            if (r5 != 0) goto L_0x004f
        L_0x004d:
            r4 = r0
            goto L_0x005e
        L_0x004f:
            B2.a2 r5 = o2.C2503b.a(r4)     // Catch:{ NameNotFoundException -> 0x004d }
            android.content.pm.ApplicationInfo r4 = r4.getApplicationInfo()     // Catch:{ NameNotFoundException -> 0x004d }
            java.lang.String r4 = r4.packageName     // Catch:{ NameNotFoundException -> 0x004d }
            r1 = 0
            android.content.pm.PackageInfo r4 = r5.d(r1, r4)     // Catch:{ NameNotFoundException -> 0x004d }
        L_0x005e:
            r3.f12878x = r4
            com.google.android.gms.internal.ads.D7 r4 = com.google.android.gms.internal.ads.H7.z7
            M1.r r5 = M1.r.f3035d
            com.google.android.gms.internal.ads.F7 r1 = r5.f3038c
            java.lang.Object r1 = r1.a(r4)
            java.lang.Boolean r1 = (java.lang.Boolean) r1
            boolean r1 = r1.booleanValue()
            java.lang.String r2 = "unknown"
            if (r1 == 0) goto L_0x007f
            com.google.android.gms.internal.ads.mt r1 = Q1.e.f5021b
            java.util.Locale r1 = java.util.Locale.getDefault()
            java.lang.String r1 = r1.getCountry()
            goto L_0x0080
        L_0x007f:
            r1 = r2
        L_0x0080:
            r3.f12879y = r1
            com.google.android.gms.internal.ads.F7 r5 = r5.f3038c
            java.lang.Object r4 = r5.a(r4)
            java.lang.Boolean r4 = (java.lang.Boolean) r4
            boolean r4 = r4.booleanValue()
            if (r4 == 0) goto L_0x00af
            java.lang.Object r4 = r3.f12872r
            android.content.Context r4 = (android.content.Context) r4
            com.google.android.gms.internal.ads.mt r5 = Q1.e.f5021b
            if (r4 != 0) goto L_0x0099
            goto L_0x00b0
        L_0x0099:
            B2.a2 r4 = o2.C2503b.a(r4)     // Catch:{ NameNotFoundException -> 0x00b0 }
            java.lang.String r5 = "com.android.vending"
            r1 = 128(0x80, float:1.794E-43)
            android.content.pm.PackageInfo r4 = r4.d(r1, r5)     // Catch:{ NameNotFoundException -> 0x00b0 }
            if (r4 != 0) goto L_0x00a8
            goto L_0x00b0
        L_0x00a8:
            int r4 = r4.versionCode     // Catch:{ NameNotFoundException -> 0x00b0 }
            java.lang.String r0 = java.lang.Integer.toString(r4)     // Catch:{ NameNotFoundException -> 0x00b0 }
            goto L_0x00b0
        L_0x00af:
            r0 = r2
        L_0x00b0:
            r3.f12880z = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.C0862Yb.<init>(android.content.Context, Q1.a):void");
    }

    public C0862Yb(Context context, C1437mq mqVar, C1960ym ymVar, C1262iq iqVar) {
        Uri uri;
        Context applicationContext = context.getApplicationContext();
        this.f12872r = applicationContext;
        this.f12871A = mqVar;
        this.f12880z = ymVar;
        this.f12879y = iqVar;
        int i6 = So.f11890a;
        Looper myLooper = Looper.myLooper();
        KE ke = null;
        Handler handler = new Handler(myLooper == null ? Looper.getMainLooper() : myLooper, (Handler.Callback) null);
        this.f12875u = handler;
        this.f12876v = new JE(this);
        this.f12877w = new i2(7, this, false);
        IE ie = IE.f10264c;
        String str = Build.MANUFACTURER;
        if (str.equals("Amazon") || str.equals("Xiaomi")) {
            uri = Settings.Global.getUriFor("external_surround_sound_enabled");
        } else {
            uri = null;
        }
        this.f12873s = uri != null ? new KE(this, handler, applicationContext.getContentResolver(), uri) : ke;
    }

    public C0862Yb(Context context, C1400lx lxVar, Intent intent) {
        this.f12877w = new ArrayList();
        this.f12872r = context;
        this.f12876v = lxVar;
        this.f12879y = "OverlayDisplayService";
        this.f12873s = intent;
        this.f12875u = C7.i(new Fi(27, (byte) 0));
        this.f12878x = new It(this);
    }
}
