package B2;

import C.M;
import G2.j;
import G2.r;
import N.C0221t;
import T3.f;
import V4.i;
import android.app.ActivityOptions;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.media.AudioManager;
import android.media.Spatializer;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.LocaleList;
import android.os.Looper;
import android.text.TextUtils;
import android.util.SparseArray;
import com.google.android.gms.internal.ads.BG;
import com.google.android.gms.internal.ads.C0707Ca;
import com.google.android.gms.internal.ads.C0880a4;
import com.google.android.gms.internal.ads.C0960bv;
import com.google.android.gms.internal.ads.C0965c0;
import com.google.android.gms.internal.ads.C1058e4;
import com.google.android.gms.internal.ads.C1135fu;
import com.google.android.gms.internal.ads.C1626r3;
import com.google.android.gms.internal.ads.C1758u3;
import com.google.android.gms.internal.ads.C7;
import com.google.android.gms.internal.ads.CG;
import com.google.android.gms.internal.ads.F3;
import com.google.android.gms.internal.ads.Fi;
import com.google.android.gms.internal.ads.GG;
import com.google.android.gms.internal.ads.Gu;
import com.google.android.gms.internal.ads.HG;
import com.google.android.gms.internal.ads.I7;
import com.google.android.gms.internal.ads.JG;
import com.google.android.gms.internal.ads.K;
import com.google.android.gms.internal.ads.Km;
import com.google.android.gms.internal.ads.Ku;
import com.google.android.gms.internal.ads.MG;
import com.google.android.gms.internal.ads.Mu;
import com.google.android.gms.internal.ads.Q1;
import com.google.android.gms.internal.ads.So;
import com.google.android.gms.internal.ads.T1;
import com.google.android.gms.internal.ads.Tl;
import com.google.android.gms.internal.ads.W;
import com.google.android.gms.internal.measurement.D0;
import i2.y;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.util.Arrays;
import java.util.Objects;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.atomic.AtomicMarkableReference;
import java.util.concurrent.atomic.AtomicReference;
import java.util.concurrent.locks.ReentrantLock;
import n.C2477s;
import n5.h;
import p1.C2572c;
import s2.e;
import w3.C2789e;

/* renamed from: B2.k0  reason: case insensitive filesystem */
public final class C0044k0 implements K, JG {

    /* renamed from: w  reason: collision with root package name */
    public static volatile int f1195w = 1;

    /* renamed from: r  reason: collision with root package name */
    public final /* synthetic */ int f1196r;

    /* renamed from: s  reason: collision with root package name */
    public final Object f1197s;

    /* renamed from: t  reason: collision with root package name */
    public boolean f1198t;

    /* renamed from: u  reason: collision with root package name */
    public Object f1199u;

    /* renamed from: v  reason: collision with root package name */
    public Object f1200v;

    public /* synthetic */ C0044k0(int i6, Object obj, Object obj2, Object obj3, boolean z3) {
        this.f1196r = i6;
        this.f1197s = obj;
        this.f1199u = obj2;
        this.f1200v = obj3;
        this.f1198t = z3;
    }

    public static C0044k0 j(Context context, ExecutorService executorService, boolean z3) {
        j jVar = new j();
        if (z3) {
            executorService.execute(new Km(11, context, jVar));
        } else {
            executorService.execute(new Tl(15, (Object) jVar));
        }
        return new C0044k0(6, context, executorService, jVar.f2110a, z3);
    }

    public void a(String str, long j) {
        e(str, String.valueOf(j));
    }

    public C0960bv b(int i6, C0707Ca ca, int[] iArr) {
        GG gg = (GG) this.f1199u;
        BG bg = new BG((MG) this.f1197s, gg);
        int i7 = ((int[]) this.f1200v)[i6];
        Ku ku = Mu.f10874s;
        I7.j(4, "initialCapacity");
        Object[] objArr = new Object[4];
        int i8 = 0;
        int i9 = 0;
        while (i8 < ca.f9127a) {
            int i10 = i6;
            C0707Ca ca2 = ca;
            CG cg = new CG(i10, ca2, i8, gg, iArr[i8], this.f1198t, bg);
            int length = objArr.length;
            int i11 = i9 + 1;
            int d6 = Gu.d(length, i11);
            if (d6 > length) {
                objArr = Arrays.copyOf(objArr, d6);
            }
            objArr[i9] = cg;
            i8++;
            i9 = i11;
            i6 = i10;
            ca = ca2;
        }
        return Mu.n(i9, objArr);
    }

    public void c(String str, Object obj) {
        e eVar = new e(7);
        ((e) this.f1200v).f21362u = eVar;
        this.f1200v = eVar;
        eVar.f21361t = obj;
        eVar.f21360s = str;
    }

    public void d(String str, boolean z3) {
        e(str, String.valueOf(z3));
    }

    public void e(String str, String str2) {
        e eVar = new e(7);
        ((e) this.f1200v).f21362u = eVar;
        this.f1200v = eVar;
        eVar.f21361t = str2;
        eVar.f21360s = str;
    }

    public i f() {
        String str;
        Bundle bundle;
        Intent intent = (Intent) this.f1197s;
        Bundle bundle2 = null;
        if (!intent.hasExtra("android.support.customtabs.extra.SESSION")) {
            Bundle bundle3 = new Bundle();
            bundle3.putBinder("android.support.customtabs.extra.SESSION", (IBinder) null);
            intent.putExtras(bundle3);
        }
        intent.putExtra("android.support.customtabs.extra.EXTRA_ENABLE_INSTANT_APPS", this.f1198t);
        ((C2572c) this.f1199u).getClass();
        intent.putExtras(new Bundle());
        intent.putExtra("androidx.browser.customtabs.extra.SHARE_STATE", 0);
        int i6 = Build.VERSION.SDK_INT;
        LocaleList adjustedDefault = LocaleList.getAdjustedDefault();
        if (adjustedDefault.size() > 0) {
            str = adjustedDefault.get(0).toLanguageTag();
        } else {
            str = null;
        }
        if (!TextUtils.isEmpty(str)) {
            if (intent.hasExtra("com.android.browser.headers")) {
                bundle = intent.getBundleExtra("com.android.browser.headers");
            } else {
                bundle = new Bundle();
            }
            if (!bundle.containsKey("Accept-Language")) {
                bundle.putString("Accept-Language", str);
                intent.putExtra("com.android.browser.headers", bundle);
            }
        }
        if (i6 >= 34) {
            if (((ActivityOptions) this.f1200v) == null) {
                this.f1200v = ActivityOptions.makeBasic();
            }
            C0221t.i((ActivityOptions) this.f1200v);
        }
        if (i6 >= 36) {
            if (((ActivityOptions) this.f1200v) == null) {
                this.f1200v = ActivityOptions.makeBasic();
            }
            M.f((ActivityOptions) this.f1200v, !intent.getBooleanExtra("androidx.browser.customtabs.extra.DISABLE_BACKGROUND_INTERACTION", false));
        }
        ActivityOptions activityOptions = (ActivityOptions) this.f1200v;
        if (activityOptions != null) {
            bundle2 = activityOptions.toBundle();
        }
        return new i(26, (Object) intent, (Object) bundle2);
    }

    public boolean g(int[] iArr) {
        h.e("tableIds", iArr);
        ReentrantLock reentrantLock = (ReentrantLock) this.f1197s;
        reentrantLock.lock();
        try {
            boolean z3 = false;
            for (int i6 : iArr) {
                long[] jArr = (long[]) this.f1199u;
                long j = jArr[i6];
                jArr[i6] = 1 + j;
                if (j == 0) {
                    z3 = true;
                    this.f1198t = true;
                }
            }
            return z3;
        } finally {
            reentrantLock.unlock();
        }
    }

    public boolean h(int[] iArr) {
        h.e("tableIds", iArr);
        ReentrantLock reentrantLock = (ReentrantLock) this.f1197s;
        reentrantLock.lock();
        try {
            boolean z3 = false;
            for (int i6 : iArr) {
                long[] jArr = (long[]) this.f1199u;
                long j = jArr[i6];
                jArr[i6] = j - 1;
                if (j == 1) {
                    z3 = true;
                    this.f1198t = true;
                }
            }
            return z3;
        } finally {
            reentrantLock.unlock();
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:11:0x0025, code lost:
        r3 = new A1.o(24, r2);
        r4 = (java.util.concurrent.atomic.AtomicReference) r2.f1199u;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:13:0x0035, code lost:
        if (r4.compareAndSet((java.lang.Object) null, r3) == false) goto L_0x0045;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:14:0x0037, code lost:
        ((v3.C2756c) ((A3.e) r2.f1200v).f291t).f22115b.a(r3);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:15:0x0044, code lost:
        return true;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:17:0x0049, code lost:
        if (r4.get() == null) goto L_0x0030;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:18:0x004b, code lost:
        return true;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public boolean i(java.lang.String r3, java.lang.String r4) {
        /*
            r2 = this;
            monitor-enter(r2)
            java.lang.Object r0 = r2.f1197s     // Catch:{ all -> 0x0014 }
            java.util.concurrent.atomic.AtomicMarkableReference r0 = (java.util.concurrent.atomic.AtomicMarkableReference) r0     // Catch:{ all -> 0x0014 }
            java.lang.Object r0 = r0.getReference()     // Catch:{ all -> 0x0014 }
            w3.e r0 = (w3.C2789e) r0     // Catch:{ all -> 0x0014 }
            boolean r3 = r0.b(r3, r4)     // Catch:{ all -> 0x0014 }
            if (r3 != 0) goto L_0x0016
            r3 = 0
            monitor-exit(r2)     // Catch:{ all -> 0x0014 }
            return r3
        L_0x0014:
            r3 = move-exception
            goto L_0x004c
        L_0x0016:
            java.lang.Object r3 = r2.f1197s     // Catch:{ all -> 0x0014 }
            java.util.concurrent.atomic.AtomicMarkableReference r3 = (java.util.concurrent.atomic.AtomicMarkableReference) r3     // Catch:{ all -> 0x0014 }
            java.lang.Object r4 = r3.getReference()     // Catch:{ all -> 0x0014 }
            w3.e r4 = (w3.C2789e) r4     // Catch:{ all -> 0x0014 }
            r0 = 1
            r3.set(r4, r0)     // Catch:{ all -> 0x0014 }
            monitor-exit(r2)     // Catch:{ all -> 0x0014 }
            A1.o r3 = new A1.o
            r4 = 24
            r3.<init>(r4, r2)
            java.lang.Object r4 = r2.f1199u
            java.util.concurrent.atomic.AtomicReference r4 = (java.util.concurrent.atomic.AtomicReference) r4
        L_0x0030:
            r1 = 0
            boolean r1 = r4.compareAndSet(r1, r3)
            if (r1 == 0) goto L_0x0045
            java.lang.Object r4 = r2.f1200v
            A3.e r4 = (A3.e) r4
            java.lang.Object r4 = r4.f291t
            v3.c r4 = (v3.C2756c) r4
            v3.b r4 = r4.f22115b
            r4.a(r3)
            return r0
        L_0x0045:
            java.lang.Object r1 = r4.get()
            if (r1 == 0) goto L_0x0030
            return r0
        L_0x004c:
            monitor-exit(r2)     // Catch:{ all -> 0x0014 }
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: B2.C0044k0.i(java.lang.String, java.lang.String):boolean");
    }

    public String k() {
        if (!this.f1198t) {
            this.f1198t = true;
            this.f1199u = ((C0047l0) this.f1200v).v().getString((String) this.f1197s, (String) null);
        }
        return (String) this.f1199u;
    }

    public void l(String str) {
        SharedPreferences.Editor edit = ((C0047l0) this.f1200v).v().edit();
        edit.putString((String) this.f1197s, str);
        edit.apply();
        this.f1199u = str;
    }

    public void m(int i6, long j, Exception exc) {
        o(i6, j, exc, (String) null, (String) null);
    }

    public void n(long j, int i6) {
        o(i6, j, (Exception) null, (String) null, (String) null);
    }

    public G2.i o(int i6, long j, Exception exc, String str, String str2) {
        if (!this.f1198t) {
            return ((r) this.f1200v).f((ExecutorService) this.f1199u, new Fi(24, (byte) 0));
        }
        C0880a4 w6 = C1058e4.w();
        String packageName = ((Context) this.f1197s).getPackageName();
        w6.d();
        C1058e4.x((C1058e4) w6.f17338s, packageName);
        w6.d();
        C1058e4.B((C1058e4) w6.f17338s, j);
        int i7 = f1195w;
        w6.d();
        C1058e4.D((C1058e4) w6.f17338s, i7);
        if (exc != null) {
            Object obj = C1135fu.f14215a;
            StringWriter stringWriter = new StringWriter();
            exc.printStackTrace(new PrintWriter(stringWriter));
            String stringWriter2 = stringWriter.toString();
            w6.d();
            C1058e4.C((C1058e4) w6.f17338s, stringWriter2);
            String name = exc.getClass().getName();
            w6.d();
            C1058e4.A((C1058e4) w6.f17338s, name);
        }
        if (str2 != null) {
            w6.d();
            C1058e4.y((C1058e4) w6.f17338s, str2);
        }
        if (str != null) {
            w6.d();
            C1058e4.z((C1058e4) w6.f17338s, str);
        }
        return ((r) this.f1200v).f((ExecutorService) this.f1199u, new K.h((Object) w6, i6, 9));
    }

    public void q() {
        ((K) this.f1197s).q();
        if (this.f1198t) {
            int i6 = 0;
            while (true) {
                SparseArray sparseArray = (SparseArray) this.f1200v;
                if (i6 < sparseArray.size()) {
                    ((T1) sparseArray.valueAt(i6)).f11935i = true;
                    i6++;
                } else {
                    return;
                }
            }
        }
    }

    public C0965c0 r(int i6, int i7) {
        K k5 = (K) this.f1197s;
        if (i7 != 3) {
            this.f1198t = true;
            return k5.r(i6, i7);
        }
        SparseArray sparseArray = (SparseArray) this.f1200v;
        T1 t12 = (T1) sparseArray.get(i6);
        if (t12 != null) {
            return t12;
        }
        T1 t13 = new T1(k5.r(i6, 3), (Q1) this.f1199u);
        sparseArray.put(i6, t13);
        return t13;
    }

    public void t(W w6) {
        ((K) this.f1197s).t(w6);
    }

    public String toString() {
        switch (this.f1196r) {
            case 1:
                boolean z3 = this.f1198t;
                StringBuilder sb = new StringBuilder(32);
                sb.append((String) this.f1197s);
                sb.append('{');
                String str = "";
                for (e eVar = (e) ((e) this.f1199u).f21362u; eVar != null; eVar = (e) eVar.f21362u) {
                    Object obj = eVar.f21361t;
                    if ((eVar instanceof J2.e) || obj != null || !z3) {
                        sb.append(str);
                        String str2 = (String) eVar.f21360s;
                        if (str2 != null) {
                            sb.append(str2);
                            sb.append('=');
                        }
                        if (obj == null || !obj.getClass().isArray()) {
                            sb.append(obj);
                        } else {
                            String deepToString = Arrays.deepToString(new Object[]{obj});
                            sb.append(deepToString, 1, deepToString.length() - 1);
                        }
                        str = ", ";
                    }
                }
                sb.append('}');
                return sb.toString();
            case 2:
                StringBuilder sb2 = new StringBuilder("DatabaseInfo(databaseId:");
                sb2.append((f) this.f1200v);
                sb2.append(" host:");
                return C2477s.h(sb2, (String) this.f1199u, ")");
            default:
                return super.toString();
        }
    }

    public C0044k0(F3 f32) {
        this.f1196r = 5;
        this.f1198t = false;
        this.f1197s = null;
        this.f1199u = null;
        this.f1200v = f32;
    }

    public /* synthetic */ C0044k0(MG mg, GG gg, boolean z3, int[] iArr) {
        this.f1196r = 7;
        this.f1197s = mg;
        this.f1199u = gg;
        this.f1198t = z3;
        this.f1200v = iArr;
    }

    public C0044k0(Object obj, C1626r3 r3Var) {
        this.f1196r = 5;
        this.f1198t = false;
        this.f1197s = obj;
        this.f1199u = r3Var;
        this.f1200v = null;
    }

    public C0044k0(C0047l0 l0Var, String str) {
        this.f1196r = 0;
        Objects.requireNonNull(l0Var);
        this.f1200v = l0Var;
        y.e(str);
        this.f1197s = str;
    }

    public C0044k0(K k5, Q1 q12) {
        this.f1196r = 4;
        this.f1197s = k5;
        this.f1199u = q12;
        this.f1200v = new SparseArray();
    }

    public C0044k0(Context context, MG mg) {
        AudioManager audioManager;
        this.f1196r = 8;
        if (context == null) {
            audioManager = null;
        } else {
            audioManager = (AudioManager) context.getSystemService("audio");
        }
        boolean z3 = false;
        if (audioManager == null || So.e(context)) {
            this.f1197s = null;
            this.f1198t = false;
            this.f1199u = null;
            this.f1200v = null;
            return;
        }
        Spatializer b6 = audioManager.getSpatializer();
        this.f1197s = b6;
        this.f1198t = b6.getImmersiveAudioLevel() != 0 ? true : z3;
        HG hg = new HG(mg);
        this.f1200v = hg;
        Looper myLooper = Looper.myLooper();
        C7.I(myLooper);
        Handler handler = new Handler(myLooper);
        this.f1199u = handler;
        b6.addOnSpatializerStateChangedListener(new C1758u3(handler, 2), hg);
    }

    public C0044k0(f fVar, String str, String str2, boolean z3) {
        this.f1196r = 2;
        this.f1200v = fVar;
        this.f1197s = str;
        this.f1199u = str2;
        this.f1198t = z3;
    }

    public C0044k0(String str) {
        this.f1196r = 1;
        e eVar = new e(7);
        this.f1199u = eVar;
        this.f1200v = eVar;
        this.f1198t = false;
        this.f1197s = str;
    }

    public C0044k0(A3.e eVar, boolean z3) {
        this.f1196r = 11;
        this.f1200v = eVar;
        this.f1199u = new AtomicReference((Object) null);
        this.f1198t = z3;
        this.f1197s = new AtomicMarkableReference(new C2789e(z3 ? 8192 : 1024), false);
    }

    public C0044k0(int i6) {
        this.f1196r = 10;
        this.f1197s = new ReentrantLock();
        this.f1199u = new long[i6];
        this.f1200v = new boolean[i6];
    }

    public C0044k0() {
        this.f1196r = 9;
        this.f1197s = new Intent("android.intent.action.VIEW");
        this.f1199u = new Object();
        this.f1198t = true;
    }

    public C0044k0(D0 d02) {
        this.f1196r = 9;
        Intent intent = new Intent("android.intent.action.VIEW");
        this.f1197s = intent;
        this.f1199u = new Object();
        this.f1198t = true;
        if (d02 != null) {
            intent.setPackage(((ComponentName) d02.f18115u).getPackageName());
            Bundle bundle = new Bundle();
            bundle.putBinder("android.support.customtabs.extra.SESSION", (r.f) d02.f18114t);
            intent.putExtras(bundle);
        }
    }
}
