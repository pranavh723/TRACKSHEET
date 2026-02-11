package a;

import C.K;
import K5.a;
import K5.c;
import K5.d;
import V4.i;
import W.f;
import W1.l;
import X2.C0443a;
import Y0.C0460c;
import Y4.g;
import a3.C0497a;
import a3.C0499c;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcelable;
import android.util.Log;
import android.util.Size;
import android.util.SizeF;
import androidx.glance.appwidget.protobuf.C0576i;
import b3.C0627a;
import c5.C0686c;
import c5.C0692i;
import com.google.android.gms.internal.measurement.C2021a2;
import e3.C2247a;
import io.flutter.plugins.firebase.analytics.Constants;
import java.io.Serializable;
import java.lang.reflect.InvocationTargetException;
import java.math.RoundingMode;
import java.security.GeneralSecurityException;
import java.security.Provider;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.logging.Logger;
import javax.crypto.Mac;
import m5.p;
import n.C2464l0;
import n5.h;
import v5.m;
import x0.y;
import x5.C2931v;

/* renamed from: a.a  reason: case insensitive filesystem */
public abstract class C0491a implements C0499c {
    public static final ExecutorService b(boolean z3) {
        ExecutorService newFixedThreadPool = Executors.newFixedThreadPool(Math.max(2, Math.min(Runtime.getRuntime().availableProcessors() - 1, 4)), new C0460c(z3));
        h.d("newFixedThreadPool(...)", newFixedThreadPool);
        return newFixedThreadPool;
    }

    public static final void c(a aVar, c cVar, String str) {
        Logger logger = d.f2631i;
        logger.fine(cVar.f2625b + ' ' + String.format("%-22s", Arrays.copyOf(new Object[]{str}, 1)) + ": " + aVar.f2618a);
    }

    public static final f d(String str) {
        h.e(Constants.NAME, str);
        return new f(str);
    }

    public static final Bundle e(g... gVarArr) {
        Bundle bundle = new Bundle(gVarArr.length);
        for (g gVar : gVarArr) {
            String str = (String) gVar.f6963r;
            Object obj = gVar.f6964s;
            if (obj == null) {
                bundle.putString(str, (String) null);
            } else if (obj instanceof Boolean) {
                bundle.putBoolean(str, ((Boolean) obj).booleanValue());
            } else if (obj instanceof Byte) {
                bundle.putByte(str, ((Number) obj).byteValue());
            } else if (obj instanceof Character) {
                bundle.putChar(str, ((Character) obj).charValue());
            } else if (obj instanceof Double) {
                bundle.putDouble(str, ((Number) obj).doubleValue());
            } else if (obj instanceof Float) {
                bundle.putFloat(str, ((Number) obj).floatValue());
            } else if (obj instanceof Integer) {
                bundle.putInt(str, ((Number) obj).intValue());
            } else if (obj instanceof Long) {
                bundle.putLong(str, ((Number) obj).longValue());
            } else if (obj instanceof Short) {
                bundle.putShort(str, ((Number) obj).shortValue());
            } else if (obj instanceof Bundle) {
                bundle.putBundle(str, (Bundle) obj);
            } else if (obj instanceof CharSequence) {
                bundle.putCharSequence(str, (CharSequence) obj);
            } else if (obj instanceof Parcelable) {
                bundle.putParcelable(str, (Parcelable) obj);
            } else if (obj instanceof boolean[]) {
                bundle.putBooleanArray(str, (boolean[]) obj);
            } else if (obj instanceof byte[]) {
                bundle.putByteArray(str, (byte[]) obj);
            } else if (obj instanceof char[]) {
                bundle.putCharArray(str, (char[]) obj);
            } else if (obj instanceof double[]) {
                bundle.putDoubleArray(str, (double[]) obj);
            } else if (obj instanceof float[]) {
                bundle.putFloatArray(str, (float[]) obj);
            } else if (obj instanceof int[]) {
                bundle.putIntArray(str, (int[]) obj);
            } else if (obj instanceof long[]) {
                bundle.putLongArray(str, (long[]) obj);
            } else if (obj instanceof short[]) {
                bundle.putShortArray(str, (short[]) obj);
            } else if (obj instanceof Object[]) {
                Class<?> componentType = obj.getClass().getComponentType();
                h.b(componentType);
                if (Parcelable.class.isAssignableFrom(componentType)) {
                    bundle.putParcelableArray(str, (Parcelable[]) obj);
                } else if (String.class.isAssignableFrom(componentType)) {
                    bundle.putStringArray(str, (String[]) obj);
                } else if (CharSequence.class.isAssignableFrom(componentType)) {
                    bundle.putCharSequenceArray(str, (CharSequence[]) obj);
                } else if (Serializable.class.isAssignableFrom(componentType)) {
                    bundle.putSerializable(str, (Serializable) obj);
                } else {
                    throw new IllegalArgumentException("Illegal value array type " + componentType.getCanonicalName() + " for key \"" + str + '\"');
                }
            } else if (obj instanceof Serializable) {
                bundle.putSerializable(str, (Serializable) obj);
            } else if (obj instanceof IBinder) {
                bundle.putBinder(str, (IBinder) obj);
            } else if (obj instanceof Size) {
                bundle.putSize(str, (Size) obj);
            } else if (obj instanceof SizeF) {
                bundle.putSizeF(str, (SizeF) obj);
            } else {
                throw new IllegalArgumentException("Illegal value type " + obj.getClass().getCanonicalName() + " for key \"" + str + '\"');
            }
        }
        return bundle;
    }

    public static final int f(D0.c cVar, String str) {
        h.e("<this>", cVar);
        int g6 = g(cVar, str);
        if (g6 >= 0) {
            return g6;
        }
        int g7 = g(cVar, "`" + str + '`');
        if (g7 >= 0) {
            return g7;
        }
        if (Build.VERSION.SDK_INT > 25 || str.length() == 0) {
            return -1;
        }
        int k5 = cVar.k();
        String concat = ".".concat(str);
        String str2 = "." + str + '`';
        for (int i6 = 0; i6 < k5; i6++) {
            String N6 = cVar.N(i6);
            if (N6.length() >= str.length() + 2 && (m.O(N6, concat) || (N6.charAt(0) == '`' && m.O(N6, str2)))) {
                return i6;
            }
        }
        return -1;
    }

    public static final int g(D0.c cVar, String str) {
        h.e("<this>", cVar);
        h.e(Constants.NAME, str);
        int k5 = cVar.k();
        for (int i6 = 0; i6 < k5; i6++) {
            if (str.equals(cVar.N(i6))) {
                return i6;
            }
        }
        return -1;
    }

    public static final void h(int i6, int i7) {
        if (i6 > i7) {
            throw new IndexOutOfBoundsException("toIndex (" + i6 + ") is greater than size (" + i7 + ").");
        }
    }

    public static C0499c i(C0497a aVar) {
        l lVar = aVar.f7249f;
        C0627a aVar2 = new C0627a(((C2247a) lVar.f6343s).b());
        try {
            Provider a6 = C0443a.a();
            if (a6 != null) {
                Mac.getInstance("AESCMAC", a6);
                return new i(11, (Object) aVar2, (Object) new i(((C2247a) lVar.f6343s).b(), a6));
            }
            throw new GeneralSecurityException("Conscrypt not available");
        } catch (GeneralSecurityException unused) {
            return aVar2;
        }
    }

    public static int j(int i6, int i7) {
        RoundingMode roundingMode = RoundingMode.UP;
        if (i7 != 0) {
            int i8 = i6 / i7;
            int i9 = i6 - (i7 * i8);
            if (i9 == 0) {
                return i8;
            }
            int i10 = ((i6 ^ i7) >> 31) | 1;
            switch (R3.d.f5388a[roundingMode.ordinal()]) {
                case 1:
                case 2:
                    return i8;
                case 3:
                    break;
                case 4:
                    if (i10 <= 0) {
                        return i8;
                    }
                    break;
                case 5:
                    if (i10 >= 0) {
                        return i8;
                    }
                    break;
                case 6:
                case 7:
                case 8:
                    int abs = Math.abs(i9);
                    int abs2 = abs - (Math.abs(i7) - abs);
                    if (abs2 == 0) {
                        RoundingMode roundingMode2 = RoundingMode.HALF_UP;
                        RoundingMode roundingMode3 = RoundingMode.HALF_EVEN;
                        return i8;
                    } else if (abs2 <= 0) {
                        return i8;
                    }
                    break;
                default:
                    throw new AssertionError();
            }
            return i8 + i10;
        }
        throw new ArithmeticException("/ by zero");
    }

    public static String k(C0576i iVar) {
        StringBuilder sb = new StringBuilder(iVar.size());
        for (int i6 = 0; i6 < iVar.size(); i6++) {
            byte b6 = iVar.b(i6);
            if (b6 == 34) {
                sb.append("\\\"");
            } else if (b6 == 39) {
                sb.append("\\'");
            } else if (b6 != 92) {
                switch (b6) {
                    case 7:
                        sb.append("\\a");
                        break;
                    case 8:
                        sb.append("\\b");
                        break;
                    case 9:
                        sb.append("\\t");
                        break;
                    case 10:
                        sb.append("\\n");
                        break;
                    case 11:
                        sb.append("\\v");
                        break;
                    case 12:
                        sb.append("\\f");
                        break;
                    case 13:
                        sb.append("\\r");
                        break;
                    default:
                        if (b6 >= 32 && b6 <= 126) {
                            sb.append((char) b6);
                            break;
                        } else {
                            sb.append('\\');
                            sb.append((char) (((b6 >>> 6) & 3) + 48));
                            sb.append((char) (((b6 >>> 3) & 7) + 48));
                            sb.append((char) ((b6 & 7) + 48));
                            break;
                        }
                        break;
                }
            } else {
                sb.append("\\\\");
            }
        }
        return sb.toString();
    }

    public static final String l(long j) {
        String str;
        if (j <= -999500000) {
            str = A.d.m(new StringBuilder(), (j - ((long) 500000000)) / ((long) 1000000000), " s ");
        } else if (j <= -999500) {
            str = A.d.m(new StringBuilder(), (j - ((long) 500000)) / ((long) 1000000), " ms");
        } else if (j <= 0) {
            str = A.d.m(new StringBuilder(), (j - ((long) 500)) / ((long) 1000), " µs");
        } else if (j < 999500) {
            str = A.d.m(new StringBuilder(), (j + ((long) 500)) / ((long) 1000), " µs");
        } else if (j < 999500000) {
            str = A.d.m(new StringBuilder(), (j + ((long) 500000)) / ((long) 1000000), " ms");
        } else {
            str = A.d.m(new StringBuilder(), (j + ((long) 500000000)) / ((long) 1000000000), " s ");
        }
        return String.format("%6s", Arrays.copyOf(new Object[]{str}, 1));
    }

    /* JADX WARNING: Code restructure failed: missing block: B:19:0x0047, code lost:
        if (r5.f1854c == r8.hashCode()) goto L_0x0049;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static android.content.res.ColorStateList m(android.content.Context r8, int r9) {
        /*
            android.content.res.Resources r0 = r8.getResources()
            android.content.res.Resources$Theme r8 = r8.getTheme()
            F.i r1 = new F.i
            r1.<init>(r0, r8)
            java.lang.Object r2 = F.j.f1859c
            monitor-enter(r2)
            java.util.WeakHashMap r3 = F.j.f1858b     // Catch:{ all -> 0x003c }
            java.lang.Object r3 = r3.get(r1)     // Catch:{ all -> 0x003c }
            android.util.SparseArray r3 = (android.util.SparseArray) r3     // Catch:{ all -> 0x003c }
            r4 = 0
            if (r3 == 0) goto L_0x0050
            int r5 = r3.size()     // Catch:{ all -> 0x003c }
            if (r5 <= 0) goto L_0x0050
            java.lang.Object r5 = r3.get(r9)     // Catch:{ all -> 0x003c }
            F.h r5 = (F.h) r5     // Catch:{ all -> 0x003c }
            if (r5 == 0) goto L_0x0050
            android.content.res.Configuration r6 = r5.f1853b     // Catch:{ all -> 0x003c }
            android.content.res.Configuration r7 = r0.getConfiguration()     // Catch:{ all -> 0x003c }
            boolean r6 = r6.equals(r7)     // Catch:{ all -> 0x003c }
            if (r6 == 0) goto L_0x004d
            if (r8 != 0) goto L_0x003f
            int r6 = r5.f1854c     // Catch:{ all -> 0x003c }
            if (r6 == 0) goto L_0x0049
            goto L_0x003f
        L_0x003c:
            r8 = move-exception
            goto L_0x00b8
        L_0x003f:
            if (r8 == 0) goto L_0x004d
            int r6 = r5.f1854c     // Catch:{ all -> 0x003c }
            int r7 = r8.hashCode()     // Catch:{ all -> 0x003c }
            if (r6 != r7) goto L_0x004d
        L_0x0049:
            android.content.res.ColorStateList r3 = r5.f1852a     // Catch:{ all -> 0x003c }
            monitor-exit(r2)     // Catch:{ all -> 0x003c }
            goto L_0x0052
        L_0x004d:
            r3.remove(r9)     // Catch:{ all -> 0x003c }
        L_0x0050:
            monitor-exit(r2)     // Catch:{ all -> 0x003c }
            r3 = r4
        L_0x0052:
            if (r3 == 0) goto L_0x0055
            return r3
        L_0x0055:
            java.lang.ThreadLocal r2 = F.j.f1857a
            java.lang.Object r3 = r2.get()
            android.util.TypedValue r3 = (android.util.TypedValue) r3
            if (r3 != 0) goto L_0x0067
            android.util.TypedValue r3 = new android.util.TypedValue
            r3.<init>()
            r2.set(r3)
        L_0x0067:
            r2 = 1
            r0.getValue(r9, r3, r2)
            int r2 = r3.type
            r3 = 28
            if (r2 < r3) goto L_0x0076
            r3 = 31
            if (r2 > r3) goto L_0x0076
            goto L_0x0087
        L_0x0076:
            android.content.res.XmlResourceParser r2 = r0.getXml(r9)
            android.content.res.ColorStateList r4 = F.c.a(r0, r2, r8)     // Catch:{ Exception -> 0x007f }
            goto L_0x0087
        L_0x007f:
            r2 = move-exception
            java.lang.String r3 = "ResourcesCompat"
            java.lang.String r5 = "Failed to inflate ColorStateList, leaving it to the framework"
            android.util.Log.w(r3, r5, r2)
        L_0x0087:
            if (r4 == 0) goto L_0x00b3
            java.lang.Object r2 = F.j.f1859c
            monitor-enter(r2)
            java.util.WeakHashMap r0 = F.j.f1858b     // Catch:{ all -> 0x009f }
            java.lang.Object r3 = r0.get(r1)     // Catch:{ all -> 0x009f }
            android.util.SparseArray r3 = (android.util.SparseArray) r3     // Catch:{ all -> 0x009f }
            if (r3 != 0) goto L_0x00a1
            android.util.SparseArray r3 = new android.util.SparseArray     // Catch:{ all -> 0x009f }
            r3.<init>()     // Catch:{ all -> 0x009f }
            r0.put(r1, r3)     // Catch:{ all -> 0x009f }
            goto L_0x00a1
        L_0x009f:
            r8 = move-exception
            goto L_0x00b1
        L_0x00a1:
            F.h r0 = new F.h     // Catch:{ all -> 0x009f }
            android.content.res.Resources r1 = r1.f1855a     // Catch:{ all -> 0x009f }
            android.content.res.Configuration r1 = r1.getConfiguration()     // Catch:{ all -> 0x009f }
            r0.<init>(r4, r1, r8)     // Catch:{ all -> 0x009f }
            r3.append(r9, r0)     // Catch:{ all -> 0x009f }
            monitor-exit(r2)     // Catch:{ all -> 0x009f }
            goto L_0x00b7
        L_0x00b1:
            monitor-exit(r2)     // Catch:{ all -> 0x009f }
            throw r8
        L_0x00b3:
            android.content.res.ColorStateList r4 = r0.getColorStateList(r9, r8)
        L_0x00b7:
            return r4
        L_0x00b8:
            monitor-exit(r2)     // Catch:{ all -> 0x003c }
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: a.C0491a.m(android.content.Context, int):android.content.res.ColorStateList");
    }

    public static final int n(D0.c cVar, String str) {
        h.e("stmt", cVar);
        int f6 = f(cVar, str);
        if (f6 >= 0) {
            return f6;
        }
        int k5 = cVar.k();
        ArrayList arrayList = new ArrayList(k5);
        for (int i6 = 0; i6 < k5; i6++) {
            arrayList.add(cVar.N(i6));
        }
        String c02 = Z4.l.c0(arrayList, (String) null, (String) null, (String) null, (m5.l) null, 63);
        throw new IllegalArgumentException("Column '" + str + "' does not exist. Available columns: [" + c02 + ']');
    }

    public static Drawable o(Context context, int i6) {
        return C2464l0.b().c(context, i6);
    }

    public static int p(Object obj) {
        if (Build.VERSION.SDK_INT >= 28) {
            return K.h(obj);
        }
        try {
            return ((Integer) obj.getClass().getMethod("getResId", new Class[0]).invoke(obj, new Object[0])).intValue();
        } catch (IllegalAccessException e4) {
            Log.e("IconCompat", "Unable to get icon resource", e4);
            return 0;
        } catch (InvocationTargetException e6) {
            Log.e("IconCompat", "Unable to get icon resource", e6);
            return 0;
        } catch (NoSuchMethodException e7) {
            Log.e("IconCompat", "Unable to get icon resource", e7);
            return 0;
        }
    }

    public static String q(Object obj) {
        if (Build.VERSION.SDK_INT >= 28) {
            return K.i(obj);
        }
        try {
            return (String) obj.getClass().getMethod("getResPackage", new Class[0]).invoke(obj, new Object[0]);
        } catch (IllegalAccessException e4) {
            Log.e("IconCompat", "Unable to get icon package", e4);
            return null;
        } catch (InvocationTargetException e6) {
            Log.e("IconCompat", "Unable to get icon package", e6);
            return null;
        } catch (NoSuchMethodException e7) {
            Log.e("IconCompat", "Unable to get icon package", e7);
            return null;
        }
    }

    public static int r(Object obj) {
        if (Build.VERSION.SDK_INT >= 28) {
            return K.p(obj);
        }
        try {
            return ((Integer) obj.getClass().getMethod("getType", new Class[0]).invoke(obj, new Object[0])).intValue();
        } catch (IllegalAccessException e4) {
            Log.e("IconCompat", "Unable to get icon type " + obj, e4);
            return -1;
        } catch (InvocationTargetException e6) {
            Log.e("IconCompat", "Unable to get icon type " + obj, e6);
            return -1;
        } catch (NoSuchMethodException e7) {
            Log.e("IconCompat", "Unable to get icon type " + obj, e7);
            return -1;
        }
    }

    public static Uri s(Object obj) {
        if (Build.VERSION.SDK_INT >= 28) {
            return K.q(obj);
        }
        try {
            return (Uri) obj.getClass().getMethod("getUri", new Class[0]).invoke(obj, new Object[0]);
        } catch (IllegalAccessException e4) {
            Log.e("IconCompat", "Unable to get icon uri", e4);
            return null;
        } catch (InvocationTargetException e6) {
            Log.e("IconCompat", "Unable to get icon uri", e6);
            return null;
        } catch (NoSuchMethodException e7) {
            Log.e("IconCompat", "Unable to get icon uri", e7);
            return null;
        }
    }

    public static String t(String str, String str2) {
        int length = str.length() - str2.length();
        if (length < 0 || length > 1) {
            throw new IllegalArgumentException("Invalid input received");
        }
        StringBuilder sb = new StringBuilder(str2.length() + str.length());
        for (int i6 = 0; i6 < str.length(); i6++) {
            sb.append(str.charAt(i6));
            if (str2.length() > i6) {
                sb.append(str2.charAt(i6));
            }
        }
        return sb.toString();
    }

    public static final Object u(p pVar) {
        Thread.interrupted();
        return C2931v.t(C0692i.f8569r, new y(pVar, (C0686c) null));
    }

    public static final f v(String str) {
        h.e(Constants.NAME, str);
        return new f(str);
    }

    public static String w(C2021a2 a2Var) {
        StringBuilder sb = new StringBuilder(a2Var.f());
        for (int i6 = 0; i6 < a2Var.f(); i6++) {
            byte b6 = a2Var.b(i6);
            if (b6 == 34) {
                sb.append("\\\"");
            } else if (b6 == 39) {
                sb.append("\\'");
            } else if (b6 != 92) {
                switch (b6) {
                    case 7:
                        sb.append("\\a");
                        break;
                    case 8:
                        sb.append("\\b");
                        break;
                    case 9:
                        sb.append("\\t");
                        break;
                    case 10:
                        sb.append("\\n");
                        break;
                    case 11:
                        sb.append("\\v");
                        break;
                    case 12:
                        sb.append("\\f");
                        break;
                    case 13:
                        sb.append("\\r");
                        break;
                    default:
                        if (b6 >= 32 && b6 <= 126) {
                            sb.append((char) b6);
                            break;
                        } else {
                            sb.append('\\');
                            sb.append((char) (((b6 >>> 6) & 3) + 48));
                            sb.append((char) (((b6 >>> 3) & 7) + 48));
                            sb.append((char) ((b6 & 7) + 48));
                            break;
                        }
                        break;
                }
            } else {
                sb.append("\\\\");
            }
        }
        return sb.toString();
    }
}
