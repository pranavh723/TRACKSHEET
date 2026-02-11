package com.google.android.gms.internal.ads;

import androidx.datastore.preferences.protobuf.C0520j;
import java.nio.ByteBuffer;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.NoSuchElementException;

/* renamed from: com.google.android.gms.internal.ads.dC  reason: case insensitive filesystem */
public final class C1022dC extends C1283jB {

    /* renamed from: y  reason: collision with root package name */
    public static final int[] f13857y = {1, 1, 2, 3, 5, 8, 13, 21, 34, 55, 89, 144, 233, 377, 610, 987, 1597, 2584, 4181, 6765, 10946, 17711, 28657, 46368, 75025, 121393, 196418, 317811, 514229, 832040, 1346269, 2178309, 3524578, 5702887, 9227465, 14930352, 24157817, 39088169, 63245986, 102334155, 165580141, 267914296, 433494437, 701408733, 1134903170, 1836311903, Integer.MAX_VALUE};

    /* renamed from: t  reason: collision with root package name */
    public final int f13858t;

    /* renamed from: u  reason: collision with root package name */
    public final C1283jB f13859u;

    /* renamed from: v  reason: collision with root package name */
    public final C1283jB f13860v;

    /* renamed from: w  reason: collision with root package name */
    public final int f13861w;

    /* renamed from: x  reason: collision with root package name */
    public final int f13862x;

    public C1022dC(C1283jB jBVar, C1283jB jBVar2) {
        this.f13859u = jBVar;
        this.f13860v = jBVar2;
        int h6 = jBVar.h();
        this.f13861w = h6;
        this.f13858t = jBVar2.h() + h6;
        this.f13862x = Math.max(jBVar.k(), jBVar2.k()) + 1;
    }

    public static int y(int i6) {
        int[] iArr = f13857y;
        if (i6 >= 47) {
            return Integer.MAX_VALUE;
        }
        return iArr[i6];
    }

    public final byte c(int i6) {
        C1283jB.x(i6, this.f13858t);
        return f(i6);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:3:0x0009, code lost:
        r13 = (com.google.android.gms.internal.ads.C1283jB) r13;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean equals(java.lang.Object r13) {
        /*
            r12 = this;
            if (r13 != r12) goto L_0x0003
            goto L_0x0057
        L_0x0003:
            boolean r0 = r13 instanceof com.google.android.gms.internal.ads.C1283jB
            r1 = 0
            if (r0 != 0) goto L_0x0009
            goto L_0x0051
        L_0x0009:
            com.google.android.gms.internal.ads.jB r13 = (com.google.android.gms.internal.ads.C1283jB) r13
            int r0 = r13.h()
            int r2 = r12.f13858t
            if (r2 == r0) goto L_0x0014
            goto L_0x0051
        L_0x0014:
            if (r2 != 0) goto L_0x0017
            goto L_0x0057
        L_0x0017:
            int r0 = r12.f14672r
            int r3 = r13.f14672r
            if (r0 == 0) goto L_0x0021
            if (r3 == 0) goto L_0x0021
            if (r0 != r3) goto L_0x0051
        L_0x0021:
            com.google.android.gms.internal.ads.cC r0 = new com.google.android.gms.internal.ads.cC
            r0.<init>(r12)
            com.google.android.gms.internal.ads.hB r3 = r0.next()
            com.google.android.gms.internal.ads.cC r4 = new com.google.android.gms.internal.ads.cC
            r4.<init>(r13)
            com.google.android.gms.internal.ads.hB r13 = r4.next()
            r5 = r1
            r6 = r5
            r7 = r6
        L_0x0036:
            int r8 = r3.h()
            int r8 = r8 - r5
            int r9 = r13.h()
            int r9 = r9 - r6
            int r10 = java.lang.Math.min(r8, r9)
            if (r5 != 0) goto L_0x004b
            boolean r11 = r3.z(r13, r6, r10)
            goto L_0x004f
        L_0x004b:
            boolean r11 = r13.z(r3, r5, r10)
        L_0x004f:
            if (r11 != 0) goto L_0x0052
        L_0x0051:
            return r1
        L_0x0052:
            int r7 = r7 + r10
            if (r7 < r2) goto L_0x005f
            if (r7 != r2) goto L_0x0059
        L_0x0057:
            r13 = 1
            return r13
        L_0x0059:
            java.lang.IllegalStateException r13 = new java.lang.IllegalStateException
            r13.<init>()
            throw r13
        L_0x005f:
            if (r10 != r8) goto L_0x0067
            com.google.android.gms.internal.ads.hB r3 = r0.next()
            r5 = r1
            goto L_0x0068
        L_0x0067:
            int r5 = r5 + r10
        L_0x0068:
            if (r10 != r9) goto L_0x0070
            com.google.android.gms.internal.ads.hB r13 = r4.next()
            r6 = r1
            goto L_0x0036
        L_0x0070:
            int r6 = r6 + r10
            goto L_0x0036
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.C1022dC.equals(java.lang.Object):boolean");
    }

    public final byte f(int i6) {
        int i7 = this.f13861w;
        if (i6 < i7) {
            return this.f13859u.f(i6);
        }
        return this.f13860v.f(i6 - i7);
    }

    public final int h() {
        return this.f13858t;
    }

    public final /* synthetic */ Iterator iterator() {
        return new C0933bC(this);
    }

    public final void j(int i6, int i7, int i8, byte[] bArr) {
        int i9 = i6 + i8;
        C1283jB jBVar = this.f13859u;
        int i10 = this.f13861w;
        if (i9 <= i10) {
            jBVar.j(i6, i7, i8, bArr);
            return;
        }
        C1283jB jBVar2 = this.f13860v;
        if (i6 >= i10) {
            jBVar2.j(i6 - i10, i7, i8, bArr);
            return;
        }
        int i11 = i10 - i6;
        jBVar.j(i6, i7, i11, bArr);
        jBVar2.j(0, i7 + i11, i8 - i11, bArr);
    }

    public final int k() {
        return this.f13862x;
    }

    public final boolean l() {
        if (this.f13858t >= y(this.f13862x)) {
            return true;
        }
        return false;
    }

    public final int n(int i6, int i7, int i8) {
        int i9 = i7 + i8;
        C1283jB jBVar = this.f13859u;
        int i10 = this.f13861w;
        if (i9 <= i10) {
            return jBVar.n(i6, i7, i8);
        }
        C1283jB jBVar2 = this.f13860v;
        if (i7 >= i10) {
            return jBVar2.n(i6, i7 - i10, i8);
        }
        int i11 = i10 - i7;
        return jBVar2.n(jBVar.n(i6, i7, i11), 0, i8 - i11);
    }

    public final C1283jB p(int i6, int i7) {
        int i8 = this.f13858t;
        int s6 = C1283jB.s(i6, i7, i8);
        if (s6 == 0) {
            return C1283jB.f14671s;
        }
        if (s6 == i8) {
            return this;
        }
        C1283jB jBVar = this.f13859u;
        int i9 = this.f13861w;
        if (i7 <= i9) {
            return jBVar.p(i6, i7);
        }
        C1283jB jBVar2 = this.f13860v;
        if (i6 < i9) {
            return new C1022dC(jBVar.p(i6, jBVar.h()), jBVar2.p(0, i7 - i9));
        }
        return jBVar2.p(i6 - i9, i7 - i9);
    }

    public final C0520j q() {
        boolean z3;
        C1197hB hBVar;
        ArrayList arrayList = new ArrayList();
        ArrayDeque arrayDeque = new ArrayDeque(this.f13862x);
        arrayDeque.push(this);
        C1283jB jBVar = this.f13859u;
        while (jBVar instanceof C1022dC) {
            C1022dC dCVar = (C1022dC) jBVar;
            arrayDeque.push(dCVar);
            jBVar = dCVar.f13859u;
        }
        C1197hB hBVar2 = (C1197hB) jBVar;
        while (true) {
            if (hBVar2 != null) {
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
                    return new C1415mB(i6, arrayList);
                }
                JB jb = new JB(0);
                jb.f10418s = arrayList.iterator();
                jb.f10420u = 0;
                Iterator it2 = arrayList.iterator();
                while (it2.hasNext()) {
                    ByteBuffer byteBuffer2 = (ByteBuffer) it2.next();
                    jb.f10420u++;
                }
                jb.f10421v = -1;
                if (!jb.p()) {
                    jb.f10419t = GB.f9724c;
                    jb.f10421v = 0;
                    jb.f10422w = 0;
                    jb.f10416A = 0;
                }
                return new C1459nB(jb);
            } else if (hBVar2 != null) {
                while (true) {
                    if (!arrayDeque.isEmpty()) {
                        C1283jB jBVar2 = ((C1022dC) arrayDeque.pop()).f13860v;
                        while (jBVar2 instanceof C1022dC) {
                            C1022dC dCVar2 = (C1022dC) jBVar2;
                            arrayDeque.push(dCVar2);
                            jBVar2 = dCVar2.f13859u;
                        }
                        hBVar = (C1197hB) jBVar2;
                        if (hBVar.h() != 0) {
                            break;
                        }
                    } else {
                        hBVar = null;
                        break;
                    }
                }
                arrayList.add(ByteBuffer.wrap(hBVar2.f14392t, hBVar2.y(), hBVar2.h()).asReadOnlyBuffer());
                hBVar2 = hBVar;
            } else {
                throw new NoSuchElementException();
            }
        }
    }

    public final void r(C1591qB qBVar) {
        this.f13859u.r(qBVar);
        this.f13860v.r(qBVar);
    }

    public final C1618qv t() {
        return new C0933bC(this);
    }
}
