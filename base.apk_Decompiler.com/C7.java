package com.google.android.gms.internal.ads;

import A.d;
import L1.m;
import M1.C0153n;
import M1.C0159q;
import M1.r;
import N2.c;
import P1.F;
import P5.k;
import Q1.e;
import Q1.j;
import android.content.ContentValues;
import android.content.Context;
import android.content.SharedPreferences;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.media.MediaCodecInfo;
import android.os.Build;
import android.os.Bundle;
import android.os.RemoteException;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Log;
import android.util.Pair;
import androidx.glance.appwidget.protobuf.C0571d;
import com.google.android.gms.internal.measurement.E1;
import com.google.android.gms.internal.measurement.L1;
import io.flutter.embedding.android.KeyboardMap;
import io.flutter.plugins.firebase.crashlytics.Constants;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.Serializable;
import java.math.RoundingMode;
import java.nio.ByteBuffer;
import java.security.GeneralSecurityException;
import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Set;
import java.util.SortedSet;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.Future;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;
import m2.b;
import n.C2477s;
import p2.C2573a;
import p2.C2574b;

public abstract class C7 {

    /* renamed from: r  reason: collision with root package name */
    public final /* synthetic */ int f9091r;

    public /* synthetic */ C7(int i6) {
        this.f9091r = i6;
    }

    public static long A(long j, long j5, RoundingMode roundingMode) {
        roundingMode.getClass();
        long j6 = j / j5;
        long j7 = j - (j5 * j6);
        if (j7 == 0) {
            return j6;
        }
        int i6 = ((int) ((j ^ j5) >> 63)) | 1;
        switch (Bv.f9051a[roundingMode.ordinal()]) {
            case 1:
                I7.C(false);
                return j6;
            case 2:
                return j6;
            case 3:
                if (i6 >= 0) {
                    return j6;
                }
                break;
            case 4:
                break;
            case 5:
                if (i6 <= 0) {
                    return j6;
                }
                break;
            case 6:
            case 7:
            case 8:
                long abs = Math.abs(j7);
                int i7 = ((abs - (Math.abs(j5) - abs)) > 0 ? 1 : ((abs - (Math.abs(j5) - abs)) == 0 ? 0 : -1));
                if (i7 == 0) {
                    if (roundingMode != RoundingMode.HALF_UP && (roundingMode != RoundingMode.HALF_EVEN || (1 & j6) == 0)) {
                        return j6;
                    }
                } else if (i7 <= 0) {
                    return j6;
                }
                break;
            default:
                throw new AssertionError();
        }
        return j6 + ((long) i6);
    }

    public static int A0(Object obj, C1066eC eCVar, byte[] bArr, int i6, int i7, int i8, C0571d dVar) {
        SB sb = (SB) eCVar;
        int i9 = dVar.f8141d + 1;
        dVar.f8141d = i9;
        if (i9 < 100) {
            SB sb2 = sb;
            Object obj2 = obj;
            int A2 = sb2.A(obj2, bArr, i6, i7, i8, dVar);
            dVar.f8141d--;
            dVar.f8140c = obj2;
            return A2;
        }
        throw new IOException("Protocol message had too many levels of nesting.  May be malicious.  Use setRecursionLimit() to increase the recursion depth limit.");
    }

    public static C1354kv B(Pu pu, Pu pu2) {
        I7.H("set1", pu);
        I7.H("set2", pu2);
        return new C1354kv(pu, pu2);
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v2, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v0, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v4, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v5, resolved type: byte} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static int B0(java.lang.Object r6, com.google.android.gms.internal.ads.C1066eC r7, byte[] r8, int r9, int r10, androidx.glance.appwidget.protobuf.C0571d r11) {
        /*
            int r0 = r9 + 1
            byte r9 = r8[r9]
            if (r9 >= 0) goto L_0x000c
            int r0 = v0(r9, r8, r0, r11)
            int r9 = r11.f8138a
        L_0x000c:
            r3 = r0
            if (r9 < 0) goto L_0x0036
            int r10 = r10 - r3
            if (r9 > r10) goto L_0x0036
            int r10 = r11.f8141d
            int r10 = r10 + 1
            r11.f8141d = r10
            r0 = 100
            if (r10 >= r0) goto L_0x002e
            int r4 = r3 + r9
            r1 = r6
            r0 = r7
            r2 = r8
            r5 = r11
            r0.h(r1, r2, r3, r4, r5)
            int r6 = r5.f8141d
            int r6 = r6 + -1
            r5.f8141d = r6
            r5.f8140c = r1
            return r4
        L_0x002e:
            com.google.android.gms.internal.ads.IB r6 = new com.google.android.gms.internal.ads.IB
            java.lang.String r7 = "Protocol message had too many levels of nesting.  May be malicious.  Use setRecursionLimit() to increase the recursion depth limit."
            r6.<init>(r7)
            throw r6
        L_0x0036:
            com.google.android.gms.internal.ads.IB r6 = new com.google.android.gms.internal.ads.IB
            java.lang.String r7 = "While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length."
            r6.<init>(r7)
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.C7.B0(java.lang.Object, com.google.android.gms.internal.ads.eC, byte[], int, int, androidx.glance.appwidget.protobuf.d):int");
    }

    /* JADX WARNING: type inference failed for: r0v1, types: [com.google.android.gms.internal.ads.Yv, com.google.android.gms.internal.ads.Xv, com.google.android.gms.internal.ads.lw, java.lang.Runnable] */
    public static Xv C0(c cVar, Pt pt, Executor executor) {
        int i6 = Yv.f12979A;
        ? yv = new Yv(cVar, pt);
        cVar.a(yv, I7.M(executor, yv));
        return yv;
    }

    public static File D(String str, String str2, File file) {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            return null;
        }
        return new File(N(file, str), str2);
    }

    public static long D0(int i6, byte[] bArr) {
        return (((long) bArr[i6]) & 255) | ((((long) bArr[i6 + 1]) & 255) << 8) | ((((long) bArr[i6 + 2]) & 255) << 16) | ((((long) bArr[i6 + 3]) & 255) << 24) | ((((long) bArr[i6 + 4]) & 255) << 32) | ((((long) bArr[i6 + 5]) & 255) << 40) | ((((long) bArr[i6 + 6]) & 255) << 48) | ((((long) bArr[i6 + 7]) & 255) << 56);
    }

    public static AbstractList E(List list, Pt pt) {
        if (list != null) {
            return new Uu(list, pt);
        }
        return new Vu(list, pt);
    }

    /* JADX WARNING: type inference failed for: r0v1, types: [com.google.android.gms.internal.ads.Wv, com.google.android.gms.internal.ads.Yv, com.google.android.gms.internal.ads.lw, java.lang.Runnable] */
    public static Wv E0(c cVar, C1093ew ewVar, Executor executor) {
        int i6 = Yv.f12979A;
        ? yv = new Yv(cVar, ewVar);
        cVar.a(yv, I7.M(executor, yv));
        return yv;
    }

    public static LinkedHashMap F(int i6) {
        int i7;
        if (i6 < 3) {
            i7 = i6 + 1;
        } else if (i6 < 1073741824) {
            i7 = (int) ((((float) i6) / 0.75f) + 1.0f);
        } else {
            i7 = Integer.MAX_VALUE;
        }
        return new LinkedHashMap(i7);
    }

    /* JADX WARNING: type inference failed for: r0v1, types: [com.google.android.gms.internal.ads.Ew, java.lang.Object, N2.c] */
    public static c F0(c cVar, long j, TimeUnit timeUnit, ScheduledExecutorService scheduledExecutorService) {
        if (cVar.isDone()) {
            return cVar;
        }
        ? obj = new Object();
        obj.f9549y = cVar;
        Tl tl = new Tl();
        tl.f12010s = obj;
        obj.f9550z = scheduledExecutorService.schedule(tl, j, timeUnit);
        cVar.a(tl, C1311jw.f14739r);
        return obj;
    }

    public static void G(byte b6, byte b7, byte b8, char[] cArr, int i6) {
        if (!q0(b7)) {
            if (b6 == -32) {
                if (b7 >= -96) {
                    b6 = -32;
                }
            }
            if (b6 == -19) {
                if (b7 < -96) {
                    b6 = -19;
                }
            }
            if (!q0(b8)) {
                cArr[i6] = (char) (((b6 & 15) << 12) | ((b7 & 63) << 6) | (b8 & 63));
                return;
            }
        }
        throw new IOException("Protocol message had invalid UTF-8.");
    }

    public static Object G0(Future future) {
        if (future.isDone()) {
            return J7.h(future);
        }
        throw new IllegalStateException(J7.A("Future was expected to be done: %s", future));
    }

    public static void H(int i6, String str, Throwable th) {
        j.h("Ad failed to load : " + i6);
        F.n(str, th);
        if (i6 != 3) {
            m.f2706B.f2714g.g(str, th);
        }
    }

    public static Object H0(C0731Fd fd) {
        try {
            return J7.h(fd);
        } catch (ExecutionException e4) {
            if (e4.getCause() instanceof Error) {
                throw new Error((Error) e4.getCause());
            }
            throw new RuntimeException(e4.getCause());
        }
    }

    public static void I(Object obj) {
        if (obj == null) {
            throw new IllegalStateException();
        }
    }

    public static byte[] J(byte[]... bArr) {
        int i6 = 0;
        int i7 = 0;
        while (true) {
            if (i6 < r3) {
                int length = bArr[i6].length;
                if (i7 <= Integer.MAX_VALUE - length) {
                    i7 += length;
                    i6++;
                } else {
                    throw new GeneralSecurityException("exceeded size limit");
                }
            } else {
                byte[] bArr2 = new byte[i7];
                int i8 = 0;
                for (byte[] bArr3 : bArr) {
                    int length2 = bArr3.length;
                    System.arraycopy(bArr3, 0, bArr2, i8, length2);
                    i8 += length2;
                }
                return bArr2;
            }
        }
    }

    public static long K(int i6, byte[] bArr) {
        int i7 = (bArr[i6 + 1] & 255) << 8;
        return ((long) (((bArr[i6 + 3] & 255) << 24) | i7 | (bArr[i6] & 255) | ((bArr[i6 + 2] & 255) << 16))) & KeyboardMap.kValueMask;
    }

    public static long L(long j, long j5) {
        I7.m("a", j);
        I7.m("b", j5);
        if (j == 0) {
            return j5;
        }
        if (j5 == 0) {
            return j;
        }
        int numberOfTrailingZeros = Long.numberOfTrailingZeros(j);
        long j6 = j >> numberOfTrailingZeros;
        int numberOfTrailingZeros2 = Long.numberOfTrailingZeros(j5);
        long j7 = j5 >> numberOfTrailingZeros2;
        while (j6 != j7) {
            long j8 = j6 - j7;
            long j9 = (j8 >> 63) & j8;
            long j10 = (j8 - j9) - j9;
            j6 = j10 >> Long.numberOfTrailingZeros(j10);
            j7 += j9;
        }
        return j6 << Math.min(numberOfTrailingZeros, numberOfTrailingZeros2);
    }

    public static C1398lv M(Set set, Tt tt) {
        if (set instanceof SortedSet) {
            SortedSet sortedSet = (SortedSet) set;
            if (sortedSet instanceof C1398lv) {
                C1398lv lvVar = (C1398lv) sortedSet;
                Tt tt2 = lvVar.f15137s;
                tt2.getClass();
                return new C1398lv((SortedSet) lvVar.f15136r, new Ut(Arrays.asList(new Tt[]{tt2, tt})));
            }
            sortedSet.getClass();
            return new C1398lv(sortedSet, tt);
        } else if (set instanceof C1398lv) {
            C1398lv lvVar2 = (C1398lv) set;
            Tt tt3 = lvVar2.f15137s;
            tt3.getClass();
            return new C1398lv(lvVar2.f15136r, new Ut(Arrays.asList(new Tt[]{tt3, tt})));
        } else {
            set.getClass();
            return new C1398lv(set, tt);
        }
    }

    public static File N(File file, String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        File file2 = new File(file, str);
        q(file2, false);
        return file2;
    }

    public static void O(byte b6, byte b7, char[] cArr, int i6) {
        if (b6 < -62 || q0(b7)) {
            throw new IOException("Protocol message had invalid UTF-8.");
        }
        cArr[i6] = (char) (((b6 & 31) << 6) | (b7 & 63));
    }

    public static void P(SQLiteDatabase sQLiteDatabase, long j, byte[] bArr) {
        ContentValues contentValues = new ContentValues();
        contentValues.put(Constants.TIMESTAMP, Long.valueOf(j));
        contentValues.put("serialized_proto_data", bArr);
        if (sQLiteDatabase.update("offline_signal_contents", contentValues, "timestamp = ?", new String[]{String.valueOf(j)}) == 0) {
            sQLiteDatabase.insert("offline_signal_contents", (String) null, contentValues);
        }
    }

    public static final byte[] R(int i6, byte[] bArr, byte[] bArr2) {
        if (bArr.length - 16 >= i6) {
            byte[] bArr3 = new byte[16];
            for (int i7 = 0; i7 < 16; i7++) {
                bArr3[i7] = (byte) (bArr[i7 + i6] ^ bArr2[i7]);
            }
            return bArr3;
        }
        throw new IllegalArgumentException("That combination of buffers, offsets and length to xor result in out-of-bond accesses.");
    }

    public static long S(long j, long j5) {
        boolean z3;
        boolean z6;
        long j6 = ~j;
        int numberOfLeadingZeros = Long.numberOfLeadingZeros(~j5) + Long.numberOfLeadingZeros(j5) + Long.numberOfLeadingZeros(j6) + Long.numberOfLeadingZeros(j);
        if (numberOfLeadingZeros > 65) {
            return j * j5;
        }
        long j7 = j ^ j5;
        boolean z7 = false;
        if (numberOfLeadingZeros < 64) {
            z3 = true;
        } else {
            z3 = false;
        }
        int i6 = (j > 0 ? 1 : (j == 0 ? 0 : -1));
        if (i6 < 0) {
            z6 = true;
        } else {
            z6 = false;
        }
        if (j5 == Long.MIN_VALUE) {
            z7 = true;
        }
        long j8 = (j7 >>> 63) + Long.MAX_VALUE;
        if (!z3 && !(z7 & z6)) {
            long j9 = j * j5;
            if (i6 == 0 || j9 / j == j5) {
                return j9;
            }
        }
        return j8;
    }

    public static void T(c cVar, C1570pr prVar) {
        if (((Boolean) C1062e8.f13994c.p()).booleanValue()) {
            C1443mw r6 = C1443mw.r(cVar);
            C1528ot otVar = new C1528ot(27, (Object) prVar);
            r6.a(new C1575pw(0, r6, otVar), C0724Ed.f9487g);
        }
    }

    public static void V(boolean z3) {
        if (!z3) {
            throw new IllegalArgumentException();
        }
    }

    public static void W(byte[] bArr, long j, int i6) {
        for (int i7 = 0; i7 < 4; i7++) {
            bArr[i6 + i7] = (byte) ((int) (255 & j));
            j >>= 8;
        }
    }

    public static boolean X(File file) {
        boolean z3;
        if (!file.exists()) {
            return true;
        }
        File[] listFiles = file.listFiles();
        if (listFiles != null) {
            z3 = true;
            for (File file2 : listFiles) {
                if (file2 == null || !X(file2) || !z3) {
                    z3 = false;
                } else {
                    z3 = true;
                }
            }
        } else {
            z3 = true;
        }
        if (!file.delete() || !z3) {
            return false;
        }
        return true;
    }

    public static boolean Y(Set set, Object obj) {
        if (set == obj) {
            return true;
        }
        if (!(obj instanceof Set)) {
            return false;
        }
        Set set2 = (Set) obj;
        try {
            if (set.size() != set2.size() || !set.containsAll(set2)) {
                return false;
            }
            return true;
        } catch (ClassCastException | NullPointerException unused) {
            return false;
        }
    }

    public static int Z(C1066eC eCVar, int i6, byte[] bArr, int i7, int i8, FB fb, C0571d dVar) {
        C1942yB b6 = eCVar.b();
        C1066eC eCVar2 = eCVar;
        byte[] bArr2 = bArr;
        int i9 = i8;
        C0571d dVar2 = dVar;
        int B02 = B0(b6, eCVar2, bArr2, i7, i9, dVar2);
        eCVar2.a(b6);
        dVar2.f8140c = b6;
        fb.add(b6);
        while (B02 < i9) {
            C0571d dVar3 = dVar2;
            int i10 = i9;
            int s02 = s0(bArr2, B02, dVar3);
            if (i6 != dVar3.f8138a) {
                break;
            }
            byte[] bArr3 = bArr2;
            C1066eC eCVar3 = eCVar2;
            C1942yB b7 = eCVar3.b();
            B02 = B0(b7, eCVar3, bArr3, s02, i10, dVar3);
            C1942yB yBVar = b7;
            eCVar2 = eCVar3;
            bArr2 = bArr3;
            i9 = i10;
            dVar2 = dVar3;
            eCVar2.a(yBVar);
            dVar2.f8140c = yBVar;
            fb.add(yBVar);
        }
        return B02;
    }

    /* JADX WARNING: type inference failed for: r0v1, types: [com.google.android.gms.internal.ads.Gv, com.google.android.gms.internal.ads.Fv, com.google.android.gms.internal.ads.lw, java.lang.Runnable] */
    public static Fv a0(c cVar, Class cls, Pt pt, C1838vw vwVar) {
        int i6 = Gv.f9804B;
        ? gv = new Gv(cVar, cls, pt);
        cVar.a(gv, I7.M(vwVar, gv));
        return gv;
    }

    public static int b(SQLiteDatabase sQLiteDatabase, int i6) {
        int i7 = 0;
        if (i6 == 2) {
            return 0;
        }
        Cursor n0 = n0(sQLiteDatabase, i6);
        if (n0.getCount() > 0) {
            n0.moveToNext();
            i7 = n0.getInt(n0.getColumnIndexOrThrow("value"));
        }
        n0.close();
        return i7;
    }

    public static void b0(Context context) {
        SharedPreferences sharedPreferences = context.getSharedPreferences("admob", 0);
        if (sharedPreferences != null) {
            sharedPreferences.edit().putInt("init_without_write", 0).putInt("crash_without_write", 0).commit();
        }
    }

    public static int c(Set set) {
        int i6;
        int i7 = 0;
        for (Object next : set) {
            if (next != null) {
                i6 = next.hashCode();
            } else {
                i6 = 0;
            }
            i7 += i6;
        }
        return i7;
    }

    public static void c0(String str, boolean z3) {
        if (!z3) {
            throw new IllegalArgumentException(str);
        }
    }

    public static int d(byte[] bArr, int i6, C0571d dVar) {
        int s02 = s0(bArr, i6, dVar);
        int i7 = dVar.f8138a;
        if (i7 < 0) {
            throw new IOException("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
        } else if (i7 > bArr.length - s02) {
            throw new IOException("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
        } else if (i7 == 0) {
            dVar.f8140c = C1283jB.f14671s;
            return s02;
        } else {
            dVar.f8140c = C1283jB.v(bArr, s02, i7);
            return s02 + i7;
        }
    }

    public static boolean d0(C1486nv nvVar, Collection collection) {
        collection.getClass();
        boolean z3 = false;
        if (!(collection instanceof Set) || collection.size() <= nvVar.size()) {
            for (Object remove : collection) {
                z3 |= nvVar.remove(remove);
            }
            return z3;
        }
        Iterator it = nvVar.iterator();
        while (it.hasNext()) {
            if (collection.contains(it.next())) {
                it.remove();
                z3 = true;
            }
        }
        return z3;
    }

    public static long e(long j, long j5) {
        boolean z3;
        boolean z6 = false;
        if ((j ^ j5) < 0) {
            z3 = true;
        } else {
            z3 = false;
        }
        long j6 = j + j5;
        if ((j ^ j6) >= 0) {
            z6 = true;
        }
        if (z3 || z6) {
            return j6;
        }
        throw new ArithmeticException(d.m(C2477s.j(j, "overflow: checkedAdd(", ", "), j5, ")"));
    }

    public static Bundle f(Pair... pairArr) {
        Bundle bundle = new Bundle();
        if (((Boolean) r.f3035d.f3038c.a(H7.f10026f2)).booleanValue()) {
            for (int i6 = 0; i6 < 2; i6++) {
                Pair pair = pairArr[i6];
                if (!TextUtils.isEmpty((CharSequence) pair.first) && ((Long) pair.second).longValue() > 0) {
                    bundle.putLong((String) pair.first, ((Long) pair.second).longValue());
                }
            }
        }
        return bundle;
    }

    public static boolean f0(File file, byte[] bArr) {
        FileOutputStream fileOutputStream = null;
        try {
            FileOutputStream fileOutputStream2 = new FileOutputStream(file);
            try {
                if (Build.VERSION.SDK_INT >= 34) {
                    file.setReadOnly();
                }
                fileOutputStream2.write(bArr);
                fileOutputStream2.flush();
                b.d(fileOutputStream2);
                return true;
            } catch (IOException unused) {
                fileOutputStream = fileOutputStream2;
                b.d(fileOutputStream);
                return false;
            } catch (Throwable th) {
                th = th;
                fileOutputStream = fileOutputStream2;
                b.d(fileOutputStream);
                throw th;
            }
        } catch (IOException unused2) {
            b.d(fileOutputStream);
            return false;
        } catch (Throwable th2) {
            th = th2;
            b.d(fileOutputStream);
            throw th;
        }
    }

    public static C1627r4 g(Context context, String str, String str2) {
        C1627r4 r4Var;
        try {
            r4Var = (C1627r4) ((LinkedBlockingQueue) new C0153n(context, str, str2).f3025v).poll(5000, TimeUnit.MILLISECONDS);
        } catch (InterruptedException unused) {
            r4Var = null;
        }
        if (r4Var == null) {
            return C0153n.q();
        }
        return r4Var;
    }

    public static int g0(Context context, String str) {
        SharedPreferences sharedPreferences = context.getSharedPreferences("admob", 0);
        if (sharedPreferences != null) {
            try {
                return sharedPreferences.getInt(str, 0);
            } catch (ClassCastException unused) {
            }
        }
        return 0;
    }

    /* JADX INFO: finally extract failed */
    public static Kq h(C1437mq mqVar) {
        Integer num;
        I7 i7;
        ByteArrayInputStream byteArrayInputStream = (ByteArrayInputStream) mqVar.f15305s;
        try {
            C1634rB rBVar = C1634rB.f16231a;
            YB yb = YB.f12805c;
            C1721tA A2 = C1721tA.A(byteArrayInputStream, C1634rB.f16232b);
            byteArrayInputStream.close();
            if (A2.w() > 0) {
                ArrayList arrayList = new ArrayList(A2.w());
                for (C1677sA sAVar : A2.B()) {
                    sAVar.getClass();
                    try {
                        int w6 = sAVar.w();
                        if (sAVar.z() == HA.RAW) {
                            num = null;
                        } else {
                            num = Integer.valueOf(w6);
                        }
                        Ty a6 = Ty.a(sAVar.x().A(), sAVar.x().z(), sAVar.x().x(), sAVar.z(), num);
                        Dy dy = Dy.f9403b;
                        C0919az azVar = (C0919az) dy.f9404a.get();
                        azVar.getClass();
                        if (!azVar.f13330b.containsKey(new Yy(Ty.class, a6.f12057b))) {
                            i7 = new C1708sy(a6);
                        } else {
                            i7 = dy.a(a6);
                        }
                        int E = sAVar.E() - 2;
                        if (!(E == 1 || E == 2)) {
                            if (E != 3) {
                                throw new GeneralSecurityException("Unknown key status");
                            }
                        }
                        arrayList.add(new Ow(i7));
                    } catch (GeneralSecurityException unused) {
                        arrayList.add((Object) null);
                    }
                }
                return new Kq(A2, Collections.unmodifiableList(arrayList));
            }
            throw new GeneralSecurityException("empty keyset");
        } catch (Throwable th) {
            byteArrayInputStream.close();
            throw th;
        }
    }

    public static int h0(Dq dq) {
        int X5 = E1.X(dq) - 1;
        if (X5 == 0 || X5 == 1) {
            return 7;
        }
        return 23;
    }

    public static C0959bu i(C0959bu buVar) {
        if ((buVar instanceof C1091eu) || (buVar instanceof C1047du)) {
            return buVar;
        }
        if (buVar instanceof Serializable) {
            return new C1047du(buVar);
        }
        return new C1091eu(buVar);
    }

    public static int i0(byte[] bArr, int i6, FB fb, C0571d dVar) {
        C1986zB zBVar = (C1986zB) fb;
        int s02 = s0(bArr, i6, dVar);
        int i7 = dVar.f8138a + s02;
        while (s02 < i7) {
            s02 = s0(bArr, s02, dVar);
            zBVar.g(dVar.f8138a);
        }
        if (s02 == i7) {
            return s02;
        }
        throw new IOException("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
    }

    /* JADX WARNING: type inference failed for: r0v1, types: [com.google.android.gms.internal.ads.Ev, com.google.android.gms.internal.ads.Gv, com.google.android.gms.internal.ads.lw, java.lang.Runnable] */
    public static Ev j0(c cVar, Class cls, C1093ew ewVar, Executor executor) {
        int i6 = Gv.f9804B;
        ? gv = new Gv(cVar, cls, ewVar);
        cVar.a(gv, I7.M(executor, gv));
        return gv;
    }

    public static void k0(boolean z3) {
        if (!z3) {
            throw new IllegalStateException();
        }
    }

    public static void l(byte b6, byte b7, byte b8, byte b9, char[] cArr, int i6) {
        if (!q0(b7)) {
            if ((((b7 + 112) + (b6 << 28)) >> 30) == 0 && !q0(b8) && !q0(b9)) {
                byte b10 = ((b6 & 7) << 18) | ((b7 & 63) << 12) | ((b8 & 63) << 6) | (b9 & 63);
                cArr[i6] = (char) ((b10 >>> 10) + 55232);
                cArr[i6 + 1] = (char) ((b10 & 1023) + 56320);
                return;
            }
        }
        throw new IOException("Protocol message had invalid UTF-8.");
    }

    public static void m(int i6, int i7) {
        if (i6 < 0 || i6 >= i7) {
            throw new IndexOutOfBoundsException();
        }
    }

    public static int m0(int i6, byte[] bArr, int i7, int i8, C1198hC hCVar, C0571d dVar) {
        if ((i6 >>> 3) != 0) {
            int i9 = i6 & 7;
            if (i9 == 0) {
                C0571d dVar2 = dVar;
                int y02 = y0(bArr, i7, dVar2);
                hCVar.c(i6, Long.valueOf(dVar2.f8139b));
                return y02;
            } else if (i9 == 1) {
                hCVar.c(i6, Long.valueOf(D0(i7, bArr)));
                return i7 + 8;
            } else if (i9 == 2) {
                byte[] bArr2 = bArr;
                C0571d dVar3 = dVar;
                int s02 = s0(bArr2, i7, dVar3);
                int i10 = dVar3.f8138a;
                if (i10 < 0) {
                    throw new IOException("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
                } else if (i10 <= bArr2.length - s02) {
                    if (i10 == 0) {
                        hCVar.c(i6, C1283jB.f14671s);
                    } else {
                        hCVar.c(i6, C1283jB.v(bArr2, s02, i10));
                    }
                    return s02 + i10;
                } else {
                    throw new IOException("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                }
            } else if (i9 == 3) {
                int i11 = (i6 & -8) | 4;
                C1198hC b6 = C1198hC.b();
                int i12 = dVar.f8141d + 1;
                dVar.f8141d = i12;
                if (i12 < 100) {
                    int i13 = 0;
                    while (true) {
                        if (i7 >= i8) {
                            break;
                        }
                        int s03 = s0(bArr, i7, dVar);
                        int i14 = dVar.f8138a;
                        if (i14 == i11) {
                            i13 = i14;
                            i7 = s03;
                            break;
                        }
                        i7 = m0(i14, bArr, s03, i8, b6, dVar);
                        i13 = i14;
                    }
                    C0571d dVar4 = dVar;
                    dVar4.f8141d--;
                    if (i7 > i8 || i13 != i11) {
                        throw new IOException("Failed to parse the message.");
                    }
                    hCVar.c(i6, b6);
                    return i7;
                }
                throw new IOException("Protocol message had too many levels of nesting.  May be malicious.  Use setRecursionLimit() to increase the recursion depth limit.");
            } else if (i9 == 5) {
                hCVar.c(i6, Integer.valueOf(y(i7, bArr)));
                return i7 + 4;
            } else {
                throw new IOException("Protocol message contained an invalid tag (zero).");
            }
        } else {
            throw new IOException("Protocol message contained an invalid tag (zero).");
        }
    }

    public static void n(c cVar, String str) {
        Mw mw = new Mw(str, 4);
        cVar.a(new C1575pw(0, cVar, mw), C0724Ed.f9487g);
    }

    public static Cursor n0(SQLiteDatabase sQLiteDatabase, int i6) {
        String[] strArr = {"value"};
        String[] strArr2 = new String[1];
        if (i6 == 0) {
            strArr2[0] = "failed_requests";
        } else if (i6 == 1) {
            strArr2[0] = "total_requests";
        } else if (i6 != 2) {
            strArr2[0] = "completed_requests";
        } else {
            strArr2[0] = "last_successful_request_time";
        }
        return sQLiteDatabase.query("offline_signal_statistics", strArr, "statistic_name = ?", strArr2, (String) null, (String) null, (String) null);
    }

    public static void o(Context context, boolean z3) {
        if (z3) {
            j.h("This request is sent from a test device.");
            return;
        }
        e eVar = C0159q.f3029f.f3030a;
        String p6 = e.p(context);
        j.h("Use RequestConfiguration.Builder().setTestDeviceIds(Arrays.asList(\"" + p6 + "\")) to get test ads on this device.");
    }

    /* JADX WARNING: type inference failed for: r0v0, types: [com.google.android.gms.internal.ads.qw, com.google.android.gms.internal.ads.Sv, java.lang.Object] */
    public static C1619qw o0(Throwable th) {
        th.getClass();
        ? obj = new Object();
        obj.g(th);
        return obj;
    }

    public static void p(N7 n7, L7 l7, String... strArr) {
        if (l7 != null) {
            m.f2706B.j.getClass();
            n7.c(l7, SystemClock.elapsedRealtime(), strArr);
        }
    }

    public static void p0(c cVar, C1745tr trVar, C1570pr prVar, boolean z3) {
        if (((Boolean) C1062e8.f13994c.p()).booleanValue()) {
            C1443mw r6 = C1443mw.r(cVar);
            L1 l12 = new L1(trVar, prVar, z3);
            r6.a(new C1575pw(0, r6, l12), C0724Ed.f9487g);
        }
    }

    public static void q(File file, boolean z3) {
        if (z3 && file.exists() && !file.isDirectory()) {
            file.delete();
        }
        if (!file.exists()) {
            file.mkdirs();
        }
    }

    public static boolean q0(byte b6) {
        if (b6 > -65) {
            return true;
        }
        return false;
    }

    public static void r(String str, Exception exc) {
        Log.e("OMIDLIB", str, exc);
    }

    public static final void s(ByteBuffer byteBuffer, ByteBuffer byteBuffer2, ByteBuffer byteBuffer3, int i6) {
        if (i6 < 0 || byteBuffer2.remaining() < i6 || byteBuffer3.remaining() < i6 || byteBuffer.remaining() < i6) {
            throw new IllegalArgumentException("That combination of buffers, offsets and length to xor result in out-of-bond accesses.");
        }
        for (int i7 = 0; i7 < i6; i7++) {
            byteBuffer.put((byte) (byteBuffer2.get() ^ byteBuffer3.get()));
        }
    }

    public static int s0(byte[] bArr, int i6, C0571d dVar) {
        int i7 = i6 + 1;
        byte b6 = bArr[i6];
        if (b6 < 0) {
            return v0(b6, bArr, i7, dVar);
        }
        dVar.f8138a = b6;
        return i7;
    }

    public static void t(AtomicReference atomicReference, Fi fi) {
        Object obj = atomicReference.get();
        if (obj != null) {
            try {
                fi.k(obj);
            } catch (RemoteException e4) {
                j.k("#007 Could not call remote method.", e4);
            } catch (NullPointerException e6) {
                j.j("NullPointerException occurs when invoking a method from a delegating listener.", e6);
            }
        }
    }

    public static C1662rw t0(Object obj) {
        if (obj == null) {
            return C1662rw.f16339s;
        }
        return new C1662rw(obj);
    }

    public static void u(C2573a aVar, Throwable th, String str) {
        C0862Yb.a((Context) C2574b.j2(aVar)).c(th, str, ((Double) C1675s8.f16432f.p()).floatValue());
    }

    public static void u0(SQLiteDatabase sQLiteDatabase, String str) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("statistic_name", str);
        contentValues.put("value", 0);
        sQLiteDatabase.insert("offline_signal_statistics", (String) null, contentValues);
    }

    public static boolean v(int i6, boolean z3) {
        int i7 = i6 & 7;
        if (i7 == 4) {
            return true;
        }
        if (!z3 || i7 != 3) {
            return false;
        }
        return true;
    }

    public static int v0(int i6, byte[] bArr, int i7, C0571d dVar) {
        byte b6 = bArr[i7];
        int i8 = i7 + 1;
        int i9 = i6 & 127;
        if (b6 >= 0) {
            dVar.f8138a = i9 | (b6 << 7);
            return i8;
        }
        int i10 = i9 | ((b6 & Byte.MAX_VALUE) << 7);
        int i11 = i7 + 2;
        byte b7 = bArr[i8];
        if (b7 >= 0) {
            dVar.f8138a = i10 | (b7 << 14);
            return i11;
        }
        int i12 = i10 | ((b7 & Byte.MAX_VALUE) << 14);
        int i13 = i7 + 3;
        byte b8 = bArr[i11];
        if (b8 >= 0) {
            dVar.f8138a = i12 | (b8 << 21);
            return i13;
        }
        int i14 = i12 | ((b8 & Byte.MAX_VALUE) << 21);
        int i15 = i7 + 4;
        byte b9 = bArr[i13];
        if (b9 >= 0) {
            dVar.f8138a = i14 | (b9 << 28);
            return i15;
        }
        int i16 = i14 | ((b9 & Byte.MAX_VALUE) << 28);
        while (true) {
            int i17 = i15 + 1;
            if (bArr[i15] < 0) {
                i15 = i17;
            } else {
                dVar.f8138a = i16;
                return i17;
            }
        }
    }

    public static boolean w(String str) {
        if (str == null || str.isEmpty()) {
            return true;
        }
        return false;
    }

    public static void w0(SQLiteDatabase sQLiteDatabase, String str) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("value", 0);
        sQLiteDatabase.update("offline_signal_statistics", contentValues, "statistic_name = ?", new String[]{str});
    }

    public static byte[] x(byte[] bArr, byte[] bArr2) {
        byte[] bArr3 = bArr;
        byte[] bArr4 = bArr2;
        long K4 = K(0, bArr3) & 67108863;
        int i6 = 3;
        long K6 = (K(3, bArr3) >> 2) & 67108611;
        long K7 = (K(6, bArr3) >> 4) & 67092735;
        long K8 = (K(9, bArr3) >> 6) & 66076671;
        long K9 = (K(12, bArr3) >> 8) & 1048575;
        byte[] bArr5 = new byte[17];
        long j = 0;
        long j5 = 0;
        long j6 = 0;
        long j7 = 0;
        long j8 = 0;
        int i7 = 0;
        while (true) {
            int length = bArr4.length;
            if (i7 < length) {
                int min = Math.min(16, length - i7);
                System.arraycopy(bArr4, i7, bArr5, 0, min);
                bArr5[min] = 1;
                if (min != 16) {
                    Arrays.fill(bArr5, min + 1, 17, (byte) 0);
                }
                long j9 = K9 * 5;
                long j10 = K8 * 5;
                long j11 = K7 * 5;
                long K10 = j8 + (K(0, bArr5) & 67108863);
                long K11 = j5 + ((K(i6, bArr5) >> 2) & 67108863);
                long K12 = j + ((K(6, bArr5) >> 4) & 67108863);
                long K13 = j6 + ((K(9, bArr5) >> 6) & 67108863);
                long j12 = K6;
                long K14 = j7 + (((K(12, bArr5) >> 8) & 67108863) | ((long) (bArr5[16] << 24)));
                long j13 = K11 * K4;
                long j14 = K11 * j12;
                long j15 = K12 * K4;
                long j16 = K11 * K7;
                long j17 = K12 * j12;
                long j18 = K13 * K4;
                long j19 = K11 * K8;
                long j20 = K12 * K7;
                long j21 = K13 * j12;
                long j22 = K14 * K4;
                long j23 = (K6 * 5 * K14) + (K13 * j11) + (K12 * j10) + (K11 * j9) + (K10 * K4);
                long j24 = j23 & 67108863;
                long j25 = K13 * j10;
                long j26 = j11 * K14;
                long j27 = j26 + j25 + (K12 * j9) + (K10 * j12) + j13 + (j23 >> 26);
                long j28 = j10 * K14;
                long j29 = j28 + (K13 * j9) + (K10 * K7) + j14 + j15 + (j27 >> 26);
                long j30 = (K14 * j9) + (K10 * K8) + j16 + j17 + j18 + (j29 >> 26);
                long j31 = (K10 * K9) + j19 + j20 + j21 + j22 + (j30 >> 26);
                long j32 = ((j31 >> 26) * 5) + j24;
                j5 = (j27 & 67108863) + (j32 >> 26);
                i7 += 16;
                j = j29 & 67108863;
                j6 = j30 & 67108863;
                j7 = j31 & 67108863;
                j8 = j32 & 67108863;
                K6 = j12;
                i6 = 3;
            } else {
                long j33 = j + (j5 >> 26);
                long j34 = j33 & 67108863;
                long j35 = j6 + (j33 >> 26);
                long j36 = j35 & 67108863;
                long j37 = j7 + (j35 >> 26);
                long j38 = j37 & 67108863;
                long j39 = ((j37 >> 26) * 5) + j8;
                long j40 = j39 >> 26;
                long j41 = j39 & 67108863;
                long j42 = j41 + 5;
                long j43 = (j5 & 67108863) + j40;
                long j44 = j43 + (j42 >> 26);
                long j45 = j34 + (j44 >> 26);
                long j46 = j36 + (j45 >> 26);
                long j47 = (j38 + (j46 >> 26)) - 67108864;
                long j48 = j47 >> 63;
                long j49 = ~j48;
                long j50 = (j43 & j48) | (j44 & 67108863 & j49);
                long j51 = (j34 & j48) | (j45 & 67108863 & j49);
                long j52 = (j36 & j48) | (j46 & 67108863 & j49);
                long j53 = (j38 & j48) | (j47 & j49);
                long K15 = K(16, bArr3) + (((j41 & j48) | (j42 & 67108863 & j49) | (j50 << 26)) & KeyboardMap.kValueMask);
                long K16 = K(20, bArr3) + (((j50 >> 6) | (j51 << 20)) & KeyboardMap.kValueMask);
                long j54 = ((j51 >> 12) | (j52 << 14)) & KeyboardMap.kValueMask;
                long K17 = K(28, bArr3) + (((j52 >> 18) | (j53 << 8)) & KeyboardMap.kValueMask);
                byte[] bArr6 = new byte[16];
                W(bArr6, K15 & KeyboardMap.kValueMask, 0);
                long j55 = K16 + (K15 >> 32);
                W(bArr6, j55 & KeyboardMap.kValueMask, 4);
                long K18 = K(24, bArr3) + j54 + (j55 >> 32);
                W(bArr6, K18 & KeyboardMap.kValueMask, 8);
                W(bArr6, (K17 + (K18 >> 32)) & KeyboardMap.kValueMask, 12);
                return bArr6;
            }
        }
    }

    public static int x0(int i6, byte[] bArr, int i7, int i8, FB fb, C0571d dVar) {
        C1986zB zBVar = (C1986zB) fb;
        int s02 = s0(bArr, i7, dVar);
        zBVar.g(dVar.f8138a);
        while (s02 < i8) {
            int s03 = s0(bArr, s02, dVar);
            if (i6 != dVar.f8138a) {
                break;
            }
            s02 = s0(bArr, s03, dVar);
            zBVar.g(dVar.f8138a);
        }
        return s02;
    }

    public static int y(int i6, byte[] bArr) {
        int i7 = (bArr[i6 + 1] & 255) << 8;
        return ((bArr[i6 + 3] & 255) << 24) | i7 | (bArr[i6] & 255) | ((bArr[i6 + 2] & 255) << 16);
    }

    public static int y0(byte[] bArr, int i6, C0571d dVar) {
        long j = (long) bArr[i6];
        int i7 = i6 + 1;
        if (j >= 0) {
            dVar.f8139b = j;
            return i7;
        }
        int i8 = i6 + 2;
        byte b6 = bArr[i7];
        long j5 = (j & 127) | (((long) (b6 & Byte.MAX_VALUE)) << 7);
        int i9 = 7;
        while (b6 < 0) {
            int i10 = i8 + 1;
            byte b7 = bArr[i8];
            i9 += 7;
            j5 |= ((long) (b7 & Byte.MAX_VALUE)) << i9;
            int i11 = i10;
            b6 = b7;
            i8 = i11;
        }
        dVar.f8139b = j5;
        return i8;
    }

    public static int z(boolean z3) {
        List j;
        try {
            C1947yG yGVar = new C1947yG();
            yGVar.d("video/avc");
            WG wg = new WG(yGVar);
            if (wg.f12553m != null) {
                C0960bv c2 = CF.c(C1712t1.E, wg, z3, false);
                int i6 = 0;
                while (i6 < c2.f13575u) {
                    if (((C1770uF) c2.get(i6)).f16912d == null || ((C1770uF) c2.get(i6)).f16912d.getVideoCapabilities() == null || (j = ((C1770uF) c2.get(i6)).f16912d.getVideoCapabilities().getSupportedPerformancePoints()) == null || j.isEmpty()) {
                        i6++;
                    } else {
                        k.k();
                        MediaCodecInfo.VideoCapabilities.PerformancePoint e4 = k.e();
                        for (int i7 = 0; i7 < j.size(); i7++) {
                            if (k.g(j.get(i7)).covers(e4)) {
                                return 2;
                            }
                        }
                        return 1;
                    }
                }
            }
        } catch (C1990zF unused) {
        }
        return 0;
    }

    /* JADX WARNING: type inference failed for: r0v0, types: [com.google.android.gms.internal.ads.Gw, java.lang.Object, java.lang.Runnable] */
    public static Gw z0(C1049dw dwVar, C1838vw vwVar) {
        ? obj = new Object();
        obj.f9808y = new Fw((Gw) obj, dwVar);
        vwVar.execute(obj);
        return obj;
    }

    public abstract Rv C(Sv sv);

    public abstract void Q(Rv rv, Rv rv2);

    public abstract void U(Rv rv, Thread thread);

    public abstract boolean e0(Sv sv, Lv lv, Lv lv2);

    public abstract Lv j(Sv sv);

    public abstract Object k();

    public abstract boolean l0(Sv sv, Object obj, Object obj2);

    public abstract boolean r0(Sv sv, Rv rv, Rv rv2);

    public String toString() {
        switch (this.f9091r) {
            case 16:
                return k().toString();
            default:
                return super.toString();
        }
    }

    public /* synthetic */ C7(boolean z3) {
        this.f9091r = 13;
    }
}
