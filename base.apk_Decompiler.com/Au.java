package com.google.android.gms.internal.ads;

import java.io.Serializable;
import java.util.AbstractMap;
import java.util.Arrays;
import java.util.Collection;
import java.util.Map;
import java.util.Objects;
import java.util.Set;

public final class Au extends AbstractMap implements Serializable {

    /* renamed from: A  reason: collision with root package name */
    public static final Object f8911A = new Object();

    /* renamed from: r  reason: collision with root package name */
    public transient Object f8912r;

    /* renamed from: s  reason: collision with root package name */
    public transient int[] f8913s;

    /* renamed from: t  reason: collision with root package name */
    public transient Object[] f8914t;

    /* renamed from: u  reason: collision with root package name */
    public transient Object[] f8915u;

    /* renamed from: v  reason: collision with root package name */
    public transient int f8916v = Math.min(Math.max(8, 1), 1073741823);

    /* renamed from: w  reason: collision with root package name */
    public transient int f8917w;

    /* renamed from: x  reason: collision with root package name */
    public transient C1968yu f8918x;

    /* renamed from: y  reason: collision with root package name */
    public transient C1968yu f8919y;

    /* renamed from: z  reason: collision with root package name */
    public transient C1836vu f8920z;

    public final int[] a() {
        int[] iArr = this.f8913s;
        Objects.requireNonNull(iArr);
        return iArr;
    }

    public final Object[] b() {
        Object[] objArr = this.f8914t;
        Objects.requireNonNull(objArr);
        return objArr;
    }

    public final Object[] c() {
        Object[] objArr = this.f8915u;
        Objects.requireNonNull(objArr);
        return objArr;
    }

    public final void clear() {
        if (!f()) {
            this.f8916v += 32;
            Map d6 = d();
            if (d6 != null) {
                this.f8916v = Math.min(Math.max(size(), 3), 1073741823);
                d6.clear();
                this.f8912r = null;
                this.f8917w = 0;
                return;
            }
            Arrays.fill(b(), 0, this.f8917w, (Object) null);
            Arrays.fill(c(), 0, this.f8917w, (Object) null);
            Object obj = this.f8912r;
            Objects.requireNonNull(obj);
            if (obj instanceof byte[]) {
                Arrays.fill((byte[]) obj, (byte) 0);
            } else if (obj instanceof short[]) {
                Arrays.fill((short[]) obj, 0);
            } else {
                Arrays.fill((int[]) obj, 0);
            }
            Arrays.fill(a(), 0, this.f8917w, 0);
            this.f8917w = 0;
        }
    }

    public final boolean containsKey(Object obj) {
        Map d6 = d();
        if (d6 != null) {
            return d6.containsKey(obj);
        }
        if (h(obj) == -1) {
            return false;
        }
        return true;
    }

    public final boolean containsValue(Object obj) {
        Map d6 = d();
        if (d6 != null) {
            return d6.containsValue(obj);
        }
        for (int i6 = 0; i6 < this.f8917w; i6++) {
            if (J7.r(obj, c()[i6])) {
                return true;
            }
        }
        return false;
    }

    public final Map d() {
        Object obj = this.f8912r;
        if (obj instanceof Map) {
            return (Map) obj;
        }
        return null;
    }

    public final void e(int i6, int i7) {
        Object obj = this.f8912r;
        Objects.requireNonNull(obj);
        int[] a6 = a();
        Object[] b6 = b();
        Object[] c2 = c();
        int size = size();
        int i8 = size - 1;
        if (i6 < i8) {
            int i9 = i6 + 1;
            Object obj2 = b6[i8];
            b6[i6] = obj2;
            c2[i6] = c2[i8];
            b6[i8] = null;
            c2[i8] = null;
            a6[i6] = a6[i8];
            a6[i8] = 0;
            int u6 = I7.u(obj2) & i7;
            int H3 = J7.H(u6, obj);
            if (H3 != size) {
                while (true) {
                    int i10 = H3 - 1;
                    int i11 = a6[i10];
                    int i12 = i11 & i7;
                    if (i12 != size) {
                        H3 = i12;
                    } else {
                        a6[i10] = (i11 & (~i7)) | (i7 & i9);
                        return;
                    }
                }
            } else {
                J7.U(u6, obj, i9);
            }
        } else {
            b6[i6] = null;
            c2[i6] = null;
            a6[i6] = 0;
        }
    }

    public final Set entrySet() {
        C1968yu yuVar = this.f8919y;
        if (yuVar != null) {
            return yuVar;
        }
        C1968yu yuVar2 = new C1968yu(this, 0);
        this.f8919y = yuVar2;
        return yuVar2;
    }

    public final boolean f() {
        return this.f8912r == null;
    }

    public final int g() {
        return (1 << (this.f8916v & 31)) - 1;
    }

    public final Object get(Object obj) {
        Map d6 = d();
        if (d6 != null) {
            return d6.get(obj);
        }
        int h6 = h(obj);
        if (h6 == -1) {
            return null;
        }
        return c()[h6];
    }

    public final int h(Object obj) {
        if (f()) {
            return -1;
        }
        int u6 = I7.u(obj);
        int g6 = g();
        Object obj2 = this.f8912r;
        Objects.requireNonNull(obj2);
        int H3 = J7.H(u6 & g6, obj2);
        if (H3 != 0) {
            int i6 = ~g6;
            int i7 = u6 & i6;
            do {
                int i8 = H3 - 1;
                int i9 = a()[i8];
                if ((i9 & i6) == i7 && J7.r(obj, b()[i8])) {
                    return i8;
                }
                H3 = i9 & g6;
            } while (H3 != 0);
        }
        return -1;
    }

    public final int i(int i6, int i7, int i8, int i9) {
        int i10 = i7 - 1;
        Object O6 = J7.O(i7);
        if (i9 != 0) {
            J7.U(i8 & i10, O6, i9 + 1);
        }
        Object obj = this.f8912r;
        Objects.requireNonNull(obj);
        int[] a6 = a();
        for (int i11 = 0; i11 <= i6; i11++) {
            int H3 = J7.H(i11, obj);
            while (H3 != 0) {
                int i12 = H3 - 1;
                int i13 = a6[i12];
                int i14 = ((~i6) & i13) | i11;
                int i15 = i14 & i10;
                int H6 = J7.H(i15, O6);
                J7.U(i15, O6, H3);
                a6[i12] = ((~i10) & i14) | (H6 & i10);
                H3 = i13 & i6;
            }
        }
        this.f8912r = O6;
        this.f8916v = ((32 - Integer.numberOfLeadingZeros(i10)) & 31) | (this.f8916v & -32);
        return i10;
    }

    public final boolean isEmpty() {
        if (size() == 0) {
            return true;
        }
        return false;
    }

    public final Object j(Object obj) {
        if (!f()) {
            int g6 = g();
            Object obj2 = this.f8912r;
            Objects.requireNonNull(obj2);
            int w6 = J7.w(obj, (Object) null, g6, obj2, a(), b(), (Object[]) null);
            if (w6 != -1) {
                Object obj3 = c()[w6];
                e(w6, g6);
                this.f8917w--;
                this.f8916v += 32;
                return obj3;
            }
        }
        return f8911A;
    }

    public final Set keySet() {
        C1968yu yuVar = this.f8918x;
        if (yuVar != null) {
            return yuVar;
        }
        C1968yu yuVar2 = new C1968yu(this, 1);
        this.f8918x = yuVar2;
        return yuVar2;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:33:0x00e1, code lost:
        if (isEmpty() != false) goto L_0x00e3;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:34:0x00e3, code lost:
        r18 = -1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:35:0x00e5, code lost:
        if (r18 < 0) goto L_0x00ff;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:36:0x00e7, code lost:
        r4.put(b()[r18], c()[r18]);
        r3 = r18 + 1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:37:0x00fa, code lost:
        if (r3 >= r0.f8917w) goto L_0x00e3;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:38:0x00fc, code lost:
        r18 = r3;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:39:0x00ff, code lost:
        r0.f8912r = r4;
        r0.f8913s = null;
        r0.f8914t = null;
        r0.f8915u = null;
        r0.f8916v += 32;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:40:0x0112, code lost:
        return r4.put(r1, r2);
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object put(java.lang.Object r24, java.lang.Object r25) {
        /*
            r23 = this;
            r0 = r23
            r1 = r24
            r2 = r25
            boolean r3 = r0.f()
            r4 = 4
            r5 = 2
            r6 = 32
            r7 = -1
            if (r3 == 0) goto L_0x0055
            boolean r3 = r0.f()
            java.lang.String r8 = "Arrays already allocated"
            com.google.android.gms.internal.ads.I7.S(r8, r3)
            int r3 = r0.f8916v
            int r8 = r3 + 1
            int r8 = java.lang.Math.max(r8, r5)
            int r9 = java.lang.Integer.highestOneBit(r8)
            double r10 = (double) r9
            int r10 = (int) r10
            if (r8 <= r10) goto L_0x002f
            int r9 = r9 + r9
            if (r9 > 0) goto L_0x002f
            r9 = 1073741824(0x40000000, float:2.0)
        L_0x002f:
            int r8 = java.lang.Math.max(r4, r9)
            java.lang.Object r9 = com.google.android.gms.internal.ads.J7.O(r8)
            r0.f8912r = r9
            int r8 = r8 + r7
            int r8 = java.lang.Integer.numberOfLeadingZeros(r8)
            int r8 = 32 - r8
            int r9 = r0.f8916v
            r9 = r9 & -32
            r8 = r8 & 31
            r8 = r8 | r9
            r0.f8916v = r8
            int[] r8 = new int[r3]
            r0.f8913s = r8
            java.lang.Object[] r8 = new java.lang.Object[r3]
            r0.f8914t = r8
            java.lang.Object[] r3 = new java.lang.Object[r3]
            r0.f8915u = r3
        L_0x0055:
            java.util.Map r3 = r0.d()
            if (r3 == 0) goto L_0x0060
            java.lang.Object r1 = r3.put(r1, r2)
            return r1
        L_0x0060:
            int[] r3 = r0.a()
            java.lang.Object[] r8 = r0.b()
            java.lang.Object[] r9 = r0.c()
            int r10 = r0.f8917w
            int r11 = r10 + 1
            int r12 = com.google.android.gms.internal.ads.I7.u(r1)
            int r13 = r0.g()
            r14 = r12 & r13
            java.lang.Object r15 = r0.f8912r
            java.util.Objects.requireNonNull(r15)
            int r15 = com.google.android.gms.internal.ads.J7.H(r14, r15)
            if (r15 != 0) goto L_0x00a3
            if (r11 <= r13) goto L_0x009a
            if (r13 >= r6) goto L_0x008c
            r16 = 4
            goto L_0x008e
        L_0x008c:
            r16 = 2
        L_0x008e:
            int r3 = r13 + 1
            int r3 = r3 * r16
            int r13 = r0.i(r13, r3, r12, r10)
        L_0x0096:
            r21 = 1
            goto L_0x0129
        L_0x009a:
            java.lang.Object r3 = r0.f8912r
            java.util.Objects.requireNonNull(r3)
            com.google.android.gms.internal.ads.J7.U(r14, r3, r11)
            goto L_0x0096
        L_0x00a3:
            int r14 = ~r13
            r17 = r7
            r7 = r12 & r14
            r18 = 0
            r19 = r18
        L_0x00ac:
            int r15 = r15 + -1
            r20 = r3[r15]
            r21 = 1
            r4 = r20 & r14
            r22 = r6
            if (r4 != r7) goto L_0x00c6
            r6 = r8[r15]
            boolean r6 = com.google.android.gms.internal.ads.J7.r(r1, r6)
            if (r6 != 0) goto L_0x00c1
            goto L_0x00c6
        L_0x00c1:
            r1 = r9[r15]
            r9[r15] = r2
            return r1
        L_0x00c6:
            r6 = r20 & r13
            int r5 = r19 + 1
            if (r6 != 0) goto L_0x0182
            r6 = 9
            if (r5 < r6) goto L_0x0113
            int r3 = r0.g()
            int r3 = r3 + 1
            java.util.LinkedHashMap r4 = new java.util.LinkedHashMap
            r5 = 1065353216(0x3f800000, float:1.0)
            r4.<init>(r3, r5)
            boolean r3 = r0.isEmpty()
            if (r3 == 0) goto L_0x00e5
        L_0x00e3:
            r18 = r17
        L_0x00e5:
            if (r18 < 0) goto L_0x00ff
            java.lang.Object[] r3 = r0.b()
            r3 = r3[r18]
            java.lang.Object[] r5 = r0.c()
            r5 = r5[r18]
            r4.put(r3, r5)
            int r3 = r18 + 1
            int r5 = r0.f8917w
            if (r3 >= r5) goto L_0x00e3
            r18 = r3
            goto L_0x00e5
        L_0x00ff:
            r0.f8912r = r4
            r3 = 0
            r0.f8913s = r3
            r0.f8914t = r3
            r0.f8915u = r3
            int r3 = r0.f8916v
            int r3 = r3 + 32
            r0.f8916v = r3
            java.lang.Object r1 = r4.put(r1, r2)
            return r1
        L_0x0113:
            if (r11 <= r13) goto L_0x0124
            r5 = r22
            if (r13 >= r5) goto L_0x011b
            r4 = 4
            goto L_0x011c
        L_0x011b:
            r4 = 2
        L_0x011c:
            int r3 = r13 + 1
            int r3 = r3 * r4
            int r13 = r0.i(r13, r3, r12, r10)
            goto L_0x0129
        L_0x0124:
            r5 = r11 & r13
            r4 = r4 | r5
            r3[r15] = r4
        L_0x0129:
            int[] r3 = r0.a()
            int r3 = r3.length
            if (r11 <= r3) goto L_0x0161
            int r4 = r3 >>> 1
            r15 = r21
            int r4 = java.lang.Math.max(r15, r4)
            int r4 = r4 + r3
            r4 = r4 | r15
            r5 = 1073741823(0x3fffffff, float:1.9999999)
            int r4 = java.lang.Math.min(r5, r4)
            if (r4 == r3) goto L_0x0161
            int[] r3 = r0.a()
            int[] r3 = java.util.Arrays.copyOf(r3, r4)
            r0.f8913s = r3
            java.lang.Object[] r3 = r0.b()
            java.lang.Object[] r3 = java.util.Arrays.copyOf(r3, r4)
            r0.f8914t = r3
            java.lang.Object[] r3 = r0.c()
            java.lang.Object[] r3 = java.util.Arrays.copyOf(r3, r4)
            r0.f8915u = r3
        L_0x0161:
            int r3 = ~r13
            r3 = r3 & r12
            int[] r4 = r0.a()
            r4[r10] = r3
            java.lang.Object[] r3 = r0.b()
            r3[r10] = r1
            java.lang.Object[] r1 = r0.c()
            r1[r10] = r2
            r0.f8917w = r11
            int r1 = r0.f8916v
            r22 = 32
            int r1 = r1 + 32
            r0.f8916v = r1
            r20 = 0
            return r20
        L_0x0182:
            r20 = 0
            r19 = r5
            r15 = r6
            r6 = r22
            goto L_0x00ac
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.Au.put(java.lang.Object, java.lang.Object):java.lang.Object");
    }

    public final Object remove(Object obj) {
        Map d6 = d();
        if (d6 != null) {
            return d6.remove(obj);
        }
        Object j = j(obj);
        if (j == f8911A) {
            return null;
        }
        return j;
    }

    public final int size() {
        Map d6 = d();
        if (d6 != null) {
            return d6.size();
        }
        return this.f8917w;
    }

    public final Collection values() {
        C1836vu vuVar = this.f8920z;
        if (vuVar != null) {
            return vuVar;
        }
        C1836vu vuVar2 = new C1836vu(1, this);
        this.f8920z = vuVar2;
        return vuVar2;
    }
}
