package com.google.protobuf;

import B5.b;
import com.google.android.gms.internal.ads.JB;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.NoSuchElementException;

/* renamed from: com.google.protobuf.q0  reason: case insensitive filesystem */
public final class C2212q0 extends C2201l {

    /* renamed from: z  reason: collision with root package name */
    public static final int[] f19106z = {1, 1, 2, 3, 5, 8, 13, 21, 34, 55, 89, 144, 233, 377, 610, 987, 1597, 2584, 4181, 6765, 10946, 17711, 28657, 46368, 75025, 121393, 196418, 317811, 514229, 832040, 1346269, 2178309, 3524578, 5702887, 9227465, 14930352, 24157817, 39088169, 63245986, 102334155, 165580141, 267914296, 433494437, 701408733, 1134903170, 1836311903, Integer.MAX_VALUE};

    /* renamed from: u  reason: collision with root package name */
    public final int f19107u;

    /* renamed from: v  reason: collision with root package name */
    public final C2201l f19108v;

    /* renamed from: w  reason: collision with root package name */
    public final C2201l f19109w;

    /* renamed from: x  reason: collision with root package name */
    public final int f19110x;

    /* renamed from: y  reason: collision with root package name */
    public final int f19111y;

    public C2212q0(C2201l lVar, C2201l lVar2) {
        this.f19108v = lVar;
        this.f19109w = lVar2;
        int size = lVar.size();
        this.f19110x = size;
        this.f19107u = lVar2.size() + size;
        this.f19111y = Math.max(lVar.l(), lVar2.l()) + 1;
    }

    public static int z(int i6) {
        if (i6 >= 47) {
            return Integer.MAX_VALUE;
        }
        return f19106z[i6];
    }

    public final ByteBuffer b() {
        return ByteBuffer.wrap(v()).asReadOnlyBuffer();
    }

    /* JADX WARNING: Code restructure failed: missing block: B:3:0x0009, code lost:
        r13 = (com.google.protobuf.C2201l) r13;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean equals(java.lang.Object r13) {
        /*
            r12 = this;
            if (r13 != r12) goto L_0x0003
            goto L_0x0058
        L_0x0003:
            boolean r0 = r13 instanceof com.google.protobuf.C2201l
            r1 = 0
            if (r0 != 0) goto L_0x0009
            goto L_0x0052
        L_0x0009:
            com.google.protobuf.l r13 = (com.google.protobuf.C2201l) r13
            int r0 = r13.size()
            int r2 = r12.f19107u
            if (r2 == r0) goto L_0x0014
            goto L_0x0052
        L_0x0014:
            if (r2 != 0) goto L_0x0017
            goto L_0x0058
        L_0x0017:
            int r0 = r12.f19061r
            int r3 = r13.f19061r
            if (r0 == 0) goto L_0x0022
            if (r3 == 0) goto L_0x0022
            if (r0 == r3) goto L_0x0022
            goto L_0x0052
        L_0x0022:
            N3.d0 r0 = new N3.d0
            r0.<init>(r12)
            com.google.protobuf.k r3 = r0.a()
            N3.d0 r4 = new N3.d0
            r4.<init>(r13)
            com.google.protobuf.k r13 = r4.a()
            r5 = r1
            r6 = r5
            r7 = r6
        L_0x0037:
            int r8 = r3.size()
            int r8 = r8 - r5
            int r9 = r13.size()
            int r9 = r9 - r6
            int r10 = java.lang.Math.min(r8, r9)
            if (r5 != 0) goto L_0x004c
            boolean r11 = r3.z(r13, r6, r10)
            goto L_0x0050
        L_0x004c:
            boolean r11 = r13.z(r3, r5, r10)
        L_0x0050:
            if (r11 != 0) goto L_0x0053
        L_0x0052:
            return r1
        L_0x0053:
            int r7 = r7 + r10
            if (r7 < r2) goto L_0x0060
            if (r7 != r2) goto L_0x005a
        L_0x0058:
            r13 = 1
            return r13
        L_0x005a:
            java.lang.IllegalStateException r13 = new java.lang.IllegalStateException
            r13.<init>()
            throw r13
        L_0x0060:
            if (r10 != r8) goto L_0x0068
            com.google.protobuf.k r3 = r0.a()
            r5 = r1
            goto L_0x0069
        L_0x0068:
            int r5 = r5 + r10
        L_0x0069:
            if (r10 != r9) goto L_0x0071
            com.google.protobuf.k r13 = r4.a()
            r6 = r1
            goto L_0x0037
        L_0x0071:
            int r6 = r6 + r10
            goto L_0x0037
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.protobuf.C2212q0.equals(java.lang.Object):boolean");
    }

    public final byte f(int i6) {
        C2201l.g(i6, this.f19107u);
        return n(i6);
    }

    public final Iterator iterator() {
        return new C2210p0(this);
    }

    public final void k(int i6, int i7, int i8, byte[] bArr) {
        int i9 = i6 + i8;
        C2201l lVar = this.f19108v;
        int i10 = this.f19110x;
        if (i9 <= i10) {
            lVar.k(i6, i7, i8, bArr);
            return;
        }
        C2201l lVar2 = this.f19109w;
        if (i6 >= i10) {
            lVar2.k(i6 - i10, i7, i8, bArr);
            return;
        }
        int i11 = i10 - i6;
        lVar.k(i6, i7, i11, bArr);
        lVar2.k(0, i7 + i11, i8 - i11, bArr);
    }

    public final int l() {
        return this.f19111y;
    }

    public final byte n(int i6) {
        int i7 = this.f19110x;
        if (i6 < i7) {
            return this.f19108v.n(i6);
        }
        return this.f19109w.n(i6 - i7);
    }

    public final boolean p() {
        if (this.f19107u >= z(this.f19111y)) {
            return true;
        }
        return false;
    }

    public final boolean q() {
        int t4 = this.f19108v.t(0, 0, this.f19110x);
        C2201l lVar = this.f19109w;
        if (lVar.t(t4, 0, lVar.size()) == 0) {
            return true;
        }
        return false;
    }

    public final b r() {
        boolean z3;
        C2199k kVar;
        ArrayList arrayList = new ArrayList();
        ArrayDeque arrayDeque = new ArrayDeque(this.f19111y);
        arrayDeque.push(this);
        C2201l lVar = this.f19108v;
        while (lVar instanceof C2212q0) {
            C2212q0 q0Var = (C2212q0) lVar;
            arrayDeque.push(q0Var);
            lVar = q0Var.f19108v;
        }
        C2199k kVar2 = (C2199k) lVar;
        while (true) {
            if (kVar2 != null) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (!z3) {
                Iterator it = arrayList.iterator();
                boolean z6 = false;
                int i6 = 0;
                while (it.hasNext()) {
                    ByteBuffer byteBuffer = (ByteBuffer) it.next();
                    i6 += byteBuffer.remaining();
                    if (byteBuffer.hasArray()) {
                        z6 |= true;
                    } else if (byteBuffer.isDirect()) {
                        z6 |= true;
                    } else {
                        z6 |= true;
                    }
                }
                if (z6) {
                    return new C2205n(i6, arrayList);
                }
                JB jb = new JB(1);
                jb.f10418s = arrayList.iterator();
                jb.f10420u = 0;
                Iterator it2 = arrayList.iterator();
                while (it2.hasNext()) {
                    ByteBuffer byteBuffer2 = (ByteBuffer) it2.next();
                    jb.f10420u++;
                }
                jb.f10421v = -1;
                if (!jb.a()) {
                    jb.f10419t = L.f18978c;
                    jb.f10421v = 0;
                    jb.f10422w = 0;
                    jb.f10416A = 0;
                }
                return new C2207o(jb);
            } else if (kVar2 != null) {
                while (true) {
                    if (!arrayDeque.isEmpty()) {
                        C2201l lVar2 = ((C2212q0) arrayDeque.pop()).f19109w;
                        while (lVar2 instanceof C2212q0) {
                            C2212q0 q0Var2 = (C2212q0) lVar2;
                            arrayDeque.push(q0Var2);
                            lVar2 = q0Var2.f19108v;
                        }
                        kVar = (C2199k) lVar2;
                        if (!kVar.isEmpty()) {
                            break;
                        }
                    } else {
                        kVar = null;
                        break;
                    }
                }
                arrayList.add(kVar2.b());
                kVar2 = kVar;
            } else {
                throw new NoSuchElementException();
            }
        }
    }

    public final int s(int i6, int i7, int i8) {
        int i9 = i7 + i8;
        C2201l lVar = this.f19108v;
        int i10 = this.f19110x;
        if (i9 <= i10) {
            return lVar.s(i6, i7, i8);
        }
        C2201l lVar2 = this.f19109w;
        if (i7 >= i10) {
            return lVar2.s(i6, i7 - i10, i8);
        }
        int i11 = i10 - i7;
        return lVar2.s(lVar.s(i6, i7, i11), 0, i8 - i11);
    }

    public final int size() {
        return this.f19107u;
    }

    public final int t(int i6, int i7, int i8) {
        int i9 = i7 + i8;
        C2201l lVar = this.f19108v;
        int i10 = this.f19110x;
        if (i9 <= i10) {
            return lVar.t(i6, i7, i8);
        }
        C2201l lVar2 = this.f19109w;
        if (i7 >= i10) {
            return lVar2.t(i6, i7 - i10, i8);
        }
        int i11 = i10 - i7;
        return lVar2.t(lVar.t(i6, i7, i11), 0, i8 - i11);
    }

    public final C2201l u(int i6, int i7) {
        int i8 = this.f19107u;
        int h6 = C2201l.h(i6, i7, i8);
        if (h6 == 0) {
            return C2201l.f19059s;
        }
        if (h6 == i8) {
            return this;
        }
        C2201l lVar = this.f19108v;
        int i9 = this.f19110x;
        if (i7 <= i9) {
            return lVar.u(i6, i7);
        }
        C2201l lVar2 = this.f19109w;
        if (i6 >= i9) {
            return lVar2.u(i6 - i9, i7 - i9);
        }
        return new C2212q0(lVar.u(i6, lVar.size()), lVar2.u(0, i7 - i9));
    }

    public final String x(Charset charset) {
        return new String(v(), charset);
    }

    public final void y(r rVar) {
        this.f19108v.y(rVar);
        this.f19109w.y(rVar);
    }
}
