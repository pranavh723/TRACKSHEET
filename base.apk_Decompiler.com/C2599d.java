package q2;

import M5.c;
import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.content.pm.ProviderInfo;
import android.os.Build;
import android.os.IBinder;
import android.util.Log;
import f2.f;
import i2.y;
import java.lang.reflect.Field;
import p1.C2570a;
import p1.C2572c;

/* renamed from: q2.d  reason: case insensitive filesystem */
public final class C2599d {

    /* renamed from: b  reason: collision with root package name */
    public static final C2570a f21196b = new C2570a(1);

    /* renamed from: c  reason: collision with root package name */
    public static final C2572c f21197c = new Object();

    /* renamed from: d  reason: collision with root package name */
    public static final C2602g f21198d = new C2602g(1);

    /* renamed from: e  reason: collision with root package name */
    public static final C2570a f21199e = new C2570a(2);

    /* renamed from: f  reason: collision with root package name */
    public static Boolean f21200f = null;

    /* renamed from: g  reason: collision with root package name */
    public static String f21201g = null;

    /* renamed from: h  reason: collision with root package name */
    public static boolean f21202h = false;

    /* renamed from: i  reason: collision with root package name */
    public static int f21203i = -1;
    public static Boolean j;

    /* renamed from: k  reason: collision with root package name */
    public static final ThreadLocal f21204k = new ThreadLocal();

    /* renamed from: l  reason: collision with root package name */
    public static final c f21205l = new c(17);

    /* renamed from: m  reason: collision with root package name */
    public static final C2602g f21206m = new C2602g(0);

    /* renamed from: n  reason: collision with root package name */
    public static C2604i f21207n;

    /* renamed from: o  reason: collision with root package name */
    public static C2605j f21208o;

    /* renamed from: a  reason: collision with root package name */
    public final Context f21209a;

    public C2599d(Context context) {
        this.f21209a = context;
    }

    public static int a(Context context, String str) {
        try {
            ClassLoader classLoader = context.getApplicationContext().getClassLoader();
            Class<?> loadClass = classLoader.loadClass("com.google.android.gms.dynamite.descriptors." + str + ".ModuleDescriptor");
            Field declaredField = loadClass.getDeclaredField("MODULE_ID");
            Field declaredField2 = loadClass.getDeclaredField("MODULE_VERSION");
            if (y.l(declaredField.get((Object) null), str)) {
                return declaredField2.getInt((Object) null);
            }
            String valueOf = String.valueOf(declaredField.get((Object) null));
            Log.e("DynamiteModule", "Module descriptor id '" + valueOf + "' didn't match expected id '" + str + "'");
            return 0;
        } catch (ClassNotFoundException unused) {
            Log.w("DynamiteModule", "Local module descriptor class for " + str + " not found.");
            return 0;
        } catch (Exception e4) {
            Log.e("DynamiteModule", "Failed to load module descriptor class: ".concat(String.valueOf(e4.getMessage())));
            return 0;
        }
    }

    /* JADX WARNING: type inference failed for: r11v0, types: [java.lang.Object, q2.h] */
    /* JADX WARNING: Removed duplicated region for block: B:150:0x02cb  */
    /* JADX WARNING: Removed duplicated region for block: B:151:0x02d1  */
    /* JADX WARNING: Removed duplicated region for block: B:154:0x02da  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static q2.C2599d c(android.content.Context r22, q2.C2598c r23, java.lang.String r24) {
        /*
            r1 = r22
            r2 = r23
            r3 = r24
            java.lang.String r0 = "No acceptable module "
            java.lang.String r4 = "VersionPolicy returned invalid code:"
            java.lang.String r5 = "Selected remote version of "
            java.lang.String r6 = "Selected remote version of "
            java.lang.String r7 = "Considering local module "
            android.content.Context r8 = r1.getApplicationContext()
            if (r8 == 0) goto L_0x02e3
            java.lang.ThreadLocal r9 = f21204k
            java.lang.Object r10 = r9.get()
            q2.h r10 = (q2.C2603h) r10
            q2.h r11 = new q2.h
            r11.<init>()
            r9.set(r11)
            M5.c r12 = f21205l
            java.lang.Object r13 = r12.get()
            java.lang.Long r13 = (java.lang.Long) r13
            long r14 = r13.longValue()
            r16 = 0
            long r18 = android.os.SystemClock.uptimeMillis()     // Catch:{ all -> 0x02c4 }
            r20 = r9
            java.lang.Long r9 = java.lang.Long.valueOf(r18)     // Catch:{ all -> 0x02c4 }
            r12.set(r9)     // Catch:{ all -> 0x02c4 }
            q2.g r9 = f21206m     // Catch:{ all -> 0x02c4 }
            com.google.android.gms.internal.ads.b r9 = r2.b(r1, r3, r9)     // Catch:{ all -> 0x02c4 }
            java.lang.String r12 = "DynamiteModule"
            r18 = r14
            int r14 = r9.f13333a     // Catch:{ all -> 0x0085 }
            int r15 = r9.f13334b     // Catch:{ all -> 0x0085 }
            r21 = r0
            java.lang.StringBuilder r0 = new java.lang.StringBuilder     // Catch:{ all -> 0x0085 }
            r0.<init>(r7)     // Catch:{ all -> 0x0085 }
            r0.append(r3)     // Catch:{ all -> 0x0085 }
            java.lang.String r7 = ":"
            r0.append(r7)     // Catch:{ all -> 0x0085 }
            r0.append(r14)     // Catch:{ all -> 0x0085 }
            java.lang.String r7 = " and remote module "
            r0.append(r7)     // Catch:{ all -> 0x0085 }
            r0.append(r3)     // Catch:{ all -> 0x0085 }
            java.lang.String r7 = ":"
            r0.append(r7)     // Catch:{ all -> 0x0085 }
            r0.append(r15)     // Catch:{ all -> 0x0085 }
            java.lang.String r0 = r0.toString()     // Catch:{ all -> 0x0085 }
            android.util.Log.i(r12, r0)     // Catch:{ all -> 0x0085 }
            int r0 = r9.f13335c     // Catch:{ all -> 0x0085 }
            if (r0 == 0) goto L_0x0297
            r7 = -1
            if (r0 != r7) goto L_0x0088
            int r0 = r9.f13333a     // Catch:{ all -> 0x0085 }
            if (r0 == 0) goto L_0x0297
            r0 = r7
            goto L_0x0088
        L_0x0085:
            r0 = move-exception
            goto L_0x02c7
        L_0x0088:
            r12 = 1
            if (r0 != r12) goto L_0x008f
            int r14 = r9.f13334b     // Catch:{ all -> 0x0085 }
            if (r14 == 0) goto L_0x0297
        L_0x008f:
            if (r0 != r7) goto L_0x00a3
            java.lang.String r0 = "Selected local version of "
            java.lang.String r0 = r0.concat(r3)     // Catch:{ all -> 0x0085 }
            java.lang.String r1 = "DynamiteModule"
            android.util.Log.i(r1, r0)     // Catch:{ all -> 0x0085 }
            q2.d r0 = new q2.d     // Catch:{ all -> 0x0085 }
            r0.<init>(r8)     // Catch:{ all -> 0x0085 }
            goto L_0x0261
        L_0x00a3:
            if (r0 != r12) goto L_0x0285
            int r0 = r9.f13334b     // Catch:{ a -> 0x0218 }
            java.lang.Class<q2.d> r4 = q2.C2599d.class
            monitor-enter(r4)     // Catch:{ RemoteException -> 0x011e, a -> 0x011b, all -> 0x0118 }
            boolean r14 = g(r1)     // Catch:{ all -> 0x0201 }
            if (r14 == 0) goto L_0x0203
            java.lang.Boolean r14 = f21200f     // Catch:{ all -> 0x0201 }
            monitor-exit(r4)     // Catch:{ all -> 0x0201 }
            if (r14 == 0) goto L_0x01f9
            boolean r4 = r14.booleanValue()     // Catch:{ RemoteException -> 0x011e, a -> 0x011b, all -> 0x0118 }
            r14 = 2
            if (r4 == 0) goto L_0x0164
            java.lang.String r4 = "DynamiteModule"
            java.lang.StringBuilder r5 = new java.lang.StringBuilder     // Catch:{ RemoteException -> 0x011e, a -> 0x011b, all -> 0x0118 }
            r5.<init>(r6)     // Catch:{ RemoteException -> 0x011e, a -> 0x011b, all -> 0x0118 }
            r5.append(r3)     // Catch:{ RemoteException -> 0x011e, a -> 0x011b, all -> 0x0118 }
            java.lang.String r6 = ", version >= "
            r5.append(r6)     // Catch:{ RemoteException -> 0x011e, a -> 0x011b, all -> 0x0118 }
            r5.append(r0)     // Catch:{ RemoteException -> 0x011e, a -> 0x011b, all -> 0x0118 }
            java.lang.String r5 = r5.toString()     // Catch:{ RemoteException -> 0x011e, a -> 0x011b, all -> 0x0118 }
            android.util.Log.i(r4, r5)     // Catch:{ RemoteException -> 0x011e, a -> 0x011b, all -> 0x0118 }
            java.lang.Class<q2.d> r4 = q2.C2599d.class
            monitor-enter(r4)     // Catch:{ RemoteException -> 0x011e, a -> 0x011b, all -> 0x0118 }
            q2.j r5 = f21208o     // Catch:{ all -> 0x0161 }
            monitor-exit(r4)     // Catch:{ all -> 0x0161 }
            if (r5 == 0) goto L_0x0159
            java.lang.Object r4 = r20.get()     // Catch:{ RemoteException -> 0x011e, a -> 0x011b, all -> 0x0118 }
            q2.h r4 = (q2.C2603h) r4     // Catch:{ RemoteException -> 0x011e, a -> 0x011b, all -> 0x0118 }
            if (r4 == 0) goto L_0x0151
            android.database.Cursor r6 = r4.f21213a     // Catch:{ RemoteException -> 0x011e, a -> 0x011b, all -> 0x0118 }
            if (r6 == 0) goto L_0x0151
            android.content.Context r6 = r1.getApplicationContext()     // Catch:{ RemoteException -> 0x011e, a -> 0x011b, all -> 0x0118 }
            android.database.Cursor r4 = r4.f21213a     // Catch:{ RemoteException -> 0x011e, a -> 0x011b, all -> 0x0118 }
            p2.b r15 = new p2.b     // Catch:{ RemoteException -> 0x011e, a -> 0x011b, all -> 0x0118 }
            r12 = 0
            r15.<init>(r12)     // Catch:{ RemoteException -> 0x011e, a -> 0x011b, all -> 0x0118 }
            java.lang.Class<q2.d> r12 = q2.C2599d.class
            monitor-enter(r12)     // Catch:{ RemoteException -> 0x011e, a -> 0x011b, all -> 0x0118 }
            int r15 = f21203i     // Catch:{ all -> 0x014e }
            if (r15 < r14) goto L_0x00fe
            r14 = 1
            goto L_0x00ff
        L_0x00fe:
            r14 = 0
        L_0x00ff:
            monitor-exit(r12)     // Catch:{ all -> 0x014e }
            if (r14 == 0) goto L_0x0121
            java.lang.String r12 = "DynamiteModule"
            java.lang.String r14 = "Dynamite loader version >= 2, using loadModule2NoCrashUtils"
            android.util.Log.v(r12, r14)     // Catch:{ RemoteException -> 0x011e, a -> 0x011b, all -> 0x0118 }
            p2.b r12 = new p2.b     // Catch:{ RemoteException -> 0x011e, a -> 0x011b, all -> 0x0118 }
            r12.<init>(r6)     // Catch:{ RemoteException -> 0x011e, a -> 0x011b, all -> 0x0118 }
            p2.b r6 = new p2.b     // Catch:{ RemoteException -> 0x011e, a -> 0x011b, all -> 0x0118 }
            r6.<init>(r4)     // Catch:{ RemoteException -> 0x011e, a -> 0x011b, all -> 0x0118 }
            p2.a r0 = r5.b4(r12, r3, r0, r6)     // Catch:{ RemoteException -> 0x011e, a -> 0x011b, all -> 0x0118 }
            goto L_0x0136
        L_0x0118:
            r0 = move-exception
            goto L_0x020d
        L_0x011b:
            r0 = move-exception
            goto L_0x021a
        L_0x011e:
            r0 = move-exception
            goto L_0x021b
        L_0x0121:
            java.lang.String r12 = "DynamiteModule"
            java.lang.String r14 = "Dynamite loader version < 2, falling back to loadModule2"
            android.util.Log.w(r12, r14)     // Catch:{ RemoteException -> 0x011e, a -> 0x011b, all -> 0x0118 }
            p2.b r12 = new p2.b     // Catch:{ RemoteException -> 0x011e, a -> 0x011b, all -> 0x0118 }
            r12.<init>(r6)     // Catch:{ RemoteException -> 0x011e, a -> 0x011b, all -> 0x0118 }
            p2.b r6 = new p2.b     // Catch:{ RemoteException -> 0x011e, a -> 0x011b, all -> 0x0118 }
            r6.<init>(r4)     // Catch:{ RemoteException -> 0x011e, a -> 0x011b, all -> 0x0118 }
            p2.a r0 = r5.F3(r12, r3, r0, r6)     // Catch:{ RemoteException -> 0x011e, a -> 0x011b, all -> 0x0118 }
        L_0x0136:
            java.lang.Object r0 = p2.C2574b.j2(r0)     // Catch:{ RemoteException -> 0x011e, a -> 0x011b, all -> 0x0118 }
            android.content.Context r0 = (android.content.Context) r0     // Catch:{ RemoteException -> 0x011e, a -> 0x011b, all -> 0x0118 }
            if (r0 == 0) goto L_0x0146
            q2.d r4 = new q2.d     // Catch:{ RemoteException -> 0x011e, a -> 0x011b, all -> 0x0118 }
            r4.<init>(r0)     // Catch:{ RemoteException -> 0x011e, a -> 0x011b, all -> 0x0118 }
        L_0x0143:
            r0 = r4
            goto L_0x0261
        L_0x0146:
            q2.a r0 = new q2.a     // Catch:{ RemoteException -> 0x011e, a -> 0x011b, all -> 0x0118 }
            java.lang.String r4 = "Failed to get module context"
            r0.<init>(r4)     // Catch:{ RemoteException -> 0x011e, a -> 0x011b, all -> 0x0118 }
            throw r0     // Catch:{ RemoteException -> 0x011e, a -> 0x011b, all -> 0x0118 }
        L_0x014e:
            r0 = move-exception
            monitor-exit(r12)     // Catch:{ all -> 0x014e }
            throw r0     // Catch:{ RemoteException -> 0x011e, a -> 0x011b, all -> 0x0118 }
        L_0x0151:
            q2.a r0 = new q2.a     // Catch:{ RemoteException -> 0x011e, a -> 0x011b, all -> 0x0118 }
            java.lang.String r4 = "No result cursor"
            r0.<init>(r4)     // Catch:{ RemoteException -> 0x011e, a -> 0x011b, all -> 0x0118 }
            throw r0     // Catch:{ RemoteException -> 0x011e, a -> 0x011b, all -> 0x0118 }
        L_0x0159:
            q2.a r0 = new q2.a     // Catch:{ RemoteException -> 0x011e, a -> 0x011b, all -> 0x0118 }
            java.lang.String r4 = "DynamiteLoaderV2 was not cached."
            r0.<init>(r4)     // Catch:{ RemoteException -> 0x011e, a -> 0x011b, all -> 0x0118 }
            throw r0     // Catch:{ RemoteException -> 0x011e, a -> 0x011b, all -> 0x0118 }
        L_0x0161:
            r0 = move-exception
            monitor-exit(r4)     // Catch:{ all -> 0x0161 }
            throw r0     // Catch:{ RemoteException -> 0x011e, a -> 0x011b, all -> 0x0118 }
        L_0x0164:
            java.lang.String r4 = "DynamiteModule"
            java.lang.StringBuilder r6 = new java.lang.StringBuilder     // Catch:{ RemoteException -> 0x011e, a -> 0x011b, all -> 0x0118 }
            r6.<init>(r5)     // Catch:{ RemoteException -> 0x011e, a -> 0x011b, all -> 0x0118 }
            r6.append(r3)     // Catch:{ RemoteException -> 0x011e, a -> 0x011b, all -> 0x0118 }
            java.lang.String r5 = ", version >= "
            r6.append(r5)     // Catch:{ RemoteException -> 0x011e, a -> 0x011b, all -> 0x0118 }
            r6.append(r0)     // Catch:{ RemoteException -> 0x011e, a -> 0x011b, all -> 0x0118 }
            java.lang.String r5 = r6.toString()     // Catch:{ RemoteException -> 0x011e, a -> 0x011b, all -> 0x0118 }
            android.util.Log.i(r4, r5)     // Catch:{ RemoteException -> 0x011e, a -> 0x011b, all -> 0x0118 }
            q2.i r4 = h(r1)     // Catch:{ RemoteException -> 0x011e, a -> 0x011b, all -> 0x0118 }
            if (r4 == 0) goto L_0x01f1
            android.os.Parcel r5 = r4.R()     // Catch:{ RemoteException -> 0x011e, a -> 0x011b, all -> 0x0118 }
            r6 = 6
            android.os.Parcel r5 = r4.N(r5, r6)     // Catch:{ RemoteException -> 0x011e, a -> 0x011b, all -> 0x0118 }
            int r6 = r5.readInt()     // Catch:{ RemoteException -> 0x011e, a -> 0x011b, all -> 0x0118 }
            r5.recycle()     // Catch:{ RemoteException -> 0x011e, a -> 0x011b, all -> 0x0118 }
            r5 = 3
            if (r6 < r5) goto L_0x01b7
            java.lang.Object r5 = r20.get()     // Catch:{ RemoteException -> 0x011e, a -> 0x011b, all -> 0x0118 }
            q2.h r5 = (q2.C2603h) r5     // Catch:{ RemoteException -> 0x011e, a -> 0x011b, all -> 0x0118 }
            if (r5 == 0) goto L_0x01af
            p2.b r6 = new p2.b     // Catch:{ RemoteException -> 0x011e, a -> 0x011b, all -> 0x0118 }
            r6.<init>(r1)     // Catch:{ RemoteException -> 0x011e, a -> 0x011b, all -> 0x0118 }
            android.database.Cursor r5 = r5.f21213a     // Catch:{ RemoteException -> 0x011e, a -> 0x011b, all -> 0x0118 }
            p2.b r12 = new p2.b     // Catch:{ RemoteException -> 0x011e, a -> 0x011b, all -> 0x0118 }
            r12.<init>(r5)     // Catch:{ RemoteException -> 0x011e, a -> 0x011b, all -> 0x0118 }
            p2.a r0 = r4.b4(r6, r3, r0, r12)     // Catch:{ RemoteException -> 0x011e, a -> 0x011b, all -> 0x0118 }
            goto L_0x01da
        L_0x01af:
            q2.a r0 = new q2.a     // Catch:{ RemoteException -> 0x011e, a -> 0x011b, all -> 0x0118 }
            java.lang.String r4 = "No cached result cursor holder"
            r0.<init>(r4)     // Catch:{ RemoteException -> 0x011e, a -> 0x011b, all -> 0x0118 }
            throw r0     // Catch:{ RemoteException -> 0x011e, a -> 0x011b, all -> 0x0118 }
        L_0x01b7:
            if (r6 != r14) goto L_0x01ca
            java.lang.String r5 = "DynamiteModule"
            java.lang.String r6 = "IDynamite loader version = 2"
            android.util.Log.w(r5, r6)     // Catch:{ RemoteException -> 0x011e, a -> 0x011b, all -> 0x0118 }
            p2.b r5 = new p2.b     // Catch:{ RemoteException -> 0x011e, a -> 0x011b, all -> 0x0118 }
            r5.<init>(r1)     // Catch:{ RemoteException -> 0x011e, a -> 0x011b, all -> 0x0118 }
            p2.a r0 = r4.c4(r5, r3, r0)     // Catch:{ RemoteException -> 0x011e, a -> 0x011b, all -> 0x0118 }
            goto L_0x01da
        L_0x01ca:
            java.lang.String r5 = "DynamiteModule"
            java.lang.String r6 = "Dynamite loader version < 2, falling back to createModuleContext"
            android.util.Log.w(r5, r6)     // Catch:{ RemoteException -> 0x011e, a -> 0x011b, all -> 0x0118 }
            p2.b r5 = new p2.b     // Catch:{ RemoteException -> 0x011e, a -> 0x011b, all -> 0x0118 }
            r5.<init>(r1)     // Catch:{ RemoteException -> 0x011e, a -> 0x011b, all -> 0x0118 }
            p2.a r0 = r4.F3(r5, r3, r0)     // Catch:{ RemoteException -> 0x011e, a -> 0x011b, all -> 0x0118 }
        L_0x01da:
            java.lang.Object r0 = p2.C2574b.j2(r0)     // Catch:{ RemoteException -> 0x011e, a -> 0x011b, all -> 0x0118 }
            if (r0 == 0) goto L_0x01e9
            q2.d r4 = new q2.d     // Catch:{ RemoteException -> 0x011e, a -> 0x011b, all -> 0x0118 }
            android.content.Context r0 = (android.content.Context) r0     // Catch:{ RemoteException -> 0x011e, a -> 0x011b, all -> 0x0118 }
            r4.<init>(r0)     // Catch:{ RemoteException -> 0x011e, a -> 0x011b, all -> 0x0118 }
            goto L_0x0143
        L_0x01e9:
            q2.a r0 = new q2.a     // Catch:{ RemoteException -> 0x011e, a -> 0x011b, all -> 0x0118 }
            java.lang.String r4 = "Failed to load remote module."
            r0.<init>(r4)     // Catch:{ RemoteException -> 0x011e, a -> 0x011b, all -> 0x0118 }
            throw r0     // Catch:{ RemoteException -> 0x011e, a -> 0x011b, all -> 0x0118 }
        L_0x01f1:
            q2.a r0 = new q2.a     // Catch:{ RemoteException -> 0x011e, a -> 0x011b, all -> 0x0118 }
            java.lang.String r4 = "Failed to create IDynamiteLoader."
            r0.<init>(r4)     // Catch:{ RemoteException -> 0x011e, a -> 0x011b, all -> 0x0118 }
            throw r0     // Catch:{ RemoteException -> 0x011e, a -> 0x011b, all -> 0x0118 }
        L_0x01f9:
            q2.a r0 = new q2.a     // Catch:{ RemoteException -> 0x011e, a -> 0x011b, all -> 0x0118 }
            java.lang.String r4 = "Failed to determine which loading route to use."
            r0.<init>(r4)     // Catch:{ RemoteException -> 0x011e, a -> 0x011b, all -> 0x0118 }
            throw r0     // Catch:{ RemoteException -> 0x011e, a -> 0x011b, all -> 0x0118 }
        L_0x0201:
            r0 = move-exception
            goto L_0x020b
        L_0x0203:
            q2.a r0 = new q2.a     // Catch:{ all -> 0x0201 }
            java.lang.String r5 = "Remote loading disabled"
            r0.<init>(r5)     // Catch:{ all -> 0x0201 }
            throw r0     // Catch:{ all -> 0x0201 }
        L_0x020b:
            monitor-exit(r4)     // Catch:{ all -> 0x0201 }
            throw r0     // Catch:{ RemoteException -> 0x011e, a -> 0x011b, all -> 0x0118 }
        L_0x020d:
            m2.b.a(r1, r0)     // Catch:{ a -> 0x0218 }
            q2.a r4 = new q2.a     // Catch:{ a -> 0x0218 }
            java.lang.String r5 = "Failed to load remote module."
            r4.<init>(r5, r0)     // Catch:{ a -> 0x0218 }
            throw r4     // Catch:{ a -> 0x0218 }
        L_0x0218:
            r0 = move-exception
            goto L_0x0223
        L_0x021a:
            throw r0     // Catch:{ a -> 0x0218 }
        L_0x021b:
            q2.a r4 = new q2.a     // Catch:{ a -> 0x0218 }
            java.lang.String r5 = "Failed to load remote module."
            r4.<init>(r5, r0)     // Catch:{ a -> 0x0218 }
            throw r4     // Catch:{ a -> 0x0218 }
        L_0x0223:
            java.lang.String r4 = "DynamiteModule"
            java.lang.String r5 = r0.getMessage()     // Catch:{ all -> 0x0085 }
            java.lang.StringBuilder r6 = new java.lang.StringBuilder     // Catch:{ all -> 0x0085 }
            r6.<init>()     // Catch:{ all -> 0x0085 }
            java.lang.String r12 = "Failed to load remote module: "
            r6.append(r12)     // Catch:{ all -> 0x0085 }
            r6.append(r5)     // Catch:{ all -> 0x0085 }
            java.lang.String r5 = r6.toString()     // Catch:{ all -> 0x0085 }
            android.util.Log.w(r4, r5)     // Catch:{ all -> 0x0085 }
            int r4 = r9.f13333a     // Catch:{ all -> 0x0085 }
            if (r4 == 0) goto L_0x027d
            C3.c r5 = new C3.c     // Catch:{ all -> 0x0085 }
            r6 = 12
            r9 = 0
            r5.<init>((int) r4, (int) r6, (byte) r9)     // Catch:{ all -> 0x0085 }
            com.google.android.gms.internal.ads.b r1 = r2.b(r1, r3, r5)     // Catch:{ all -> 0x0085 }
            int r1 = r1.f13335c     // Catch:{ all -> 0x0085 }
            if (r1 != r7) goto L_0x027d
            java.lang.String r0 = "Selected local version of "
            java.lang.String r0 = r0.concat(r3)     // Catch:{ all -> 0x0085 }
            java.lang.String r1 = "DynamiteModule"
            android.util.Log.i(r1, r0)     // Catch:{ all -> 0x0085 }
            q2.d r0 = new q2.d     // Catch:{ all -> 0x0085 }
            r0.<init>(r8)     // Catch:{ all -> 0x0085 }
        L_0x0261:
            int r1 = (r18 > r16 ? 1 : (r18 == r16 ? 0 : -1))
            if (r1 != 0) goto L_0x026b
            M5.c r1 = f21205l
            r1.remove()
            goto L_0x0270
        L_0x026b:
            M5.c r1 = f21205l
            r1.set(r13)
        L_0x0270:
            android.database.Cursor r1 = r11.f21213a
            if (r1 == 0) goto L_0x0277
            r1.close()
        L_0x0277:
            java.lang.ThreadLocal r1 = f21204k
            r1.set(r10)
            return r0
        L_0x027d:
            q2.a r1 = new q2.a     // Catch:{ all -> 0x0085 }
            java.lang.String r2 = "Remote load failed. No local fallback found."
            r1.<init>(r2, r0)     // Catch:{ all -> 0x0085 }
            throw r1     // Catch:{ all -> 0x0085 }
        L_0x0285:
            q2.a r1 = new q2.a     // Catch:{ all -> 0x0085 }
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch:{ all -> 0x0085 }
            r2.<init>(r4)     // Catch:{ all -> 0x0085 }
            r2.append(r0)     // Catch:{ all -> 0x0085 }
            java.lang.String r0 = r2.toString()     // Catch:{ all -> 0x0085 }
            r1.<init>(r0)     // Catch:{ all -> 0x0085 }
            throw r1     // Catch:{ all -> 0x0085 }
        L_0x0297:
            q2.a r0 = new q2.a     // Catch:{ all -> 0x0085 }
            int r1 = r9.f13333a     // Catch:{ all -> 0x0085 }
            int r2 = r9.f13334b     // Catch:{ all -> 0x0085 }
            java.lang.StringBuilder r4 = new java.lang.StringBuilder     // Catch:{ all -> 0x0085 }
            r5 = r21
            r4.<init>(r5)     // Catch:{ all -> 0x0085 }
            r4.append(r3)     // Catch:{ all -> 0x0085 }
            java.lang.String r3 = " found. Local version is "
            r4.append(r3)     // Catch:{ all -> 0x0085 }
            r4.append(r1)     // Catch:{ all -> 0x0085 }
            java.lang.String r1 = " and remote version is "
            r4.append(r1)     // Catch:{ all -> 0x0085 }
            r4.append(r2)     // Catch:{ all -> 0x0085 }
            java.lang.String r1 = "."
            r4.append(r1)     // Catch:{ all -> 0x0085 }
            java.lang.String r1 = r4.toString()     // Catch:{ all -> 0x0085 }
            r0.<init>(r1)     // Catch:{ all -> 0x0085 }
            throw r0     // Catch:{ all -> 0x0085 }
        L_0x02c4:
            r0 = move-exception
            r18 = r14
        L_0x02c7:
            int r1 = (r18 > r16 ? 1 : (r18 == r16 ? 0 : -1))
            if (r1 != 0) goto L_0x02d1
            M5.c r1 = f21205l
            r1.remove()
            goto L_0x02d6
        L_0x02d1:
            M5.c r1 = f21205l
            r1.set(r13)
        L_0x02d6:
            android.database.Cursor r1 = r11.f21213a
            if (r1 == 0) goto L_0x02dd
            r1.close()
        L_0x02dd:
            java.lang.ThreadLocal r1 = f21204k
            r1.set(r10)
            throw r0
        L_0x02e3:
            q2.a r0 = new q2.a
            java.lang.String r1 = "null application Context"
            r0.<init>(r1)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: q2.C2599d.c(android.content.Context, q2.c, java.lang.String):q2.d");
    }

    /*  JADX ERROR: IndexOutOfBoundsException in pass: RegionMakerVisitor
        java.lang.IndexOutOfBoundsException: Index: 0, Size: 0
        	at java.util.ArrayList.rangeCheck(ArrayList.java:659)
        	at java.util.ArrayList.get(ArrayList.java:435)
        	at jadx.core.dex.nodes.InsnNode.getArg(InsnNode.java:101)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverseMonitorExits(RegionMaker.java:611)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverseMonitorExits(RegionMaker.java:619)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverseMonitorExits(RegionMaker.java:619)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverseMonitorExits(RegionMaker.java:619)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverseMonitorExits(RegionMaker.java:619)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverseMonitorExits(RegionMaker.java:619)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverseMonitorExits(RegionMaker.java:619)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverseMonitorExits(RegionMaker.java:619)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverseMonitorExits(RegionMaker.java:619)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverseMonitorExits(RegionMaker.java:619)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverseMonitorExits(RegionMaker.java:619)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverseMonitorExits(RegionMaker.java:619)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverseMonitorExits(RegionMaker.java:619)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverseMonitorExits(RegionMaker.java:619)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverseMonitorExits(RegionMaker.java:619)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverseMonitorExits(RegionMaker.java:619)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverseMonitorExits(RegionMaker.java:619)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverseMonitorExits(RegionMaker.java:619)
        	at jadx.core.dex.visitors.regions.RegionMaker.processMonitorEnter(RegionMaker.java:561)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverse(RegionMaker.java:133)
        	at jadx.core.dex.visitors.regions.RegionMaker.makeRegion(RegionMaker.java:86)
        	at jadx.core.dex.visitors.regions.RegionMaker.processIf(RegionMaker.java:693)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverse(RegionMaker.java:123)
        	at jadx.core.dex.visitors.regions.RegionMaker.makeRegion(RegionMaker.java:86)
        	at jadx.core.dex.visitors.regions.RegionMaker.processMonitorEnter(RegionMaker.java:598)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverse(RegionMaker.java:133)
        	at jadx.core.dex.visitors.regions.RegionMaker.makeRegion(RegionMaker.java:86)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:49)
        */
    /* JADX WARNING: Unknown top exception splitter block from list: {B:51:0x00a2=Splitter:B:51:0x00a2, B:32:0x005c=Splitter:B:32:0x005c, B:18:0x003f=Splitter:B:18:0x003f} */
    public static int d(android.content.Context r11, java.lang.String r12, boolean r13) {
        /*
            java.lang.Class<q2.d> r0 = q2.C2599d.class
            monitor-enter(r0)     // Catch:{ all -> 0x00eb }
            java.lang.Boolean r1 = f21200f     // Catch:{ all -> 0x004c }
            r2 = 1
            r3 = 0
            r4 = 0
            if (r1 != 0) goto L_0x00df
            android.content.Context r1 = r11.getApplicationContext()     // Catch:{ ClassNotFoundException -> 0x00c0, IllegalAccessException -> 0x00be, NoSuchFieldException -> 0x00bc }
            java.lang.ClassLoader r1 = r1.getClassLoader()     // Catch:{ ClassNotFoundException -> 0x00c0, IllegalAccessException -> 0x00be, NoSuchFieldException -> 0x00bc }
            java.lang.Class<com.google.android.gms.dynamite.DynamiteModule$DynamiteLoaderClassLoader> r5 = com.google.android.gms.dynamite.DynamiteModule$DynamiteLoaderClassLoader.class
            java.lang.String r5 = r5.getName()     // Catch:{ ClassNotFoundException -> 0x00c0, IllegalAccessException -> 0x00be, NoSuchFieldException -> 0x00bc }
            java.lang.Class r1 = r1.loadClass(r5)     // Catch:{ ClassNotFoundException -> 0x00c0, IllegalAccessException -> 0x00be, NoSuchFieldException -> 0x00bc }
            java.lang.String r5 = "sClassLoader"
            java.lang.reflect.Field r1 = r1.getDeclaredField(r5)     // Catch:{ ClassNotFoundException -> 0x00c0, IllegalAccessException -> 0x00be, NoSuchFieldException -> 0x00bc }
            java.lang.Class r5 = r1.getDeclaringClass()     // Catch:{ ClassNotFoundException -> 0x00c0, IllegalAccessException -> 0x00be, NoSuchFieldException -> 0x00bc }
            monitor-enter(r5)     // Catch:{ ClassNotFoundException -> 0x00c0, IllegalAccessException -> 0x00be, NoSuchFieldException -> 0x00bc }
            java.lang.Object r6 = r1.get(r4)     // Catch:{ all -> 0x0037 }
            java.lang.ClassLoader r6 = (java.lang.ClassLoader) r6     // Catch:{ all -> 0x0037 }
            java.lang.ClassLoader r7 = java.lang.ClassLoader.getSystemClassLoader()     // Catch:{ all -> 0x0037 }
            if (r6 != r7) goto L_0x003a
            java.lang.Boolean r1 = java.lang.Boolean.FALSE     // Catch:{ all -> 0x0037 }
            goto L_0x00b8
        L_0x0037:
            r1 = move-exception
            goto L_0x00ba
        L_0x003a:
            if (r6 == 0) goto L_0x0043
            f(r6)     // Catch:{ a -> 0x003f }
        L_0x003f:
            java.lang.Boolean r1 = java.lang.Boolean.TRUE     // Catch:{ all -> 0x0037 }
            goto L_0x00b8
        L_0x0043:
            boolean r6 = g(r11)     // Catch:{ all -> 0x0037 }
            if (r6 != 0) goto L_0x004f
            monitor-exit(r5)     // Catch:{ all -> 0x0037 }
            monitor-exit(r0)     // Catch:{ all -> 0x004c }
            return r3
        L_0x004c:
            r12 = move-exception
            goto L_0x0227
        L_0x004f:
            boolean r6 = f21202h     // Catch:{ all -> 0x0037 }
            if (r6 != 0) goto L_0x00af
            java.lang.Boolean r6 = java.lang.Boolean.TRUE     // Catch:{ all -> 0x0037 }
            boolean r7 = r6.equals(r4)     // Catch:{ all -> 0x0037 }
            if (r7 == 0) goto L_0x005c
            goto L_0x00af
        L_0x005c:
            int r7 = e(r11, r12, r13, r2)     // Catch:{ a -> 0x00a5 }
            java.lang.String r8 = f21201g     // Catch:{ a -> 0x00a5 }
            if (r8 == 0) goto L_0x00a2
            boolean r8 = r8.isEmpty()     // Catch:{ a -> 0x00a5 }
            if (r8 == 0) goto L_0x006b
            goto L_0x00a2
        L_0x006b:
            java.lang.ClassLoader r8 = q2.C2600e.m()     // Catch:{ a -> 0x00a5 }
            if (r8 == 0) goto L_0x0072
            goto L_0x0097
        L_0x0072:
            int r8 = android.os.Build.VERSION.SDK_INT     // Catch:{ a -> 0x00a5 }
            r9 = 29
            if (r8 < r9) goto L_0x0089
            O1.j.b()     // Catch:{ a -> 0x00a5 }
            java.lang.String r8 = f21201g     // Catch:{ a -> 0x00a5 }
            i2.y.h(r8)     // Catch:{ a -> 0x00a5 }
            java.lang.ClassLoader r9 = java.lang.ClassLoader.getSystemClassLoader()     // Catch:{ a -> 0x00a5 }
            dalvik.system.DelegateLastClassLoader r8 = O1.j.a(r9, r8)     // Catch:{ a -> 0x00a5 }
            goto L_0x0097
        L_0x0089:
            q2.f r8 = new q2.f     // Catch:{ a -> 0x00a5 }
            java.lang.String r9 = f21201g     // Catch:{ a -> 0x00a5 }
            i2.y.h(r9)     // Catch:{ a -> 0x00a5 }
            java.lang.ClassLoader r10 = java.lang.ClassLoader.getSystemClassLoader()     // Catch:{ a -> 0x00a5 }
            r8.<init>(r9, r10)     // Catch:{ a -> 0x00a5 }
        L_0x0097:
            f(r8)     // Catch:{ a -> 0x00a5 }
            r1.set(r4, r8)     // Catch:{ a -> 0x00a5 }
            f21200f = r6     // Catch:{ a -> 0x00a5 }
            monitor-exit(r5)     // Catch:{ all -> 0x0037 }
            monitor-exit(r0)     // Catch:{ all -> 0x004c }
            return r7
        L_0x00a2:
            monitor-exit(r5)     // Catch:{ all -> 0x0037 }
            monitor-exit(r0)     // Catch:{ all -> 0x004c }
            return r7
        L_0x00a5:
            java.lang.ClassLoader r6 = java.lang.ClassLoader.getSystemClassLoader()     // Catch:{ all -> 0x0037 }
            r1.set(r4, r6)     // Catch:{ all -> 0x0037 }
            java.lang.Boolean r1 = java.lang.Boolean.FALSE     // Catch:{ all -> 0x0037 }
            goto L_0x00b8
        L_0x00af:
            java.lang.ClassLoader r6 = java.lang.ClassLoader.getSystemClassLoader()     // Catch:{ all -> 0x0037 }
            r1.set(r4, r6)     // Catch:{ all -> 0x0037 }
            java.lang.Boolean r1 = java.lang.Boolean.FALSE     // Catch:{ all -> 0x0037 }
        L_0x00b8:
            monitor-exit(r5)     // Catch:{ all -> 0x0037 }
            goto L_0x00dd
        L_0x00ba:
            monitor-exit(r5)     // Catch:{ all -> 0x0037 }
            throw r1     // Catch:{ ClassNotFoundException -> 0x00c0, IllegalAccessException -> 0x00be, NoSuchFieldException -> 0x00bc }
        L_0x00bc:
            r1 = move-exception
            goto L_0x00c1
        L_0x00be:
            r1 = move-exception
            goto L_0x00c1
        L_0x00c0:
            r1 = move-exception
        L_0x00c1:
            java.lang.String r5 = "DynamiteModule"
            java.lang.String r1 = r1.toString()     // Catch:{ all -> 0x004c }
            java.lang.StringBuilder r6 = new java.lang.StringBuilder     // Catch:{ all -> 0x004c }
            r6.<init>()     // Catch:{ all -> 0x004c }
            java.lang.String r7 = "Failed to load module via V2: "
            r6.append(r7)     // Catch:{ all -> 0x004c }
            r6.append(r1)     // Catch:{ all -> 0x004c }
            java.lang.String r1 = r6.toString()     // Catch:{ all -> 0x004c }
            android.util.Log.w(r5, r1)     // Catch:{ all -> 0x004c }
            java.lang.Boolean r1 = java.lang.Boolean.FALSE     // Catch:{ all -> 0x004c }
        L_0x00dd:
            f21200f = r1     // Catch:{ all -> 0x004c }
        L_0x00df:
            monitor-exit(r0)     // Catch:{ all -> 0x004c }
            boolean r0 = r1.booleanValue()     // Catch:{ all -> 0x00eb }
            if (r0 == 0) goto L_0x010a
            int r11 = e(r11, r12, r13, r3)     // Catch:{ a -> 0x00ee }
            return r11
        L_0x00eb:
            r12 = move-exception
            goto L_0x0229
        L_0x00ee:
            r12 = move-exception
            java.lang.String r13 = "DynamiteModule"
            java.lang.String r12 = r12.getMessage()     // Catch:{ all -> 0x00eb }
            java.lang.StringBuilder r0 = new java.lang.StringBuilder     // Catch:{ all -> 0x00eb }
            r0.<init>()     // Catch:{ all -> 0x00eb }
            java.lang.String r1 = "Failed to retrieve remote module version: "
            r0.append(r1)     // Catch:{ all -> 0x00eb }
            r0.append(r12)     // Catch:{ all -> 0x00eb }
            java.lang.String r12 = r0.toString()     // Catch:{ all -> 0x00eb }
            android.util.Log.w(r13, r12)     // Catch:{ all -> 0x00eb }
            return r3
        L_0x010a:
            q2.i r0 = h(r11)     // Catch:{ all -> 0x00eb }
            if (r0 != 0) goto L_0x0112
            goto L_0x021e
        L_0x0112:
            android.os.Parcel r1 = r0.R()     // Catch:{ RemoteException -> 0x0139 }
            r5 = 6
            android.os.Parcel r1 = r0.N(r1, r5)     // Catch:{ RemoteException -> 0x0139 }
            int r5 = r1.readInt()     // Catch:{ RemoteException -> 0x0139 }
            r1.recycle()     // Catch:{ RemoteException -> 0x0139 }
            r1 = 3
            if (r5 < r1) goto L_0x01ae
            java.lang.ThreadLocal r1 = f21204k     // Catch:{ RemoteException -> 0x0139 }
            java.lang.Object r5 = r1.get()     // Catch:{ RemoteException -> 0x0139 }
            q2.h r5 = (q2.C2603h) r5     // Catch:{ RemoteException -> 0x0139 }
            if (r5 == 0) goto L_0x013c
            android.database.Cursor r5 = r5.f21213a     // Catch:{ RemoteException -> 0x0139 }
            if (r5 == 0) goto L_0x013c
            int r3 = r5.getInt(r3)     // Catch:{ RemoteException -> 0x0139 }
            goto L_0x021e
        L_0x0139:
            r12 = move-exception
            goto L_0x01fe
        L_0x013c:
            p2.b r5 = new p2.b     // Catch:{ RemoteException -> 0x0139 }
            r5.<init>(r11)     // Catch:{ RemoteException -> 0x0139 }
            M5.c r6 = f21205l     // Catch:{ RemoteException -> 0x0139 }
            java.lang.Object r6 = r6.get()     // Catch:{ RemoteException -> 0x0139 }
            java.lang.Long r6 = (java.lang.Long) r6     // Catch:{ RemoteException -> 0x0139 }
            long r6 = r6.longValue()     // Catch:{ RemoteException -> 0x0139 }
            android.os.Parcel r8 = r0.R()     // Catch:{ RemoteException -> 0x0139 }
            v2.C2752a.c(r8, r5)     // Catch:{ RemoteException -> 0x0139 }
            r8.writeString(r12)     // Catch:{ RemoteException -> 0x0139 }
            r8.writeInt(r13)     // Catch:{ RemoteException -> 0x0139 }
            r8.writeLong(r6)     // Catch:{ RemoteException -> 0x0139 }
            r12 = 7
            android.os.Parcel r12 = r0.N(r8, r12)     // Catch:{ RemoteException -> 0x0139 }
            p2.a r12 = A.d.n(r12)     // Catch:{ RemoteException -> 0x0139 }
            java.lang.Object r12 = p2.C2574b.j2(r12)     // Catch:{ RemoteException -> 0x0139 }
            android.database.Cursor r12 = (android.database.Cursor) r12     // Catch:{ RemoteException -> 0x0139 }
            if (r12 == 0) goto L_0x019b
            boolean r13 = r12.moveToFirst()     // Catch:{ RemoteException -> 0x0199, all -> 0x0197 }
            if (r13 != 0) goto L_0x0175
            goto L_0x019b
        L_0x0175:
            int r13 = r12.getInt(r3)     // Catch:{ RemoteException -> 0x0199, all -> 0x0197 }
            if (r13 <= 0) goto L_0x018e
            java.lang.Object r0 = r1.get()     // Catch:{ RemoteException -> 0x0199, all -> 0x0197 }
            q2.h r0 = (q2.C2603h) r0     // Catch:{ RemoteException -> 0x0199, all -> 0x0197 }
            if (r0 == 0) goto L_0x018a
            android.database.Cursor r1 = r0.f21213a     // Catch:{ RemoteException -> 0x0199, all -> 0x0197 }
            if (r1 != 0) goto L_0x018a
            r0.f21213a = r12     // Catch:{ RemoteException -> 0x0199, all -> 0x0197 }
            goto L_0x018b
        L_0x018a:
            r2 = r3
        L_0x018b:
            if (r2 == 0) goto L_0x018e
            goto L_0x018f
        L_0x018e:
            r4 = r12
        L_0x018f:
            if (r4 == 0) goto L_0x0194
            r4.close()     // Catch:{ all -> 0x00eb }
        L_0x0194:
            r3 = r13
            goto L_0x021e
        L_0x0197:
            r13 = move-exception
            goto L_0x01a9
        L_0x0199:
            r13 = move-exception
            goto L_0x01ac
        L_0x019b:
            java.lang.String r13 = "DynamiteModule"
            java.lang.String r0 = "Failed to retrieve remote module version."
            android.util.Log.w(r13, r0)     // Catch:{ RemoteException -> 0x0199, all -> 0x0197 }
            if (r12 == 0) goto L_0x021e
            r12.close()     // Catch:{ all -> 0x00eb }
            goto L_0x021e
        L_0x01a9:
            r4 = r12
            goto L_0x0221
        L_0x01ac:
            r4 = r12
            goto L_0x01ff
        L_0x01ae:
            r2 = 2
            if (r5 != r2) goto L_0x01d7
            java.lang.String r1 = "DynamiteModule"
            java.lang.String r2 = "IDynamite loader version = 2, no high precision latency measurement."
            android.util.Log.w(r1, r2)     // Catch:{ RemoteException -> 0x0139 }
            p2.b r1 = new p2.b     // Catch:{ RemoteException -> 0x0139 }
            r1.<init>(r11)     // Catch:{ RemoteException -> 0x0139 }
            android.os.Parcel r2 = r0.R()     // Catch:{ RemoteException -> 0x0139 }
            v2.C2752a.c(r2, r1)     // Catch:{ RemoteException -> 0x0139 }
            r2.writeString(r12)     // Catch:{ RemoteException -> 0x0139 }
            r2.writeInt(r13)     // Catch:{ RemoteException -> 0x0139 }
            r12 = 5
            android.os.Parcel r12 = r0.N(r2, r12)     // Catch:{ RemoteException -> 0x0139 }
            int r13 = r12.readInt()     // Catch:{ RemoteException -> 0x0139 }
            r12.recycle()     // Catch:{ RemoteException -> 0x0139 }
            goto L_0x0194
        L_0x01d7:
            java.lang.String r2 = "DynamiteModule"
            java.lang.String r5 = "IDynamite loader version < 2, falling back to getModuleVersion2"
            android.util.Log.w(r2, r5)     // Catch:{ RemoteException -> 0x0139 }
            p2.b r2 = new p2.b     // Catch:{ RemoteException -> 0x0139 }
            r2.<init>(r11)     // Catch:{ RemoteException -> 0x0139 }
            android.os.Parcel r5 = r0.R()     // Catch:{ RemoteException -> 0x0139 }
            v2.C2752a.c(r5, r2)     // Catch:{ RemoteException -> 0x0139 }
            r5.writeString(r12)     // Catch:{ RemoteException -> 0x0139 }
            r5.writeInt(r13)     // Catch:{ RemoteException -> 0x0139 }
            android.os.Parcel r12 = r0.N(r5, r1)     // Catch:{ RemoteException -> 0x0139 }
            int r13 = r12.readInt()     // Catch:{ RemoteException -> 0x0139 }
            r12.recycle()     // Catch:{ RemoteException -> 0x0139 }
            goto L_0x0194
        L_0x01fc:
            r13 = r12
            goto L_0x0221
        L_0x01fe:
            r13 = r12
        L_0x01ff:
            java.lang.String r12 = "DynamiteModule"
            java.lang.String r13 = r13.getMessage()     // Catch:{ all -> 0x021f }
            java.lang.StringBuilder r0 = new java.lang.StringBuilder     // Catch:{ all -> 0x021f }
            r0.<init>()     // Catch:{ all -> 0x021f }
            java.lang.String r1 = "Failed to retrieve remote module version: "
            r0.append(r1)     // Catch:{ all -> 0x021f }
            r0.append(r13)     // Catch:{ all -> 0x021f }
            java.lang.String r13 = r0.toString()     // Catch:{ all -> 0x021f }
            android.util.Log.w(r12, r13)     // Catch:{ all -> 0x021f }
            if (r4 == 0) goto L_0x021e
            r4.close()     // Catch:{ all -> 0x00eb }
        L_0x021e:
            return r3
        L_0x021f:
            r12 = move-exception
            goto L_0x01fc
        L_0x0221:
            if (r4 == 0) goto L_0x0226
            r4.close()     // Catch:{ all -> 0x00eb }
        L_0x0226:
            throw r13     // Catch:{ all -> 0x00eb }
        L_0x0227:
            monitor-exit(r0)     // Catch:{ all -> 0x004c }
            throw r12     // Catch:{ all -> 0x00eb }
        L_0x0229:
            m2.b.a(r11, r12)
            throw r12
        */
        throw new UnsupportedOperationException("Method not decompiled: q2.C2599d.d(android.content.Context, java.lang.String, boolean):int");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:90:0x0134, code lost:
        if (r5 != false) goto L_0x0141;
     */
    /* JADX WARNING: Missing exception handler attribute for start block: B:13:0x0055 */
    /* JADX WARNING: Removed duplicated region for block: B:125:0x018e  */
    /* JADX WARNING: Removed duplicated region for block: B:60:0x00e4 A[SYNTHETIC, Splitter:B:60:0x00e4] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static int e(android.content.Context r12, java.lang.String r13, boolean r14, boolean r15) {
        /*
            r1 = 0
            M5.c r0 = f21205l     // Catch:{ Exception -> 0x0151 }
            java.lang.Object r0 = r0.get()     // Catch:{ Exception -> 0x0151 }
            java.lang.Long r0 = (java.lang.Long) r0     // Catch:{ Exception -> 0x0151 }
            long r2 = r0.longValue()     // Catch:{ Exception -> 0x0151 }
            java.lang.String r0 = "api_force_staging"
            java.lang.String r4 = "api"
            r5 = 1
            if (r5 == r14) goto L_0x0015
            r0 = r4
        L_0x0015:
            android.net.Uri$Builder r14 = new android.net.Uri$Builder     // Catch:{ Exception -> 0x0151 }
            r14.<init>()     // Catch:{ Exception -> 0x0151 }
            java.lang.String r4 = "content"
            android.net.Uri$Builder r14 = r14.scheme(r4)     // Catch:{ Exception -> 0x0151 }
            java.lang.String r4 = "com.google.android.gms.chimera"
            android.net.Uri$Builder r14 = r14.authority(r4)     // Catch:{ Exception -> 0x0151 }
            android.net.Uri$Builder r14 = r14.path(r0)     // Catch:{ Exception -> 0x0151 }
            android.net.Uri$Builder r13 = r14.appendPath(r13)     // Catch:{ Exception -> 0x0151 }
            java.lang.String r14 = "requestStartUptime"
            java.lang.String r0 = java.lang.String.valueOf(r2)     // Catch:{ Exception -> 0x0151 }
            android.net.Uri$Builder r13 = r13.appendQueryParameter(r14, r0)     // Catch:{ Exception -> 0x0151 }
            android.net.Uri r7 = r13.build()     // Catch:{ Exception -> 0x0151 }
            android.content.ContentResolver r12 = r12.getContentResolver()     // Catch:{ Exception -> 0x0151 }
            android.content.ContentProviderClient r6 = r12.acquireUnstableContentProviderClient(r7)     // Catch:{ Exception -> 0x0151 }
            r12 = 0
            r13 = 2
            if (r6 != 0) goto L_0x004b
        L_0x0048:
            r3 = r1
            goto L_0x00e2
        L_0x004b:
            r8 = 0
            r9 = 0
            r10 = 0
            r11 = 0
            android.database.Cursor r14 = r6.query(r7, r8, r9, r10, r11)     // Catch:{ RemoteException -> 0x0055, all -> 0x00d1 }
            if (r14 != 0) goto L_0x0059
        L_0x0055:
            r6.release()     // Catch:{ Exception -> 0x0151 }
            goto L_0x0048
        L_0x0059:
            int r0 = r14.getCount()     // Catch:{ all -> 0x008f }
            int r2 = r14.getColumnCount()     // Catch:{ all -> 0x008f }
            android.database.MatrixCursor r3 = new android.database.MatrixCursor     // Catch:{ all -> 0x008f }
            java.lang.String[] r4 = r14.getColumnNames()     // Catch:{ all -> 0x008f }
            r3.<init>(r4, r0)     // Catch:{ all -> 0x008f }
            r4 = r12
        L_0x006b:
            if (r4 >= r0) goto L_0x00ca
            boolean r7 = r14.moveToPosition(r4)     // Catch:{ all -> 0x008f }
            if (r7 == 0) goto L_0x00c2
            java.lang.Object[] r7 = new java.lang.Object[r2]     // Catch:{ all -> 0x008f }
            r8 = r12
        L_0x0076:
            if (r8 >= r2) goto L_0x00bc
            int r9 = r14.getType(r8)     // Catch:{ all -> 0x008f }
            if (r9 == 0) goto L_0x00b7
            if (r9 == r5) goto L_0x00ac
            if (r9 == r13) goto L_0x00a1
            r10 = 3
            if (r9 == r10) goto L_0x009a
            r10 = 4
            if (r9 != r10) goto L_0x0092
            byte[] r9 = r14.getBlob(r8)     // Catch:{ all -> 0x008f }
            r7[r8] = r9     // Catch:{ all -> 0x008f }
            goto L_0x00b9
        L_0x008f:
            r0 = move-exception
            r2 = r0
            goto L_0x00d4
        L_0x0092:
            android.os.RemoteException r0 = new android.os.RemoteException     // Catch:{ all -> 0x008f }
            java.lang.String r2 = "Unknown column type"
            r0.<init>(r2)     // Catch:{ all -> 0x008f }
            throw r0     // Catch:{ all -> 0x008f }
        L_0x009a:
            java.lang.String r9 = r14.getString(r8)     // Catch:{ all -> 0x008f }
            r7[r8] = r9     // Catch:{ all -> 0x008f }
            goto L_0x00b9
        L_0x00a1:
            double r9 = r14.getDouble(r8)     // Catch:{ all -> 0x008f }
            java.lang.Double r9 = java.lang.Double.valueOf(r9)     // Catch:{ all -> 0x008f }
            r7[r8] = r9     // Catch:{ all -> 0x008f }
            goto L_0x00b9
        L_0x00ac:
            long r9 = r14.getLong(r8)     // Catch:{ all -> 0x008f }
            java.lang.Long r9 = java.lang.Long.valueOf(r9)     // Catch:{ all -> 0x008f }
            r7[r8] = r9     // Catch:{ all -> 0x008f }
            goto L_0x00b9
        L_0x00b7:
            r7[r8] = r1     // Catch:{ all -> 0x008f }
        L_0x00b9:
            int r8 = r8 + 1
            goto L_0x0076
        L_0x00bc:
            r3.addRow(r7)     // Catch:{ all -> 0x008f }
            int r4 = r4 + 1
            goto L_0x006b
        L_0x00c2:
            android.os.RemoteException r0 = new android.os.RemoteException     // Catch:{ all -> 0x008f }
            java.lang.String r2 = "Cursor read incomplete (ContentProvider dead?)"
            r0.<init>(r2)     // Catch:{ all -> 0x008f }
            throw r0     // Catch:{ all -> 0x008f }
        L_0x00ca:
            r14.close()     // Catch:{ RemoteException -> 0x0055, all -> 0x00d1 }
            r6.release()     // Catch:{ Exception -> 0x0151 }
            goto L_0x00e2
        L_0x00d1:
            r0 = move-exception
            r12 = r0
            goto L_0x00de
        L_0x00d4:
            r14.close()     // Catch:{ all -> 0x00d8 }
            goto L_0x00dd
        L_0x00d8:
            r0 = move-exception
            r14 = r0
            r2.addSuppressed(r14)     // Catch:{ RemoteException -> 0x0055, all -> 0x00d1 }
        L_0x00dd:
            throw r2     // Catch:{ RemoteException -> 0x0055, all -> 0x00d1 }
        L_0x00de:
            r6.release()     // Catch:{ Exception -> 0x0151 }
            throw r12     // Catch:{ Exception -> 0x0151 }
        L_0x00e2:
            if (r3 == 0) goto L_0x015a
            boolean r14 = r3.moveToFirst()     // Catch:{ Exception -> 0x013e, all -> 0x013b }
            if (r14 == 0) goto L_0x015a
            int r14 = r3.getInt(r12)     // Catch:{ Exception -> 0x013e, all -> 0x013b }
            if (r14 <= 0) goto L_0x0137
            java.lang.Class<q2.d> r2 = q2.C2599d.class
            monitor-enter(r2)     // Catch:{ Exception -> 0x013e, all -> 0x013b }
            java.lang.String r13 = r3.getString(r13)     // Catch:{ all -> 0x0108 }
            f21201g = r13     // Catch:{ all -> 0x0108 }
            java.lang.String r13 = "loaderVersion"
            int r13 = r3.getColumnIndex(r13)     // Catch:{ all -> 0x0108 }
            if (r13 < 0) goto L_0x010b
            int r13 = r3.getInt(r13)     // Catch:{ all -> 0x0108 }
            f21203i = r13     // Catch:{ all -> 0x0108 }
            goto L_0x010b
        L_0x0108:
            r0 = move-exception
            r12 = r0
            goto L_0x0139
        L_0x010b:
            java.lang.String r13 = "disableStandaloneDynamiteLoader2"
            int r13 = r3.getColumnIndex(r13)     // Catch:{ all -> 0x0108 }
            if (r13 < 0) goto L_0x011f
            int r13 = r3.getInt(r13)     // Catch:{ all -> 0x0108 }
            if (r13 == 0) goto L_0x011b
            r13 = r5
            goto L_0x011c
        L_0x011b:
            r13 = r12
        L_0x011c:
            f21202h = r13     // Catch:{ all -> 0x0108 }
            goto L_0x0120
        L_0x011f:
            r13 = r12
        L_0x0120:
            monitor-exit(r2)     // Catch:{ all -> 0x0108 }
            java.lang.ThreadLocal r0 = f21204k     // Catch:{ Exception -> 0x013e, all -> 0x013b }
            java.lang.Object r0 = r0.get()     // Catch:{ Exception -> 0x013e, all -> 0x013b }
            q2.h r0 = (q2.C2603h) r0     // Catch:{ Exception -> 0x013e, all -> 0x013b }
            if (r0 == 0) goto L_0x0132
            android.database.Cursor r2 = r0.f21213a     // Catch:{ Exception -> 0x013e, all -> 0x013b }
            if (r2 != 0) goto L_0x0132
            r0.f21213a = r3     // Catch:{ Exception -> 0x013e, all -> 0x013b }
            goto L_0x0133
        L_0x0132:
            r5 = r12
        L_0x0133:
            r12 = r13
            if (r5 == 0) goto L_0x0137
            goto L_0x0141
        L_0x0137:
            r1 = r3
            goto L_0x0141
        L_0x0139:
            monitor-exit(r2)     // Catch:{ all -> 0x0108 }
            throw r12     // Catch:{ Exception -> 0x013e, all -> 0x013b }
        L_0x013b:
            r0 = move-exception
            r12 = r0
            goto L_0x0169
        L_0x013e:
            r0 = move-exception
            r12 = r0
            goto L_0x016b
        L_0x0141:
            if (r15 == 0) goto L_0x0154
            if (r12 != 0) goto L_0x0146
            goto L_0x0154
        L_0x0146:
            q2.a r12 = new q2.a     // Catch:{ Exception -> 0x0151 }
            java.lang.String r13 = "forcing fallback to container DynamiteLoader impl"
            r12.<init>(r13)     // Catch:{ Exception -> 0x0151 }
            throw r12     // Catch:{ Exception -> 0x0151 }
        L_0x014e:
            r0 = move-exception
            r12 = r0
            goto L_0x018c
        L_0x0151:
            r0 = move-exception
            r12 = r0
            goto L_0x016c
        L_0x0154:
            if (r1 == 0) goto L_0x0159
            r1.close()
        L_0x0159:
            return r14
        L_0x015a:
            java.lang.String r12 = "DynamiteModule"
            java.lang.String r13 = "Failed to retrieve remote module version."
            android.util.Log.w(r12, r13)     // Catch:{ Exception -> 0x013e, all -> 0x013b }
            q2.a r12 = new q2.a     // Catch:{ Exception -> 0x013e, all -> 0x013b }
            java.lang.String r13 = "Failed to connect to dynamite module ContentResolver."
            r12.<init>(r13)     // Catch:{ Exception -> 0x013e, all -> 0x013b }
            throw r12     // Catch:{ Exception -> 0x013e, all -> 0x013b }
        L_0x0169:
            r1 = r3
            goto L_0x018c
        L_0x016b:
            r1 = r3
        L_0x016c:
            boolean r13 = r12 instanceof q2.C2596a     // Catch:{ all -> 0x014e }
            if (r13 == 0) goto L_0x0171
            throw r12     // Catch:{ all -> 0x014e }
        L_0x0171:
            q2.a r13 = new q2.a     // Catch:{ all -> 0x014e }
            java.lang.String r14 = r12.getMessage()     // Catch:{ all -> 0x014e }
            java.lang.StringBuilder r15 = new java.lang.StringBuilder     // Catch:{ all -> 0x014e }
            r15.<init>()     // Catch:{ all -> 0x014e }
            java.lang.String r0 = "V2 version check failed: "
            r15.append(r0)     // Catch:{ all -> 0x014e }
            r15.append(r14)     // Catch:{ all -> 0x014e }
            java.lang.String r14 = r15.toString()     // Catch:{ all -> 0x014e }
            r13.<init>(r14, r12)     // Catch:{ all -> 0x014e }
            throw r13     // Catch:{ all -> 0x014e }
        L_0x018c:
            if (r1 == 0) goto L_0x0191
            r1.close()
        L_0x0191:
            throw r12
        */
        throw new UnsupportedOperationException("Method not decompiled: q2.C2599d.e(android.content.Context, java.lang.String, boolean, boolean):int");
    }

    /* JADX WARNING: type inference failed for: r1v4, types: [android.os.IInterface] */
    /* JADX WARNING: type inference failed for: r1v5, types: [com.google.android.gms.internal.ads.D5] */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Unknown variable types count: 1 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static void f(java.lang.ClassLoader r3) {
        /*
            java.lang.String r0 = "com.google.android.gms.dynamite.IDynamiteLoaderV2"
            java.lang.String r1 = "com.google.android.gms.dynamiteloader.DynamiteLoaderV2"
            java.lang.Class r3 = r3.loadClass(r1)     // Catch:{ ClassNotFoundException | IllegalAccessException | InstantiationException | NoSuchMethodException | InvocationTargetException -> 0x0039 }
            r1 = 0
            java.lang.Class[] r2 = new java.lang.Class[r1]     // Catch:{ ClassNotFoundException | IllegalAccessException | InstantiationException | NoSuchMethodException | InvocationTargetException -> 0x0039 }
            java.lang.reflect.Constructor r3 = r3.getConstructor(r2)     // Catch:{ ClassNotFoundException | IllegalAccessException | InstantiationException | NoSuchMethodException | InvocationTargetException -> 0x0039 }
            java.lang.Object[] r1 = new java.lang.Object[r1]     // Catch:{ ClassNotFoundException | IllegalAccessException | InstantiationException | NoSuchMethodException | InvocationTargetException -> 0x0039 }
            java.lang.Object r3 = r3.newInstance(r1)     // Catch:{ ClassNotFoundException | IllegalAccessException | InstantiationException | NoSuchMethodException | InvocationTargetException -> 0x0039 }
            android.os.IBinder r3 = (android.os.IBinder) r3     // Catch:{ ClassNotFoundException | IllegalAccessException | InstantiationException | NoSuchMethodException | InvocationTargetException -> 0x0039 }
            if (r3 != 0) goto L_0x001b
            r3 = 0
            goto L_0x002e
        L_0x001b:
            android.os.IInterface r1 = r3.queryLocalInterface(r0)     // Catch:{ ClassNotFoundException | IllegalAccessException | InstantiationException | NoSuchMethodException | InvocationTargetException -> 0x0039 }
            boolean r2 = r1 instanceof q2.C2605j     // Catch:{ ClassNotFoundException | IllegalAccessException | InstantiationException | NoSuchMethodException | InvocationTargetException -> 0x0039 }
            if (r2 == 0) goto L_0x0027
            r3 = r1
            q2.j r3 = (q2.C2605j) r3     // Catch:{ ClassNotFoundException | IllegalAccessException | InstantiationException | NoSuchMethodException | InvocationTargetException -> 0x0039 }
            goto L_0x002e
        L_0x0027:
            q2.j r1 = new q2.j     // Catch:{ ClassNotFoundException | IllegalAccessException | InstantiationException | NoSuchMethodException | InvocationTargetException -> 0x0039 }
            r2 = 3
            r1.<init>(r3, r0, r2)     // Catch:{ IllegalAccessException -> 0x0037, InstantiationException -> 0x0035, InvocationTargetException -> 0x0033, NoSuchMethodException -> 0x0031 }
            r3 = r1
        L_0x002e:
            f21208o = r3     // Catch:{ ClassNotFoundException | IllegalAccessException | InstantiationException | NoSuchMethodException | InvocationTargetException -> 0x0039 }
            return
        L_0x0031:
            r3 = move-exception
            goto L_0x003a
        L_0x0033:
            r3 = move-exception
            goto L_0x003a
        L_0x0035:
            r3 = move-exception
            goto L_0x003a
        L_0x0037:
            r3 = move-exception
            goto L_0x003a
        L_0x0039:
            r3 = move-exception
        L_0x003a:
            q2.a r0 = new q2.a
            java.lang.String r1 = "Failed to instantiate dynamite loader"
            r0.<init>(r1, r3)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: q2.C2599d.f(java.lang.ClassLoader):void");
    }

    public static boolean g(Context context) {
        int i6;
        ApplicationInfo applicationInfo;
        Boolean bool = Boolean.TRUE;
        if (bool.equals((Object) null) || bool.equals(j)) {
            return true;
        }
        boolean z3 = false;
        if (j == null) {
            PackageManager packageManager = context.getPackageManager();
            if (Build.VERSION.SDK_INT >= 29) {
                i6 = 268435456;
            } else {
                i6 = 0;
            }
            ProviderInfo resolveContentProvider = packageManager.resolveContentProvider("com.google.android.gms.chimera", i6);
            if (f.f19415b.c(context, 10000000) == 0 && resolveContentProvider != null && "com.google.android.gms".equals(resolveContentProvider.packageName)) {
                z3 = true;
            }
            j = Boolean.valueOf(z3);
            if (z3 && (applicationInfo = resolveContentProvider.applicationInfo) != null && (applicationInfo.flags & 129) == 0) {
                Log.i("DynamiteModule", "Non-system-image GmsCore APK, forcing V1");
                f21202h = true;
            }
        }
        if (!z3) {
            Log.e("DynamiteModule", "Invalid GmsCore APK, remote loading disabled.");
        }
        return z3;
    }

    /* JADX WARNING: type inference failed for: r3v6, types: [com.google.android.gms.internal.ads.D5] */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static q2.C2604i h(android.content.Context r6) {
        /*
            java.lang.String r0 = "Failed to load IDynamiteLoader from GmsCore: "
            java.lang.Class<q2.d> r1 = q2.C2599d.class
            monitor-enter(r1)
            q2.i r2 = f21207n     // Catch:{ all -> 0x000b }
            if (r2 == 0) goto L_0x000d
            monitor-exit(r1)     // Catch:{ all -> 0x000b }
            return r2
        L_0x000b:
            r6 = move-exception
            goto L_0x005d
        L_0x000d:
            r2 = 0
            java.lang.String r3 = "com.google.android.gms"
            r4 = 3
            android.content.Context r6 = r6.createPackageContext(r3, r4)     // Catch:{ Exception -> 0x0036 }
            java.lang.ClassLoader r6 = r6.getClassLoader()     // Catch:{ Exception -> 0x0036 }
            java.lang.String r3 = "com.google.android.gms.chimera.container.DynamiteLoaderImpl"
            java.lang.Class r6 = r6.loadClass(r3)     // Catch:{ Exception -> 0x0036 }
            java.lang.Object r6 = r6.newInstance()     // Catch:{ Exception -> 0x0036 }
            android.os.IBinder r6 = (android.os.IBinder) r6     // Catch:{ Exception -> 0x0036 }
            if (r6 != 0) goto L_0x0029
            r3 = r2
            goto L_0x0040
        L_0x0029:
            java.lang.String r3 = "com.google.android.gms.dynamite.IDynamiteLoader"
            android.os.IInterface r3 = r6.queryLocalInterface(r3)     // Catch:{ Exception -> 0x0036 }
            boolean r4 = r3 instanceof q2.C2604i     // Catch:{ Exception -> 0x0036 }
            if (r4 == 0) goto L_0x0038
            q2.i r3 = (q2.C2604i) r3     // Catch:{ Exception -> 0x0036 }
            goto L_0x0040
        L_0x0036:
            r6 = move-exception
            goto L_0x0046
        L_0x0038:
            q2.i r3 = new q2.i     // Catch:{ Exception -> 0x0036 }
            java.lang.String r4 = "com.google.android.gms.dynamite.IDynamiteLoader"
            r5 = 3
            r3.<init>(r6, r4, r5)     // Catch:{ Exception -> 0x0036 }
        L_0x0040:
            if (r3 == 0) goto L_0x005b
            f21207n = r3     // Catch:{ Exception -> 0x0036 }
            monitor-exit(r1)     // Catch:{ all -> 0x000b }
            return r3
        L_0x0046:
            java.lang.String r3 = "DynamiteModule"
            java.lang.String r6 = r6.getMessage()     // Catch:{ all -> 0x000b }
            java.lang.StringBuilder r4 = new java.lang.StringBuilder     // Catch:{ all -> 0x000b }
            r4.<init>(r0)     // Catch:{ all -> 0x000b }
            r4.append(r6)     // Catch:{ all -> 0x000b }
            java.lang.String r6 = r4.toString()     // Catch:{ all -> 0x000b }
            android.util.Log.e(r3, r6)     // Catch:{ all -> 0x000b }
        L_0x005b:
            monitor-exit(r1)     // Catch:{ all -> 0x000b }
            return r2
        L_0x005d:
            monitor-exit(r1)     // Catch:{ all -> 0x000b }
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: q2.C2599d.h(android.content.Context):q2.i");
    }

    public final IBinder b(String str) {
        try {
            return (IBinder) this.f21209a.getClassLoader().loadClass(str).newInstance();
        } catch (ClassNotFoundException | IllegalAccessException | InstantiationException e4) {
            throw new Exception("Failed to instantiate module class: ".concat(str), e4);
        }
    }
}
