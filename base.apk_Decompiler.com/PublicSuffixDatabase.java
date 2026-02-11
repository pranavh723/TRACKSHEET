package okhttp3.internal.publicsuffix;

import A.d;
import Z4.l;
import Z4.t;
import android.support.v4.media.session.b;
import java.util.ArrayList;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.atomic.AtomicBoolean;
import n5.h;
import v5.e;

public final class PublicSuffixDatabase {

    /* renamed from: e  reason: collision with root package name */
    public static final byte[] f21095e = {42};

    /* renamed from: f  reason: collision with root package name */
    public static final List f21096f = b.y("*");

    /* renamed from: g  reason: collision with root package name */
    public static final PublicSuffixDatabase f21097g = new PublicSuffixDatabase();

    /* renamed from: a  reason: collision with root package name */
    public final AtomicBoolean f21098a = new AtomicBoolean(false);

    /* renamed from: b  reason: collision with root package name */
    public final CountDownLatch f21099b = new CountDownLatch(1);

    /* renamed from: c  reason: collision with root package name */
    public byte[] f21100c;

    /* renamed from: d  reason: collision with root package name */
    public byte[] f21101d;

    public static List c(String str) {
        List<Object> g02 = e.g0(str, new char[]{'.'});
        if (!h.a(l.d0(g02), "")) {
            return g02;
        }
        int size = g02.size() - 1;
        if (size < 0) {
            size = 0;
        }
        if (size >= 0) {
            t tVar = t.f7150r;
            if (size == 0) {
                return tVar;
            }
            if (size >= g02.size()) {
                return l.k0(g02);
            }
            if (size != 1) {
                ArrayList arrayList = new ArrayList(size);
                int i6 = 0;
                for (Object add : g02) {
                    arrayList.add(add);
                    i6++;
                    if (i6 == size) {
                        break;
                    }
                }
                int size2 = arrayList.size();
                if (size2 == 0) {
                    return tVar;
                }
                if (size2 != 1) {
                    return arrayList;
                }
                return b.y(arrayList.get(0));
            } else if (!g02.isEmpty()) {
                return b.y(g02.get(0));
            } else {
                throw new NoSuchElementException("List is empty.");
            }
        } else {
            throw new IllegalArgumentException(d.h(size, "Requested element count ", " is less than zero.").toString());
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:7:0x0023, code lost:
        if (r3 != false) goto L_0x0025;
     */
    /* JADX WARNING: Removed duplicated region for block: B:65:0x00dc  */
    /* JADX WARNING: Removed duplicated region for block: B:66:0x00eb  */
    /* JADX WARNING: Removed duplicated region for block: B:83:0x012f A[RETURN] */
    /* JADX WARNING: Removed duplicated region for block: B:84:0x0130  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.String a(java.lang.String r13) {
        /*
            r12 = this;
            r0 = 0
            r1 = 1
            java.lang.String r2 = java.net.IDN.toUnicode(r13)
            java.lang.String r3 = "unicodeDomain"
            n5.h.d(r3, r2)
            java.util.List r2 = c(r2)
            java.util.concurrent.atomic.AtomicBoolean r3 = r12.f21098a
            boolean r3 = r3.get()
            if (r3 != 0) goto L_0x004f
            java.util.concurrent.atomic.AtomicBoolean r3 = r12.f21098a
            boolean r3 = r3.compareAndSet(r0, r1)
            if (r3 == 0) goto L_0x004f
            r3 = r0
        L_0x0020:
            r12.b()     // Catch:{ InterruptedIOException -> 0x0040, IOException -> 0x002f }
            if (r3 == 0) goto L_0x005c
        L_0x0025:
            java.lang.Thread r3 = java.lang.Thread.currentThread()
            r3.interrupt()
            goto L_0x005c
        L_0x002d:
            r13 = move-exception
            goto L_0x0045
        L_0x002f:
            r4 = move-exception
            P5.o r5 = P5.o.f4963a     // Catch:{ all -> 0x002d }
            P5.o r5 = P5.o.f4963a     // Catch:{ all -> 0x002d }
            java.lang.String r6 = "Failed to read public suffix list"
            r5.getClass()     // Catch:{ all -> 0x002d }
            r5 = 5
            P5.o.i(r5, r6, r4)     // Catch:{ all -> 0x002d }
            if (r3 == 0) goto L_0x005c
            goto L_0x0025
        L_0x0040:
            java.lang.Thread.interrupted()     // Catch:{ all -> 0x002d }
            r3 = r1
            goto L_0x0020
        L_0x0045:
            if (r3 == 0) goto L_0x004e
            java.lang.Thread r0 = java.lang.Thread.currentThread()
            r0.interrupt()
        L_0x004e:
            throw r13
        L_0x004f:
            java.util.concurrent.CountDownLatch r3 = r12.f21099b     // Catch:{ InterruptedException -> 0x0055 }
            r3.await()     // Catch:{ InterruptedException -> 0x0055 }
            goto L_0x005c
        L_0x0055:
            java.lang.Thread r3 = java.lang.Thread.currentThread()
            r3.interrupt()
        L_0x005c:
            byte[] r3 = r12.f21100c
            if (r3 == 0) goto L_0x017e
            int r3 = r2.size()
            byte[][] r4 = new byte[r3][]
            r5 = r0
        L_0x0067:
            if (r5 >= r3) goto L_0x0083
            java.lang.Object r6 = r2.get(r5)
            java.lang.String r6 = (java.lang.String) r6
            java.nio.charset.Charset r7 = java.nio.charset.StandardCharsets.UTF_8
            java.lang.String r8 = "UTF_8"
            n5.h.d(r8, r7)
            byte[] r6 = r6.getBytes(r7)
            java.lang.String r7 = "this as java.lang.String).getBytes(charset)"
            n5.h.d(r7, r6)
            r4[r5] = r6
            int r5 = r5 + r1
            goto L_0x0067
        L_0x0083:
            r5 = r0
        L_0x0084:
            r6 = 0
            java.lang.String r7 = "publicSuffixListBytes"
            if (r5 >= r3) goto L_0x009a
            byte[] r8 = r12.f21100c
            if (r8 == 0) goto L_0x0096
            java.lang.String r8 = B2.B.e(r8, r4, r5)
            if (r8 == 0) goto L_0x0094
            goto L_0x009b
        L_0x0094:
            int r5 = r5 + r1
            goto L_0x0084
        L_0x0096:
            n5.h.i(r7)
            throw r6
        L_0x009a:
            r8 = r6
        L_0x009b:
            if (r3 <= r1) goto L_0x00bd
            java.lang.Object r5 = r4.clone()
            byte[][] r5 = (byte[][]) r5
            int r9 = r5.length
            int r9 = r9 - r1
            r10 = r0
        L_0x00a6:
            if (r10 >= r9) goto L_0x00bd
            byte[] r11 = f21095e
            r5[r10] = r11
            byte[] r11 = r12.f21100c
            if (r11 == 0) goto L_0x00b9
            java.lang.String r11 = B2.B.e(r11, r5, r10)
            if (r11 == 0) goto L_0x00b7
            goto L_0x00be
        L_0x00b7:
            int r10 = r10 + r1
            goto L_0x00a6
        L_0x00b9:
            n5.h.i(r7)
            throw r6
        L_0x00bd:
            r11 = r6
        L_0x00be:
            if (r11 == 0) goto L_0x00d7
            int r3 = r3 - r1
            r5 = r0
        L_0x00c2:
            if (r5 >= r3) goto L_0x00d7
            byte[] r7 = r12.f21101d
            if (r7 == 0) goto L_0x00d1
            java.lang.String r7 = B2.B.e(r7, r4, r5)
            if (r7 == 0) goto L_0x00cf
            goto L_0x00d8
        L_0x00cf:
            int r5 = r5 + r1
            goto L_0x00c2
        L_0x00d1:
            java.lang.String r13 = "publicSuffixExceptionListBytes"
            n5.h.i(r13)
            throw r6
        L_0x00d7:
            r7 = r6
        L_0x00d8:
            r3 = 46
            if (r7 == 0) goto L_0x00eb
            java.lang.String r4 = "!"
            java.lang.String r4 = r4.concat(r7)
            char[] r5 = new char[r1]
            r5[r0] = r3
            java.util.List r3 = v5.e.g0(r4, r5)
            goto L_0x0117
        L_0x00eb:
            if (r8 != 0) goto L_0x00f2
            if (r11 != 0) goto L_0x00f2
            java.util.List r3 = f21096f
            goto L_0x0117
        L_0x00f2:
            Z4.t r4 = Z4.t.f7150r
            if (r8 == 0) goto L_0x00ff
            char[] r5 = new char[r1]
            r5[r0] = r3
            java.util.List r5 = v5.e.g0(r8, r5)
            goto L_0x0100
        L_0x00ff:
            r5 = r4
        L_0x0100:
            if (r11 == 0) goto L_0x010a
            char[] r4 = new char[r1]
            r4[r0] = r3
            java.util.List r4 = v5.e.g0(r11, r4)
        L_0x010a:
            int r3 = r5.size()
            int r7 = r4.size()
            if (r3 <= r7) goto L_0x0116
            r3 = r5
            goto L_0x0117
        L_0x0116:
            r3 = r4
        L_0x0117:
            int r4 = r2.size()
            int r5 = r3.size()
            r7 = 33
            if (r4 != r5) goto L_0x0130
            java.lang.Object r4 = r3.get(r0)
            java.lang.String r4 = (java.lang.String) r4
            char r4 = r4.charAt(r0)
            if (r4 == r7) goto L_0x0130
            return r6
        L_0x0130:
            java.lang.Object r4 = r3.get(r0)
            java.lang.String r4 = (java.lang.String) r4
            char r4 = r4.charAt(r0)
            if (r4 != r7) goto L_0x0146
            int r1 = r2.size()
            int r2 = r3.size()
            int r1 = r1 - r2
            goto L_0x0151
        L_0x0146:
            int r2 = r2.size()
            int r3 = r3.size()
            int r3 = r3 + r1
            int r1 = r2 - r3
        L_0x0151:
            java.util.List r13 = c(r13)
            Z4.r r2 = new Z4.r
            r2.<init>(r0, r13)
            if (r1 < 0) goto L_0x016c
            if (r1 != 0) goto L_0x015f
            goto L_0x0165
        L_0x015f:
            u5.b r13 = new u5.b
            r13.<init>(r2, r1)
            r2 = r13
        L_0x0165:
            java.lang.String r13 = "."
            java.lang.String r13 = u5.C2710f.E(r2, r13)
            return r13
        L_0x016c:
            java.lang.String r13 = "Requested element count "
            java.lang.String r0 = " is less than zero."
            java.lang.String r13 = A.d.h(r1, r13, r0)
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r13 = r13.toString()
            r0.<init>(r13)
            throw r0
        L_0x017e:
            java.lang.IllegalStateException r13 = new java.lang.IllegalStateException
            java.lang.String r0 = "Unable to load publicsuffixes.gz resource from the classpath."
            r13.<init>(r0)
            throw r13
        */
        throw new UnsupportedOperationException("Method not decompiled: okhttp3.internal.publicsuffix.PublicSuffixDatabase.a(java.lang.String):java.lang.String");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:18:0x004d, code lost:
        r0 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:26:0x0054, code lost:
        r2 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:28:?, code lost:
        com.google.android.gms.internal.measurement.G1.d(r0, r1);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:29:0x0058, code lost:
        throw r2;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:30:0x0059, code lost:
        r5.f21099b.countDown();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:31:0x005e, code lost:
        throw r0;
     */
    /* JADX WARNING: Exception block dominator not found, dom blocks: [] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void b() {
        /*
            r5 = this;
            java.lang.Class<okhttp3.internal.publicsuffix.PublicSuffixDatabase> r0 = okhttp3.internal.publicsuffix.PublicSuffixDatabase.class
            java.lang.String r1 = "publicsuffixes.gz"
            java.io.InputStream r0 = r0.getResourceAsStream(r1)     // Catch:{ all -> 0x004d }
            if (r0 != 0) goto L_0x0010
        L_0x000a:
            java.util.concurrent.CountDownLatch r0 = r5.f21099b
            r0.countDown()
            return
        L_0x0010:
            U5.k r1 = new U5.k     // Catch:{ all -> 0x004d }
            java.util.logging.Logger r2 = U5.m.f6039a     // Catch:{ all -> 0x004d }
            U5.d r2 = new U5.d     // Catch:{ all -> 0x004d }
            U5.x r3 = new U5.x     // Catch:{ all -> 0x004d }
            r3.<init>()     // Catch:{ all -> 0x004d }
            r4 = 1
            r2.<init>(r4, r0, r3)     // Catch:{ all -> 0x004d }
            r1.<init>(r2)     // Catch:{ all -> 0x004d }
            U5.p r0 = new U5.p     // Catch:{ all -> 0x004d }
            r0.<init>(r1)     // Catch:{ all -> 0x004d }
            int r1 = r0.t()     // Catch:{ all -> 0x0052 }
            long r1 = (long) r1     // Catch:{ all -> 0x0052 }
            r0.F(r1)     // Catch:{ all -> 0x0052 }
            U5.f r3 = r0.f6046s     // Catch:{ all -> 0x0052 }
            byte[] r1 = r3.y(r1)     // Catch:{ all -> 0x0052 }
            int r2 = r0.t()     // Catch:{ all -> 0x0052 }
            long r2 = (long) r2     // Catch:{ all -> 0x0052 }
            r0.F(r2)     // Catch:{ all -> 0x0052 }
            U5.f r4 = r0.f6046s     // Catch:{ all -> 0x0052 }
            byte[] r2 = r4.y(r2)     // Catch:{ all -> 0x0052 }
            r0.close()     // Catch:{ all -> 0x004d }
            monitor-enter(r5)     // Catch:{ all -> 0x004d }
            r5.f21100c = r1     // Catch:{ all -> 0x004f }
            r5.f21101d = r2     // Catch:{ all -> 0x004f }
            monitor-exit(r5)     // Catch:{ all -> 0x004d }
            goto L_0x000a
        L_0x004d:
            r0 = move-exception
            goto L_0x0059
        L_0x004f:
            r0 = move-exception
            monitor-exit(r5)     // Catch:{ all -> 0x004d }
            throw r0     // Catch:{ all -> 0x004d }
        L_0x0052:
            r1 = move-exception
            throw r1     // Catch:{ all -> 0x0054 }
        L_0x0054:
            r2 = move-exception
            com.google.android.gms.internal.measurement.G1.d(r0, r1)     // Catch:{ all -> 0x004d }
            throw r2     // Catch:{ all -> 0x004d }
        L_0x0059:
            java.util.concurrent.CountDownLatch r1 = r5.f21099b
            r1.countDown()
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: okhttp3.internal.publicsuffix.PublicSuffixDatabase.b():void");
    }
}
