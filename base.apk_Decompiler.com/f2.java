package B2;

import android.content.ComponentName;
import android.content.Context;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.ServiceInfo;
import android.content.pm.Signature;
import android.net.Uri;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteException;
import android.text.TextUtils;
import com.google.android.gms.internal.measurement.L;
import f2.f;
import i2.y;
import io.flutter.plugins.firebase.analytics.Constants;
import java.io.ByteArrayInputStream;
import java.math.BigInteger;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.security.cert.CertificateException;
import java.security.cert.CertificateFactory;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Objects;
import java.util.Random;
import java.util.TreeSet;
import java.util.concurrent.atomic.AtomicLong;
import javax.security.auth.x500.X500Principal;
import o0.d;
import o2.C2503b;

public final class f2 extends K0 {

    /* renamed from: A  reason: collision with root package name */
    public static final String[] f1082A = {"firebase_", "google_", "ga_"};

    /* renamed from: B  reason: collision with root package name */
    public static final String[] f1083B = {"_err"};

    /* renamed from: u  reason: collision with root package name */
    public SecureRandom f1084u;

    /* renamed from: v  reason: collision with root package name */
    public final AtomicLong f1085v = new AtomicLong(0);

    /* renamed from: w  reason: collision with root package name */
    public int f1086w;

    /* renamed from: x  reason: collision with root package name */
    public d f1087x;

    /* renamed from: y  reason: collision with root package name */
    public Boolean f1088y;

    /* renamed from: z  reason: collision with root package name */
    public Integer f1089z = null;

    public f2(C0088z0 z0Var) {
        super(z0Var);
    }

    public static void H(e2 e2Var, String str, int i6, String str2, String str3, int i7) {
        Bundle bundle = new Bundle();
        j0(i6, bundle);
        if (!TextUtils.isEmpty(str2) && !TextUtils.isEmpty(str3)) {
            bundle.putString(str2, str3);
        }
        if (i6 == 6 || i6 == 7 || i6 == 2) {
            bundle.putLong("_el", (long) i7);
        }
        e2Var.X(str, "_err", bundle);
    }

    public static MessageDigest I() {
        int i6 = 0;
        while (i6 < 2) {
            try {
                MessageDigest instance = MessageDigest.getInstance("MD5");
                if (instance != null) {
                    return instance;
                }
                i6++;
            } catch (NoSuchAlgorithmException unused) {
            }
        }
        return null;
    }

    public static long J(byte[] bArr) {
        boolean z3;
        y.h(bArr);
        int length = bArr.length;
        int i6 = 0;
        if (length > 0) {
            z3 = true;
        } else {
            z3 = false;
        }
        y.k(z3);
        int i7 = length - 1;
        long j = 0;
        while (i7 >= 0 && i7 >= bArr.length - 8) {
            j += (((long) bArr[i7]) & 255) << i6;
            i6 += 8;
            i7--;
        }
        return j;
    }

    public static boolean K(Context context) {
        try {
            PackageManager packageManager = context.getPackageManager();
            if (packageManager != null) {
                ServiceInfo serviceInfo = packageManager.getServiceInfo(new ComponentName(context, "com.google.android.gms.measurement.AppMeasurementJobService"), 0);
                if (serviceInfo == null || !serviceInfo.enabled) {
                    return false;
                }
                return true;
            }
        } catch (PackageManager.NameNotFoundException unused) {
        }
        return false;
    }

    public static boolean M(String str) {
        String str2 = (String) H.f736r0.a((Object) null);
        if (str2.equals("*") || Arrays.asList(str2.split(",")).contains(str)) {
            return true;
        }
        return false;
    }

    public static boolean O(String str) {
        if (TextUtils.isEmpty(str) || !str.startsWith("_")) {
            return false;
        }
        return true;
    }

    public static boolean P(String str, String[] strArr) {
        y.h(strArr);
        for (String equals : strArr) {
            if (Objects.equals(str, equals)) {
                return true;
            }
        }
        return false;
    }

    public static byte[] U(Parcelable parcelable) {
        if (parcelable == null) {
            return null;
        }
        Parcel obtain = Parcel.obtain();
        try {
            parcelable.writeToParcel(obtain, 0);
            return obtain.marshall();
        } finally {
            obtain.recycle();
        }
    }

    public static ArrayList f0(List list) {
        if (list == null) {
            return new ArrayList(0);
        }
        ArrayList arrayList = new ArrayList(list.size());
        Iterator it = list.iterator();
        while (it.hasNext()) {
            C0028f fVar = (C0028f) it.next();
            Bundle bundle = new Bundle();
            bundle.putString("app_id", fVar.f1030r);
            bundle.putString("origin", fVar.f1031s);
            bundle.putLong("creation_timestamp", fVar.f1033u);
            bundle.putString(Constants.NAME, fVar.f1032t.f1007s);
            Object b6 = fVar.f1032t.b();
            y.h(b6);
            Q0.d(bundle, b6);
            bundle.putBoolean("active", fVar.f1034v);
            String str = fVar.f1035w;
            if (str != null) {
                bundle.putString("trigger_event_name", str);
            }
            C0081x xVar = fVar.f1036x;
            if (xVar != null) {
                bundle.putString("timed_out_event_name", xVar.f1377r);
                C0078w wVar = xVar.f1378s;
                if (wVar != null) {
                    bundle.putBundle("timed_out_event_params", wVar.g());
                }
            }
            bundle.putLong("trigger_timeout", fVar.f1037y);
            C0081x xVar2 = fVar.f1038z;
            if (xVar2 != null) {
                bundle.putString("triggered_event_name", xVar2.f1377r);
                C0078w wVar2 = xVar2.f1378s;
                if (wVar2 != null) {
                    bundle.putBundle("triggered_event_params", wVar2.g());
                }
            }
            bundle.putLong("triggered_timestamp", fVar.f1032t.f1008t);
            bundle.putLong("time_to_live", fVar.f1028A);
            C0081x xVar3 = fVar.f1029B;
            if (xVar3 != null) {
                bundle.putString("expired_event_name", xVar3.f1377r);
                C0078w wVar3 = xVar3.f1378s;
                if (wVar3 != null) {
                    bundle.putBundle("expired_event_params", wVar3.g());
                }
            }
            arrayList.add(bundle);
        }
        return arrayList;
    }

    public static boolean g0(Context context) {
        y.h(context);
        try {
            PackageManager packageManager = context.getPackageManager();
            if (packageManager != null) {
                ActivityInfo receiverInfo = packageManager.getReceiverInfo(new ComponentName(context, "com.google.android.gms.measurement.AppMeasurementReceiver"), 0);
                if (receiverInfo == null || !receiverInfo.enabled) {
                    return false;
                }
                return true;
            }
        } catch (PackageManager.NameNotFoundException unused) {
        }
        return false;
    }

    public static void h0(C0057o1 o1Var, Bundle bundle, boolean z3) {
        if (!(bundle == null || o1Var == null)) {
            if (!bundle.containsKey("_sc") || z3) {
                String str = o1Var.f1264a;
                if (str != null) {
                    bundle.putString("_sn", str);
                } else {
                    bundle.remove("_sn");
                }
                String str2 = o1Var.f1265b;
                if (str2 != null) {
                    bundle.putString("_sc", str2);
                } else {
                    bundle.remove("_sc");
                }
                bundle.putLong("_si", o1Var.f1266c);
                return;
            }
            z3 = false;
        }
        if (bundle != null && o1Var == null && z3) {
            bundle.remove("_sn");
            bundle.remove("_sc");
            bundle.remove("_si");
        }
    }

    public static final boolean j0(int i6, Bundle bundle) {
        if (bundle == null || bundle.getLong("_err") != 0) {
            return false;
        }
        bundle.putLong("_err", (long) i6);
        return true;
    }

    public static boolean o0(String str) {
        y.e(str);
        if (str.charAt(0) != '_' || str.equals("_ep")) {
            return true;
        }
        return false;
    }

    public static String w(int i6, String str, boolean z3) {
        if (str == null) {
            return null;
        }
        if (str.codePointCount(0, str.length()) <= i6) {
            return str;
        }
        if (z3) {
            return String.valueOf(str.substring(0, str.offsetByCodePoints(0, i6))).concat("...");
        }
        return null;
    }

    public static boolean y0(Object obj) {
        if ((obj instanceof Parcelable[]) || (obj instanceof ArrayList) || (obj instanceof Bundle)) {
            return true;
        }
        return false;
    }

    public final void A(C0014a0 a0Var, int i6) {
        Bundle bundle = (Bundle) a0Var.f963e;
        Iterator it = new TreeSet(bundle.keySet()).iterator();
        int i7 = 0;
        boolean z3 = false;
        while (it.hasNext()) {
            String str = (String) it.next();
            if (o0(str) && (i7 = i7 + 1) > i6) {
                C0088z0 z0Var = (C0088z0) this.f768s;
                if (!z0Var.f1412u.B((String) null, H.f711f1) || !z3) {
                    StringBuilder sb = new StringBuilder(String.valueOf(i6).length() + 37);
                    sb.append("Event can't contain more than ");
                    sb.append(i6);
                    sb.append(" params");
                    String sb2 = sb.toString();
                    Z z6 = z0Var.f1414w;
                    C0088z0.l(z6);
                    T t4 = z0Var.f1391A;
                    z6.f912z.h(t4.a((String) a0Var.f961c), t4.e(bundle), sb2);
                    j0(5, bundle);
                }
                bundle.remove(str);
                z3 = true;
            }
        }
    }

    public final void A0(String str, String str2, Bundle bundle, List list, boolean z3) {
        int i6;
        int i7;
        Z z6;
        String str3;
        int i8;
        String str4;
        String str5 = str;
        Bundle bundle2 = bundle;
        List list2 = list;
        if (bundle2 != null) {
            C0088z0 z0Var = (C0088z0) this.f768s;
            f2 f2Var = ((C0088z0) z0Var.f1412u.f768s).f1417z;
            C0088z0.j(f2Var);
            if (true != f2Var.V(231100000)) {
                i6 = 0;
            } else {
                i6 = 35;
            }
            Iterator it = new TreeSet(bundle2.keySet()).iterator();
            int i9 = 0;
            boolean z7 = false;
            while (it.hasNext()) {
                String str6 = (String) it.next();
                if (list2 == null || !list2.contains(str6)) {
                    if (!z3) {
                        i7 = w0(str6);
                    } else {
                        i7 = 0;
                    }
                    if (i7 == 0) {
                        i7 = x0(str6);
                    }
                } else {
                    i7 = 0;
                }
                if (i7 != 0) {
                    if (i7 == 3) {
                        str4 = str6;
                    } else {
                        str4 = null;
                    }
                    D(bundle2, i7, str6, str4);
                    bundle2.remove(str6);
                    String str7 = str2;
                } else {
                    boolean y02 = y0(bundle2.get(str6));
                    Z z8 = z0Var.f1414w;
                    if (y02) {
                        C0088z0.l(z8);
                        z8.f904C.i("Nested Bundle parameters are not allowed; discarded. event name, param name, child param name", str5, str2, str6);
                        i8 = 22;
                        z6 = z8;
                        str3 = null;
                    } else {
                        String str8 = str2;
                        z6 = z8;
                        str3 = null;
                        i8 = x(str5, str6, bundle2.get(str6), bundle2, list2, z3, false);
                    }
                    if (i8 != 0 && !"_ev".equals(str6)) {
                        D(bundle2, i8, str6, bundle2.get(str6));
                        bundle2.remove(str6);
                    } else if (o0(str6) && !P(str6, Q0.f832h)) {
                        i9++;
                        boolean V6 = V(231100000);
                        T t4 = z0Var.f1391A;
                        if (!V6) {
                            C0088z0.l(z6);
                            z6.f912z.h(t4.a(str5), t4.e(bundle2), "Item array not supported on client's version of Google Play Services (Android Only)");
                            j0(23, bundle2);
                            bundle2.remove(str6);
                        } else {
                            Z z9 = z6;
                            if (i9 > i6) {
                                if (!z0Var.f1412u.B(str3, H.f711f1) || !z7) {
                                    C0088z0.l(z9);
                                    StringBuilder sb = new StringBuilder(String.valueOf(i6).length() + 55);
                                    sb.append("Item can't contain more than ");
                                    sb.append(i6);
                                    sb.append(" item-scoped custom params");
                                    z9.f912z.h(t4.a(str5), t4.e(bundle2), sb.toString());
                                }
                                j0(28, bundle2);
                                bundle2.remove(str6);
                                list2 = list;
                                z7 = true;
                            }
                        }
                    }
                }
                list2 = list;
            }
        }
    }

    public final void B(Parcelable[] parcelableArr, int i6) {
        y.h(parcelableArr);
        for (Bundle bundle : parcelableArr) {
            Iterator it = new TreeSet(bundle.keySet()).iterator();
            int i7 = 0;
            boolean z3 = false;
            while (it.hasNext()) {
                String str = (String) it.next();
                if (o0(str) && !P(str, Q0.f832h) && (i7 = i7 + 1) > i6) {
                    C0088z0 z0Var = (C0088z0) this.f768s;
                    if (!z0Var.f1412u.B((String) null, H.f711f1) || !z3) {
                        Z z6 = z0Var.f1414w;
                        C0088z0.l(z6);
                        StringBuilder sb = new StringBuilder(String.valueOf(i6).length() + 60);
                        sb.append("Param can't contain more than ");
                        sb.append(i6);
                        sb.append(" item-scoped custom parameters");
                        String sb2 = sb.toString();
                        T t4 = z0Var.f1391A;
                        z6.f912z.h(t4.b(str), t4.e(bundle), sb2);
                    }
                    j0(28, bundle);
                    bundle.remove(str);
                    z3 = true;
                }
            }
        }
    }

    public final void C(Bundle bundle, Bundle bundle2) {
        if (bundle2 != null) {
            for (String next : bundle2.keySet()) {
                if (!bundle.containsKey(next)) {
                    f2 f2Var = ((C0088z0) this.f768s).f1417z;
                    C0088z0.j(f2Var);
                    f2Var.G(bundle, next, bundle2.get(next));
                }
            }
        }
    }

    public final void D(Bundle bundle, int i6, String str, Object obj) {
        if (j0(i6, bundle)) {
            ((C0088z0) this.f768s).getClass();
            bundle.putString("_ev", w(40, str, true));
            if (obj == null) {
                return;
            }
            if ((obj instanceof String) || (obj instanceof CharSequence)) {
                bundle.putLong("_el", (long) obj.toString().length());
            }
        }
    }

    public final int E(String str, Object obj) {
        boolean z3;
        if ("_ldl".equals(str)) {
            z3 = z0("user property referrer", str, l0(str), obj);
        } else {
            z3 = z0("user property", str, l0(str), obj);
        }
        if (z3) {
            return 0;
        }
        return 7;
    }

    public final Object F(String str, Object obj) {
        if ("_ldl".equals(str)) {
            return k0(l0(str), obj, true, false);
        }
        return k0(l0(str), obj, false, false);
    }

    public final void G(Bundle bundle, String str, Object obj) {
        String str2;
        if (bundle != null) {
            if (obj instanceof Long) {
                bundle.putLong(str, ((Long) obj).longValue());
            } else if (obj instanceof String) {
                bundle.putString(str, String.valueOf(obj));
            } else if (obj instanceof Double) {
                bundle.putDouble(str, ((Double) obj).doubleValue());
            } else if (obj instanceof Bundle[]) {
                bundle.putParcelableArray(str, (Bundle[]) obj);
            } else if (str != null) {
                if (obj != null) {
                    str2 = obj.getClass().getSimpleName();
                } else {
                    str2 = null;
                }
                C0088z0 z0Var = (C0088z0) this.f768s;
                Z z3 = z0Var.f1414w;
                C0088z0.l(z3);
                z3.f904C.h(z0Var.f1391A.b(str), str2, "Not putting event parameter. Invalid value type. name, type");
            }
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:54:0x00c8  */
    /* JADX WARNING: Removed duplicated region for block: B:57:0x00ce A[RETURN] */
    /* JADX WARNING: Removed duplicated region for block: B:58:0x00d1 A[RETURN] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final long L() {
        /*
            r12 = this;
            r12.r()
            java.lang.Object r0 = r12.f768s
            B2.z0 r0 = (B2.C0088z0) r0
            B2.P r1 = r0.q()
            B2.Z r2 = r0.f1414w
            java.lang.String r1 = r1.x()
            boolean r1 = M(r1)
            r3 = 0
            if (r1 != 0) goto L_0x001a
            return r3
        L_0x001a:
            int r1 = android.os.Build.VERSION.SDK_INT
            r5 = 0
            r6 = 30
            r7 = 0
            if (r1 >= r6) goto L_0x0025
            r8 = 4
            goto L_0x0050
        L_0x0025:
            int r8 = android.os.ext.SdkExtensions.getExtensionVersion(30)
            r9 = 4
            if (r8 >= r9) goto L_0x002f
            r8 = 8
            goto L_0x0050
        L_0x002f:
            if (r1 < r6) goto L_0x003d
            int r1 = android.os.ext.SdkExtensions.getExtensionVersion(30)
            r6 = 3
            if (r1 <= r6) goto L_0x003d
            int r1 = android.os.ext.SdkExtensions.getExtensionVersion(1000000)
            goto L_0x003e
        L_0x003d:
            r1 = r5
        L_0x003e:
            B2.G r6 = B2.H.f725l0
            java.lang.Object r6 = r6.a(r7)
            java.lang.Integer r6 = (java.lang.Integer) r6
            int r6 = r6.intValue()
            if (r1 >= r6) goto L_0x004f
            r8 = 16
            goto L_0x0050
        L_0x004f:
            r8 = r3
        L_0x0050:
            java.lang.String r1 = "android.permission.ACCESS_ADSERVICES_ATTRIBUTION"
            boolean r1 = r12.N(r1)
            if (r1 != 0) goto L_0x005b
            r10 = 2
            long r8 = r8 | r10
        L_0x005b:
            int r1 = (r8 > r3 ? 1 : (r8 == r3 ? 0 : -1))
            if (r1 != 0) goto L_0x00ca
            java.lang.Boolean r1 = r12.f1088y
            if (r1 != 0) goto L_0x00c0
            o0.d r1 = r12.f1087x
            if (r1 != 0) goto L_0x006f
            android.content.Context r0 = r0.f1409r
            o0.d r0 = o0.d.b(r0)
            r12.f1087x = r0
        L_0x006f:
            o0.d r0 = r12.f1087x
            if (r0 != 0) goto L_0x0074
            goto L_0x00c6
        L_0x0074:
            N2.c r0 = r0.c()
            java.util.concurrent.TimeUnit r1 = java.util.concurrent.TimeUnit.MILLISECONDS     // Catch:{ CancellationException -> 0x00a5, ExecutionException -> 0x00a3, InterruptedException -> 0x00a1, TimeoutException -> 0x009e }
            r10 = 10000(0x2710, double:4.9407E-320)
            java.lang.Object r0 = r0.get(r10, r1)     // Catch:{ CancellationException -> 0x00a5, ExecutionException -> 0x00a3, InterruptedException -> 0x00a1, TimeoutException -> 0x009e }
            java.lang.Integer r0 = (java.lang.Integer) r0     // Catch:{ CancellationException -> 0x00a5, ExecutionException -> 0x00a3, InterruptedException -> 0x00a1, TimeoutException -> 0x009e }
            if (r0 == 0) goto L_0x0095
            int r1 = r0.intValue()     // Catch:{ CancellationException -> 0x0093, ExecutionException -> 0x0091, InterruptedException -> 0x008f, TimeoutException -> 0x008d }
            r6 = 1
            if (r1 != r6) goto L_0x0095
            r5 = r6
            goto L_0x0095
        L_0x008d:
            r1 = move-exception
            goto L_0x009c
        L_0x008f:
            r1 = move-exception
            goto L_0x009c
        L_0x0091:
            r1 = move-exception
            goto L_0x009c
        L_0x0093:
            r1 = move-exception
            goto L_0x009c
        L_0x0095:
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r5)     // Catch:{ CancellationException -> 0x0093, ExecutionException -> 0x0091, InterruptedException -> 0x008f, TimeoutException -> 0x008d }
            r12.f1088y = r1     // Catch:{ CancellationException -> 0x0093, ExecutionException -> 0x0091, InterruptedException -> 0x008f, TimeoutException -> 0x008d }
            goto L_0x00b6
        L_0x009c:
            r7 = r0
            goto L_0x00a7
        L_0x009e:
            r0 = move-exception
        L_0x009f:
            r1 = r0
            goto L_0x00a7
        L_0x00a1:
            r0 = move-exception
            goto L_0x009f
        L_0x00a3:
            r0 = move-exception
            goto L_0x009f
        L_0x00a5:
            r0 = move-exception
            goto L_0x009f
        L_0x00a7:
            B2.C0088z0.l(r2)
            java.lang.String r0 = "Measurement manager api exception"
            B2.X r5 = r2.f902A
            r5.g(r0, r1)
            java.lang.Boolean r0 = java.lang.Boolean.FALSE
            r12.f1088y = r0
            r0 = r7
        L_0x00b6:
            B2.C0088z0.l(r2)
            java.lang.String r1 = "Measurement manager api status result"
            B2.X r2 = r2.f906F
            r2.g(r1, r0)
        L_0x00c0:
            java.lang.Boolean r0 = r12.f1088y
            boolean r5 = r0.booleanValue()
        L_0x00c6:
            if (r5 != 0) goto L_0x00ca
            r8 = 64
        L_0x00ca:
            int r0 = (r8 > r3 ? 1 : (r8 == r3 ? 0 : -1))
            if (r0 != 0) goto L_0x00d1
            r0 = 1
            return r0
        L_0x00d1:
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: B2.f2.L():long");
    }

    public final boolean N(String str) {
        r();
        C0088z0 z0Var = (C0088z0) this.f768s;
        if (C2503b.a(z0Var.f1409r).f967a.checkCallingOrSelfPermission(str) == 0) {
            return true;
        }
        Z z3 = z0Var.f1414w;
        C0088z0.l(z3);
        z3.E.g("Permission not granted", str);
        return false;
    }

    public final boolean Q(String str, String str2) {
        if (!TextUtils.isEmpty(str2)) {
            return true;
        }
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        return ((C0088z0) this.f768s).f1412u.v("debug.firebase.analytics.app").equals(str);
    }

    public final Bundle R(Bundle bundle) {
        Bundle bundle2 = new Bundle();
        if (bundle != null) {
            for (String next : bundle.keySet()) {
                Object y2 = y(next, bundle.get(next));
                if (y2 == null) {
                    C0088z0 z0Var = (C0088z0) this.f768s;
                    Z z3 = z0Var.f1414w;
                    C0088z0.l(z3);
                    z3.f904C.g("Param value can't be null", z0Var.f1391A.b(next));
                } else {
                    G(bundle2, next, y2);
                }
            }
        }
        return bundle2;
    }

    public final C0081x S(String str, Bundle bundle, String str2, long j, boolean z3) {
        Bundle bundle2;
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        if (u0(str) == 0) {
            if (bundle != null) {
                bundle2 = new Bundle(bundle);
            } else {
                bundle2 = new Bundle();
            }
            bundle2.putString("_o", str2);
            Bundle z6 = z(str, bundle2, Collections.singletonList("_o"), true);
            if (z3) {
                z6 = R(z6);
            }
            y.h(z6);
            return new C0081x(str, new C0078w(z6), str2, j);
        }
        String str3 = str;
        C0088z0 z0Var = (C0088z0) this.f768s;
        Z z7 = z0Var.f1414w;
        C0088z0.l(z7);
        z7.f910x.g("Invalid conditional property event name", z0Var.f1391A.c(str3));
        throw new IllegalArgumentException();
    }

    public final boolean T(Context context, String str) {
        Signature[] signatureArr;
        C0088z0 z0Var = (C0088z0) this.f768s;
        X500Principal x500Principal = new X500Principal("CN=Android Debug,O=Android,C=US");
        try {
            PackageInfo d6 = C2503b.a(context).d(64, str);
            if (d6 == null || (signatureArr = d6.signatures) == null || signatureArr.length <= 0) {
                return true;
            }
            return ((X509Certificate) CertificateFactory.getInstance("X.509").generateCertificate(new ByteArrayInputStream(signatureArr[0].toByteArray()))).getSubjectX500Principal().equals(x500Principal);
        } catch (CertificateException e4) {
            Z z3 = z0Var.f1414w;
            C0088z0.l(z3);
            z3.f910x.g("Error obtaining certificate", e4);
            return true;
        } catch (PackageManager.NameNotFoundException e6) {
            Z z6 = z0Var.f1414w;
            C0088z0.l(z6);
            z6.f910x.g("Package name not found", e6);
            return true;
        }
    }

    public final boolean V(int i6) {
        Boolean bool = ((C0088z0) this.f768s).o().f590w;
        if (W() >= i6 / 1000) {
            return true;
        }
        if (bool == null || bool.booleanValue()) {
            return false;
        }
        return true;
    }

    public final int W() {
        if (this.f1089z == null) {
            f fVar = f.f19415b;
            Context context = ((C0088z0) this.f768s).f1409r;
            fVar.getClass();
            this.f1089z = Integer.valueOf(f.a(context) / 1000);
        }
        return this.f1089z.intValue();
    }

    public final void X(Bundle bundle, long j) {
        long j5 = bundle.getLong("_et");
        if (j5 != 0) {
            Z z3 = ((C0088z0) this.f768s).f1414w;
            C0088z0.l(z3);
            z3.f902A.g("Params already contained engagement", Long.valueOf(j5));
        } else {
            j5 = 0;
        }
        bundle.putLong("_et", j + j5);
    }

    public final void Y(String str, L l5) {
        Bundle bundle = new Bundle();
        bundle.putString("r", str);
        try {
            l5.l1(bundle);
        } catch (RemoteException e4) {
            Z z3 = ((C0088z0) this.f768s).f1414w;
            C0088z0.l(z3);
            z3.f902A.g("Error returning string value to wrapper", e4);
        }
    }

    public final void Z(L l5, long j) {
        Bundle bundle = new Bundle();
        bundle.putLong("r", j);
        try {
            l5.l1(bundle);
        } catch (RemoteException e4) {
            Z z3 = ((C0088z0) this.f768s).f1414w;
            C0088z0.l(z3);
            z3.f902A.g("Error returning long value to wrapper", e4);
        }
    }

    public final void a0(L l5, int i6) {
        Bundle bundle = new Bundle();
        bundle.putInt("r", i6);
        try {
            l5.l1(bundle);
        } catch (RemoteException e4) {
            Z z3 = ((C0088z0) this.f768s).f1414w;
            C0088z0.l(z3);
            z3.f902A.g("Error returning int value to wrapper", e4);
        }
    }

    public final void b0(L l5, byte[] bArr) {
        Bundle bundle = new Bundle();
        bundle.putByteArray("r", bArr);
        try {
            l5.l1(bundle);
        } catch (RemoteException e4) {
            Z z3 = ((C0088z0) this.f768s).f1414w;
            C0088z0.l(z3);
            z3.f902A.g("Error returning byte array to wrapper", e4);
        }
    }

    public final void c0(L l5, boolean z3) {
        Bundle bundle = new Bundle();
        bundle.putBoolean("r", z3);
        try {
            l5.l1(bundle);
        } catch (RemoteException e4) {
            Z z6 = ((C0088z0) this.f768s).f1414w;
            C0088z0.l(z6);
            z6.f902A.g("Error returning boolean value to wrapper", e4);
        }
    }

    public final void d0(L l5, Bundle bundle) {
        try {
            l5.l1(bundle);
        } catch (RemoteException e4) {
            Z z3 = ((C0088z0) this.f768s).f1414w;
            C0088z0.l(z3);
            z3.f902A.g("Error returning bundle value to wrapper", e4);
        }
    }

    public final void e0(L l5, ArrayList arrayList) {
        Bundle bundle = new Bundle();
        bundle.putParcelableArrayList("r", arrayList);
        try {
            l5.l1(bundle);
        } catch (RemoteException e4) {
            Z z3 = ((C0088z0) this.f768s).f1414w;
            C0088z0.l(z3);
            z3.f902A.g("Error returning bundle list to wrapper", e4);
        }
    }

    public final String i0() {
        byte[] bArr = new byte[16];
        n0().nextBytes(bArr);
        return String.format(Locale.US, "%032x", new Object[]{new BigInteger(1, bArr)});
    }

    public final Object k0(int i6, Object obj, boolean z3, boolean z6) {
        long j;
        if (obj == null) {
            return null;
        }
        if ((obj instanceof Long) || (obj instanceof Double)) {
            return obj;
        }
        if (obj instanceof Integer) {
            return Long.valueOf((long) ((Integer) obj).intValue());
        }
        if (obj instanceof Byte) {
            return Long.valueOf((long) ((Byte) obj).byteValue());
        }
        if (obj instanceof Short) {
            return Long.valueOf((long) ((Short) obj).shortValue());
        }
        if (obj instanceof Boolean) {
            if (true != ((Boolean) obj).booleanValue()) {
                j = 0;
            } else {
                j = 1;
            }
            return Long.valueOf(j);
        } else if (obj instanceof Float) {
            return Double.valueOf(((Float) obj).doubleValue());
        } else {
            if ((obj instanceof String) || (obj instanceof Character) || (obj instanceof CharSequence)) {
                return w(i6, obj.toString(), z3);
            }
            if (!z6) {
                return null;
            }
            if (!(obj instanceof Bundle[]) && !(obj instanceof Parcelable[])) {
                return null;
            }
            ArrayList arrayList = new ArrayList();
            for (Parcelable parcelable : (Parcelable[]) obj) {
                if (parcelable instanceof Bundle) {
                    Bundle R6 = R((Bundle) parcelable);
                    if (!R6.isEmpty()) {
                        arrayList.add(R6);
                    }
                }
            }
            return arrayList.toArray(new Bundle[arrayList.size()]);
        }
    }

    public final int l0(String str) {
        boolean equals = "_ldl".equals(str);
        C0088z0 z0Var = (C0088z0) this.f768s;
        if (equals) {
            z0Var.getClass();
            return 2048;
        } else if ("_id".equals(str)) {
            z0Var.getClass();
            return 256;
        } else if ("_lgclid".equals(str)) {
            z0Var.getClass();
            return 100;
        } else {
            z0Var.getClass();
            return 36;
        }
    }

    public final long m0() {
        long andIncrement;
        long j;
        AtomicLong atomicLong = this.f1085v;
        if (atomicLong.get() == 0) {
            synchronized (atomicLong) {
                long nanoTime = System.nanoTime();
                ((C0088z0) this.f768s).f1392B.getClass();
                long nextLong = new Random(nanoTime ^ System.currentTimeMillis()).nextLong();
                int i6 = this.f1086w + 1;
                this.f1086w = i6;
                j = nextLong + ((long) i6);
            }
            return j;
        }
        AtomicLong atomicLong2 = this.f1085v;
        synchronized (atomicLong2) {
            atomicLong2.compareAndSet(-1, 1);
            andIncrement = atomicLong2.getAndIncrement();
        }
        return andIncrement;
    }

    public final SecureRandom n0() {
        r();
        if (this.f1084u == null) {
            this.f1084u = new SecureRandom();
        }
        return this.f1084u;
    }

    public final Bundle p0(Uri uri) {
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        String str7;
        String str8;
        String str9;
        String str10;
        Uri uri2 = uri;
        if (uri2 != null) {
            try {
                if (uri2.isHierarchical()) {
                    str9 = uri2.getQueryParameter("utm_campaign");
                    str8 = uri2.getQueryParameter("utm_source");
                    str7 = uri2.getQueryParameter("utm_medium");
                    str6 = uri2.getQueryParameter("gclid");
                    str5 = uri2.getQueryParameter("gbraid");
                    str4 = uri2.getQueryParameter("utm_id");
                    str3 = uri2.getQueryParameter("dclid");
                    str2 = uri2.getQueryParameter("srsltid");
                    str = uri2.getQueryParameter("sfmc_id");
                } else {
                    str9 = null;
                    str8 = null;
                    str7 = null;
                    str6 = null;
                    str5 = null;
                    str4 = null;
                    str3 = null;
                    str2 = null;
                    str = null;
                }
                if (TextUtils.isEmpty(str9) && TextUtils.isEmpty(str8) && TextUtils.isEmpty(str7) && TextUtils.isEmpty(str6) && TextUtils.isEmpty(str5) && TextUtils.isEmpty(str4) && TextUtils.isEmpty(str3) && TextUtils.isEmpty(str2) && TextUtils.isEmpty(str)) {
                    return null;
                }
                Bundle bundle = new Bundle();
                if (!TextUtils.isEmpty(str9)) {
                    str10 = "sfmc_id";
                    bundle.putString("campaign", str9);
                } else {
                    str10 = "sfmc_id";
                }
                if (!TextUtils.isEmpty(str8)) {
                    bundle.putString("source", str8);
                }
                if (!TextUtils.isEmpty(str7)) {
                    bundle.putString("medium", str7);
                }
                if (!TextUtils.isEmpty(str6)) {
                    bundle.putString("gclid", str6);
                }
                if (!TextUtils.isEmpty(str5)) {
                    bundle.putString("gbraid", str5);
                }
                String queryParameter = uri2.getQueryParameter("gad_source");
                if (!TextUtils.isEmpty(queryParameter)) {
                    bundle.putString("gad_source", queryParameter);
                }
                String queryParameter2 = uri2.getQueryParameter("utm_term");
                if (!TextUtils.isEmpty(queryParameter2)) {
                    bundle.putString("term", queryParameter2);
                }
                String queryParameter3 = uri2.getQueryParameter("utm_content");
                if (!TextUtils.isEmpty(queryParameter3)) {
                    bundle.putString("content", queryParameter3);
                }
                String queryParameter4 = uri2.getQueryParameter("aclid");
                if (!TextUtils.isEmpty(queryParameter4)) {
                    bundle.putString("aclid", queryParameter4);
                }
                String queryParameter5 = uri2.getQueryParameter("cp1");
                if (!TextUtils.isEmpty(queryParameter5)) {
                    bundle.putString("cp1", queryParameter5);
                }
                String queryParameter6 = uri2.getQueryParameter("anid");
                if (!TextUtils.isEmpty(queryParameter6)) {
                    bundle.putString("anid", queryParameter6);
                }
                if (!TextUtils.isEmpty(str4)) {
                    bundle.putString("campaign_id", str4);
                }
                if (!TextUtils.isEmpty(str3)) {
                    bundle.putString("dclid", str3);
                }
                String queryParameter7 = uri2.getQueryParameter("utm_source_platform");
                if (!TextUtils.isEmpty(queryParameter7)) {
                    bundle.putString("source_platform", queryParameter7);
                }
                String queryParameter8 = uri2.getQueryParameter("utm_creative_format");
                if (!TextUtils.isEmpty(queryParameter8)) {
                    bundle.putString("creative_format", queryParameter8);
                }
                String queryParameter9 = uri2.getQueryParameter("utm_marketing_tactic");
                if (!TextUtils.isEmpty(queryParameter9)) {
                    bundle.putString("marketing_tactic", queryParameter9);
                }
                if (!TextUtils.isEmpty(str2)) {
                    bundle.putString("srsltid", str2);
                }
                if (!TextUtils.isEmpty(str)) {
                    bundle.putString(str10, str);
                }
                for (String next : uri2.getQueryParameterNames()) {
                    if (next.startsWith("gad_")) {
                        String queryParameter10 = uri2.getQueryParameter(next);
                        if (!TextUtils.isEmpty(queryParameter10)) {
                            bundle.putString(next, queryParameter10);
                        }
                    }
                }
                return bundle;
            } catch (UnsupportedOperationException e4) {
                Z z3 = ((C0088z0) this.f768s).f1414w;
                C0088z0.l(z3);
                z3.f902A.g("Install referrer url isn't a hierarchical URI", e4);
                return null;
            }
        } else {
            return null;
        }
    }

    public final boolean q0(String str, String str2) {
        C0088z0 z0Var = (C0088z0) this.f768s;
        if (str2 == null) {
            Z z3 = z0Var.f1414w;
            C0088z0.l(z3);
            z3.f912z.g("Name is required and can't be null. Type", str);
            return false;
        } else if (str2.length() == 0) {
            Z z6 = z0Var.f1414w;
            C0088z0.l(z6);
            z6.f912z.g("Name is required and can't be empty. Type", str);
            return false;
        } else {
            int codePointAt = str2.codePointAt(0);
            if (!Character.isLetter(codePointAt)) {
                Z z7 = z0Var.f1414w;
                C0088z0.l(z7);
                z7.f912z.h(str, str2, "Name must start with a letter. Type, name");
                return false;
            }
            int length = str2.length();
            int charCount = Character.charCount(codePointAt);
            while (charCount < length) {
                int codePointAt2 = str2.codePointAt(charCount);
                if (codePointAt2 == 95 || Character.isLetterOrDigit(codePointAt2)) {
                    charCount += Character.charCount(codePointAt2);
                } else {
                    Z z8 = z0Var.f1414w;
                    C0088z0.l(z8);
                    z8.f912z.h(str, str2, "Name must consist of letters, digits or _ (underscores). Type, name");
                    return false;
                }
            }
            return true;
        }
    }

    public final boolean r0(String str, String str2) {
        C0088z0 z0Var = (C0088z0) this.f768s;
        if (str2 == null) {
            Z z3 = z0Var.f1414w;
            C0088z0.l(z3);
            z3.f912z.g("Name is required and can't be null. Type", str);
            return false;
        } else if (str2.length() == 0) {
            Z z6 = z0Var.f1414w;
            C0088z0.l(z6);
            z6.f912z.g("Name is required and can't be empty. Type", str);
            return false;
        } else {
            int codePointAt = str2.codePointAt(0);
            if (!Character.isLetter(codePointAt)) {
                if (codePointAt == 95) {
                    codePointAt = 95;
                } else {
                    Z z7 = z0Var.f1414w;
                    C0088z0.l(z7);
                    z7.f912z.h(str, str2, "Name must start with a letter or _ (underscore). Type, name");
                    return false;
                }
            }
            int length = str2.length();
            int charCount = Character.charCount(codePointAt);
            while (charCount < length) {
                int codePointAt2 = str2.codePointAt(charCount);
                if (codePointAt2 == 95 || Character.isLetterOrDigit(codePointAt2)) {
                    charCount += Character.charCount(codePointAt2);
                } else {
                    Z z8 = z0Var.f1414w;
                    C0088z0.l(z8);
                    z8.f912z.h(str, str2, "Name must consist of letters, digits or _ (underscores). Type, name");
                    return false;
                }
            }
            return true;
        }
    }

    public final boolean s() {
        return true;
    }

    public final boolean s0(String str, String[] strArr, String[] strArr2, String str2) {
        C0088z0 z0Var = (C0088z0) this.f768s;
        if (str2 == null) {
            Z z3 = z0Var.f1414w;
            C0088z0.l(z3);
            z3.f912z.g("Name is required and can't be null. Type", str);
            return false;
        }
        String[] strArr3 = f1082A;
        for (int i6 = 0; i6 < 3; i6++) {
            if (str2.startsWith(strArr3[i6])) {
                Z z6 = z0Var.f1414w;
                C0088z0.l(z6);
                z6.f912z.h(str, str2, "Name starts with reserved prefix. Type, name");
                return false;
            }
        }
        if (strArr == null || !P(str2, strArr)) {
            return true;
        }
        if (strArr2 != null && P(str2, strArr2)) {
            return true;
        }
        Z z7 = z0Var.f1414w;
        C0088z0.l(z7);
        z7.f912z.h(str, str2, "Name is reserved. Type, name");
        return false;
    }

    public final boolean t0(int i6, String str, String str2) {
        C0088z0 z0Var = (C0088z0) this.f768s;
        if (str2 == null) {
            Z z3 = z0Var.f1414w;
            C0088z0.l(z3);
            z3.f912z.g("Name is required and can't be null. Type", str);
            return false;
        } else if (str2.codePointCount(0, str2.length()) <= i6) {
            return true;
        } else {
            Z z6 = z0Var.f1414w;
            C0088z0.l(z6);
            z6.f912z.i("Name is too long. Type, maximum supported length, name", str, Integer.valueOf(i6), str2);
            return false;
        }
    }

    public final int u0(String str) {
        if (!r0("event", str)) {
            return 2;
        }
        if (!s0("event", Q0.f825a, Q0.f826b, str)) {
            return 13;
        }
        ((C0088z0) this.f768s).getClass();
        if (!t0(40, "event", str)) {
            return 2;
        }
        return 0;
    }

    public final boolean v(String str) {
        boolean isEmpty = TextUtils.isEmpty(str);
        C0088z0 z0Var = (C0088z0) this.f768s;
        if (!isEmpty) {
            y.h(str);
            if (str.matches("^1:\\d+:android:[a-f0-9]+$")) {
                return true;
            }
            Z z3 = z0Var.f1414w;
            C0088z0.l(z3);
            z3.f912z.g("Invalid google_app_id. Firebase Analytics disabled. See https://goo.gl/NAOOOI. provided id", Z.z(str));
            return false;
        }
        Z z6 = z0Var.f1414w;
        C0088z0.l(z6);
        z6.f912z.f("Missing google_app_id. Firebase Analytics disabled. See https://goo.gl/NAOOOI");
        return false;
    }

    public final int v0(String str) {
        if (!r0("user property", str)) {
            return 6;
        }
        if (!s0("user property", Q0.f833i, (String[]) null, str)) {
            return 15;
        }
        ((C0088z0) this.f768s).getClass();
        if (!t0(24, "user property", str)) {
            return 6;
        }
        return 0;
    }

    public final int w0(String str) {
        if (!q0("event param", str)) {
            return 3;
        }
        if (!s0("event param", (String[]) null, (String[]) null, str)) {
            return 14;
        }
        ((C0088z0) this.f768s).getClass();
        if (!t0(40, "event param", str)) {
            return 3;
        }
        return 0;
    }

    /* JADX WARNING: Removed duplicated region for block: B:35:0x00af  */
    /* JADX WARNING: Removed duplicated region for block: B:36:0x00b5  */
    /* JADX WARNING: Removed duplicated region for block: B:39:0x00c8  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final int x(java.lang.String r13, java.lang.String r14, java.lang.Object r15, android.os.Bundle r16, java.util.List r17, boolean r18, boolean r19) {
        /*
            r12 = this;
            r3 = r16
            r12.r()
            boolean r4 = y0(r15)
            java.lang.String r5 = "param"
            java.lang.Object r6 = r12.f768s
            B2.z0 r6 = (B2.C0088z0) r6
            r7 = 0
            if (r4 == 0) goto L_0x009b
            if (r19 == 0) goto L_0x009d
            java.lang.String[] r4 = B2.Q0.f831g
            boolean r4 = P(r14, r4)
            if (r4 != 0) goto L_0x001f
            r1 = 20
            return r1
        L_0x001f:
            B2.C1 r4 = r6.o()
            r4.r()
            r4.s()
            boolean r8 = r4.y()
            if (r8 != 0) goto L_0x0030
            goto L_0x0045
        L_0x0030:
            java.lang.Object r4 = r4.f768s
            B2.z0 r4 = (B2.C0088z0) r4
            B2.f2 r4 = r4.f1417z
            B2.C0088z0.j(r4)
            int r4 = r4.W()
            r8 = 200900(0x310c4, float:2.81521E-40)
            if (r4 >= r8) goto L_0x0045
            r1 = 25
            return r1
        L_0x0045:
            boolean r4 = r15 instanceof android.os.Parcelable[]
            if (r4 == 0) goto L_0x004e
            r8 = r15
            android.os.Parcelable[] r8 = (android.os.Parcelable[]) r8
            int r8 = r8.length
            goto L_0x0059
        L_0x004e:
            boolean r8 = r15 instanceof java.util.ArrayList
            if (r8 == 0) goto L_0x009b
            r8 = r15
            java.util.ArrayList r8 = (java.util.ArrayList) r8
            int r8 = r8.size()
        L_0x0059:
            r9 = 200(0xc8, float:2.8E-43)
            if (r8 <= r9) goto L_0x009b
            B2.Z r10 = r6.f1414w
            B2.C0088z0.l(r10)
            java.lang.Integer r8 = java.lang.Integer.valueOf(r8)
            java.lang.String r11 = "Parameter array is too long; discarded. Value kind, name, array length"
            B2.X r10 = r10.f904C
            r10.i(r11, r5, r14, r8)
            r8 = 17
            if (r4 == 0) goto L_0x0081
            r4 = r15
            android.os.Parcelable[] r4 = (android.os.Parcelable[]) r4
            int r10 = r4.length
            if (r10 <= r9) goto L_0x00a0
            java.lang.Object[] r4 = java.util.Arrays.copyOf(r4, r9)
            android.os.Parcelable[] r4 = (android.os.Parcelable[]) r4
            r3.putParcelableArray(r14, r4)
            goto L_0x00a0
        L_0x0081:
            boolean r4 = r15 instanceof java.util.ArrayList
            if (r4 == 0) goto L_0x00a0
            r4 = r15
            java.util.ArrayList r4 = (java.util.ArrayList) r4
            int r10 = r4.size()
            if (r10 <= r9) goto L_0x00a0
            java.util.ArrayList r10 = new java.util.ArrayList
            java.util.List r4 = r4.subList(r7, r9)
            r10.<init>(r4)
            r3.putParcelableArrayList(r14, r10)
            goto L_0x00a0
        L_0x009b:
            r8 = r7
            goto L_0x00a0
        L_0x009d:
            r1 = 21
            return r1
        L_0x00a0:
            boolean r3 = O(r13)
            r4 = 500(0x1f4, float:7.0E-43)
            if (r3 != 0) goto L_0x00b5
            boolean r3 = O(r14)
            if (r3 == 0) goto L_0x00af
            goto L_0x00b5
        L_0x00af:
            B2.h r3 = r6.f1412u
            r3.getClass()
            goto L_0x00c0
        L_0x00b5:
            B2.h r3 = r6.f1412u
            r3.getClass()
            r3 = 256(0x100, float:3.59E-43)
            int r4 = java.lang.Math.max(r4, r3)
        L_0x00c0:
            boolean r3 = r12.z0(r5, r14, r4, r15)
            if (r3 == 0) goto L_0x00c8
            goto L_0x0148
        L_0x00c8:
            if (r19 == 0) goto L_0x0149
            boolean r3 = r15 instanceof android.os.Bundle
            if (r3 == 0) goto L_0x00dc
            r3 = r15
            android.os.Bundle r3 = (android.os.Bundle) r3
            r0 = r12
            r1 = r13
            r2 = r14
            r4 = r17
            r5 = r18
            r0.A0(r1, r2, r3, r4, r5)
            return r8
        L_0x00dc:
            boolean r0 = r15 instanceof android.os.Parcelable[]
            if (r0 == 0) goto L_0x010d
            r9 = r15
            android.os.Parcelable[] r9 = (android.os.Parcelable[]) r9
            int r10 = r9.length
        L_0x00e4:
            if (r7 >= r10) goto L_0x0148
            r0 = r9[r7]
            boolean r1 = r0 instanceof android.os.Bundle
            if (r1 != 0) goto L_0x00fd
            B2.Z r1 = r6.f1414w
            B2.C0088z0.l(r1)
            java.lang.Class r0 = r0.getClass()
            java.lang.String r3 = "All Parcelable[] elements must be of type Bundle. Value type, name"
            B2.X r1 = r1.f904C
            r1.h(r0, r14, r3)
            goto L_0x0149
        L_0x00fd:
            r3 = r0
            android.os.Bundle r3 = (android.os.Bundle) r3
            r0 = r12
            r1 = r13
            r2 = r14
            r4 = r17
            r5 = r18
            r0.A0(r1, r2, r3, r4, r5)
            int r7 = r7 + 1
            goto L_0x00e4
        L_0x010d:
            boolean r0 = r15 instanceof java.util.ArrayList
            if (r0 == 0) goto L_0x0149
            r9 = r15
            java.util.ArrayList r9 = (java.util.ArrayList) r9
            int r10 = r9.size()
        L_0x0118:
            if (r7 >= r10) goto L_0x0148
            java.lang.Object r0 = r9.get(r7)
            boolean r1 = r0 instanceof android.os.Bundle
            if (r1 != 0) goto L_0x0138
            B2.Z r1 = r6.f1414w
            B2.C0088z0.l(r1)
            if (r0 == 0) goto L_0x012e
            java.lang.Class r0 = r0.getClass()
            goto L_0x0130
        L_0x012e:
            java.lang.String r0 = "null"
        L_0x0130:
            java.lang.String r3 = "All ArrayList elements must be of type Bundle. Value type, name"
            B2.X r1 = r1.f904C
            r1.h(r0, r14, r3)
            goto L_0x0149
        L_0x0138:
            r3 = r0
            android.os.Bundle r3 = (android.os.Bundle) r3
            r0 = r12
            r1 = r13
            r2 = r14
            r4 = r17
            r5 = r18
            r0.A0(r1, r2, r3, r4, r5)
            int r7 = r7 + 1
            goto L_0x0118
        L_0x0148:
            return r8
        L_0x0149:
            r0 = 4
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: B2.f2.x(java.lang.String, java.lang.String, java.lang.Object, android.os.Bundle, java.util.List, boolean, boolean):int");
    }

    public final int x0(String str) {
        if (!r0("event param", str)) {
            return 3;
        }
        if (!s0("event param", (String[]) null, (String[]) null, str)) {
            return 14;
        }
        ((C0088z0) this.f768s).getClass();
        if (!t0(40, "event param", str)) {
            return 3;
        }
        return 0;
    }

    public final Object y(String str, Object obj) {
        boolean equals = "_ev".equals(str);
        int i6 = 500;
        C0088z0 z0Var = (C0088z0) this.f768s;
        if (equals) {
            z0Var.f1412u.getClass();
            return k0(Math.max(500, 256), obj, true, true);
        }
        if (O(str)) {
            z0Var.f1412u.getClass();
            i6 = Math.max(500, 256);
        } else {
            z0Var.f1412u.getClass();
        }
        return k0(i6, obj, false, true);
    }

    public final Bundle z(String str, Bundle bundle, List list, boolean z3) {
        int i6;
        int i7;
        String str2;
        String str3;
        String str4 = str;
        Bundle bundle2 = bundle;
        List list2 = list;
        boolean P6 = P(str4, Q0.f828d);
        if (bundle2 == null) {
            return null;
        }
        Bundle bundle3 = new Bundle(bundle2);
        C0088z0 z0Var = (C0088z0) this.f768s;
        f2 f2Var = ((C0088z0) z0Var.f1412u.f768s).f1417z;
        C0088z0.j(f2Var);
        if (f2Var.V(201500000)) {
            i6 = 100;
        } else {
            i6 = 25;
        }
        int i8 = i6;
        Iterator it = new TreeSet(bundle2.keySet()).iterator();
        int i9 = 0;
        boolean z6 = false;
        while (it.hasNext()) {
            String str5 = (String) it.next();
            if (list2 == null || !list2.contains(str5)) {
                if (!z3) {
                    i7 = w0(str5);
                } else {
                    i7 = 0;
                }
                if (i7 == 0) {
                    i7 = x0(str5);
                }
            } else {
                i7 = 0;
            }
            if (i7 != 0) {
                if (i7 == 3) {
                    str3 = str5;
                } else {
                    str3 = null;
                }
                D(bundle3, i7, str5, str3);
                bundle3.remove(str5);
            } else {
                int x6 = x(str4, str5, bundle2.get(str5), bundle3, list2, z3, P6);
                if (x6 == 17) {
                    D(bundle3, 17, str5, Boolean.FALSE);
                } else if (x6 != 0 && !"_ev".equals(str5)) {
                    if (x6 == 21) {
                        str2 = str4;
                    } else {
                        str2 = str5;
                    }
                    D(bundle3, x6, str2, bundle2.get(str5));
                    bundle3.remove(str5);
                }
                if (o0(str5) && (i9 = i9 + 1) > i8) {
                    if (!z0Var.f1412u.B((String) null, H.f711f1) || !z6) {
                        StringBuilder sb = new StringBuilder(String.valueOf(i8).length() + 37);
                        sb.append("Event can't contain more than ");
                        sb.append(i8);
                        sb.append(" params");
                        String sb2 = sb.toString();
                        Z z7 = z0Var.f1414w;
                        C0088z0.l(z7);
                        T t4 = z0Var.f1391A;
                        z7.f912z.h(t4.a(str4), t4.e(bundle2), sb2);
                    }
                    j0(5, bundle3);
                    bundle3.remove(str5);
                    z6 = true;
                }
            }
            list2 = list;
        }
        return bundle3;
    }

    public final boolean z0(String str, String str2, int i6, Object obj) {
        if (obj == null || (obj instanceof Long) || (obj instanceof Float) || (obj instanceof Integer) || (obj instanceof Byte) || (obj instanceof Short) || (obj instanceof Boolean) || (obj instanceof Double)) {
            return true;
        }
        if (!(obj instanceof String) && !(obj instanceof Character) && !(obj instanceof CharSequence)) {
            return false;
        }
        String obj2 = obj.toString();
        if (obj2.codePointCount(0, obj2.length()) > i6) {
            Z z3 = ((C0088z0) this.f768s).f1414w;
            C0088z0.l(z3);
            z3.f904C.i("Value is too long; discarded. Value kind, name, value length", str, str2, Integer.valueOf(obj2.length()));
            return false;
        }
        return true;
    }
}
