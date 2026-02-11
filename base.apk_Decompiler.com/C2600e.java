package q2;

import A1.h;
import F0.d;
import H5.u;
import N.C0226y;
import Q1.j;
import Y.b;
import Y0.C0458a;
import Y4.e;
import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.os.Build;
import android.os.StrictMode;
import android.webkit.WebView;
import androidx.datastore.preferences.protobuf.C0517g;
import com.google.android.gms.internal.ads.C0862Yb;
import com.google.android.gms.internal.ads.L3;
import com.google.android.gms.internal.measurement.C2033d;
import com.google.android.gms.internal.measurement.C2048g;
import com.google.android.gms.internal.measurement.C2078m;
import com.google.android.gms.internal.measurement.C2083n;
import com.google.android.gms.internal.measurement.D0;
import com.google.android.gms.internal.measurement.G1;
import i4.c;
import io.flutter.embedding.android.KeyboardMap;
import java.io.IOException;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.MappedByteBuffer;
import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.logging.Level;
import java.util.logging.Logger;
import m5.C2402a;
import n.C2477s;
import u.k;
import x5.C2934y;

/* renamed from: q2.e  reason: case insensitive filesystem */
public abstract class C2600e {

    /* renamed from: a  reason: collision with root package name */
    public static ClassLoader f21210a;

    /* renamed from: b  reason: collision with root package name */
    public static Thread f21211b;

    public static k a(C2934y yVar) {
        return G1.i(new h(29, yVar));
    }

    public static long b(boolean z3, int i6, C0458a aVar, long j, long j5, int i7, boolean z6, long j6, long j7, long j8, long j9) {
        long j10;
        long j11;
        n5.h.e("backoffPolicy", aVar);
        if (j9 != Long.MAX_VALUE && z6) {
            if (i7 != 0) {
                long j12 = j5 + 900000;
                if (j9 < j12) {
                    return j12;
                }
            }
            return j9;
        } else if (z3) {
            if (aVar == C0458a.f6801s) {
                j11 = j * ((long) i6);
            } else {
                j11 = (long) Math.scalb((float) j, i6 - 1);
            }
            if (j11 > 18000000) {
                j11 = 18000000;
            }
            return j5 + j11;
        } else if (z6) {
            if (i7 == 0) {
                j10 = j5 + j6;
            } else {
                j10 = j5 + j8;
            }
            if (j7 == j8 || i7 != 0) {
                return j10;
            }
            return (j8 - j7) + j10;
        } else if (j5 == -1) {
            return Long.MAX_VALUE;
        } else {
            return j5 + j6;
        }
    }

    public static byte[] d(ArrayDeque arrayDeque, int i6) {
        if (arrayDeque.isEmpty()) {
            return new byte[0];
        }
        byte[] bArr = (byte[]) arrayDeque.remove();
        if (bArr.length == i6) {
            return bArr;
        }
        int length = i6 - bArr.length;
        byte[] copyOf = Arrays.copyOf(bArr, i6);
        while (length > 0) {
            byte[] bArr2 = (byte[]) arrayDeque.remove();
            int min = Math.min(length, bArr2.length);
            System.arraycopy(bArr2, 0, copyOf, i6 - length, min);
            length -= min;
        }
        return copyOf;
    }

    public static boolean e(Object obj, Object obj2) {
        if (obj == obj2) {
            return true;
        }
        if (obj == null || !obj.equals(obj2)) {
            return false;
        }
        return true;
    }

    public static String f(C0517g gVar) {
        StringBuilder sb = new StringBuilder(gVar.size());
        for (int i6 = 0; i6 < gVar.size(); i6++) {
            byte b6 = gVar.b(i6);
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

    public static InvocationHandler g() {
        ClassLoader classLoader;
        if (Build.VERSION.SDK_INT >= 28) {
            classLoader = WebView.getWebViewClassLoader();
        } else {
            try {
                Method declaredMethod = WebView.class.getDeclaredMethod("getFactory", new Class[0]);
                declaredMethod.setAccessible(true);
                classLoader = declaredMethod.invoke((Object) null, new Object[0]).getClass().getClassLoader();
            } catch (IllegalAccessException | NoSuchMethodException | InvocationTargetException e4) {
                throw new RuntimeException(e4);
            }
        }
        return (InvocationHandler) Class.forName("org.chromium.support_lib_glue.SupportLibReflectionUtil", false, classLoader).getDeclaredMethod("createWebViewProviderFactory", new Class[0]).invoke((Object) null, new Object[0]);
    }

    public static u h(String str) {
        if (str.equals("http/1.0")) {
            return u.HTTP_1_0;
        }
        if (str.equals("http/1.1")) {
            return u.HTTP_1_1;
        }
        if (str.equals("h2_prior_knowledge")) {
            return u.H2_PRIOR_KNOWLEDGE;
        }
        if (str.equals("h2")) {
            return u.HTTP_2;
        }
        if (str.equals("spdy/3.1")) {
            return u.SPDY_3;
        }
        if (str.equals("quic")) {
            return u.QUIC;
        }
        throw new IOException("Unexpected protocol: ".concat(str));
    }

    public static d i(c cVar, SQLiteDatabase sQLiteDatabase) {
        n5.h.e("refHolder", cVar);
        d dVar = (d) cVar.f19947s;
        if (dVar != null && dVar.f1878r.equals(sQLiteDatabase)) {
            return dVar;
        }
        d dVar2 = new d(sQLiteDatabase);
        cVar.f19947s = dVar2;
        return dVar2;
    }

    /* JADX WARNING: type inference failed for: r1v0, types: [Y4.m, Y4.d, java.lang.Object] */
    public static Y4.d j(C2402a aVar) {
        e[] eVarArr = e.f6962r;
        Y4.k kVar = Y4.k.f6970a;
        ? obj = new Object();
        obj.f6972r = aVar;
        obj.f6973s = kVar;
        return obj;
    }

    /* JADX WARNING: type inference failed for: r0v14, types: [N.y, Y.b] */
    public static b k(MappedByteBuffer mappedByteBuffer) {
        long j;
        ByteBuffer duplicate = mappedByteBuffer.duplicate();
        duplicate.order(ByteOrder.BIG_ENDIAN);
        duplicate.position(duplicate.position() + 4);
        int i6 = duplicate.getShort() & 65535;
        if (i6 <= 100) {
            duplicate.position(duplicate.position() + 6);
            int i7 = 0;
            while (true) {
                if (i7 >= i6) {
                    j = -1;
                    break;
                }
                int i8 = duplicate.getInt();
                duplicate.position(duplicate.position() + 4);
                j = ((long) duplicate.getInt()) & KeyboardMap.kValueMask;
                duplicate.position(duplicate.position() + 4);
                if (1835365473 == i8) {
                    break;
                }
                i7++;
            }
            if (j != -1) {
                duplicate.position(duplicate.position() + ((int) (j - ((long) duplicate.position()))));
                duplicate.position(duplicate.position() + 12);
                long j5 = ((long) duplicate.getInt()) & KeyboardMap.kValueMask;
                for (int i9 = 0; ((long) i9) < j5; i9++) {
                    int i10 = duplicate.getInt();
                    long j6 = ((long) duplicate.getInt()) & KeyboardMap.kValueMask;
                    duplicate.getInt();
                    if (1164798569 == i10 || 1701669481 == i10) {
                        duplicate.position((int) (j6 + j));
                        ? yVar = new C0226y();
                        duplicate.order(ByteOrder.LITTLE_ENDIAN);
                        int position = duplicate.position() + duplicate.getInt(duplicate.position());
                        yVar.f3345u = duplicate;
                        yVar.f3342r = position;
                        int i11 = position - duplicate.getInt(position);
                        yVar.f3343s = i11;
                        yVar.f3344t = ((ByteBuffer) yVar.f3345u).getShort(i11);
                        return yVar;
                    }
                }
            }
            throw new IOException("Cannot read metadata.");
        }
        throw new IOException("Cannot read metadata.");
    }

    public static byte[] l(L3 l32) {
        int i6;
        ArrayDeque arrayDeque = new ArrayDeque(20);
        int min = Math.min(8192, Math.max(128, Integer.highestOneBit(0) * 2));
        int i7 = 0;
        while (i7 < 2147483639) {
            int min2 = Math.min(min, 2147483639 - i7);
            byte[] bArr = new byte[min2];
            arrayDeque.add(bArr);
            int i8 = 0;
            while (i8 < min2) {
                int read = l32.read(bArr, i8, min2 - i8);
                if (read == -1) {
                    return d(arrayDeque, i7);
                }
                i8 += read;
                i7 += read;
            }
            long j = (long) min;
            if (min < 4096) {
                i6 = 4;
            } else {
                i6 = 2;
            }
            long j5 = j * ((long) i6);
            if (j5 > 2147483647L) {
                min = Integer.MAX_VALUE;
            } else if (j5 < -2147483648L) {
                min = Integer.MIN_VALUE;
            } else {
                min = (int) j5;
            }
        }
        if (l32.read() == -1) {
            return d(arrayDeque, 2147483639);
        }
        throw new OutOfMemoryError("input is too large to fit in a byte array");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:50:0x00a4, code lost:
        if (r1 == null) goto L_0x00d1;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static synchronized java.lang.ClassLoader m() {
        /*
            java.lang.Class<q2.e> r0 = q2.C2600e.class
            monitor-enter(r0)
            java.lang.ClassLoader r1 = f21210a     // Catch:{ all -> 0x00a7 }
            if (r1 != 0) goto L_0x00d6
            java.lang.Thread r1 = f21211b     // Catch:{ all -> 0x00a7 }
            r2 = 0
            if (r1 != 0) goto L_0x00ab
            android.os.Looper r1 = android.os.Looper.getMainLooper()     // Catch:{ all -> 0x00a7 }
            java.lang.Thread r1 = r1.getThread()     // Catch:{ all -> 0x00a7 }
            java.lang.ThreadGroup r1 = r1.getThreadGroup()     // Catch:{ all -> 0x00a7 }
            if (r1 != 0) goto L_0x001d
            r1 = r2
            goto L_0x00a2
        L_0x001d:
            java.lang.Class<java.lang.Void> r3 = java.lang.Void.class
            monitor-enter(r3)     // Catch:{ all -> 0x00a7 }
            int r4 = r1.activeGroupCount()     // Catch:{ SecurityException -> 0x0042 }
            java.lang.ThreadGroup[] r5 = new java.lang.ThreadGroup[r4]     // Catch:{ SecurityException -> 0x0042 }
            r1.enumerate(r5)     // Catch:{ SecurityException -> 0x0042 }
            r6 = 0
            r7 = r6
        L_0x002b:
            if (r7 >= r4) goto L_0x0044
            r8 = r5[r7]     // Catch:{ SecurityException -> 0x0042 }
            java.lang.String r9 = "dynamiteLoader"
            java.lang.String r10 = r8.getName()     // Catch:{ SecurityException -> 0x0042 }
            boolean r9 = r9.equals(r10)     // Catch:{ SecurityException -> 0x0042 }
            if (r9 == 0) goto L_0x003c
            goto L_0x0045
        L_0x003c:
            int r7 = r7 + 1
            goto L_0x002b
        L_0x003f:
            r1 = move-exception
            goto L_0x00a9
        L_0x0042:
            r1 = move-exception
            goto L_0x0084
        L_0x0044:
            r8 = r2
        L_0x0045:
            if (r8 != 0) goto L_0x004e
            java.lang.ThreadGroup r8 = new java.lang.ThreadGroup     // Catch:{ SecurityException -> 0x0042 }
            java.lang.String r4 = "dynamiteLoader"
            r8.<init>(r1, r4)     // Catch:{ SecurityException -> 0x0042 }
        L_0x004e:
            int r1 = r8.activeCount()     // Catch:{ SecurityException -> 0x0042 }
            java.lang.Thread[] r4 = new java.lang.Thread[r1]     // Catch:{ SecurityException -> 0x0042 }
            r8.enumerate(r4)     // Catch:{ SecurityException -> 0x0042 }
        L_0x0057:
            if (r6 >= r1) goto L_0x006b
            r5 = r4[r6]     // Catch:{ SecurityException -> 0x0042 }
            java.lang.String r7 = "GmsDynamite"
            java.lang.String r9 = r5.getName()     // Catch:{ SecurityException -> 0x0042 }
            boolean r7 = r7.equals(r9)     // Catch:{ SecurityException -> 0x0042 }
            if (r7 == 0) goto L_0x0068
            goto L_0x006c
        L_0x0068:
            int r6 = r6 + 1
            goto L_0x0057
        L_0x006b:
            r5 = r2
        L_0x006c:
            if (r5 != 0) goto L_0x00a0
            U5.b r1 = new U5.b     // Catch:{ SecurityException -> 0x0082 }
            java.lang.String r4 = "GmsDynamite"
            r1.<init>(r8, r4)     // Catch:{ SecurityException -> 0x0082 }
            r1.setContextClassLoader(r2)     // Catch:{ SecurityException -> 0x007d }
            r1.start()     // Catch:{ SecurityException -> 0x007d }
            r5 = r1
            goto L_0x00a0
        L_0x007d:
            r4 = move-exception
            r5 = r1
            goto L_0x0086
        L_0x0080:
            r4 = r1
            goto L_0x0086
        L_0x0082:
            r1 = move-exception
            goto L_0x0080
        L_0x0084:
            r4 = r1
            r5 = r2
        L_0x0086:
            java.lang.String r1 = "DynamiteLoaderV2CL"
            java.lang.String r4 = r4.getMessage()     // Catch:{ all -> 0x003f }
            java.lang.StringBuilder r6 = new java.lang.StringBuilder     // Catch:{ all -> 0x003f }
            r6.<init>()     // Catch:{ all -> 0x003f }
            java.lang.String r7 = "Failed to enumerate thread/threadgroup "
            r6.append(r7)     // Catch:{ all -> 0x003f }
            r6.append(r4)     // Catch:{ all -> 0x003f }
            java.lang.String r4 = r6.toString()     // Catch:{ all -> 0x003f }
            android.util.Log.w(r1, r4)     // Catch:{ all -> 0x003f }
        L_0x00a0:
            monitor-exit(r3)     // Catch:{ all -> 0x003f }
            r1 = r5
        L_0x00a2:
            f21211b = r1     // Catch:{ all -> 0x00a7 }
            if (r1 != 0) goto L_0x00ab
            goto L_0x00d1
        L_0x00a7:
            r1 = move-exception
            goto L_0x00da
        L_0x00a9:
            monitor-exit(r3)     // Catch:{ all -> 0x003f }
            throw r1     // Catch:{ all -> 0x00a7 }
        L_0x00ab:
            monitor-enter(r1)     // Catch:{ all -> 0x00a7 }
            java.lang.Thread r3 = f21211b     // Catch:{ SecurityException -> 0x00b5 }
            java.lang.ClassLoader r2 = r3.getContextClassLoader()     // Catch:{ SecurityException -> 0x00b5 }
            goto L_0x00d0
        L_0x00b3:
            r2 = move-exception
            goto L_0x00d4
        L_0x00b5:
            r3 = move-exception
            java.lang.String r4 = "DynamiteLoaderV2CL"
            java.lang.String r3 = r3.getMessage()     // Catch:{ all -> 0x00b3 }
            java.lang.StringBuilder r5 = new java.lang.StringBuilder     // Catch:{ all -> 0x00b3 }
            r5.<init>()     // Catch:{ all -> 0x00b3 }
            java.lang.String r6 = "Failed to get thread context classloader "
            r5.append(r6)     // Catch:{ all -> 0x00b3 }
            r5.append(r3)     // Catch:{ all -> 0x00b3 }
            java.lang.String r3 = r5.toString()     // Catch:{ all -> 0x00b3 }
            android.util.Log.w(r4, r3)     // Catch:{ all -> 0x00b3 }
        L_0x00d0:
            monitor-exit(r1)     // Catch:{ all -> 0x00b3 }
        L_0x00d1:
            f21210a = r2     // Catch:{ all -> 0x00a7 }
            goto L_0x00d6
        L_0x00d4:
            monitor-exit(r1)     // Catch:{ all -> 0x00b3 }
            throw r2     // Catch:{ all -> 0x00a7 }
        L_0x00d6:
            java.lang.ClassLoader r1 = f21210a     // Catch:{ all -> 0x00a7 }
            monitor-exit(r0)
            return r1
        L_0x00da:
            monitor-exit(r0)     // Catch:{ all -> 0x00a7 }
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: q2.C2600e.m():java.lang.ClassLoader");
    }

    public static Object n(Context context, Callable callable) {
        StrictMode.ThreadPolicy threadPolicy;
        try {
            threadPolicy = StrictMode.getThreadPolicy();
            StrictMode.setThreadPolicy(new StrictMode.ThreadPolicy.Builder(threadPolicy).permitDiskReads().permitDiskWrites().build());
            Object call = callable.call();
            StrictMode.setThreadPolicy(threadPolicy);
            return call;
        } catch (Throwable th) {
            j.g("Unexpected exception.", th);
            C0862Yb.a(context).b("StrictModeUtil.runWithLaxStrictMode", th);
            return null;
        }
    }

    public static String o(Object... objArr) {
        int length;
        int length2;
        int indexOf;
        String str;
        int i6 = 0;
        int i7 = 0;
        while (true) {
            length = objArr.length;
            if (i7 >= length) {
                break;
            }
            Object obj = objArr[i7];
            if (obj == null) {
                str = "null";
            } else {
                try {
                    str = obj.toString();
                } catch (Exception e4) {
                    Exception exc = e4;
                    String e6 = C2477s.e(obj.getClass().getName(), "@", Integer.toHexString(System.identityHashCode(obj)));
                    Logger.getLogger("com.google.common.base.Strings").logp(Level.WARNING, "com.google.common.base.Strings", "lenientToString", "Exception during lenientFormat for ".concat(e6), exc);
                    str = A.d.l("<", e6, " threw ", exc.getClass().getName(), ">");
                }
            }
            objArr[i7] = str;
            i7++;
        }
        StringBuilder sb = new StringBuilder((length * 16) + 29);
        int i8 = 0;
        while (true) {
            length2 = objArr.length;
            if (i6 >= length2 || (indexOf = "expected a non-null reference".indexOf("%s", i8)) == -1) {
                sb.append("expected a non-null reference", i8, 29);
            } else {
                sb.append("expected a non-null reference", i8, indexOf);
                sb.append(objArr[i6]);
                i6++;
                i8 = indexOf + 2;
            }
        }
        sb.append("expected a non-null reference", i8, 29);
        if (i6 < length2) {
            sb.append(" [");
            sb.append(objArr[i6]);
            for (int i9 = i6 + 1; i9 < objArr.length; i9++) {
                sb.append(", ");
                sb.append(objArr[i9]);
            }
            sb.append(']');
        }
        return sb.toString();
    }

    /* JADX WARNING: Removed duplicated region for block: B:25:0x0067  */
    /* JADX WARNING: Removed duplicated region for block: B:31:0x009c A[RETURN] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static com.google.android.gms.internal.measurement.C2083n p(com.google.android.gms.internal.measurement.C2033d r10, com.google.android.gms.internal.measurement.D0 r11, java.util.ArrayList r12, boolean r13) {
        /*
            r0 = -1
            java.lang.String r1 = "reduce"
            r2 = 1
            x3.u0.G(r1, r2, r12)
            r3 = 2
            x3.u0.H(r1, r3, r12)
            r1 = 0
            java.lang.Object r4 = r12.get(r1)
            com.google.android.gms.internal.measurement.n r4 = (com.google.android.gms.internal.measurement.C2083n) r4
            java.lang.Object r5 = r11.f18113s
            com.google.android.gms.internal.measurement.t r5 = (com.google.android.gms.internal.measurement.C2112t) r5
            com.google.android.gms.internal.measurement.n r4 = r5.c(r11, r4)
            boolean r5 = r4 instanceof com.google.android.gms.internal.measurement.C2053h
            if (r5 == 0) goto L_0x00a5
            int r5 = r12.size()
            if (r5 != r3) goto L_0x003f
            java.lang.Object r12 = r12.get(r2)
            com.google.android.gms.internal.measurement.n r12 = (com.google.android.gms.internal.measurement.C2083n) r12
            java.lang.Object r5 = r11.f18113s
            com.google.android.gms.internal.measurement.t r5 = (com.google.android.gms.internal.measurement.C2112t) r5
            com.google.android.gms.internal.measurement.n r12 = r5.c(r11, r12)
            boolean r5 = r12 instanceof com.google.android.gms.internal.measurement.C2043f
            if (r5 != 0) goto L_0x0037
            goto L_0x0046
        L_0x0037:
            java.lang.IllegalArgumentException r10 = new java.lang.IllegalArgumentException
            java.lang.String r11 = "Failed to parse initial value"
            r10.<init>(r11)
            throw r10
        L_0x003f:
            int r12 = r10.r()
            if (r12 == 0) goto L_0x009d
            r12 = 0
        L_0x0046:
            com.google.android.gms.internal.measurement.h r4 = (com.google.android.gms.internal.measurement.C2053h) r4
            int r5 = r10.r()
            if (r13 == 0) goto L_0x0050
            r6 = r1
            goto L_0x0052
        L_0x0050:
            int r6 = r5 + -1
        L_0x0052:
            if (r13 == 0) goto L_0x0056
            int r5 = r5 + r0
            goto L_0x0057
        L_0x0056:
            r5 = r1
        L_0x0057:
            if (r2 == r13) goto L_0x005a
            goto L_0x005b
        L_0x005a:
            r0 = r2
        L_0x005b:
            if (r12 != 0) goto L_0x0062
            com.google.android.gms.internal.measurement.n r12 = r10.s(r6)
        L_0x0061:
            int r6 = r6 + r0
        L_0x0062:
            int r13 = r5 - r6
            int r13 = r13 * r0
            if (r13 < 0) goto L_0x009c
            boolean r13 = r10.v(r6)
            if (r13 == 0) goto L_0x0061
            com.google.android.gms.internal.measurement.n r13 = r10.s(r6)
            double r7 = (double) r6
            com.google.android.gms.internal.measurement.g r9 = new com.google.android.gms.internal.measurement.g
            java.lang.Double r7 = java.lang.Double.valueOf(r7)
            r9.<init>(r7)
            r7 = 4
            com.google.android.gms.internal.measurement.n[] r7 = new com.google.android.gms.internal.measurement.C2083n[r7]
            r7[r1] = r12
            r7[r2] = r13
            r7[r3] = r9
            r12 = 3
            r7[r12] = r10
            java.util.List r12 = java.util.Arrays.asList(r7)
            com.google.android.gms.internal.measurement.n r12 = r4.a(r11, r12)
            boolean r13 = r12 instanceof com.google.android.gms.internal.measurement.C2043f
            if (r13 != 0) goto L_0x0094
            goto L_0x0061
        L_0x0094:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r11 = "Reduce operation failed"
            r10.<init>(r11)
            throw r10
        L_0x009c:
            return r12
        L_0x009d:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r11 = "Empty array with no initial value error"
            r10.<init>(r11)
            throw r10
        L_0x00a5:
            java.lang.IllegalArgumentException r10 = new java.lang.IllegalArgumentException
            java.lang.String r11 = "Callback should be a method"
            r10.<init>(r11)
            throw r10
        */
        throw new UnsupportedOperationException("Method not decompiled: q2.C2600e.p(com.google.android.gms.internal.measurement.d, com.google.android.gms.internal.measurement.D0, java.util.ArrayList, boolean):com.google.android.gms.internal.measurement.n");
    }

    public static C2033d q(C2033d dVar, D0 d02, C2078m mVar, Boolean bool, Boolean bool2) {
        C2033d dVar2 = new C2033d();
        Iterator q6 = dVar.q();
        while (q6.hasNext()) {
            int intValue = ((Integer) q6.next()).intValue();
            if (dVar.v(intValue)) {
                C2083n a6 = mVar.a(d02, Arrays.asList(new C2083n[]{dVar.s(intValue), new C2048g(Double.valueOf((double) intValue)), dVar}));
                if (a6.b().equals(bool)) {
                    break;
                } else if (bool2 == null || a6.b().equals(bool2)) {
                    dVar2.u(intValue, a6);
                }
            }
        }
        return dVar2;
    }

    public abstract List c(String str, List list);
}
