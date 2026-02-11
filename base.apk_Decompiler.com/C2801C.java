package w4;

import M4.b0;
import N2.c;
import O1.i;
import Q1.g;
import Q1.j;
import Q3.A;
import Y0.B;
import Y0.C0458a;
import Y0.C0462e;
import Y0.I;
import Y4.h;
import Z4.l;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.net.NetworkRequest;
import android.os.Bundle;
import android.provider.Settings;
import android.text.TextUtils;
import android.util.Log;
import com.google.android.gms.internal.ads.C1150g8;
import com.google.android.gms.internal.ads.C7;
import com.google.firebase.messaging.FirebaseMessagingService;
import f3.C2274g;
import g1.k;
import g1.r;
import io.flutter.plugin.common.MethodCall;
import io.flutter.plugins.firebase.crashlytics.Constants;
import j3.b;
import java.lang.reflect.Method;
import java.util.LinkedHashSet;
import java.util.Locale;
import m5.C2402a;
import n.C2477s;
import n5.C2497d;
import u3.C2694i;
import x3.u0;

/* renamed from: w4.C  reason: case insensitive filesystem */
public abstract class C2801C {

    /* renamed from: a  reason: collision with root package name */
    public static volatile b0 f22308a;

    /* renamed from: b  reason: collision with root package name */
    public static volatile b0 f22309b;

    /* renamed from: c  reason: collision with root package name */
    public static volatile b0 f22310c;

    /* renamed from: d  reason: collision with root package name */
    public static volatile b0 f22311d;

    /* renamed from: e  reason: collision with root package name */
    public static volatile b0 f22312e;

    public static final void A(Object obj) {
        if (obj instanceof h) {
            throw ((h) obj).f6965r;
        }
    }

    public static final boolean B(String str, C2402a aVar) {
        try {
            boolean booleanValue = ((Boolean) aVar.a()).booleanValue();
            if (!booleanValue && str != null) {
                Log.e("ReflectionGuard", str);
            }
            return booleanValue;
        } catch (ClassNotFoundException unused) {
            if (str == null) {
                str = "";
            }
            Log.e("ReflectionGuard", "ClassNotFound: ".concat(str));
            return false;
        } catch (NoSuchMethodException unused2) {
            if (str == null) {
                str = "";
            }
            Log.e("ReflectionGuard", "NoSuchMethod: ".concat(str));
            return false;
        }
    }

    public static int C(int i6) {
        if (i6 == 0) {
            return 1;
        }
        if (i6 == 1) {
            return 2;
        }
        if (i6 == 2) {
            return 3;
        }
        if (i6 == 3) {
            return 4;
        }
        if (i6 != 4) {
            return 0;
        }
        return 5;
    }

    public static void D(Context context) {
        boolean z3;
        Object obj = g.f5029b;
        if (((Boolean) C1150g8.f14263a.p()).booleanValue()) {
            try {
                if (Settings.Global.getInt(context.getContentResolver(), "development_settings_enabled", 0) != 0) {
                    synchronized (g.f5029b) {
                        z3 = g.f5030c;
                    }
                    if (!z3) {
                        c q6 = new i(context).q();
                        j.h("Updating ad debug logging enablement.");
                        C7.n(q6, "AdDebugLogUpdater.updateEnablement");
                    }
                }
            } catch (Exception e4) {
                j.j("Fail to determine debug setting.", e4);
            }
        }
    }

    public static Object E(Class cls, String str, C2694i... iVarArr) {
        int length = iVarArr.length;
        Class[] clsArr = new Class[length];
        Object[] objArr = new Object[length];
        for (int i6 = 0; i6 < iVarArr.length; i6++) {
            C2694i iVar = iVarArr[i6];
            iVar.getClass();
            clsArr[i6] = (Class) iVar.f21744s;
            objArr[i6] = iVarArr[i6].f21745t;
        }
        return cls.getDeclaredMethod(str, clsArr).invoke((Object) null, objArr);
    }

    public static final boolean a(int i6, int i7, int i8, byte[] bArr, byte[] bArr2) {
        n5.h.e("a", bArr);
        n5.h.e("b", bArr2);
        for (int i9 = 0; i9 < i8; i9++) {
            if (bArr[i9 + i6] != bArr2[i9 + i7]) {
                return false;
            }
        }
        return true;
    }

    public static String b(int i6, String str, int i7) {
        if (i6 < 0) {
            return u0.v("%s (%s) must not be negative", str, Integer.valueOf(i6));
        }
        if (i7 >= 0) {
            return u0.v("%s (%s) must not be greater than size (%s)", str, Integer.valueOf(i6), Integer.valueOf(i7));
        }
        throw new IllegalArgumentException(C2477s.c(i7, "negative size: "));
    }

    public static void c(int i6, String str, boolean z3) {
        if (!z3) {
            throw new IllegalArgumentException(u0.v(str, Integer.valueOf(i6)));
        }
    }

    public static void d(long j, String str, boolean z3) {
        if (!z3) {
            throw new IllegalArgumentException(u0.v(str, Long.valueOf(j)));
        }
    }

    public static void e(Object obj, String str, boolean z3) {
        if (!z3) {
            throw new IllegalArgumentException(u0.v(str, obj));
        }
    }

    public static void f(String str, boolean z3) {
        if (!z3) {
            throw new IllegalArgumentException(str);
        }
    }

    public static void g(boolean z3) {
        if (!z3) {
            throw new IllegalArgumentException();
        }
    }

    public static void h(int i6, int i7) {
        String str;
        if (i6 < 0 || i6 >= i7) {
            if (i6 < 0) {
                str = u0.v("%s (%s) must not be negative", "index", Integer.valueOf(i6));
            } else if (i7 >= 0) {
                str = u0.v("%s (%s) must be less than size (%s)", "index", Integer.valueOf(i6), Integer.valueOf(i7));
            } else {
                throw new IllegalArgumentException(C2477s.c(i7, "negative size: "));
            }
            throw new IndexOutOfBoundsException(str);
        }
    }

    public static void i(String str, Object obj) {
        if (obj == null) {
            throw new NullPointerException(String.valueOf(str));
        }
    }

    public static final void j(long j, long j5, long j6) {
        if ((j5 | j6) < 0 || j5 > j || j - j5 < j6) {
            StringBuilder j7 = C2477s.j(j, "size=", " offset=");
            j7.append(j5);
            j7.append(" byteCount=");
            j7.append(j6);
            throw new ArrayIndexOutOfBoundsException(j7.toString());
        }
    }

    public static void k(int i6, int i7) {
        if (i6 < 0 || i6 > i7) {
            throw new IndexOutOfBoundsException(b(i6, "index", i7));
        }
    }

    public static void l(int i6, int i7, int i8) {
        String str;
        if (i6 < 0 || i7 < i6 || i7 > i8) {
            if (i6 < 0 || i6 > i8) {
                str = b(i6, "start index", i8);
            } else if (i7 < 0 || i7 > i8) {
                str = b(i7, "end index", i8);
            } else {
                str = u0.v("end index (%s) must not be less than start index (%s)", Integer.valueOf(i7), Integer.valueOf(i6));
            }
            throw new IndexOutOfBoundsException(str);
        }
    }

    public static void m(Object obj, String str, boolean z3) {
        if (!z3) {
            throw new IllegalStateException(u0.v(str, obj));
        }
    }

    public static void n(String str, boolean z3) {
        if (!z3) {
            throw new IllegalStateException(String.valueOf(str));
        }
    }

    public static final h o(Throwable th) {
        n5.h.e(Constants.EXCEPTION, th);
        return new h(th);
    }

    public static boolean p() {
        ApplicationInfo applicationInfo;
        Bundle bundle;
        try {
            C2274g.e();
            C2274g e4 = C2274g.e();
            e4.a();
            Context context = e4.f19463a;
            SharedPreferences sharedPreferences = context.getSharedPreferences("com.google.firebase.messaging", 0);
            if (sharedPreferences.contains("export_to_big_query")) {
                return sharedPreferences.getBoolean("export_to_big_query", false);
            }
            try {
                PackageManager packageManager = context.getPackageManager();
                if (!(packageManager == null || (applicationInfo = packageManager.getApplicationInfo(context.getPackageName(), 128)) == null || (bundle = applicationInfo.metaData) == null || !bundle.containsKey("delivery_metrics_exported_to_big_query_enabled"))) {
                    return applicationInfo.metaData.getBoolean("delivery_metrics_exported_to_big_query_enabled", false);
                }
            } catch (PackageManager.NameNotFoundException unused) {
            }
            return false;
        } catch (IllegalStateException unused2) {
            Log.i("FirebaseMessaging", "FirebaseApp has not being initialized. Device might be in direct boot mode. Skip exporting delivery metrics to Big Query");
            return false;
        }
    }

    public static boolean q(Method method, C2497d dVar) {
        Class a6 = dVar.a();
        n5.h.c("null cannot be cast to non-null type java.lang.Class<T of kotlin.jvm.JvmClassMappingKt.<get-java>>", a6);
        return method.getReturnType().equals(a6);
    }

    public static F4.c r(MethodCall methodCall, F4.h hVar) {
        C0458a aVar;
        long j;
        if (methodCall.argument("backoffPolicyType") == null) {
            return null;
        }
        try {
            Object argument = methodCall.argument("backoffPolicyType");
            n5.h.b(argument);
            String upperCase = ((String) argument).toUpperCase(Locale.ROOT);
            n5.h.d("toUpperCase(...)", upperCase);
            aVar = C0458a.valueOf(upperCase);
        } catch (Exception unused) {
            aVar = F4.g.f2015a;
        }
        Integer num = (Integer) methodCall.argument("backoffDelayInMilliseconds");
        if (num != null) {
            j = (long) num.intValue();
        } else {
            j = 0;
        }
        return new F4.c(aVar, j);
    }

    public static C0462e s(MethodCall methodCall) {
        B b6;
        boolean z3;
        boolean z6;
        boolean z7;
        try {
            Object argument = methodCall.argument("networkType");
            n5.h.b(argument);
            String upperCase = ((String) argument).toUpperCase(Locale.ROOT);
            n5.h.d("toUpperCase(...)", upperCase);
            b6 = B.valueOf(upperCase);
        } catch (Exception unused) {
            b6 = F4.g.f2016b;
        }
        B b7 = b6;
        Boolean bool = (Boolean) methodCall.argument("requiresBatteryNotLow");
        boolean z8 = false;
        if (bool != null) {
            z3 = bool.booleanValue();
        } else {
            z3 = false;
        }
        Boolean bool2 = (Boolean) methodCall.argument("requiresCharging");
        if (bool2 != null) {
            z6 = bool2.booleanValue();
        } else {
            z6 = false;
        }
        Boolean bool3 = (Boolean) methodCall.argument("requiresDeviceIdle");
        if (bool3 != null) {
            z7 = bool3.booleanValue();
        } else {
            z7 = false;
        }
        Boolean bool4 = (Boolean) methodCall.argument("requiresStorageNotLow");
        if (bool4 != null) {
            z8 = bool4.booleanValue();
        }
        B b8 = B.f6749r;
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        n5.h.e("networkType", b7);
        return new C0462e(new h1.g((NetworkRequest) null), b7, z6, z7, z3, z8, -1, -1, l.n0(linkedHashSet));
    }

    public static I t(MethodCall methodCall) {
        try {
            Object argument = methodCall.argument("outOfQuotaPolicy");
            n5.h.b(argument);
            String upperCase = ((String) argument).toUpperCase(Locale.ROOT);
            n5.h.d("toUpperCase(...)", upperCase);
            return I.valueOf(upperCase);
        } catch (Exception unused) {
            C0458a aVar = F4.g.f2015a;
            return null;
        }
    }

    public static final k u(r rVar) {
        n5.h.e("<this>", rVar);
        return new k(rVar.f19569a, rVar.f19587t);
    }

    public static void v(c cVar) {
        m(cVar, "Future was expected to be done: %s", cVar.isDone());
        boolean z3 = false;
        while (true) {
            try {
                cVar.get();
                break;
            } catch (InterruptedException unused) {
                z3 = true;
            } catch (Throwable th) {
                if (z3) {
                    Thread.currentThread().interrupt();
                }
                throw th;
            }
        }
        if (z3) {
            Thread.currentThread().interrupt();
        }
    }

    public static boolean w(byte b6) {
        if (b6 > -65) {
            return true;
        }
        return false;
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v0, resolved type: h4.d} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v1, resolved type: h4.d} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v17, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v3, resolved type: h4.d} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r18v0, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v6, resolved type: h4.d} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r18v1, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r18v2, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v19, resolved type: h4.d} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Removed duplicated region for block: B:103:0x018c A[SYNTHETIC, Splitter:B:103:0x018c] */
    /* JADX WARNING: Removed duplicated region for block: B:107:0x0196  */
    /* JADX WARNING: Removed duplicated region for block: B:118:0x01b8  */
    /* JADX WARNING: Removed duplicated region for block: B:34:0x0089 A[SYNTHETIC, Splitter:B:34:0x0089] */
    /* JADX WARNING: Removed duplicated region for block: B:42:0x00b5  */
    /* JADX WARNING: Removed duplicated region for block: B:44:0x00b9  */
    /* JADX WARNING: Removed duplicated region for block: B:47:0x00c5  */
    /* JADX WARNING: Removed duplicated region for block: B:53:0x00e3  */
    /* JADX WARNING: Removed duplicated region for block: B:54:0x00e5  */
    /* JADX WARNING: Removed duplicated region for block: B:58:0x00f1  */
    /* JADX WARNING: Removed duplicated region for block: B:60:0x00f5  */
    /* JADX WARNING: Removed duplicated region for block: B:64:0x0102  */
    /* JADX WARNING: Removed duplicated region for block: B:67:0x010c  */
    /* JADX WARNING: Removed duplicated region for block: B:68:0x010e  */
    /* JADX WARNING: Removed duplicated region for block: B:75:0x0122  */
    /* JADX WARNING: Removed duplicated region for block: B:76:0x0125  */
    /* JADX WARNING: Removed duplicated region for block: B:79:0x012f  */
    /* JADX WARNING: Removed duplicated region for block: B:80:0x0131  */
    /* JADX WARNING: Removed duplicated region for block: B:83:0x013a  */
    /* JADX WARNING: Removed duplicated region for block: B:84:0x013d  */
    /* JADX WARNING: Removed duplicated region for block: B:87:0x0147  */
    /* JADX WARNING: Removed duplicated region for block: B:88:0x014a  */
    /* JADX WARNING: Removed duplicated region for block: B:91:0x0156 A[SYNTHETIC, Splitter:B:91:0x0156] */
    /* JADX WARNING: Removed duplicated region for block: B:97:0x0172 A[SYNTHETIC, Splitter:B:97:0x0172] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static void x(android.content.Intent r21) {
        /*
            r1 = r21
            r2 = 2
            boolean r0 = z(r1)
            if (r0 == 0) goto L_0x0012
            java.lang.String r0 = "_nr"
            android.os.Bundle r3 = r1.getExtras()
            y(r3, r0)
        L_0x0012:
            r0 = 0
            if (r1 == 0) goto L_0x0027
            java.lang.String r3 = "com.google.firebase.messaging.RECEIVE_DIRECT_BOOT"
            java.lang.String r4 = r1.getAction()
            boolean r3 = r3.equals(r4)
            if (r3 == 0) goto L_0x0022
            goto L_0x0027
        L_0x0022:
            boolean r3 = p()
            goto L_0x0028
        L_0x0027:
            r3 = r0
        L_0x0028:
            if (r3 == 0) goto L_0x020e
            a4.b r3 = com.google.firebase.messaging.FirebaseMessaging.f18823m
            java.lang.Object r3 = r3.get()
            r1.f r3 = (r1.f) r3
            java.lang.String r4 = "FirebaseMessaging"
            if (r3 != 0) goto L_0x003c
            java.lang.String r0 = "TransportFactory is null. Skip exporting message delivery metrics to Big Query"
            android.util.Log.e(r4, r0)
            return
        L_0x003c:
            r5 = 0
            if (r1 != 0) goto L_0x0041
            goto L_0x01bf
        L_0x0041:
            android.os.Bundle r6 = r1.getExtras()
            if (r6 != 0) goto L_0x0049
            android.os.Bundle r6 = android.os.Bundle.EMPTY
        L_0x0049:
            java.lang.String r7 = "google.ttl"
            java.lang.Object r7 = r6.get(r7)
            boolean r8 = r7 instanceof java.lang.Integer
            if (r8 == 0) goto L_0x005c
            java.lang.Integer r7 = (java.lang.Integer) r7
            int r7 = r7.intValue()
        L_0x0059:
            r17 = r7
            goto L_0x007b
        L_0x005c:
            boolean r8 = r7 instanceof java.lang.String
            if (r8 == 0) goto L_0x0079
            r8 = r7
            java.lang.String r8 = (java.lang.String) r8     // Catch:{ NumberFormatException -> 0x0068 }
            int r7 = java.lang.Integer.parseInt(r8)     // Catch:{ NumberFormatException -> 0x0068 }
            goto L_0x0059
        L_0x0068:
            java.lang.StringBuilder r8 = new java.lang.StringBuilder
            java.lang.String r9 = "Invalid TTL: "
            r8.<init>(r9)
            r8.append(r7)
            java.lang.String r7 = r8.toString()
            android.util.Log.w(r4, r7)
        L_0x0079:
            r17 = r0
        L_0x007b:
            java.lang.String r7 = "google.to"
            java.lang.String r7 = r6.getString(r7)
            boolean r8 = android.text.TextUtils.isEmpty(r7)
            if (r8 != 0) goto L_0x0089
        L_0x0087:
            r12 = r7
            goto L_0x00a2
        L_0x0089:
            f3.g r7 = f3.C2274g.e()     // Catch:{ InterruptedException | ExecutionException -> 0x0207 }
            java.lang.Object r8 = b4.C0631d.f8447m     // Catch:{ InterruptedException -> 0x0205 }
            java.lang.Class<b4.e> r8 = b4.e.class
            java.lang.Object r7 = r7.c(r8)     // Catch:{ InterruptedException -> 0x0205 }
            b4.d r7 = (b4.C0631d) r7     // Catch:{ InterruptedException -> 0x0205 }
            G2.r r7 = r7.c()     // Catch:{ InterruptedException | ExecutionException -> 0x0207 }
            java.lang.Object r7 = W5.b.e(r7)     // Catch:{ InterruptedException | ExecutionException -> 0x0207 }
            java.lang.String r7 = (java.lang.String) r7     // Catch:{ InterruptedException | ExecutionException -> 0x0207 }
            goto L_0x0087
        L_0x00a2:
            f3.g r7 = f3.C2274g.e()
            r7.a()
            android.content.Context r7 = r7.f19463a
            java.lang.String r14 = r7.getPackageName()
            boolean r7 = Q3.A.T(r6)
            if (r7 == 0) goto L_0x00b9
            h4.b r7 = h4.b.DISPLAY_NOTIFICATION
        L_0x00b7:
            r13 = r7
            goto L_0x00bc
        L_0x00b9:
            h4.b r7 = h4.b.DATA_MESSAGE
            goto L_0x00b7
        L_0x00bc:
            java.lang.String r7 = "google.delivered_priority"
            java.lang.String r7 = r6.getString(r7)
            r8 = 1
            if (r7 != 0) goto L_0x00db
            java.lang.String r7 = "google.priority_reduced"
            java.lang.String r7 = r6.getString(r7)
            java.lang.String r9 = "1"
            boolean r7 = r9.equals(r7)
            if (r7 == 0) goto L_0x00d5
        L_0x00d3:
            r7 = r2
            goto L_0x00ef
        L_0x00d5:
            java.lang.String r7 = "google.priority"
            java.lang.String r7 = r6.getString(r7)
        L_0x00db:
            java.lang.String r9 = "high"
            boolean r9 = r9.equals(r7)
            if (r9 == 0) goto L_0x00e5
            r7 = r8
            goto L_0x00ef
        L_0x00e5:
            java.lang.String r9 = "normal"
            boolean r7 = r9.equals(r7)
            if (r7 == 0) goto L_0x00ee
            goto L_0x00d3
        L_0x00ee:
            r7 = r0
        L_0x00ef:
            if (r7 != r2) goto L_0x00f5
            r0 = 5
        L_0x00f2:
            r16 = r0
            goto L_0x00fa
        L_0x00f5:
            if (r7 != r8) goto L_0x00f2
            r0 = 10
            goto L_0x00f2
        L_0x00fa:
            java.lang.String r0 = "google.message_id"
            java.lang.String r0 = r6.getString(r0)
            if (r0 != 0) goto L_0x0108
            java.lang.String r0 = "message_id"
            java.lang.String r0 = r6.getString(r0)
        L_0x0108:
            java.lang.String r7 = ""
            if (r0 == 0) goto L_0x010e
            r11 = r0
            goto L_0x010f
        L_0x010e:
            r11 = r7
        L_0x010f:
            java.lang.String r0 = "from"
            java.lang.String r0 = r6.getString(r0)
            if (r0 == 0) goto L_0x0120
            java.lang.String r9 = "/topics/"
            boolean r9 = r0.startsWith(r9)
            if (r9 == 0) goto L_0x0120
            r5 = r0
        L_0x0120:
            if (r5 == 0) goto L_0x0125
            r18 = r5
            goto L_0x0127
        L_0x0125:
            r18 = r7
        L_0x0127:
            java.lang.String r0 = "collapse_key"
            java.lang.String r0 = r6.getString(r0)
            if (r0 == 0) goto L_0x0131
            r15 = r0
            goto L_0x0132
        L_0x0131:
            r15 = r7
        L_0x0132:
            java.lang.String r0 = "google.c.a.m_l"
            java.lang.String r0 = r6.getString(r0)
            if (r0 == 0) goto L_0x013d
            r19 = r0
            goto L_0x013f
        L_0x013d:
            r19 = r7
        L_0x013f:
            java.lang.String r0 = "google.c.a.c_l"
            java.lang.String r0 = r6.getString(r0)
            if (r0 == 0) goto L_0x014a
            r20 = r0
            goto L_0x014c
        L_0x014a:
            r20 = r7
        L_0x014c:
            java.lang.String r0 = "google.c.sender.id"
            boolean r5 = r6.containsKey(r0)
            r9 = 0
            if (r5 == 0) goto L_0x0165
            java.lang.String r0 = r6.getString(r0)     // Catch:{ NumberFormatException -> 0x015f }
            long r5 = java.lang.Long.parseLong(r0)     // Catch:{ NumberFormatException -> 0x015f }
            goto L_0x01b4
        L_0x015f:
            r0 = move-exception
            java.lang.String r5 = "error parsing project number"
            android.util.Log.w(r4, r5, r0)
        L_0x0165:
            f3.g r5 = f3.C2274g.e()
            r5.a()
            f3.j r6 = r5.f19465c
            java.lang.String r0 = r6.f19481e
            if (r0 == 0) goto L_0x017d
            long r5 = java.lang.Long.parseLong(r0)     // Catch:{ NumberFormatException -> 0x0177 }
            goto L_0x01b4
        L_0x0177:
            r0 = move-exception
            java.lang.String r7 = "error parsing sender ID"
            android.util.Log.w(r4, r7, r0)
        L_0x017d:
            r5.a()
            java.lang.String r0 = r6.f19478b
            java.lang.String r5 = "1:"
            boolean r5 = r0.startsWith(r5)
            java.lang.String r6 = "error parsing app ID"
            if (r5 != 0) goto L_0x0196
            long r5 = java.lang.Long.parseLong(r0)     // Catch:{ NumberFormatException -> 0x0191 }
            goto L_0x01b4
        L_0x0191:
            r0 = move-exception
            android.util.Log.w(r4, r6, r0)
            goto L_0x019f
        L_0x0196:
            java.lang.String r5 = ":"
            java.lang.String[] r0 = r0.split(r5)
            int r5 = r0.length
            if (r5 >= r2) goto L_0x01a1
        L_0x019f:
            r5 = r9
            goto L_0x01b4
        L_0x01a1:
            r0 = r0[r8]
            boolean r5 = r0.isEmpty()
            if (r5 == 0) goto L_0x01aa
            goto L_0x019f
        L_0x01aa:
            long r5 = java.lang.Long.parseLong(r0)     // Catch:{ NumberFormatException -> 0x01af }
            goto L_0x01b4
        L_0x01af:
            r0 = move-exception
            android.util.Log.w(r4, r6, r0)
            goto L_0x019f
        L_0x01b4:
            int r0 = (r5 > r9 ? 1 : (r5 == r9 ? 0 : -1))
            if (r0 <= 0) goto L_0x01b9
            r9 = r5
        L_0x01b9:
            h4.d r8 = new h4.d
            r8.<init>(r9, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20)
            r5 = r8
        L_0x01bf:
            if (r5 != 0) goto L_0x01c2
            goto L_0x020e
        L_0x01c2:
            java.lang.String r0 = "google.product_id"
            r6 = 111881503(0x6ab2d1f, float:6.438935E-35)
            int r0 = r1.getIntExtra(r0, r6)     // Catch:{ RuntimeException -> 0x01fe }
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)     // Catch:{ RuntimeException -> 0x01fe }
            r1.b r1 = new r1.b     // Catch:{ RuntimeException -> 0x01fe }
            r1.<init>(r0)     // Catch:{ RuntimeException -> 0x01fe }
            java.lang.String r0 = "FCM_CLIENT_EVENT_LOGGING"
            java.lang.String r6 = "proto"
            r1.c r7 = new r1.c     // Catch:{ RuntimeException -> 0x01fe }
            r7.<init>(r6)     // Catch:{ RuntimeException -> 0x01fe }
            Z2.c r6 = new Z2.c     // Catch:{ RuntimeException -> 0x01fe }
            r8 = 4
            r6.<init>(r8)     // Catch:{ RuntimeException -> 0x01fe }
            u1.o r3 = (u1.o) r3     // Catch:{ RuntimeException -> 0x01fe }
            M1.n r0 = r3.a(r0, r7, r6)     // Catch:{ RuntimeException -> 0x01fe }
            h4.e r3 = new h4.e     // Catch:{ RuntimeException -> 0x01fe }
            r3.<init>(r5)     // Catch:{ RuntimeException -> 0x01fe }
            r1.a r5 = new r1.a     // Catch:{ RuntimeException -> 0x01fe }
            r1.d r6 = r1.d.f21258r     // Catch:{ RuntimeException -> 0x01fe }
            r5.<init>(r3, r6, r1)     // Catch:{ RuntimeException -> 0x01fe }
            p3.h r1 = new p3.h     // Catch:{ RuntimeException -> 0x01fe }
            r1.<init>(r2)     // Catch:{ RuntimeException -> 0x01fe }
            r0.m(r5, r1)     // Catch:{ RuntimeException -> 0x01fe }
            goto L_0x020e
        L_0x01fe:
            r0 = move-exception
            java.lang.String r1 = "Failed to send big query analytics payload."
            android.util.Log.w(r4, r1, r0)
            goto L_0x020e
        L_0x0205:
            r0 = move-exception
            goto L_0x0208
        L_0x0207:
            r0 = move-exception
        L_0x0208:
            java.lang.RuntimeException r1 = new java.lang.RuntimeException
            r1.<init>(r0)
            throw r1
        L_0x020e:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: w4.C2801C.x(android.content.Intent):void");
    }

    public static void y(Bundle bundle, String str) {
        String str2;
        try {
            C2274g.e();
            if (bundle == null) {
                bundle = new Bundle();
            }
            Bundle bundle2 = new Bundle();
            String string = bundle.getString("google.c.a.c_id");
            if (string != null) {
                bundle2.putString("_nmid", string);
            }
            String string2 = bundle.getString("google.c.a.c_l");
            if (string2 != null) {
                bundle2.putString("_nmn", string2);
            }
            String string3 = bundle.getString("google.c.a.m_l");
            if (!TextUtils.isEmpty(string3)) {
                bundle2.putString("label", string3);
            }
            String string4 = bundle.getString("google.c.a.m_c");
            if (!TextUtils.isEmpty(string4)) {
                bundle2.putString("message_channel", string4);
            }
            String string5 = bundle.getString("from");
            String str3 = null;
            if (string5 == null || !string5.startsWith("/topics/")) {
                string5 = null;
            }
            if (string5 != null) {
                bundle2.putString("_nt", string5);
            }
            String string6 = bundle.getString("google.c.a.ts");
            if (string6 != null) {
                try {
                    bundle2.putInt("_nmt", Integer.parseInt(string6));
                } catch (NumberFormatException e4) {
                    Log.w("FirebaseMessaging", "Error while parsing timestamp in GCM event", e4);
                }
            }
            if (bundle.containsKey("google.c.a.udt")) {
                str3 = bundle.getString("google.c.a.udt");
            }
            if (str3 != null) {
                try {
                    bundle2.putInt("_ndt", Integer.parseInt(str3));
                } catch (NumberFormatException e6) {
                    Log.w("FirebaseMessaging", "Error while parsing use_device_time in GCM event", e6);
                }
            }
            if (A.T(bundle)) {
                str2 = "display";
            } else {
                str2 = "data";
            }
            if ("_nr".equals(str) || "_nf".equals(str)) {
                bundle2.putString("_nmc", str2);
            }
            if (Log.isLoggable("FirebaseMessaging", 3)) {
                Log.d("FirebaseMessaging", "Logging to scion event=" + str + " scionPayload=" + bundle2);
            }
            b bVar = (b) C2274g.e().c(b.class);
            if (bVar != null) {
                ((j3.c) bVar).a("fcm", str, bundle2);
            } else {
                Log.w("FirebaseMessaging", "Unable to log event: analytics library is missing");
            }
        } catch (IllegalStateException unused) {
            Log.e("FirebaseMessaging", "Default FirebaseApp has not been initialized. Skip logging event to GA.");
        }
    }

    public static boolean z(Intent intent) {
        Bundle extras;
        if (intent == null || FirebaseMessagingService.ACTION_DIRECT_BOOT_REMOTE_INTENT.equals(intent.getAction()) || (extras = intent.getExtras()) == null) {
            return false;
        }
        return "1".equals(extras.getString("google.c.a.e"));
    }
}
