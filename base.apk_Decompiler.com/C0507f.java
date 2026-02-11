package a5;

import com.google.android.gms.internal.measurement.C2051g2;
import java.io.Serializable;
import java.util.Arrays;
import java.util.Collection;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;
import n5.h;
import o5.C2565b;

/* renamed from: a5.f  reason: case insensitive filesystem */
public final class C0507f implements Map, Serializable, C2565b {
    public static final C0507f E;

    /* renamed from: A  reason: collision with root package name */
    public C0508g f7269A;

    /* renamed from: B  reason: collision with root package name */
    public C0509h f7270B;

    /* renamed from: C  reason: collision with root package name */
    public C0508g f7271C;

    /* renamed from: D  reason: collision with root package name */
    public boolean f7272D;

    /* renamed from: r  reason: collision with root package name */
    public Object[] f7273r;

    /* renamed from: s  reason: collision with root package name */
    public Object[] f7274s;

    /* renamed from: t  reason: collision with root package name */
    public int[] f7275t;

    /* renamed from: u  reason: collision with root package name */
    public int[] f7276u;

    /* renamed from: v  reason: collision with root package name */
    public int f7277v;

    /* renamed from: w  reason: collision with root package name */
    public int f7278w;

    /* renamed from: x  reason: collision with root package name */
    public int f7279x;

    /* renamed from: y  reason: collision with root package name */
    public int f7280y;

    /* renamed from: z  reason: collision with root package name */
    public int f7281z;

    static {
        C0507f fVar = new C0507f(0);
        fVar.f7272D = true;
        E = fVar;
    }

    public C0507f() {
        this(8);
    }

    public final int a(Object obj) {
        b();
        while (true) {
            int i6 = i(obj);
            int i7 = this.f7277v * 2;
            int length = this.f7276u.length / 2;
            if (i7 > length) {
                i7 = length;
            }
            int i8 = 0;
            while (true) {
                int[] iArr = this.f7276u;
                int i9 = iArr[i6];
                if (i9 <= 0) {
                    int i10 = this.f7278w;
                    Object[] objArr = this.f7273r;
                    if (i10 >= objArr.length) {
                        f(1);
                    } else {
                        int i11 = i10 + 1;
                        this.f7278w = i11;
                        objArr[i10] = obj;
                        this.f7275t[i10] = i6;
                        iArr[i6] = i11;
                        this.f7281z++;
                        this.f7280y++;
                        if (i8 > this.f7277v) {
                            this.f7277v = i8;
                        }
                        return i10;
                    }
                } else if (h.a(this.f7273r[i9 - 1], obj)) {
                    return -i9;
                } else {
                    i8++;
                    if (i8 > i7) {
                        j(this.f7276u.length * 2);
                        break;
                    }
                    int i12 = i6 - 1;
                    if (i6 == 0) {
                        i6 = this.f7276u.length - 1;
                    } else {
                        i6 = i12;
                    }
                }
            }
        }
    }

    public final void b() {
        if (this.f7272D) {
            throw new UnsupportedOperationException();
        }
    }

    public final void c(boolean z3) {
        int i6;
        Object[] objArr = this.f7274s;
        int i7 = 0;
        int i8 = 0;
        while (true) {
            i6 = this.f7278w;
            if (i7 >= i6) {
                break;
            }
            int[] iArr = this.f7275t;
            int i9 = iArr[i7];
            if (i9 >= 0) {
                Object[] objArr2 = this.f7273r;
                objArr2[i8] = objArr2[i7];
                if (objArr != null) {
                    objArr[i8] = objArr[i7];
                }
                if (z3) {
                    iArr[i8] = i9;
                    this.f7276u[i9] = i8 + 1;
                }
                i8++;
            }
            i7++;
        }
        C2051g2.r(this.f7273r, i8, i6);
        if (objArr != null) {
            C2051g2.r(objArr, i8, this.f7278w);
        }
        this.f7278w = i8;
    }

    public final void clear() {
        b();
        int i6 = this.f7278w - 1;
        if (i6 >= 0) {
            int i7 = 0;
            while (true) {
                int[] iArr = this.f7275t;
                int i8 = iArr[i7];
                if (i8 >= 0) {
                    this.f7276u[i8] = 0;
                    iArr[i7] = -1;
                }
                if (i7 == i6) {
                    break;
                }
                i7++;
            }
        }
        C2051g2.r(this.f7273r, 0, this.f7278w);
        Object[] objArr = this.f7274s;
        if (objArr != null) {
            C2051g2.r(objArr, 0, this.f7278w);
        }
        this.f7281z = 0;
        this.f7278w = 0;
        this.f7280y++;
    }

    public final boolean containsKey(Object obj) {
        if (g(obj) >= 0) {
            return true;
        }
        return false;
    }

    public final boolean containsValue(Object obj) {
        if (h(obj) >= 0) {
            return true;
        }
        return false;
    }

    public final boolean d(Collection collection) {
        h.e("m", collection);
        for (Object next : collection) {
            if (next != null) {
                try {
                    if (!e((Map.Entry) next)) {
                    }
                } catch (ClassCastException unused) {
                }
            }
            return false;
        }
        return true;
    }

    public final boolean e(Map.Entry entry) {
        h.e("entry", entry);
        int g6 = g(entry.getKey());
        if (g6 < 0) {
            return false;
        }
        Object[] objArr = this.f7274s;
        h.b(objArr);
        return h.a(objArr[g6], entry.getValue());
    }

    public final Set entrySet() {
        C0508g gVar = this.f7271C;
        if (gVar != null) {
            return gVar;
        }
        C0508g gVar2 = new C0508g(this, 0);
        this.f7271C = gVar2;
        return gVar2;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof Map)) {
            return false;
        }
        Map map = (Map) obj;
        if (this.f7281z != map.size() || !d(map.entrySet())) {
            return false;
        }
        return true;
    }

    public final void f(int i6) {
        Object[] objArr;
        Object[] objArr2 = this.f7273r;
        int length = objArr2.length;
        int i7 = this.f7278w;
        int i8 = length - i7;
        int i9 = i7 - this.f7281z;
        int i10 = 1;
        if (i8 >= i6 || i8 + i9 < i6 || i9 < objArr2.length / 4) {
            int i11 = i7 + i6;
            if (i11 < 0) {
                throw new OutOfMemoryError();
            } else if (i11 > objArr2.length) {
                int length2 = objArr2.length;
                int i12 = length2 + (length2 >> 1);
                if (i12 - i11 < 0) {
                    i12 = i11;
                }
                if (i12 - 2147483639 > 0) {
                    if (i11 > 2147483639) {
                        i12 = Integer.MAX_VALUE;
                    } else {
                        i12 = 2147483639;
                    }
                }
                Object[] copyOf = Arrays.copyOf(objArr2, i12);
                h.d("copyOf(...)", copyOf);
                this.f7273r = copyOf;
                Object[] objArr3 = this.f7274s;
                if (objArr3 != null) {
                    objArr = Arrays.copyOf(objArr3, i12);
                    h.d("copyOf(...)", objArr);
                } else {
                    objArr = null;
                }
                this.f7274s = objArr;
                int[] copyOf2 = Arrays.copyOf(this.f7275t, i12);
                h.d("copyOf(...)", copyOf2);
                this.f7275t = copyOf2;
                if (i12 >= 1) {
                    i10 = i12;
                }
                int highestOneBit = Integer.highestOneBit(i10 * 3);
                if (highestOneBit > this.f7276u.length) {
                    j(highestOneBit);
                }
            }
        } else {
            c(true);
        }
    }

    public final int g(Object obj) {
        int i6 = i(obj);
        int i7 = this.f7277v;
        while (true) {
            int i8 = this.f7276u[i6];
            if (i8 == 0) {
                return -1;
            }
            if (i8 > 0) {
                int i9 = i8 - 1;
                if (h.a(this.f7273r[i9], obj)) {
                    return i9;
                }
            }
            i7--;
            if (i7 < 0) {
                return -1;
            }
            int i10 = i6 - 1;
            if (i6 == 0) {
                i6 = this.f7276u.length - 1;
            } else {
                i6 = i10;
            }
        }
    }

    public final Object get(Object obj) {
        int g6 = g(obj);
        if (g6 < 0) {
            return null;
        }
        Object[] objArr = this.f7274s;
        h.b(objArr);
        return objArr[g6];
    }

    public final int h(Object obj) {
        int i6 = this.f7278w;
        while (true) {
            i6--;
            if (i6 < 0) {
                return -1;
            }
            if (this.f7275t[i6] >= 0) {
                Object[] objArr = this.f7274s;
                h.b(objArr);
                if (h.a(objArr[i6], obj)) {
                    return i6;
                }
            }
        }
    }

    public final int hashCode() {
        int i6;
        int i7;
        C0505d dVar = new C0505d(this, 0);
        int i8 = 0;
        while (dVar.hasNext()) {
            int i9 = dVar.f3342r;
            C0507f fVar = (C0507f) dVar.f3345u;
            if (i9 < fVar.f7278w) {
                dVar.f3342r = i9 + 1;
                dVar.f3343s = i9;
                Object obj = fVar.f7273r[i9];
                if (obj != null) {
                    i6 = obj.hashCode();
                } else {
                    i6 = 0;
                }
                Object[] objArr = fVar.f7274s;
                h.b(objArr);
                Object obj2 = objArr[dVar.f3343s];
                if (obj2 != null) {
                    i7 = obj2.hashCode();
                } else {
                    i7 = 0;
                }
                dVar.e();
                i8 += i6 ^ i7;
            } else {
                throw new NoSuchElementException();
            }
        }
        return i8;
    }

    public final int i(Object obj) {
        int i6;
        if (obj != null) {
            i6 = obj.hashCode();
        } else {
            i6 = 0;
        }
        return (i6 * -1640531527) >>> this.f7279x;
    }

    public final boolean isEmpty() {
        if (this.f7281z == 0) {
            return true;
        }
        return false;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:9:0x0032, code lost:
        r3[r0] = r6;
        r5.f7275t[r2] = r0;
        r2 = r6;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void j(int r6) {
        /*
            r5 = this;
            int r0 = r5.f7280y
            int r0 = r0 + 1
            r5.f7280y = r0
            int r0 = r5.f7278w
            int r1 = r5.f7281z
            r2 = 0
            if (r0 <= r1) goto L_0x0010
            r5.c(r2)
        L_0x0010:
            int[] r0 = new int[r6]
            r5.f7276u = r0
            int r6 = java.lang.Integer.numberOfLeadingZeros(r6)
            int r6 = r6 + 1
            r5.f7279x = r6
        L_0x001c:
            int r6 = r5.f7278w
            if (r2 >= r6) goto L_0x0050
            int r6 = r2 + 1
            java.lang.Object[] r0 = r5.f7273r
            r0 = r0[r2]
            int r0 = r5.i(r0)
            int r1 = r5.f7277v
        L_0x002c:
            int[] r3 = r5.f7276u
            r4 = r3[r0]
            if (r4 != 0) goto L_0x003a
            r3[r0] = r6
            int[] r1 = r5.f7275t
            r1[r2] = r0
            r2 = r6
            goto L_0x001c
        L_0x003a:
            int r1 = r1 + -1
            if (r1 < 0) goto L_0x0048
            int r4 = r0 + -1
            if (r0 != 0) goto L_0x0046
            int r0 = r3.length
            int r0 = r0 + -1
            goto L_0x002c
        L_0x0046:
            r0 = r4
            goto L_0x002c
        L_0x0048:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r0 = "This cannot happen with fixed magic multiplier and grow-only hash array. Have object hashCodes changed?"
            r6.<init>(r0)
            throw r6
        L_0x0050:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: a5.C0507f.j(int):void");
    }

    /* JADX WARNING: Removed duplicated region for block: B:28:0x0068 A[SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void k(int r12) {
        /*
            r11 = this;
            java.lang.Object[] r0 = r11.f7273r
            java.lang.String r1 = "<this>"
            n5.h.e(r1, r0)
            r1 = 0
            r0[r12] = r1
            java.lang.Object[] r0 = r11.f7274s
            if (r0 == 0) goto L_0x0010
            r0[r12] = r1
        L_0x0010:
            int[] r0 = r11.f7275t
            r0 = r0[r12]
            int r1 = r11.f7277v
            int r1 = r1 * 2
            int[] r2 = r11.f7276u
            int r2 = r2.length
            int r2 = r2 / 2
            if (r1 <= r2) goto L_0x0020
            r1 = r2
        L_0x0020:
            r2 = 0
            r3 = r1
            r4 = r2
            r1 = r0
        L_0x0024:
            int r5 = r0 + -1
            if (r0 != 0) goto L_0x002e
            int[] r0 = r11.f7276u
            int r0 = r0.length
            int r0 = r0 + -1
            goto L_0x002f
        L_0x002e:
            r0 = r5
        L_0x002f:
            int r4 = r4 + 1
            int r5 = r11.f7277v
            r6 = -1
            if (r4 <= r5) goto L_0x003b
            int[] r0 = r11.f7276u
            r0[r1] = r2
            goto L_0x006c
        L_0x003b:
            int[] r5 = r11.f7276u
            r7 = r5[r0]
            if (r7 != 0) goto L_0x0044
            r5[r1] = r2
            goto L_0x006c
        L_0x0044:
            if (r7 >= 0) goto L_0x004b
            r5[r1] = r6
        L_0x0048:
            r1 = r0
            r4 = r2
            goto L_0x0065
        L_0x004b:
            java.lang.Object[] r5 = r11.f7273r
            int r8 = r7 + -1
            r5 = r5[r8]
            int r5 = r11.i(r5)
            int r5 = r5 - r0
            int[] r9 = r11.f7276u
            int r10 = r9.length
            int r10 = r10 + -1
            r5 = r5 & r10
            if (r5 < r4) goto L_0x0065
            r9[r1] = r7
            int[] r4 = r11.f7275t
            r4[r8] = r1
            goto L_0x0048
        L_0x0065:
            int r3 = r3 + r6
            if (r3 >= 0) goto L_0x0024
            int[] r0 = r11.f7276u
            r0[r1] = r6
        L_0x006c:
            int[] r0 = r11.f7275t
            r0[r12] = r6
            int r12 = r11.f7281z
            int r12 = r12 + r6
            r11.f7281z = r12
            int r12 = r11.f7280y
            int r12 = r12 + 1
            r11.f7280y = r12
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: a5.C0507f.k(int):void");
    }

    public final Set keySet() {
        C0508g gVar = this.f7269A;
        if (gVar != null) {
            return gVar;
        }
        C0508g gVar2 = new C0508g(this, 1);
        this.f7269A = gVar2;
        return gVar2;
    }

    public final Object put(Object obj, Object obj2) {
        b();
        int a6 = a(obj);
        Object[] objArr = this.f7274s;
        if (objArr == null) {
            int length = this.f7273r.length;
            if (length >= 0) {
                objArr = new Object[length];
                this.f7274s = objArr;
            } else {
                throw new IllegalArgumentException("capacity must be non-negative.");
            }
        }
        if (a6 < 0) {
            int i6 = (-a6) - 1;
            Object obj3 = objArr[i6];
            objArr[i6] = obj2;
            return obj3;
        }
        objArr[a6] = obj2;
        return null;
    }

    public final void putAll(Map map) {
        h.e("from", map);
        b();
        Set<Map.Entry> entrySet = map.entrySet();
        if (!entrySet.isEmpty()) {
            f(entrySet.size());
            for (Map.Entry entry : entrySet) {
                int a6 = a(entry.getKey());
                Object[] objArr = this.f7274s;
                if (objArr == null) {
                    int length = this.f7273r.length;
                    if (length >= 0) {
                        objArr = new Object[length];
                        this.f7274s = objArr;
                    } else {
                        throw new IllegalArgumentException("capacity must be non-negative.");
                    }
                }
                if (a6 >= 0) {
                    objArr[a6] = entry.getValue();
                } else {
                    int i6 = (-a6) - 1;
                    if (!h.a(entry.getValue(), objArr[i6])) {
                        objArr[i6] = entry.getValue();
                    }
                }
            }
        }
    }

    public final Object remove(Object obj) {
        b();
        int g6 = g(obj);
        if (g6 < 0) {
            return null;
        }
        Object[] objArr = this.f7274s;
        h.b(objArr);
        Object obj2 = objArr[g6];
        k(g6);
        return obj2;
    }

    public final int size() {
        return this.f7281z;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder((this.f7281z * 3) + 2);
        sb.append("{");
        C0505d dVar = new C0505d(this, 0);
        int i6 = 0;
        while (dVar.hasNext()) {
            if (i6 > 0) {
                sb.append(", ");
            }
            int i7 = dVar.f3342r;
            C0507f fVar = (C0507f) dVar.f3345u;
            if (i7 < fVar.f7278w) {
                dVar.f3342r = i7 + 1;
                dVar.f3343s = i7;
                Object obj = fVar.f7273r[i7];
                if (obj == fVar) {
                    sb.append("(this Map)");
                } else {
                    sb.append(obj);
                }
                sb.append('=');
                Object[] objArr = fVar.f7274s;
                h.b(objArr);
                Object obj2 = objArr[dVar.f3343s];
                if (obj2 == fVar) {
                    sb.append("(this Map)");
                } else {
                    sb.append(obj2);
                }
                dVar.e();
                i6++;
            } else {
                throw new NoSuchElementException();
            }
        }
        sb.append("}");
        String sb2 = sb.toString();
        h.d("toString(...)", sb2);
        return sb2;
    }

    public final Collection values() {
        C0509h hVar = this.f7270B;
        if (hVar != null) {
            return hVar;
        }
        C0509h hVar2 = new C0509h(this);
        this.f7270B = hVar2;
        return hVar2;
    }

    public C0507f(int i6) {
        if (i6 >= 0) {
            Object[] objArr = new Object[i6];
            int[] iArr = new int[i6];
            int highestOneBit = Integer.highestOneBit((i6 < 1 ? 1 : i6) * 3);
            this.f7273r = objArr;
            this.f7274s = null;
            this.f7275t = iArr;
            this.f7276u = new int[highestOneBit];
            this.f7277v = 2;
            this.f7278w = 0;
            this.f7279x = Integer.numberOfLeadingZeros(highestOneBit) + 1;
            return;
        }
        throw new IllegalArgumentException("capacity must be non-negative.");
    }
}
