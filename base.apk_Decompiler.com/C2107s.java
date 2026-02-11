package com.google.android.gms.internal.measurement;

import A.d;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import x3.u0;

/* renamed from: com.google.android.gms.internal.measurement.s  reason: case insensitive filesystem */
public final class C2107s {

    /* renamed from: a  reason: collision with root package name */
    public final ArrayList f18524a = new ArrayList();

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ int f18525b;

    public C2107s(int i6) {
        this.f18525b = i6;
    }

    public static C2078m c(D0 d02, ArrayList arrayList) {
        C2127w wVar = C2127w.ADD;
        u0.G("FN", 2, arrayList);
        C2083n c2 = ((C2112t) d02.f18113s).c(d02, (C2083n) arrayList.get(0));
        C2083n c6 = ((C2112t) d02.f18113s).c(d02, (C2083n) arrayList.get(1));
        if (c6 instanceof C2033d) {
            List p6 = ((C2033d) c6).p();
            List arrayList2 = new ArrayList();
            if (arrayList.size() > 2) {
                arrayList2 = arrayList.subList(2, arrayList.size());
            }
            return new C2078m(c2.j(), (ArrayList) p6, arrayList2, d02);
        }
        throw new IllegalArgumentException(d.j("FN requires an ArrayValue of parameter names found ", c6.getClass().getCanonicalName()));
    }

    public static boolean d(C2083n nVar, C2083n nVar2) {
        int i6;
        if (nVar instanceof C2063j) {
            nVar = new C2098q(nVar.j());
        }
        if (nVar2 instanceof C2063j) {
            nVar2 = new C2098q(nVar2.j());
        }
        if (!(nVar instanceof C2098q) || !(nVar2 instanceof C2098q)) {
            double doubleValue = nVar.h().doubleValue();
            double doubleValue2 = nVar2.h().doubleValue();
            if (Double.isNaN(doubleValue) || Double.isNaN(doubleValue2) || ((doubleValue == 0.0d && doubleValue2 == 0.0d) || ((i6 == 0 && doubleValue2 == 0.0d) || Double.compare(doubleValue, doubleValue2) >= 0))) {
                return false;
            }
            return true;
        } else if (((C2098q) nVar).f18517r.compareTo(((C2098q) nVar2).f18517r) < 0) {
            return true;
        } else {
            return false;
        }
    }

    public static C2083n e(C2122v vVar, C2083n nVar, C2083n nVar2) {
        if (nVar instanceof Iterable) {
            return g(vVar, ((Iterable) nVar).iterator(), nVar2);
        }
        throw new IllegalArgumentException("Non-iterable type in for...of loop.");
    }

    public static boolean f(C2083n nVar, C2083n nVar2) {
        if (nVar.getClass().equals(nVar2.getClass())) {
            if ((nVar instanceof r) || (nVar instanceof C2073l)) {
                return true;
            }
            if (nVar instanceof C2048g) {
                if (Double.isNaN(nVar.h().doubleValue()) || Double.isNaN(nVar2.h().doubleValue()) || nVar.h().doubleValue() != nVar2.h().doubleValue()) {
                    return false;
                }
                return true;
            } else if (nVar instanceof C2098q) {
                return nVar.j().equals(nVar2.j());
            } else {
                if (nVar instanceof C2038e) {
                    return nVar.b().equals(nVar2.b());
                }
                if (nVar == nVar2) {
                    return true;
                }
                return false;
            }
        } else if (((nVar instanceof r) || (nVar instanceof C2073l)) && ((nVar2 instanceof r) || (nVar2 instanceof C2073l))) {
            return true;
        } else {
            boolean z3 = nVar instanceof C2048g;
            if (z3 && (nVar2 instanceof C2098q)) {
                return f(nVar, new C2048g(nVar2.h()));
            }
            boolean z6 = nVar instanceof C2098q;
            if (z6 && (nVar2 instanceof C2048g)) {
                return f(new C2048g(nVar.h()), nVar2);
            }
            if (nVar instanceof C2038e) {
                return f(new C2048g(nVar.h()), nVar2);
            }
            if (nVar2 instanceof C2038e) {
                return f(nVar, new C2048g(nVar2.h()));
            }
            if ((z6 || z3) && (nVar2 instanceof C2063j)) {
                return f(nVar, new C2098q(nVar2.j()));
            }
            if (!(nVar instanceof C2063j) || (!(nVar2 instanceof C2098q) && !(nVar2 instanceof C2048g))) {
                return false;
            }
            return f(new C2098q(nVar.j()), nVar2);
        }
    }

    public static C2083n g(C2122v vVar, Iterator it, C2083n nVar) {
        D0 d02;
        if (it != null) {
            while (it.hasNext()) {
                C2083n nVar2 = (C2083n) it.next();
                switch (vVar.f18546a) {
                    case 0:
                        d02 = vVar.f18547b.i();
                        String str = vVar.f18548c;
                        d02.l(str, nVar2);
                        ((HashMap) d02.f18115u).put(str, Boolean.TRUE);
                        break;
                    case 1:
                        d02 = vVar.f18547b.i();
                        d02.l(vVar.f18548c, nVar2);
                        break;
                    default:
                        String str2 = vVar.f18548c;
                        d02 = vVar.f18547b;
                        d02.l(str2, nVar2);
                        break;
                }
                C2083n h6 = d02.h((C2033d) nVar);
                if (h6 instanceof C2043f) {
                    C2043f fVar = (C2043f) h6;
                    if ("break".equals(fVar.f18427s)) {
                        return C2083n.f18489f;
                    }
                    if ("return".equals(fVar.f18427s)) {
                        return fVar;
                    }
                }
            }
        }
        return C2083n.f18489f;
    }

    public static boolean h(C2083n nVar, C2083n nVar2) {
        if (nVar instanceof C2063j) {
            nVar = new C2098q(nVar.j());
        }
        if (nVar2 instanceof C2063j) {
            nVar2 = new C2098q(nVar2.j());
        }
        if (((!(nVar instanceof C2098q) || !(nVar2 instanceof C2098q)) && (Double.isNaN(nVar.h().doubleValue()) || Double.isNaN(nVar2.h().doubleValue()))) || d(nVar2, nVar)) {
            return false;
        }
        return true;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:294:0x0924, code lost:
        if ("return".equals(r4.f18427s) != false) goto L_0x0926;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final com.google.android.gms.internal.measurement.C2083n a(java.lang.String r13, com.google.android.gms.internal.measurement.D0 r14, java.util.ArrayList r15) {
        /*
            r12 = this;
            java.lang.String r0 = "return"
            java.lang.String r1 = "break"
            r2 = 3
            r3 = 0
            r4 = 0
            r5 = 2
            r6 = 1
            int r7 = r12.f18525b
            switch(r7) {
                case 0: goto L_0x0cd6;
                case 1: goto L_0x0c60;
                case 2: goto L_0x09f5;
                case 3: goto L_0x095e;
                case 4: goto L_0x05fb;
                case 5: goto L_0x0419;
                case 6: goto L_0x03e2;
                default: goto L_0x000e;
            }
        L_0x000e:
            com.google.android.gms.internal.measurement.w r0 = com.google.android.gms.internal.measurement.C2127w.ADD
            com.google.android.gms.internal.measurement.w r0 = x3.u0.J(r13)
            int r0 = r0.ordinal()
            if (r0 == r2) goto L_0x038b
            r1 = 14
            if (r0 == r1) goto L_0x031c
            r1 = 24
            if (r0 == r1) goto L_0x02f3
            r1 = 33
            if (r0 == r1) goto L_0x02be
            r1 = 49
            if (r0 == r1) goto L_0x02b5
            r1 = 58
            if (r0 == r1) goto L_0x0236
            r1 = 17
            if (r0 == r1) goto L_0x01f9
            r1 = 18
            if (r0 == r1) goto L_0x0191
            r1 = 35
            if (r0 == r1) goto L_0x00e9
            r1 = 36
            if (r0 == r1) goto L_0x00e9
            switch(r0) {
                case 62: goto L_0x0091;
                case 63: goto L_0x0088;
                case 64: goto L_0x0045;
                default: goto L_0x0041;
            }
        L_0x0041:
            r12.b(r13)
            throw r3
        L_0x0045:
            java.lang.String r13 = "VAR"
            x3.u0.G(r13, r6, r15)
            java.util.Iterator r13 = r15.iterator()
        L_0x004e:
            boolean r15 = r13.hasNext()
            if (r15 == 0) goto L_0x0084
            java.lang.Object r15 = r13.next()
            com.google.android.gms.internal.measurement.n r15 = (com.google.android.gms.internal.measurement.C2083n) r15
            java.lang.Object r0 = r14.f18113s
            com.google.android.gms.internal.measurement.t r0 = (com.google.android.gms.internal.measurement.C2112t) r0
            com.google.android.gms.internal.measurement.n r15 = r0.c(r14, r15)
            boolean r0 = r15 instanceof com.google.android.gms.internal.measurement.C2098q
            if (r0 == 0) goto L_0x0070
            com.google.android.gms.internal.measurement.q r15 = (com.google.android.gms.internal.measurement.C2098q) r15
            java.lang.String r15 = r15.f18517r
            com.google.android.gms.internal.measurement.r r0 = com.google.android.gms.internal.measurement.C2083n.f18489f
            r14.l(r15, r0)
            goto L_0x004e
        L_0x0070:
            java.lang.IllegalArgumentException r13 = new java.lang.IllegalArgumentException
            java.lang.Class r14 = r15.getClass()
            java.lang.String r14 = r14.getCanonicalName()
            java.lang.String r15 = "Expected string for var name. got "
            java.lang.String r14 = A.d.j(r15, r14)
            r13.<init>(r14)
            throw r13
        L_0x0084:
            com.google.android.gms.internal.measurement.r r13 = com.google.android.gms.internal.measurement.C2083n.f18489f
            goto L_0x03c1
        L_0x0088:
            java.lang.String r13 = "UNDEFINED"
            x3.u0.F(r13, r4, r15)
            com.google.android.gms.internal.measurement.r r13 = com.google.android.gms.internal.measurement.C2083n.f18489f
            goto L_0x03c1
        L_0x0091:
            java.lang.String r13 = "TYPEOF"
            x3.u0.F(r13, r6, r15)
            java.lang.Object r13 = r15.get(r4)
            com.google.android.gms.internal.measurement.n r13 = (com.google.android.gms.internal.measurement.C2083n) r13
            java.lang.Object r15 = r14.f18113s
            com.google.android.gms.internal.measurement.t r15 = (com.google.android.gms.internal.measurement.C2112t) r15
            com.google.android.gms.internal.measurement.n r13 = r15.c(r14, r13)
            boolean r14 = r13 instanceof com.google.android.gms.internal.measurement.r
            if (r14 == 0) goto L_0x00ab
            java.lang.String r13 = "undefined"
            goto L_0x00d1
        L_0x00ab:
            boolean r14 = r13 instanceof com.google.android.gms.internal.measurement.C2038e
            if (r14 == 0) goto L_0x00b2
            java.lang.String r13 = "boolean"
            goto L_0x00d1
        L_0x00b2:
            boolean r14 = r13 instanceof com.google.android.gms.internal.measurement.C2048g
            if (r14 == 0) goto L_0x00b9
            java.lang.String r13 = "number"
            goto L_0x00d1
        L_0x00b9:
            boolean r14 = r13 instanceof com.google.android.gms.internal.measurement.C2098q
            if (r14 == 0) goto L_0x00c0
            java.lang.String r13 = "string"
            goto L_0x00d1
        L_0x00c0:
            boolean r14 = r13 instanceof com.google.android.gms.internal.measurement.C2078m
            if (r14 == 0) goto L_0x00c7
            java.lang.String r13 = "function"
            goto L_0x00d1
        L_0x00c7:
            boolean r14 = r13 instanceof com.google.android.gms.internal.measurement.C2088o
            if (r14 != 0) goto L_0x00d9
            boolean r14 = r13 instanceof com.google.android.gms.internal.measurement.C2043f
            if (r14 != 0) goto L_0x00d9
            java.lang.String r13 = "object"
        L_0x00d1:
            com.google.android.gms.internal.measurement.q r14 = new com.google.android.gms.internal.measurement.q
            r14.<init>(r13)
        L_0x00d6:
            r13 = r14
            goto L_0x03c1
        L_0x00d9:
            java.lang.IllegalArgumentException r14 = new java.lang.IllegalArgumentException
            java.lang.Object[] r13 = new java.lang.Object[]{r13}
            java.lang.String r15 = "Unsupported value type %s in typeof"
            java.lang.String r13 = java.lang.String.format(r15, r13)
            r14.<init>(r13)
            throw r14
        L_0x00e9:
            java.lang.String r13 = "GET_PROPERTY"
            x3.u0.F(r13, r5, r15)
            java.lang.Object r13 = r15.get(r4)
            com.google.android.gms.internal.measurement.n r13 = (com.google.android.gms.internal.measurement.C2083n) r13
            java.lang.Object r0 = r14.f18113s
            com.google.android.gms.internal.measurement.t r0 = (com.google.android.gms.internal.measurement.C2112t) r0
            com.google.android.gms.internal.measurement.n r13 = r0.c(r14, r13)
            java.lang.Object r15 = r15.get(r6)
            com.google.android.gms.internal.measurement.n r15 = (com.google.android.gms.internal.measurement.C2083n) r15
            java.lang.Object r0 = r14.f18113s
            com.google.android.gms.internal.measurement.t r0 = (com.google.android.gms.internal.measurement.C2112t) r0
            com.google.android.gms.internal.measurement.n r14 = r0.c(r14, r15)
            boolean r15 = r13 instanceof com.google.android.gms.internal.measurement.C2033d
            if (r15 == 0) goto L_0x0124
            boolean r15 = x3.u0.I(r14)
            if (r15 == 0) goto L_0x0124
            com.google.android.gms.internal.measurement.d r13 = (com.google.android.gms.internal.measurement.C2033d) r13
            java.lang.Double r14 = r14.h()
            int r14 = r14.intValue()
            com.google.android.gms.internal.measurement.n r13 = r13.s(r14)
            goto L_0x03c1
        L_0x0124:
            boolean r15 = r13 instanceof com.google.android.gms.internal.measurement.C2063j
            if (r15 == 0) goto L_0x0134
            com.google.android.gms.internal.measurement.j r13 = (com.google.android.gms.internal.measurement.C2063j) r13
            java.lang.String r14 = r14.j()
            com.google.android.gms.internal.measurement.n r13 = r13.g(r14)
            goto L_0x03c1
        L_0x0134:
            boolean r15 = r13 instanceof com.google.android.gms.internal.measurement.C2098q
            if (r15 == 0) goto L_0x018d
            java.lang.String r15 = r14.j()
            java.lang.String r0 = "length"
            boolean r15 = r0.equals(r15)
            if (r15 == 0) goto L_0x0158
            com.google.android.gms.internal.measurement.g r14 = new com.google.android.gms.internal.measurement.g
            com.google.android.gms.internal.measurement.q r13 = (com.google.android.gms.internal.measurement.C2098q) r13
            java.lang.String r13 = r13.f18517r
            int r13 = r13.length()
            double r0 = (double) r13
            java.lang.Double r13 = java.lang.Double.valueOf(r0)
            r14.<init>(r13)
            goto L_0x00d6
        L_0x0158:
            boolean r15 = x3.u0.I(r14)
            if (r15 == 0) goto L_0x018d
            java.lang.Double r15 = r14.h()
            double r0 = r15.doubleValue()
            com.google.android.gms.internal.measurement.q r13 = (com.google.android.gms.internal.measurement.C2098q) r13
            java.lang.String r15 = r13.f18517r
            int r15 = r15.length()
            double r2 = (double) r15
            int r15 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r15 >= 0) goto L_0x018d
            com.google.android.gms.internal.measurement.q r15 = new com.google.android.gms.internal.measurement.q
            java.lang.Double r14 = r14.h()
            int r14 = r14.intValue()
            java.lang.String r13 = r13.f18517r
            char r13 = r13.charAt(r14)
            java.lang.String r13 = java.lang.String.valueOf(r13)
            r15.<init>(r13)
        L_0x018a:
            r13 = r15
            goto L_0x03c1
        L_0x018d:
            com.google.android.gms.internal.measurement.r r13 = com.google.android.gms.internal.measurement.C2083n.f18489f
            goto L_0x03c1
        L_0x0191:
            boolean r13 = r15.isEmpty()
            if (r13 == 0) goto L_0x019e
            com.google.android.gms.internal.measurement.k r13 = new com.google.android.gms.internal.measurement.k
            r13.<init>()
            goto L_0x03c1
        L_0x019e:
            int r13 = r15.size()
            int r13 = r13 % r5
            if (r13 != 0) goto L_0x01e9
            com.google.android.gms.internal.measurement.k r13 = new com.google.android.gms.internal.measurement.k
            r13.<init>()
        L_0x01aa:
            int r0 = r15.size()
            int r0 = r0 + -1
            if (r4 >= r0) goto L_0x03c1
            java.lang.Object r0 = r15.get(r4)
            com.google.android.gms.internal.measurement.n r0 = (com.google.android.gms.internal.measurement.C2083n) r0
            java.lang.Object r1 = r14.f18113s
            com.google.android.gms.internal.measurement.t r1 = (com.google.android.gms.internal.measurement.C2112t) r1
            com.google.android.gms.internal.measurement.n r0 = r1.c(r14, r0)
            int r1 = r4 + 1
            java.lang.Object r1 = r15.get(r1)
            com.google.android.gms.internal.measurement.n r1 = (com.google.android.gms.internal.measurement.C2083n) r1
            java.lang.Object r2 = r14.f18113s
            com.google.android.gms.internal.measurement.t r2 = (com.google.android.gms.internal.measurement.C2112t) r2
            com.google.android.gms.internal.measurement.n r1 = r2.c(r14, r1)
            boolean r2 = r0 instanceof com.google.android.gms.internal.measurement.C2043f
            if (r2 != 0) goto L_0x01e1
            boolean r2 = r1 instanceof com.google.android.gms.internal.measurement.C2043f
            if (r2 != 0) goto L_0x01e1
            java.lang.String r0 = r0.j()
            r13.l(r0, r1)
            int r4 = r4 + r5
            goto L_0x01aa
        L_0x01e1:
            java.lang.IllegalStateException r13 = new java.lang.IllegalStateException
            java.lang.String r14 = "Failed to evaluate map entry"
            r13.<init>(r14)
            throw r13
        L_0x01e9:
            java.lang.IllegalArgumentException r13 = new java.lang.IllegalArgumentException
            int r14 = r15.size()
            java.lang.String r15 = "CREATE_OBJECT requires an even number of arguments, found "
            java.lang.String r14 = n.C2477s.c(r14, r15)
            r13.<init>(r14)
            throw r13
        L_0x01f9:
            boolean r13 = r15.isEmpty()
            if (r13 == 0) goto L_0x0206
            com.google.android.gms.internal.measurement.d r13 = new com.google.android.gms.internal.measurement.d
            r13.<init>()
            goto L_0x03c1
        L_0x0206:
            com.google.android.gms.internal.measurement.d r13 = new com.google.android.gms.internal.measurement.d
            r13.<init>()
            java.util.Iterator r15 = r15.iterator()
        L_0x020f:
            boolean r0 = r15.hasNext()
            if (r0 == 0) goto L_0x03c1
            java.lang.Object r0 = r15.next()
            com.google.android.gms.internal.measurement.n r0 = (com.google.android.gms.internal.measurement.C2083n) r0
            java.lang.Object r1 = r14.f18113s
            com.google.android.gms.internal.measurement.t r1 = (com.google.android.gms.internal.measurement.C2112t) r1
            com.google.android.gms.internal.measurement.n r0 = r1.c(r14, r0)
            boolean r1 = r0 instanceof com.google.android.gms.internal.measurement.C2043f
            if (r1 != 0) goto L_0x022e
            int r1 = r4 + 1
            r13.u(r4, r0)
            r4 = r1
            goto L_0x020f
        L_0x022e:
            java.lang.IllegalStateException r13 = new java.lang.IllegalStateException
            java.lang.String r14 = "Failed to evaluate array element"
            r13.<init>(r14)
            throw r13
        L_0x0236:
            java.lang.String r13 = "SET_PROPERTY"
            x3.u0.F(r13, r2, r15)
            java.lang.Object r13 = r15.get(r4)
            com.google.android.gms.internal.measurement.n r13 = (com.google.android.gms.internal.measurement.C2083n) r13
            java.lang.Object r0 = r14.f18113s
            com.google.android.gms.internal.measurement.t r0 = (com.google.android.gms.internal.measurement.C2112t) r0
            com.google.android.gms.internal.measurement.n r13 = r0.c(r14, r13)
            java.lang.Object r0 = r15.get(r6)
            com.google.android.gms.internal.measurement.n r0 = (com.google.android.gms.internal.measurement.C2083n) r0
            java.lang.Object r1 = r14.f18113s
            com.google.android.gms.internal.measurement.t r1 = (com.google.android.gms.internal.measurement.C2112t) r1
            com.google.android.gms.internal.measurement.n r0 = r1.c(r14, r0)
            java.lang.Object r15 = r15.get(r5)
            com.google.android.gms.internal.measurement.n r15 = (com.google.android.gms.internal.measurement.C2083n) r15
            com.google.android.gms.internal.measurement.n r14 = r1.c(r14, r15)
            com.google.android.gms.internal.measurement.r r15 = com.google.android.gms.internal.measurement.C2083n.f18489f
            if (r13 == r15) goto L_0x0291
            com.google.android.gms.internal.measurement.l r15 = com.google.android.gms.internal.measurement.C2083n.f18490g
            if (r13 == r15) goto L_0x0291
            boolean r15 = r13 instanceof com.google.android.gms.internal.measurement.C2033d
            if (r15 == 0) goto L_0x0280
            boolean r15 = r0 instanceof com.google.android.gms.internal.measurement.C2048g
            if (r15 == 0) goto L_0x0280
            com.google.android.gms.internal.measurement.d r13 = (com.google.android.gms.internal.measurement.C2033d) r13
            com.google.android.gms.internal.measurement.g r0 = (com.google.android.gms.internal.measurement.C2048g) r0
            java.lang.Double r15 = r0.f18435r
            int r15 = r15.intValue()
            r13.u(r15, r14)
            goto L_0x00d6
        L_0x0280:
            boolean r15 = r13 instanceof com.google.android.gms.internal.measurement.C2063j
            if (r15 != 0) goto L_0x0286
            goto L_0x00d6
        L_0x0286:
            com.google.android.gms.internal.measurement.j r13 = (com.google.android.gms.internal.measurement.C2063j) r13
            java.lang.String r15 = r0.j()
            r13.l(r15, r14)
            goto L_0x00d6
        L_0x0291:
            java.lang.IllegalStateException r14 = new java.lang.IllegalStateException
            java.lang.String r15 = r0.j()
            java.lang.String r13 = r13.j()
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Can't set property "
            r0.<init>(r1)
            r0.append(r15)
            java.lang.String r15 = " of "
            r0.append(r15)
            r0.append(r13)
            java.lang.String r13 = r0.toString()
            r14.<init>(r13)
            throw r14
        L_0x02b5:
            java.lang.String r13 = "NULL"
            x3.u0.F(r13, r4, r15)
            com.google.android.gms.internal.measurement.l r13 = com.google.android.gms.internal.measurement.C2083n.f18490g
            goto L_0x03c1
        L_0x02be:
            java.lang.String r13 = "GET"
            x3.u0.F(r13, r6, r15)
            java.lang.Object r13 = r15.get(r4)
            com.google.android.gms.internal.measurement.n r13 = (com.google.android.gms.internal.measurement.C2083n) r13
            java.lang.Object r15 = r14.f18113s
            com.google.android.gms.internal.measurement.t r15 = (com.google.android.gms.internal.measurement.C2112t) r15
            com.google.android.gms.internal.measurement.n r13 = r15.c(r14, r13)
            boolean r15 = r13 instanceof com.google.android.gms.internal.measurement.C2098q
            if (r15 == 0) goto L_0x02df
            com.google.android.gms.internal.measurement.q r13 = (com.google.android.gms.internal.measurement.C2098q) r13
            java.lang.String r13 = r13.f18517r
            com.google.android.gms.internal.measurement.n r13 = r14.m(r13)
            goto L_0x03c1
        L_0x02df:
            java.lang.IllegalArgumentException r14 = new java.lang.IllegalArgumentException
            java.lang.Class r13 = r13.getClass()
            java.lang.String r13 = r13.getCanonicalName()
            java.lang.String r15 = "Expected string for get var. got "
            java.lang.String r13 = A.d.j(r15, r13)
            r14.<init>(r13)
            throw r14
        L_0x02f3:
            java.lang.String r13 = "EXPRESSION_LIST"
            x3.u0.G(r13, r6, r15)
            com.google.android.gms.internal.measurement.r r13 = com.google.android.gms.internal.measurement.C2083n.f18489f
        L_0x02fa:
            int r0 = r15.size()
            if (r4 >= r0) goto L_0x03c1
            java.lang.Object r13 = r15.get(r4)
            com.google.android.gms.internal.measurement.n r13 = (com.google.android.gms.internal.measurement.C2083n) r13
            java.lang.Object r0 = r14.f18113s
            com.google.android.gms.internal.measurement.t r0 = (com.google.android.gms.internal.measurement.C2112t) r0
            com.google.android.gms.internal.measurement.n r13 = r0.c(r14, r13)
            boolean r0 = r13 instanceof com.google.android.gms.internal.measurement.C2043f
            if (r0 != 0) goto L_0x0314
            int r4 = r4 + r6
            goto L_0x02fa
        L_0x0314:
            java.lang.IllegalStateException r13 = new java.lang.IllegalStateException
            java.lang.String r14 = "ControlValue cannot be in an expression list"
            r13.<init>(r14)
            throw r13
        L_0x031c:
            java.lang.String r13 = "CONST"
            x3.u0.G(r13, r5, r15)
            int r13 = r15.size()
            int r13 = r13 % r5
            if (r13 != 0) goto L_0x037b
        L_0x0328:
            int r13 = r15.size()
            int r13 = r13 + -1
            if (r4 >= r13) goto L_0x0378
            java.lang.Object r13 = r15.get(r4)
            com.google.android.gms.internal.measurement.n r13 = (com.google.android.gms.internal.measurement.C2083n) r13
            java.lang.Object r0 = r14.f18113s
            com.google.android.gms.internal.measurement.t r0 = (com.google.android.gms.internal.measurement.C2112t) r0
            com.google.android.gms.internal.measurement.n r13 = r0.c(r14, r13)
            boolean r0 = r13 instanceof com.google.android.gms.internal.measurement.C2098q
            if (r0 == 0) goto L_0x0364
            com.google.android.gms.internal.measurement.q r13 = (com.google.android.gms.internal.measurement.C2098q) r13
            java.lang.String r13 = r13.f18517r
            int r0 = r4 + 1
            java.lang.Object r0 = r15.get(r0)
            com.google.android.gms.internal.measurement.n r0 = (com.google.android.gms.internal.measurement.C2083n) r0
            java.lang.Object r1 = r14.f18113s
            com.google.android.gms.internal.measurement.t r1 = (com.google.android.gms.internal.measurement.C2112t) r1
            com.google.android.gms.internal.measurement.n r0 = r1.c(r14, r0)
            r14.l(r13, r0)
            java.lang.Object r0 = r14.f18115u
            java.util.HashMap r0 = (java.util.HashMap) r0
            java.lang.Boolean r1 = java.lang.Boolean.TRUE
            r0.put(r13, r1)
            int r4 = r4 + r5
            goto L_0x0328
        L_0x0364:
            java.lang.IllegalArgumentException r14 = new java.lang.IllegalArgumentException
            java.lang.Class r13 = r13.getClass()
            java.lang.String r13 = r13.getCanonicalName()
            java.lang.String r15 = "Expected string for const name. got "
            java.lang.String r13 = A.d.j(r15, r13)
            r14.<init>(r13)
            throw r14
        L_0x0378:
            com.google.android.gms.internal.measurement.r r13 = com.google.android.gms.internal.measurement.C2083n.f18489f
            goto L_0x03c1
        L_0x037b:
            java.lang.IllegalArgumentException r13 = new java.lang.IllegalArgumentException
            int r14 = r15.size()
            java.lang.String r15 = "CONST requires an even number of arguments, found "
            java.lang.String r14 = n.C2477s.c(r14, r15)
            r13.<init>(r14)
            throw r13
        L_0x038b:
            java.lang.String r13 = "ASSIGN"
            x3.u0.F(r13, r5, r15)
            java.lang.Object r13 = r15.get(r4)
            com.google.android.gms.internal.measurement.n r13 = (com.google.android.gms.internal.measurement.C2083n) r13
            java.lang.Object r0 = r14.f18113s
            com.google.android.gms.internal.measurement.t r0 = (com.google.android.gms.internal.measurement.C2112t) r0
            com.google.android.gms.internal.measurement.n r13 = r0.c(r14, r13)
            boolean r0 = r13 instanceof com.google.android.gms.internal.measurement.C2098q
            if (r0 == 0) goto L_0x03ce
            com.google.android.gms.internal.measurement.q r13 = (com.google.android.gms.internal.measurement.C2098q) r13
            java.lang.String r0 = r13.f18517r
            boolean r0 = r14.j(r0)
            java.lang.String r13 = r13.f18517r
            if (r0 == 0) goto L_0x03c2
            java.lang.Object r15 = r15.get(r6)
            com.google.android.gms.internal.measurement.n r15 = (com.google.android.gms.internal.measurement.C2083n) r15
            java.lang.Object r0 = r14.f18113s
            com.google.android.gms.internal.measurement.t r0 = (com.google.android.gms.internal.measurement.C2112t) r0
            com.google.android.gms.internal.measurement.n r15 = r0.c(r14, r15)
            r14.k(r13, r15)
            goto L_0x018a
        L_0x03c1:
            return r13
        L_0x03c2:
            java.lang.IllegalArgumentException r14 = new java.lang.IllegalArgumentException
            java.lang.String r15 = "Attempting to assign undefined value "
            java.lang.String r13 = A.d.j(r15, r13)
            r14.<init>(r13)
            throw r14
        L_0x03ce:
            java.lang.IllegalArgumentException r14 = new java.lang.IllegalArgumentException
            java.lang.Class r13 = r13.getClass()
            java.lang.String r13 = r13.getCanonicalName()
            java.lang.String r15 = "Expected string for assign var. got "
            java.lang.String r13 = A.d.j(r15, r13)
            r14.<init>(r13)
            throw r14
        L_0x03e2:
            if (r13 == 0) goto L_0x040d
            boolean r0 = r13.isEmpty()
            if (r0 != 0) goto L_0x040d
            boolean r0 = r14.j(r13)
            if (r0 == 0) goto L_0x040d
            com.google.android.gms.internal.measurement.n r0 = r14.m(r13)
            boolean r1 = r0 instanceof com.google.android.gms.internal.measurement.C2053h
            if (r1 == 0) goto L_0x03ff
            com.google.android.gms.internal.measurement.h r0 = (com.google.android.gms.internal.measurement.C2053h) r0
            com.google.android.gms.internal.measurement.n r13 = r0.a(r14, r15)
            return r13
        L_0x03ff:
            java.lang.IllegalArgumentException r14 = new java.lang.IllegalArgumentException
            java.lang.String r15 = "Function "
            java.lang.String r0 = " is not defined"
            java.lang.String r13 = A.d.k(r15, r13, r0)
            r14.<init>(r13)
            throw r14
        L_0x040d:
            java.lang.IllegalArgumentException r14 = new java.lang.IllegalArgumentException
            java.lang.String r15 = "Command not found: "
            java.lang.String r13 = A.d.j(r15, r13)
            r14.<init>(r13)
            throw r14
        L_0x0419:
            com.google.android.gms.internal.measurement.w r0 = com.google.android.gms.internal.measurement.C2127w.ADD
            com.google.android.gms.internal.measurement.w r0 = x3.u0.J(r13)
            int r0 = r0.ordinal()
            if (r0 == 0) goto L_0x0591
            r1 = 21
            if (r0 == r1) goto L_0x0555
            r1 = 59
            if (r0 == r1) goto L_0x0516
            r1 = 52
            if (r0 == r1) goto L_0x04f9
            r1 = 53
            if (r0 == r1) goto L_0x04f9
            r1 = 55
            if (r0 == r1) goto L_0x04e6
            r1 = 56
            if (r0 == r1) goto L_0x04e6
            switch(r0) {
                case 44: goto L_0x04a9;
                case 45: goto L_0x046b;
                case 46: goto L_0x0444;
                default: goto L_0x0440;
            }
        L_0x0440:
            r12.b(r13)
            throw r3
        L_0x0444:
            java.lang.String r13 = "NEGATE"
            x3.u0.F(r13, r6, r15)
            java.lang.Object r13 = r15.get(r4)
            com.google.android.gms.internal.measurement.n r13 = (com.google.android.gms.internal.measurement.C2083n) r13
            java.lang.Object r15 = r14.f18113s
            com.google.android.gms.internal.measurement.t r15 = (com.google.android.gms.internal.measurement.C2112t) r15
            com.google.android.gms.internal.measurement.n r13 = r15.c(r14, r13)
            com.google.android.gms.internal.measurement.g r14 = new com.google.android.gms.internal.measurement.g
            java.lang.Double r13 = r13.h()
            double r0 = r13.doubleValue()
            double r0 = -r0
            java.lang.Double r13 = java.lang.Double.valueOf(r0)
            r14.<init>(r13)
            goto L_0x05fa
        L_0x046b:
            java.lang.String r13 = "MULTIPLY"
            x3.u0.F(r13, r5, r15)
            java.lang.Object r13 = r15.get(r4)
            com.google.android.gms.internal.measurement.n r13 = (com.google.android.gms.internal.measurement.C2083n) r13
            java.lang.Object r0 = r14.f18113s
            com.google.android.gms.internal.measurement.t r0 = (com.google.android.gms.internal.measurement.C2112t) r0
            com.google.android.gms.internal.measurement.n r13 = r0.c(r14, r13)
            java.lang.Double r13 = r13.h()
            double r0 = r13.doubleValue()
            java.lang.Object r13 = r15.get(r6)
            com.google.android.gms.internal.measurement.n r13 = (com.google.android.gms.internal.measurement.C2083n) r13
            java.lang.Object r15 = r14.f18113s
            com.google.android.gms.internal.measurement.t r15 = (com.google.android.gms.internal.measurement.C2112t) r15
            com.google.android.gms.internal.measurement.n r13 = r15.c(r14, r13)
            java.lang.Double r13 = r13.h()
            double r13 = r13.doubleValue()
            double r13 = r13 * r0
            com.google.android.gms.internal.measurement.g r15 = new com.google.android.gms.internal.measurement.g
            java.lang.Double r13 = java.lang.Double.valueOf(r13)
            r15.<init>(r13)
        L_0x04a6:
            r14 = r15
            goto L_0x05fa
        L_0x04a9:
            java.lang.String r13 = "MODULUS"
            x3.u0.F(r13, r5, r15)
            java.lang.Object r13 = r15.get(r4)
            com.google.android.gms.internal.measurement.n r13 = (com.google.android.gms.internal.measurement.C2083n) r13
            java.lang.Object r0 = r14.f18113s
            com.google.android.gms.internal.measurement.t r0 = (com.google.android.gms.internal.measurement.C2112t) r0
            com.google.android.gms.internal.measurement.n r13 = r0.c(r14, r13)
            java.lang.Double r13 = r13.h()
            double r0 = r13.doubleValue()
            java.lang.Object r13 = r15.get(r6)
            com.google.android.gms.internal.measurement.n r13 = (com.google.android.gms.internal.measurement.C2083n) r13
            java.lang.Object r15 = r14.f18113s
            com.google.android.gms.internal.measurement.t r15 = (com.google.android.gms.internal.measurement.C2112t) r15
            com.google.android.gms.internal.measurement.n r13 = r15.c(r14, r13)
            java.lang.Double r13 = r13.h()
            double r13 = r13.doubleValue()
            double r0 = r0 % r13
            com.google.android.gms.internal.measurement.g r14 = new com.google.android.gms.internal.measurement.g
            java.lang.Double r13 = java.lang.Double.valueOf(r0)
            r14.<init>(r13)
            goto L_0x05fa
        L_0x04e6:
            x3.u0.F(r13, r6, r15)
            java.lang.Object r13 = r15.get(r4)
            com.google.android.gms.internal.measurement.n r13 = (com.google.android.gms.internal.measurement.C2083n) r13
            java.lang.Object r15 = r14.f18113s
            com.google.android.gms.internal.measurement.t r15 = (com.google.android.gms.internal.measurement.C2112t) r15
            com.google.android.gms.internal.measurement.n r14 = r15.c(r14, r13)
            goto L_0x05fa
        L_0x04f9:
            x3.u0.F(r13, r5, r15)
            java.lang.Object r13 = r15.get(r4)
            com.google.android.gms.internal.measurement.n r13 = (com.google.android.gms.internal.measurement.C2083n) r13
            java.lang.Object r0 = r14.f18113s
            com.google.android.gms.internal.measurement.t r0 = (com.google.android.gms.internal.measurement.C2112t) r0
            com.google.android.gms.internal.measurement.n r13 = r0.c(r14, r13)
            java.lang.Object r15 = r15.get(r6)
            com.google.android.gms.internal.measurement.n r15 = (com.google.android.gms.internal.measurement.C2083n) r15
            r14.g(r15)
            r14 = r13
            goto L_0x05fa
        L_0x0516:
            java.lang.String r13 = "SUBTRACT"
            x3.u0.F(r13, r5, r15)
            java.lang.Object r13 = r15.get(r4)
            com.google.android.gms.internal.measurement.n r13 = (com.google.android.gms.internal.measurement.C2083n) r13
            java.lang.Object r0 = r14.f18113s
            com.google.android.gms.internal.measurement.t r0 = (com.google.android.gms.internal.measurement.C2112t) r0
            com.google.android.gms.internal.measurement.n r13 = r0.c(r14, r13)
            java.lang.Object r15 = r15.get(r6)
            com.google.android.gms.internal.measurement.n r15 = (com.google.android.gms.internal.measurement.C2083n) r15
            java.lang.Object r0 = r14.f18113s
            com.google.android.gms.internal.measurement.t r0 = (com.google.android.gms.internal.measurement.C2112t) r0
            com.google.android.gms.internal.measurement.n r14 = r0.c(r14, r15)
            java.lang.Double r14 = r14.h()
            double r14 = r14.doubleValue()
            double r14 = -r14
            com.google.android.gms.internal.measurement.g r0 = new com.google.android.gms.internal.measurement.g
            java.lang.Double r13 = r13.h()
            double r1 = r13.doubleValue()
            double r1 = r1 + r14
            java.lang.Double r13 = java.lang.Double.valueOf(r1)
            r0.<init>(r13)
            r14 = r0
            goto L_0x05fa
        L_0x0555:
            java.lang.String r13 = "DIVIDE"
            x3.u0.F(r13, r5, r15)
            java.lang.Object r13 = r15.get(r4)
            com.google.android.gms.internal.measurement.n r13 = (com.google.android.gms.internal.measurement.C2083n) r13
            java.lang.Object r0 = r14.f18113s
            com.google.android.gms.internal.measurement.t r0 = (com.google.android.gms.internal.measurement.C2112t) r0
            com.google.android.gms.internal.measurement.n r13 = r0.c(r14, r13)
            java.lang.Double r13 = r13.h()
            double r0 = r13.doubleValue()
            java.lang.Object r13 = r15.get(r6)
            com.google.android.gms.internal.measurement.n r13 = (com.google.android.gms.internal.measurement.C2083n) r13
            java.lang.Object r15 = r14.f18113s
            com.google.android.gms.internal.measurement.t r15 = (com.google.android.gms.internal.measurement.C2112t) r15
            com.google.android.gms.internal.measurement.n r13 = r15.c(r14, r13)
            java.lang.Double r13 = r13.h()
            double r13 = r13.doubleValue()
            double r0 = r0 / r13
            com.google.android.gms.internal.measurement.g r14 = new com.google.android.gms.internal.measurement.g
            java.lang.Double r13 = java.lang.Double.valueOf(r0)
            r14.<init>(r13)
            goto L_0x05fa
        L_0x0591:
            java.lang.String r13 = "ADD"
            x3.u0.F(r13, r5, r15)
            java.lang.Object r13 = r15.get(r4)
            com.google.android.gms.internal.measurement.n r13 = (com.google.android.gms.internal.measurement.C2083n) r13
            java.lang.Object r0 = r14.f18113s
            com.google.android.gms.internal.measurement.t r0 = (com.google.android.gms.internal.measurement.C2112t) r0
            com.google.android.gms.internal.measurement.n r13 = r0.c(r14, r13)
            java.lang.Object r15 = r15.get(r6)
            com.google.android.gms.internal.measurement.n r15 = (com.google.android.gms.internal.measurement.C2083n) r15
            java.lang.Object r0 = r14.f18113s
            com.google.android.gms.internal.measurement.t r0 = (com.google.android.gms.internal.measurement.C2112t) r0
            com.google.android.gms.internal.measurement.n r14 = r0.c(r14, r15)
            boolean r15 = r13 instanceof com.google.android.gms.internal.measurement.C2063j
            if (r15 != 0) goto L_0x05df
            boolean r15 = r13 instanceof com.google.android.gms.internal.measurement.C2098q
            if (r15 != 0) goto L_0x05df
            boolean r15 = r14 instanceof com.google.android.gms.internal.measurement.C2063j
            if (r15 != 0) goto L_0x05df
            boolean r15 = r14 instanceof com.google.android.gms.internal.measurement.C2098q
            if (r15 == 0) goto L_0x05c3
            goto L_0x05df
        L_0x05c3:
            com.google.android.gms.internal.measurement.g r15 = new com.google.android.gms.internal.measurement.g
            java.lang.Double r13 = r13.h()
            double r0 = r13.doubleValue()
            java.lang.Double r13 = r14.h()
            double r13 = r13.doubleValue()
            double r13 = r13 + r0
            java.lang.Double r13 = java.lang.Double.valueOf(r13)
            r15.<init>(r13)
            goto L_0x04a6
        L_0x05df:
            com.google.android.gms.internal.measurement.q r15 = new com.google.android.gms.internal.measurement.q
            java.lang.String r13 = r13.j()
            java.lang.String r14 = r14.j()
            java.lang.String r13 = java.lang.String.valueOf(r13)
            java.lang.String r14 = java.lang.String.valueOf(r14)
            java.lang.String r13 = r13.concat(r14)
            r15.<init>(r13)
            goto L_0x04a6
        L_0x05fa:
            return r14
        L_0x05fb:
            com.google.android.gms.internal.measurement.w r7 = com.google.android.gms.internal.measurement.C2127w.ADD
            com.google.android.gms.internal.measurement.w r7 = x3.u0.J(r13)
            int r7 = r7.ordinal()
            r8 = 65
            r9 = 4
            if (r7 == r8) goto L_0x08ce
            switch(r7) {
                case 26: goto L_0x0857;
                case 27: goto L_0x080d;
                case 28: goto L_0x0791;
                case 29: goto L_0x06e3;
                case 30: goto L_0x069d;
                case 31: goto L_0x0657;
                case 32: goto L_0x0611;
                default: goto L_0x060d;
            }
        L_0x060d:
            r12.b(r13)
            throw r3
        L_0x0611:
            java.lang.String r13 = "FOR_OF_LET"
            x3.u0.F(r13, r2, r15)
            java.lang.Object r13 = r15.get(r4)
            boolean r13 = r13 instanceof com.google.android.gms.internal.measurement.C2098q
            if (r13 == 0) goto L_0x064f
            java.lang.Object r13 = r15.get(r4)
            com.google.android.gms.internal.measurement.n r13 = (com.google.android.gms.internal.measurement.C2083n) r13
            java.lang.String r13 = r13.j()
            java.lang.Object r0 = r15.get(r6)
            com.google.android.gms.internal.measurement.n r0 = (com.google.android.gms.internal.measurement.C2083n) r0
            java.lang.Object r1 = r14.f18113s
            com.google.android.gms.internal.measurement.t r1 = (com.google.android.gms.internal.measurement.C2112t) r1
            com.google.android.gms.internal.measurement.n r0 = r1.c(r14, r0)
            java.lang.Object r15 = r15.get(r5)
            com.google.android.gms.internal.measurement.n r15 = (com.google.android.gms.internal.measurement.C2083n) r15
            java.lang.Object r1 = r14.f18113s
            com.google.android.gms.internal.measurement.t r1 = (com.google.android.gms.internal.measurement.C2112t) r1
            com.google.android.gms.internal.measurement.n r15 = r1.c(r14, r15)
            com.google.android.gms.internal.measurement.v r1 = new com.google.android.gms.internal.measurement.v
            r1.<init>(r14, r13, r6)
            com.google.android.gms.internal.measurement.n r13 = e(r1, r0, r15)
            goto L_0x095d
        L_0x064f:
            java.lang.IllegalArgumentException r13 = new java.lang.IllegalArgumentException
            java.lang.String r14 = "Variable name in FOR_OF_LET must be a string"
            r13.<init>(r14)
            throw r13
        L_0x0657:
            java.lang.String r13 = "FOR_OF_CONST"
            x3.u0.F(r13, r2, r15)
            java.lang.Object r13 = r15.get(r4)
            boolean r13 = r13 instanceof com.google.android.gms.internal.measurement.C2098q
            if (r13 == 0) goto L_0x0695
            java.lang.Object r13 = r15.get(r4)
            com.google.android.gms.internal.measurement.n r13 = (com.google.android.gms.internal.measurement.C2083n) r13
            java.lang.String r13 = r13.j()
            java.lang.Object r0 = r15.get(r6)
            com.google.android.gms.internal.measurement.n r0 = (com.google.android.gms.internal.measurement.C2083n) r0
            java.lang.Object r1 = r14.f18113s
            com.google.android.gms.internal.measurement.t r1 = (com.google.android.gms.internal.measurement.C2112t) r1
            com.google.android.gms.internal.measurement.n r0 = r1.c(r14, r0)
            java.lang.Object r15 = r15.get(r5)
            com.google.android.gms.internal.measurement.n r15 = (com.google.android.gms.internal.measurement.C2083n) r15
            java.lang.Object r1 = r14.f18113s
            com.google.android.gms.internal.measurement.t r1 = (com.google.android.gms.internal.measurement.C2112t) r1
            com.google.android.gms.internal.measurement.n r15 = r1.c(r14, r15)
            com.google.android.gms.internal.measurement.v r1 = new com.google.android.gms.internal.measurement.v
            r1.<init>(r14, r13, r4)
            com.google.android.gms.internal.measurement.n r13 = e(r1, r0, r15)
            goto L_0x095d
        L_0x0695:
            java.lang.IllegalArgumentException r13 = new java.lang.IllegalArgumentException
            java.lang.String r14 = "Variable name in FOR_OF_CONST must be a string"
            r13.<init>(r14)
            throw r13
        L_0x069d:
            java.lang.String r13 = "FOR_OF"
            x3.u0.F(r13, r2, r15)
            java.lang.Object r13 = r15.get(r4)
            boolean r13 = r13 instanceof com.google.android.gms.internal.measurement.C2098q
            if (r13 == 0) goto L_0x06db
            java.lang.Object r13 = r15.get(r4)
            com.google.android.gms.internal.measurement.n r13 = (com.google.android.gms.internal.measurement.C2083n) r13
            java.lang.String r13 = r13.j()
            java.lang.Object r0 = r15.get(r6)
            com.google.android.gms.internal.measurement.n r0 = (com.google.android.gms.internal.measurement.C2083n) r0
            java.lang.Object r1 = r14.f18113s
            com.google.android.gms.internal.measurement.t r1 = (com.google.android.gms.internal.measurement.C2112t) r1
            com.google.android.gms.internal.measurement.n r0 = r1.c(r14, r0)
            java.lang.Object r15 = r15.get(r5)
            com.google.android.gms.internal.measurement.n r15 = (com.google.android.gms.internal.measurement.C2083n) r15
            java.lang.Object r1 = r14.f18113s
            com.google.android.gms.internal.measurement.t r1 = (com.google.android.gms.internal.measurement.C2112t) r1
            com.google.android.gms.internal.measurement.n r15 = r1.c(r14, r15)
            com.google.android.gms.internal.measurement.v r1 = new com.google.android.gms.internal.measurement.v
            r1.<init>(r14, r13, r5)
            com.google.android.gms.internal.measurement.n r13 = e(r1, r0, r15)
            goto L_0x095d
        L_0x06db:
            java.lang.IllegalArgumentException r13 = new java.lang.IllegalArgumentException
            java.lang.String r14 = "Variable name in FOR_OF must be a string"
            r13.<init>(r14)
            throw r13
        L_0x06e3:
            java.lang.String r13 = "FOR_LET"
            x3.u0.F(r13, r9, r15)
            java.lang.Object r13 = r15.get(r4)
            com.google.android.gms.internal.measurement.n r13 = (com.google.android.gms.internal.measurement.C2083n) r13
            java.lang.Object r3 = r14.f18113s
            com.google.android.gms.internal.measurement.t r3 = (com.google.android.gms.internal.measurement.C2112t) r3
            com.google.android.gms.internal.measurement.n r13 = r3.c(r14, r13)
            boolean r3 = r13 instanceof com.google.android.gms.internal.measurement.C2033d
            if (r3 == 0) goto L_0x0789
            com.google.android.gms.internal.measurement.d r13 = (com.google.android.gms.internal.measurement.C2033d) r13
            java.lang.Object r3 = r15.get(r6)
            com.google.android.gms.internal.measurement.n r3 = (com.google.android.gms.internal.measurement.C2083n) r3
            java.lang.Object r5 = r15.get(r5)
            com.google.android.gms.internal.measurement.n r5 = (com.google.android.gms.internal.measurement.C2083n) r5
            java.lang.Object r15 = r15.get(r2)
            com.google.android.gms.internal.measurement.n r15 = (com.google.android.gms.internal.measurement.C2083n) r15
            java.lang.Object r2 = r14.f18113s
            com.google.android.gms.internal.measurement.t r2 = (com.google.android.gms.internal.measurement.C2112t) r2
            com.google.android.gms.internal.measurement.n r15 = r2.c(r14, r15)
            com.google.android.gms.internal.measurement.D0 r7 = r14.i()
            r8 = r4
        L_0x071b:
            int r9 = r13.r()
            if (r8 >= r9) goto L_0x0732
            com.google.android.gms.internal.measurement.n r9 = r13.s(r8)
            java.lang.String r9 = r9.j()
            com.google.android.gms.internal.measurement.n r10 = r14.m(r9)
            r7.k(r9, r10)
            int r8 = r8 + r6
            goto L_0x071b
        L_0x0732:
            com.google.android.gms.internal.measurement.n r8 = r2.c(r14, r3)
            java.lang.Boolean r8 = r8.b()
            boolean r8 = r8.booleanValue()
            if (r8 == 0) goto L_0x0785
            r8 = r15
            com.google.android.gms.internal.measurement.d r8 = (com.google.android.gms.internal.measurement.C2033d) r8
            com.google.android.gms.internal.measurement.n r8 = r14.h(r8)
            boolean r9 = r8 instanceof com.google.android.gms.internal.measurement.C2043f
            if (r9 == 0) goto L_0x0764
            com.google.android.gms.internal.measurement.f r8 = (com.google.android.gms.internal.measurement.C2043f) r8
            java.lang.String r9 = r8.f18427s
            boolean r9 = r1.equals(r9)
            if (r9 == 0) goto L_0x0759
            com.google.android.gms.internal.measurement.r r13 = com.google.android.gms.internal.measurement.C2083n.f18489f
            goto L_0x095d
        L_0x0759:
            java.lang.String r9 = r8.f18427s
            boolean r9 = r0.equals(r9)
            if (r9 == 0) goto L_0x0764
            r13 = r8
            goto L_0x095d
        L_0x0764:
            com.google.android.gms.internal.measurement.D0 r8 = r14.i()
            r9 = r4
        L_0x0769:
            int r10 = r13.r()
            if (r9 >= r10) goto L_0x0780
            com.google.android.gms.internal.measurement.n r10 = r13.s(r9)
            java.lang.String r10 = r10.j()
            com.google.android.gms.internal.measurement.n r11 = r7.m(r10)
            r8.k(r10, r11)
            int r9 = r9 + r6
            goto L_0x0769
        L_0x0780:
            r8.g(r5)
            r7 = r8
            goto L_0x0732
        L_0x0785:
            com.google.android.gms.internal.measurement.r r13 = com.google.android.gms.internal.measurement.C2083n.f18489f
            goto L_0x095d
        L_0x0789:
            java.lang.IllegalArgumentException r13 = new java.lang.IllegalArgumentException
            java.lang.String r14 = "Initializer variables in FOR_LET must be an ArrayList"
            r13.<init>(r14)
            throw r13
        L_0x0791:
            java.lang.String r13 = "FOR_IN_LET"
            x3.u0.F(r13, r2, r15)
            java.lang.Object r13 = r15.get(r4)
            boolean r13 = r13 instanceof com.google.android.gms.internal.measurement.C2098q
            if (r13 == 0) goto L_0x0805
            java.lang.Object r13 = r15.get(r4)
            com.google.android.gms.internal.measurement.n r13 = (com.google.android.gms.internal.measurement.C2083n) r13
            java.lang.String r13 = r13.j()
            java.lang.Object r2 = r15.get(r6)
            com.google.android.gms.internal.measurement.n r2 = (com.google.android.gms.internal.measurement.C2083n) r2
            java.lang.Object r3 = r14.f18113s
            com.google.android.gms.internal.measurement.t r3 = (com.google.android.gms.internal.measurement.C2112t) r3
            com.google.android.gms.internal.measurement.n r2 = r3.c(r14, r2)
            java.lang.Object r15 = r15.get(r5)
            com.google.android.gms.internal.measurement.n r15 = (com.google.android.gms.internal.measurement.C2083n) r15
            java.lang.Object r3 = r14.f18113s
            com.google.android.gms.internal.measurement.t r3 = (com.google.android.gms.internal.measurement.C2112t) r3
            com.google.android.gms.internal.measurement.n r15 = r3.c(r14, r15)
            java.util.Iterator r2 = r2.c()
            if (r2 == 0) goto L_0x0801
        L_0x07ca:
            boolean r3 = r2.hasNext()
            if (r3 == 0) goto L_0x0801
            java.lang.Object r3 = r2.next()
            com.google.android.gms.internal.measurement.n r3 = (com.google.android.gms.internal.measurement.C2083n) r3
            com.google.android.gms.internal.measurement.D0 r4 = r14.i()
            r4.l(r13, r3)
            r3 = r15
            com.google.android.gms.internal.measurement.d r3 = (com.google.android.gms.internal.measurement.C2033d) r3
            com.google.android.gms.internal.measurement.n r3 = r4.h(r3)
            boolean r4 = r3 instanceof com.google.android.gms.internal.measurement.C2043f
            if (r4 == 0) goto L_0x07ca
            com.google.android.gms.internal.measurement.f r3 = (com.google.android.gms.internal.measurement.C2043f) r3
            java.lang.String r4 = r3.f18427s
            boolean r4 = r1.equals(r4)
            if (r4 == 0) goto L_0x07f6
            com.google.android.gms.internal.measurement.r r13 = com.google.android.gms.internal.measurement.C2083n.f18489f
            goto L_0x095d
        L_0x07f6:
            java.lang.String r4 = r3.f18427s
            boolean r4 = r0.equals(r4)
            if (r4 == 0) goto L_0x07ca
        L_0x07fe:
            r13 = r3
            goto L_0x095d
        L_0x0801:
            com.google.android.gms.internal.measurement.r r13 = com.google.android.gms.internal.measurement.C2083n.f18489f
            goto L_0x095d
        L_0x0805:
            java.lang.IllegalArgumentException r13 = new java.lang.IllegalArgumentException
            java.lang.String r14 = "Variable name in FOR_IN_LET must be a string"
            r13.<init>(r14)
            throw r13
        L_0x080d:
            java.lang.String r13 = "FOR_IN_CONST"
            x3.u0.F(r13, r2, r15)
            java.lang.Object r13 = r15.get(r4)
            boolean r13 = r13 instanceof com.google.android.gms.internal.measurement.C2098q
            if (r13 == 0) goto L_0x084f
            java.lang.Object r13 = r15.get(r4)
            com.google.android.gms.internal.measurement.n r13 = (com.google.android.gms.internal.measurement.C2083n) r13
            java.lang.String r13 = r13.j()
            java.lang.Object r0 = r15.get(r6)
            com.google.android.gms.internal.measurement.n r0 = (com.google.android.gms.internal.measurement.C2083n) r0
            java.lang.Object r1 = r14.f18113s
            com.google.android.gms.internal.measurement.t r1 = (com.google.android.gms.internal.measurement.C2112t) r1
            com.google.android.gms.internal.measurement.n r0 = r1.c(r14, r0)
            java.lang.Object r15 = r15.get(r5)
            com.google.android.gms.internal.measurement.n r15 = (com.google.android.gms.internal.measurement.C2083n) r15
            java.lang.Object r1 = r14.f18113s
            com.google.android.gms.internal.measurement.t r1 = (com.google.android.gms.internal.measurement.C2112t) r1
            com.google.android.gms.internal.measurement.n r15 = r1.c(r14, r15)
            com.google.android.gms.internal.measurement.v r1 = new com.google.android.gms.internal.measurement.v
            r1.<init>(r14, r13, r4)
            java.util.Iterator r13 = r0.c()
            com.google.android.gms.internal.measurement.n r13 = g(r1, r13, r15)
            goto L_0x095d
        L_0x084f:
            java.lang.IllegalArgumentException r13 = new java.lang.IllegalArgumentException
            java.lang.String r14 = "Variable name in FOR_IN_CONST must be a string"
            r13.<init>(r14)
            throw r13
        L_0x0857:
            java.lang.String r13 = "FOR_IN"
            x3.u0.F(r13, r2, r15)
            java.lang.Object r13 = r15.get(r4)
            boolean r13 = r13 instanceof com.google.android.gms.internal.measurement.C2098q
            if (r13 == 0) goto L_0x08c6
            java.lang.Object r13 = r15.get(r4)
            com.google.android.gms.internal.measurement.n r13 = (com.google.android.gms.internal.measurement.C2083n) r13
            java.lang.String r13 = r13.j()
            java.lang.Object r2 = r15.get(r6)
            com.google.android.gms.internal.measurement.n r2 = (com.google.android.gms.internal.measurement.C2083n) r2
            java.lang.Object r3 = r14.f18113s
            com.google.android.gms.internal.measurement.t r3 = (com.google.android.gms.internal.measurement.C2112t) r3
            com.google.android.gms.internal.measurement.n r2 = r3.c(r14, r2)
            java.lang.Object r15 = r15.get(r5)
            com.google.android.gms.internal.measurement.n r15 = (com.google.android.gms.internal.measurement.C2083n) r15
            java.lang.Object r3 = r14.f18113s
            com.google.android.gms.internal.measurement.t r3 = (com.google.android.gms.internal.measurement.C2112t) r3
            com.google.android.gms.internal.measurement.n r15 = r3.c(r14, r15)
            java.util.Iterator r2 = r2.c()
            if (r2 == 0) goto L_0x08c2
        L_0x0890:
            boolean r3 = r2.hasNext()
            if (r3 == 0) goto L_0x08c2
            java.lang.Object r3 = r2.next()
            com.google.android.gms.internal.measurement.n r3 = (com.google.android.gms.internal.measurement.C2083n) r3
            r14.l(r13, r3)
            r3 = r15
            com.google.android.gms.internal.measurement.d r3 = (com.google.android.gms.internal.measurement.C2033d) r3
            com.google.android.gms.internal.measurement.n r3 = r14.h(r3)
            boolean r4 = r3 instanceof com.google.android.gms.internal.measurement.C2043f
            if (r4 == 0) goto L_0x0890
            com.google.android.gms.internal.measurement.f r3 = (com.google.android.gms.internal.measurement.C2043f) r3
            java.lang.String r4 = r3.f18427s
            boolean r4 = r1.equals(r4)
            if (r4 == 0) goto L_0x08b8
            com.google.android.gms.internal.measurement.r r13 = com.google.android.gms.internal.measurement.C2083n.f18489f
            goto L_0x095d
        L_0x08b8:
            java.lang.String r4 = r3.f18427s
            boolean r4 = r0.equals(r4)
            if (r4 == 0) goto L_0x0890
            goto L_0x07fe
        L_0x08c2:
            com.google.android.gms.internal.measurement.r r13 = com.google.android.gms.internal.measurement.C2083n.f18489f
            goto L_0x095d
        L_0x08c6:
            java.lang.IllegalArgumentException r13 = new java.lang.IllegalArgumentException
            java.lang.String r14 = "Variable name in FOR_IN must be a string"
            r13.<init>(r14)
            throw r13
        L_0x08ce:
            java.lang.String r13 = "WHILE"
            x3.u0.F(r13, r9, r15)
            java.lang.Object r13 = r15.get(r4)
            com.google.android.gms.internal.measurement.n r13 = (com.google.android.gms.internal.measurement.C2083n) r13
            java.lang.Object r3 = r15.get(r6)
            com.google.android.gms.internal.measurement.n r3 = (com.google.android.gms.internal.measurement.C2083n) r3
            java.lang.Object r4 = r15.get(r5)
            com.google.android.gms.internal.measurement.n r4 = (com.google.android.gms.internal.measurement.C2083n) r4
            java.lang.Object r15 = r15.get(r2)
            com.google.android.gms.internal.measurement.n r15 = (com.google.android.gms.internal.measurement.C2083n) r15
            java.lang.Object r2 = r14.f18113s
            com.google.android.gms.internal.measurement.t r2 = (com.google.android.gms.internal.measurement.C2112t) r2
            com.google.android.gms.internal.measurement.n r15 = r2.c(r14, r15)
            java.lang.Object r2 = r14.f18113s
            com.google.android.gms.internal.measurement.t r2 = (com.google.android.gms.internal.measurement.C2112t) r2
            com.google.android.gms.internal.measurement.n r4 = r2.c(r14, r4)
            java.lang.Boolean r4 = r4.b()
            boolean r4 = r4.booleanValue()
            if (r4 != 0) goto L_0x0906
            goto L_0x0928
        L_0x0906:
            r4 = r15
            com.google.android.gms.internal.measurement.d r4 = (com.google.android.gms.internal.measurement.C2033d) r4
            com.google.android.gms.internal.measurement.n r4 = r14.h(r4)
            boolean r5 = r4 instanceof com.google.android.gms.internal.measurement.C2043f
            if (r5 == 0) goto L_0x0928
            com.google.android.gms.internal.measurement.f r4 = (com.google.android.gms.internal.measurement.C2043f) r4
            java.lang.String r5 = r4.f18427s
            boolean r5 = r1.equals(r5)
            if (r5 == 0) goto L_0x091e
            com.google.android.gms.internal.measurement.r r13 = com.google.android.gms.internal.measurement.C2083n.f18489f
            goto L_0x095d
        L_0x091e:
            java.lang.String r5 = r4.f18427s
            boolean r5 = r0.equals(r5)
            if (r5 == 0) goto L_0x0928
        L_0x0926:
            r13 = r4
            goto L_0x095d
        L_0x0928:
            com.google.android.gms.internal.measurement.n r4 = r2.c(r14, r13)
            java.lang.Boolean r4 = r4.b()
            boolean r4 = r4.booleanValue()
            if (r4 == 0) goto L_0x095b
            r4 = r15
            com.google.android.gms.internal.measurement.d r4 = (com.google.android.gms.internal.measurement.C2033d) r4
            com.google.android.gms.internal.measurement.n r4 = r14.h(r4)
            boolean r5 = r4 instanceof com.google.android.gms.internal.measurement.C2043f
            if (r5 == 0) goto L_0x0957
            com.google.android.gms.internal.measurement.f r4 = (com.google.android.gms.internal.measurement.C2043f) r4
            java.lang.String r5 = r4.f18427s
            boolean r5 = r1.equals(r5)
            if (r5 == 0) goto L_0x094e
            com.google.android.gms.internal.measurement.r r13 = com.google.android.gms.internal.measurement.C2083n.f18489f
            goto L_0x095d
        L_0x094e:
            java.lang.String r5 = r4.f18427s
            boolean r5 = r0.equals(r5)
            if (r5 == 0) goto L_0x0957
            goto L_0x0926
        L_0x0957:
            r14.g(r3)
            goto L_0x0928
        L_0x095b:
            com.google.android.gms.internal.measurement.r r13 = com.google.android.gms.internal.measurement.C2083n.f18489f
        L_0x095d:
            return r13
        L_0x095e:
            com.google.android.gms.internal.measurement.w r0 = com.google.android.gms.internal.measurement.C2127w.ADD
            com.google.android.gms.internal.measurement.w r0 = x3.u0.J(r13)
            int r0 = r0.ordinal()
            if (r0 == r6) goto L_0x09c9
            r1 = 47
            if (r0 == r1) goto L_0x09a2
            r1 = 50
            if (r0 != r1) goto L_0x099e
            java.lang.String r13 = "OR"
            x3.u0.F(r13, r5, r15)
            java.lang.Object r13 = r15.get(r4)
            com.google.android.gms.internal.measurement.n r13 = (com.google.android.gms.internal.measurement.C2083n) r13
            java.lang.Object r0 = r14.f18113s
            com.google.android.gms.internal.measurement.t r0 = (com.google.android.gms.internal.measurement.C2112t) r0
            com.google.android.gms.internal.measurement.n r13 = r0.c(r14, r13)
            java.lang.Boolean r0 = r13.b()
            boolean r0 = r0.booleanValue()
            if (r0 != 0) goto L_0x09f4
            java.lang.Object r13 = r15.get(r6)
            com.google.android.gms.internal.measurement.n r13 = (com.google.android.gms.internal.measurement.C2083n) r13
            java.lang.Object r15 = r14.f18113s
            com.google.android.gms.internal.measurement.t r15 = (com.google.android.gms.internal.measurement.C2112t) r15
            com.google.android.gms.internal.measurement.n r13 = r15.c(r14, r13)
            goto L_0x09f4
        L_0x099e:
            r12.b(r13)
            throw r3
        L_0x09a2:
            java.lang.String r13 = "NOT"
            x3.u0.F(r13, r6, r15)
            java.lang.Object r13 = r15.get(r4)
            com.google.android.gms.internal.measurement.n r13 = (com.google.android.gms.internal.measurement.C2083n) r13
            java.lang.Object r15 = r14.f18113s
            com.google.android.gms.internal.measurement.t r15 = (com.google.android.gms.internal.measurement.C2112t) r15
            com.google.android.gms.internal.measurement.n r13 = r15.c(r14, r13)
            com.google.android.gms.internal.measurement.e r14 = new com.google.android.gms.internal.measurement.e
            java.lang.Boolean r13 = r13.b()
            boolean r13 = r13.booleanValue()
            r13 = r13 ^ r6
            java.lang.Boolean r13 = java.lang.Boolean.valueOf(r13)
            r14.<init>(r13)
            r13 = r14
            goto L_0x09f4
        L_0x09c9:
            java.lang.String r13 = "AND"
            x3.u0.F(r13, r5, r15)
            java.lang.Object r13 = r15.get(r4)
            com.google.android.gms.internal.measurement.n r13 = (com.google.android.gms.internal.measurement.C2083n) r13
            java.lang.Object r0 = r14.f18113s
            com.google.android.gms.internal.measurement.t r0 = (com.google.android.gms.internal.measurement.C2112t) r0
            com.google.android.gms.internal.measurement.n r13 = r0.c(r14, r13)
            java.lang.Boolean r0 = r13.b()
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto L_0x09f4
            java.lang.Object r13 = r15.get(r6)
            com.google.android.gms.internal.measurement.n r13 = (com.google.android.gms.internal.measurement.C2083n) r13
            java.lang.Object r15 = r14.f18113s
            com.google.android.gms.internal.measurement.t r15 = (com.google.android.gms.internal.measurement.C2112t) r15
            com.google.android.gms.internal.measurement.n r13 = r15.c(r14, r13)
        L_0x09f4:
            return r13
        L_0x09f5:
            com.google.android.gms.internal.measurement.w r7 = com.google.android.gms.internal.measurement.C2127w.ADD
            com.google.android.gms.internal.measurement.w r7 = x3.u0.J(r13)
            int r7 = r7.ordinal()
            if (r7 == r5) goto L_0x0bfe
            r8 = 15
            java.lang.String r9 = "BREAK"
            if (r7 == r8) goto L_0x0bf8
            r8 = 25
            if (r7 == r8) goto L_0x0bf3
            r8 = 41
            if (r7 == r8) goto L_0x0b9f
            r8 = 54
            if (r7 == r8) goto L_0x0b98
            r8 = 57
            if (r7 == r8) goto L_0x0b73
            r8 = 19
            if (r7 == r8) goto L_0x0b4b
            r8 = 20
            if (r7 == r8) goto L_0x0b32
            r8 = 60
            if (r7 == r8) goto L_0x0a7d
            r0 = 61
            if (r7 == r0) goto L_0x0a44
            switch(r7) {
                case 11: goto L_0x0a35;
                case 12: goto L_0x0a2e;
                case 13: goto L_0x0b4b;
                default: goto L_0x0a2a;
            }
        L_0x0a2a:
            r12.b(r13)
            throw r3
        L_0x0a2e:
            x3.u0.F(r9, r4, r15)
            com.google.android.gms.internal.measurement.f r13 = com.google.android.gms.internal.measurement.C2083n.f18492i
            goto L_0x0c43
        L_0x0a35:
            com.google.android.gms.internal.measurement.D0 r13 = r14.i()
            com.google.android.gms.internal.measurement.d r14 = new com.google.android.gms.internal.measurement.d
            r14.<init>(r15)
            com.google.android.gms.internal.measurement.n r13 = r13.h(r14)
            goto L_0x0c43
        L_0x0a44:
            java.lang.String r13 = "TERNARY"
            x3.u0.F(r13, r2, r15)
            java.lang.Object r13 = r15.get(r4)
            com.google.android.gms.internal.measurement.n r13 = (com.google.android.gms.internal.measurement.C2083n) r13
            java.lang.Object r0 = r14.f18113s
            com.google.android.gms.internal.measurement.t r0 = (com.google.android.gms.internal.measurement.C2112t) r0
            com.google.android.gms.internal.measurement.n r13 = r0.c(r14, r13)
            java.lang.Boolean r13 = r13.b()
            boolean r13 = r13.booleanValue()
            java.lang.Object r0 = r14.f18113s
            com.google.android.gms.internal.measurement.t r0 = (com.google.android.gms.internal.measurement.C2112t) r0
            if (r13 == 0) goto L_0x0a71
            java.lang.Object r13 = r15.get(r6)
            com.google.android.gms.internal.measurement.n r13 = (com.google.android.gms.internal.measurement.C2083n) r13
            com.google.android.gms.internal.measurement.n r13 = r0.c(r14, r13)
            goto L_0x0c43
        L_0x0a71:
            java.lang.Object r13 = r15.get(r5)
            com.google.android.gms.internal.measurement.n r13 = (com.google.android.gms.internal.measurement.C2083n) r13
            com.google.android.gms.internal.measurement.n r13 = r0.c(r14, r13)
            goto L_0x0c43
        L_0x0a7d:
            java.lang.String r13 = "SWITCH"
            x3.u0.F(r13, r2, r15)
            java.lang.Object r13 = r15.get(r4)
            com.google.android.gms.internal.measurement.n r13 = (com.google.android.gms.internal.measurement.C2083n) r13
            java.lang.Object r2 = r14.f18113s
            com.google.android.gms.internal.measurement.t r2 = (com.google.android.gms.internal.measurement.C2112t) r2
            com.google.android.gms.internal.measurement.n r13 = r2.c(r14, r13)
            java.lang.Object r2 = r15.get(r6)
            com.google.android.gms.internal.measurement.n r2 = (com.google.android.gms.internal.measurement.C2083n) r2
            java.lang.Object r3 = r14.f18113s
            com.google.android.gms.internal.measurement.t r3 = (com.google.android.gms.internal.measurement.C2112t) r3
            com.google.android.gms.internal.measurement.n r2 = r3.c(r14, r2)
            java.lang.Object r15 = r15.get(r5)
            com.google.android.gms.internal.measurement.n r15 = (com.google.android.gms.internal.measurement.C2083n) r15
            com.google.android.gms.internal.measurement.n r15 = r3.c(r14, r15)
            boolean r5 = r2 instanceof com.google.android.gms.internal.measurement.C2033d
            if (r5 == 0) goto L_0x0b2a
            boolean r5 = r15 instanceof com.google.android.gms.internal.measurement.C2033d
            if (r5 == 0) goto L_0x0b22
            com.google.android.gms.internal.measurement.d r2 = (com.google.android.gms.internal.measurement.C2033d) r2
            com.google.android.gms.internal.measurement.d r15 = (com.google.android.gms.internal.measurement.C2033d) r15
            r5 = r4
            r7 = r5
        L_0x0ab6:
            int r8 = r2.r()
            if (r5 >= r8) goto L_0x0af0
            if (r7 != 0) goto L_0x0acf
            com.google.android.gms.internal.measurement.n r7 = r2.s(r5)
            com.google.android.gms.internal.measurement.n r7 = r3.c(r14, r7)
            boolean r7 = r13.equals(r7)
            if (r7 == 0) goto L_0x0acd
            goto L_0x0acf
        L_0x0acd:
            r7 = r4
            goto L_0x0aee
        L_0x0acf:
            com.google.android.gms.internal.measurement.n r7 = r15.s(r5)
            com.google.android.gms.internal.measurement.n r7 = r3.c(r14, r7)
            boolean r8 = r7 instanceof com.google.android.gms.internal.measurement.C2043f
            if (r8 == 0) goto L_0x0aed
            r13 = r7
            com.google.android.gms.internal.measurement.f r13 = (com.google.android.gms.internal.measurement.C2043f) r13
            java.lang.String r13 = r13.f18427s
            boolean r13 = r13.equals(r1)
            if (r13 == 0) goto L_0x0aea
            com.google.android.gms.internal.measurement.r r13 = com.google.android.gms.internal.measurement.C2083n.f18489f
            goto L_0x0c43
        L_0x0aea:
            r13 = r7
            goto L_0x0c43
        L_0x0aed:
            r7 = r6
        L_0x0aee:
            int r5 = r5 + r6
            goto L_0x0ab6
        L_0x0af0:
            int r13 = r2.r()
            int r13 = r13 + r6
            int r1 = r15.r()
            if (r13 != r1) goto L_0x0b1e
            int r13 = r2.r()
            com.google.android.gms.internal.measurement.n r13 = r15.s(r13)
            com.google.android.gms.internal.measurement.n r13 = r3.c(r14, r13)
            boolean r14 = r13 instanceof com.google.android.gms.internal.measurement.C2043f
            if (r14 == 0) goto L_0x0b1e
            r14 = r13
            com.google.android.gms.internal.measurement.f r14 = (com.google.android.gms.internal.measurement.C2043f) r14
            java.lang.String r14 = r14.f18427s
            boolean r15 = r14.equals(r0)
            if (r15 != 0) goto L_0x0c43
            java.lang.String r15 = "continue"
            boolean r14 = r14.equals(r15)
            if (r14 != 0) goto L_0x0c43
        L_0x0b1e:
            com.google.android.gms.internal.measurement.r r13 = com.google.android.gms.internal.measurement.C2083n.f18489f
            goto L_0x0c43
        L_0x0b22:
            java.lang.IllegalArgumentException r13 = new java.lang.IllegalArgumentException
            java.lang.String r14 = "Malformed SWITCH statement, case statements are not a list"
            r13.<init>(r14)
            throw r13
        L_0x0b2a:
            java.lang.IllegalArgumentException r13 = new java.lang.IllegalArgumentException
            java.lang.String r14 = "Malformed SWITCH statement, cases are not a list"
            r13.<init>(r14)
            throw r13
        L_0x0b32:
            java.lang.String r13 = "DEFINE_FUNCTION"
            x3.u0.G(r13, r5, r15)
            com.google.android.gms.internal.measurement.m r13 = c(r14, r15)
            java.lang.String r15 = r13.f18447r
            if (r15 != 0) goto L_0x0b46
            java.lang.String r15 = ""
            r14.k(r15, r13)
            goto L_0x0c43
        L_0x0b46:
            r14.k(r15, r13)
            goto L_0x0c43
        L_0x0b4b:
            boolean r13 = r15.isEmpty()
            if (r13 == 0) goto L_0x0b55
            com.google.android.gms.internal.measurement.r r13 = com.google.android.gms.internal.measurement.C2083n.f18489f
            goto L_0x0c43
        L_0x0b55:
            java.lang.Object r13 = r15.get(r4)
            com.google.android.gms.internal.measurement.n r13 = (com.google.android.gms.internal.measurement.C2083n) r13
            java.lang.Object r15 = r14.f18113s
            com.google.android.gms.internal.measurement.t r15 = (com.google.android.gms.internal.measurement.C2112t) r15
            com.google.android.gms.internal.measurement.n r13 = r15.c(r14, r13)
            boolean r15 = r13 instanceof com.google.android.gms.internal.measurement.C2033d
            if (r15 == 0) goto L_0x0b6f
            com.google.android.gms.internal.measurement.d r13 = (com.google.android.gms.internal.measurement.C2033d) r13
            com.google.android.gms.internal.measurement.n r13 = r14.h(r13)
            goto L_0x0c43
        L_0x0b6f:
            com.google.android.gms.internal.measurement.r r13 = com.google.android.gms.internal.measurement.C2083n.f18489f
            goto L_0x0c43
        L_0x0b73:
            boolean r13 = r15.isEmpty()
            if (r13 == 0) goto L_0x0b7d
            com.google.android.gms.internal.measurement.f r13 = com.google.android.gms.internal.measurement.C2083n.j
            goto L_0x0c43
        L_0x0b7d:
            java.lang.String r13 = "RETURN"
            x3.u0.F(r13, r6, r15)
            java.lang.Object r13 = r15.get(r4)
            com.google.android.gms.internal.measurement.n r13 = (com.google.android.gms.internal.measurement.C2083n) r13
            java.lang.Object r15 = r14.f18113s
            com.google.android.gms.internal.measurement.t r15 = (com.google.android.gms.internal.measurement.C2112t) r15
            com.google.android.gms.internal.measurement.n r13 = r15.c(r14, r13)
            com.google.android.gms.internal.measurement.f r14 = new com.google.android.gms.internal.measurement.f
            r14.<init>(r0, r13)
            r13 = r14
            goto L_0x0c43
        L_0x0b98:
            com.google.android.gms.internal.measurement.d r13 = new com.google.android.gms.internal.measurement.d
            r13.<init>(r15)
            goto L_0x0c43
        L_0x0b9f:
            java.lang.String r13 = "IF"
            x3.u0.G(r13, r5, r15)
            java.lang.Object r13 = r15.get(r4)
            com.google.android.gms.internal.measurement.n r13 = (com.google.android.gms.internal.measurement.C2083n) r13
            java.lang.Object r0 = r14.f18113s
            com.google.android.gms.internal.measurement.t r0 = (com.google.android.gms.internal.measurement.C2112t) r0
            com.google.android.gms.internal.measurement.n r13 = r0.c(r14, r13)
            java.lang.Object r0 = r15.get(r6)
            com.google.android.gms.internal.measurement.n r0 = (com.google.android.gms.internal.measurement.C2083n) r0
            java.lang.Object r1 = r14.f18113s
            com.google.android.gms.internal.measurement.t r1 = (com.google.android.gms.internal.measurement.C2112t) r1
            com.google.android.gms.internal.measurement.n r0 = r1.c(r14, r0)
            int r2 = r15.size()
            if (r2 <= r5) goto L_0x0bd0
            java.lang.Object r15 = r15.get(r5)
            com.google.android.gms.internal.measurement.n r15 = (com.google.android.gms.internal.measurement.C2083n) r15
            com.google.android.gms.internal.measurement.n r3 = r1.c(r14, r15)
        L_0x0bd0:
            com.google.android.gms.internal.measurement.r r15 = com.google.android.gms.internal.measurement.C2083n.f18489f
            java.lang.Boolean r13 = r13.b()
            boolean r13 = r13.booleanValue()
            if (r13 == 0) goto L_0x0be3
            com.google.android.gms.internal.measurement.d r0 = (com.google.android.gms.internal.measurement.C2033d) r0
            com.google.android.gms.internal.measurement.n r13 = r14.h(r0)
            goto L_0x0bed
        L_0x0be3:
            if (r3 == 0) goto L_0x0bec
            com.google.android.gms.internal.measurement.d r3 = (com.google.android.gms.internal.measurement.C2033d) r3
            com.google.android.gms.internal.measurement.n r13 = r14.h(r3)
            goto L_0x0bed
        L_0x0bec:
            r13 = r15
        L_0x0bed:
            boolean r14 = r13 instanceof com.google.android.gms.internal.measurement.C2043f
            if (r6 == r14) goto L_0x0c43
            r13 = r15
            goto L_0x0c43
        L_0x0bf3:
            com.google.android.gms.internal.measurement.m r13 = c(r14, r15)
            goto L_0x0c43
        L_0x0bf8:
            x3.u0.F(r9, r4, r15)
            com.google.android.gms.internal.measurement.f r13 = com.google.android.gms.internal.measurement.C2083n.f18491h
            goto L_0x0c43
        L_0x0bfe:
            java.lang.String r13 = "APPLY"
            x3.u0.F(r13, r2, r15)
            java.lang.Object r13 = r15.get(r4)
            com.google.android.gms.internal.measurement.n r13 = (com.google.android.gms.internal.measurement.C2083n) r13
            java.lang.Object r0 = r14.f18113s
            com.google.android.gms.internal.measurement.t r0 = (com.google.android.gms.internal.measurement.C2112t) r0
            com.google.android.gms.internal.measurement.n r13 = r0.c(r14, r13)
            java.lang.Object r0 = r15.get(r6)
            com.google.android.gms.internal.measurement.n r0 = (com.google.android.gms.internal.measurement.C2083n) r0
            java.lang.Object r1 = r14.f18113s
            com.google.android.gms.internal.measurement.t r1 = (com.google.android.gms.internal.measurement.C2112t) r1
            com.google.android.gms.internal.measurement.n r0 = r1.c(r14, r0)
            java.lang.String r0 = r0.j()
            java.lang.Object r15 = r15.get(r5)
            com.google.android.gms.internal.measurement.n r15 = (com.google.android.gms.internal.measurement.C2083n) r15
            com.google.android.gms.internal.measurement.n r15 = r1.c(r14, r15)
            boolean r1 = r15 instanceof com.google.android.gms.internal.measurement.C2033d
            if (r1 == 0) goto L_0x0c4c
            boolean r1 = r0.isEmpty()
            if (r1 != 0) goto L_0x0c44
            com.google.android.gms.internal.measurement.d r15 = (com.google.android.gms.internal.measurement.C2033d) r15
            java.util.List r15 = r15.p()
            java.util.ArrayList r15 = (java.util.ArrayList) r15
            com.google.android.gms.internal.measurement.n r13 = r13.n(r0, r14, r15)
        L_0x0c43:
            return r13
        L_0x0c44:
            java.lang.IllegalArgumentException r13 = new java.lang.IllegalArgumentException
            java.lang.String r14 = "Function name for apply is undefined"
            r13.<init>(r14)
            throw r13
        L_0x0c4c:
            java.lang.IllegalArgumentException r13 = new java.lang.IllegalArgumentException
            java.lang.Class r14 = r15.getClass()
            java.lang.String r14 = r14.getCanonicalName()
            java.lang.String r15 = "Function arguments for Apply are not a list found "
            java.lang.String r14 = A.d.j(r15, r14)
            r13.<init>(r14)
            throw r13
        L_0x0c60:
            com.google.android.gms.internal.measurement.w r0 = x3.u0.J(r13)
            java.lang.String r0 = r0.name()
            x3.u0.F(r0, r5, r15)
            java.lang.Object r0 = r15.get(r4)
            com.google.android.gms.internal.measurement.n r0 = (com.google.android.gms.internal.measurement.C2083n) r0
            java.lang.Object r1 = r14.f18113s
            com.google.android.gms.internal.measurement.t r1 = (com.google.android.gms.internal.measurement.C2112t) r1
            com.google.android.gms.internal.measurement.n r0 = r1.c(r14, r0)
            java.lang.Object r15 = r15.get(r6)
            com.google.android.gms.internal.measurement.n r15 = (com.google.android.gms.internal.measurement.C2083n) r15
            java.lang.Object r1 = r14.f18113s
            com.google.android.gms.internal.measurement.t r1 = (com.google.android.gms.internal.measurement.C2112t) r1
            com.google.android.gms.internal.measurement.n r14 = r1.c(r14, r15)
            com.google.android.gms.internal.measurement.w r15 = x3.u0.J(r13)
            int r15 = r15.ordinal()
            r1 = 23
            if (r15 == r1) goto L_0x0cca
            r1 = 48
            if (r15 == r1) goto L_0x0cc5
            r1 = 42
            if (r15 == r1) goto L_0x0cc0
            r1 = 43
            if (r15 == r1) goto L_0x0cbb
            switch(r15) {
                case 37: goto L_0x0cb6;
                case 38: goto L_0x0cb1;
                case 39: goto L_0x0cac;
                case 40: goto L_0x0ca6;
                default: goto L_0x0ca2;
            }
        L_0x0ca2:
            r12.b(r13)
            throw r3
        L_0x0ca6:
            boolean r13 = x3.u0.K(r0, r14)
        L_0x0caa:
            r13 = r13 ^ r6
            goto L_0x0cce
        L_0x0cac:
            boolean r13 = x3.u0.K(r0, r14)
            goto L_0x0cce
        L_0x0cb1:
            boolean r13 = h(r14, r0)
            goto L_0x0cce
        L_0x0cb6:
            boolean r13 = d(r14, r0)
            goto L_0x0cce
        L_0x0cbb:
            boolean r13 = h(r0, r14)
            goto L_0x0cce
        L_0x0cc0:
            boolean r13 = d(r0, r14)
            goto L_0x0cce
        L_0x0cc5:
            boolean r13 = f(r0, r14)
            goto L_0x0caa
        L_0x0cca:
            boolean r13 = f(r0, r14)
        L_0x0cce:
            if (r13 == 0) goto L_0x0cd3
            com.google.android.gms.internal.measurement.e r13 = com.google.android.gms.internal.measurement.C2083n.f18493k
            goto L_0x0cd5
        L_0x0cd3:
            com.google.android.gms.internal.measurement.e r13 = com.google.android.gms.internal.measurement.C2083n.f18494l
        L_0x0cd5:
            return r13
        L_0x0cd6:
            com.google.android.gms.internal.measurement.w r0 = com.google.android.gms.internal.measurement.C2127w.ADD
            com.google.android.gms.internal.measurement.w r0 = x3.u0.J(r13)
            int r0 = r0.ordinal()
            r1 = 31
            switch(r0) {
                case 4: goto L_0x0e83;
                case 5: goto L_0x0e3b;
                case 6: goto L_0x0e0f;
                case 7: goto L_0x0dc9;
                case 8: goto L_0x0d80;
                case 9: goto L_0x0d2f;
                case 10: goto L_0x0ce9;
                default: goto L_0x0ce5;
            }
        L_0x0ce5:
            r12.b(r13)
            throw r3
        L_0x0ce9:
            java.lang.String r13 = "BITWISE_XOR"
            x3.u0.F(r13, r5, r15)
            java.lang.Object r13 = r15.get(r4)
            com.google.android.gms.internal.measurement.n r13 = (com.google.android.gms.internal.measurement.C2083n) r13
            java.lang.Object r0 = r14.f18113s
            com.google.android.gms.internal.measurement.t r0 = (com.google.android.gms.internal.measurement.C2112t) r0
            com.google.android.gms.internal.measurement.n r13 = r0.c(r14, r13)
            java.lang.Double r13 = r13.h()
            double r0 = r13.doubleValue()
            int r13 = x3.u0.L(r0)
            java.lang.Object r15 = r15.get(r6)
            com.google.android.gms.internal.measurement.n r15 = (com.google.android.gms.internal.measurement.C2083n) r15
            java.lang.Object r0 = r14.f18113s
            com.google.android.gms.internal.measurement.t r0 = (com.google.android.gms.internal.measurement.C2112t) r0
            com.google.android.gms.internal.measurement.n r14 = r0.c(r14, r15)
            java.lang.Double r14 = r14.h()
            double r14 = r14.doubleValue()
            int r14 = x3.u0.L(r14)
            r13 = r13 ^ r14
            double r13 = (double) r13
            com.google.android.gms.internal.measurement.g r15 = new com.google.android.gms.internal.measurement.g
            java.lang.Double r13 = java.lang.Double.valueOf(r13)
            r15.<init>(r13)
            goto L_0x0ec7
        L_0x0d2f:
            java.lang.String r13 = "BITWISE_UNSIGNED_RIGHT_SHIFT"
            x3.u0.F(r13, r5, r15)
            java.lang.Object r13 = r15.get(r4)
            com.google.android.gms.internal.measurement.n r13 = (com.google.android.gms.internal.measurement.C2083n) r13
            java.lang.Object r0 = r14.f18113s
            com.google.android.gms.internal.measurement.t r0 = (com.google.android.gms.internal.measurement.C2112t) r0
            com.google.android.gms.internal.measurement.n r13 = r0.c(r14, r13)
            java.lang.Double r13 = r13.h()
            double r3 = r13.doubleValue()
            int r13 = x3.u0.L(r3)
            long r3 = (long) r13
            r7 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r3 = r3 & r7
            java.lang.Object r13 = r15.get(r6)
            com.google.android.gms.internal.measurement.n r13 = (com.google.android.gms.internal.measurement.C2083n) r13
            java.lang.Object r15 = r14.f18113s
            com.google.android.gms.internal.measurement.t r15 = (com.google.android.gms.internal.measurement.C2112t) r15
            com.google.android.gms.internal.measurement.n r13 = r15.c(r14, r13)
            java.lang.Double r13 = r13.h()
            double r13 = r13.doubleValue()
            int r13 = x3.u0.L(r13)
            long r13 = (long) r13
            long r13 = r13 & r1
            int r13 = (int) r13
            long r13 = r3 >>> r13
            double r13 = (double) r13
            com.google.android.gms.internal.measurement.g r15 = new com.google.android.gms.internal.measurement.g
            java.lang.Double r13 = java.lang.Double.valueOf(r13)
            r15.<init>(r13)
            goto L_0x0ec7
        L_0x0d80:
            java.lang.String r13 = "BITWISE_RIGHT_SHIFT"
            x3.u0.F(r13, r5, r15)
            java.lang.Object r13 = r15.get(r4)
            com.google.android.gms.internal.measurement.n r13 = (com.google.android.gms.internal.measurement.C2083n) r13
            java.lang.Object r0 = r14.f18113s
            com.google.android.gms.internal.measurement.t r0 = (com.google.android.gms.internal.measurement.C2112t) r0
            com.google.android.gms.internal.measurement.n r13 = r0.c(r14, r13)
            java.lang.Double r13 = r13.h()
            double r3 = r13.doubleValue()
            int r13 = x3.u0.L(r3)
            java.lang.Object r15 = r15.get(r6)
            com.google.android.gms.internal.measurement.n r15 = (com.google.android.gms.internal.measurement.C2083n) r15
            java.lang.Object r0 = r14.f18113s
            com.google.android.gms.internal.measurement.t r0 = (com.google.android.gms.internal.measurement.C2112t) r0
            com.google.android.gms.internal.measurement.n r14 = r0.c(r14, r15)
            java.lang.Double r14 = r14.h()
            double r14 = r14.doubleValue()
            int r14 = x3.u0.L(r14)
            long r14 = (long) r14
            long r14 = r14 & r1
            int r14 = (int) r14
            int r13 = r13 >> r14
            double r13 = (double) r13
            com.google.android.gms.internal.measurement.g r15 = new com.google.android.gms.internal.measurement.g
            java.lang.Double r13 = java.lang.Double.valueOf(r13)
            r15.<init>(r13)
            goto L_0x0ec7
        L_0x0dc9:
            java.lang.String r13 = "BITWISE_OR"
            x3.u0.F(r13, r5, r15)
            java.lang.Object r13 = r15.get(r4)
            com.google.android.gms.internal.measurement.n r13 = (com.google.android.gms.internal.measurement.C2083n) r13
            java.lang.Object r0 = r14.f18113s
            com.google.android.gms.internal.measurement.t r0 = (com.google.android.gms.internal.measurement.C2112t) r0
            com.google.android.gms.internal.measurement.n r13 = r0.c(r14, r13)
            java.lang.Double r13 = r13.h()
            double r0 = r13.doubleValue()
            int r13 = x3.u0.L(r0)
            java.lang.Object r15 = r15.get(r6)
            com.google.android.gms.internal.measurement.n r15 = (com.google.android.gms.internal.measurement.C2083n) r15
            java.lang.Object r0 = r14.f18113s
            com.google.android.gms.internal.measurement.t r0 = (com.google.android.gms.internal.measurement.C2112t) r0
            com.google.android.gms.internal.measurement.n r14 = r0.c(r14, r15)
            java.lang.Double r14 = r14.h()
            double r14 = r14.doubleValue()
            int r14 = x3.u0.L(r14)
            r13 = r13 | r14
            double r13 = (double) r13
            com.google.android.gms.internal.measurement.g r15 = new com.google.android.gms.internal.measurement.g
            java.lang.Double r13 = java.lang.Double.valueOf(r13)
            r15.<init>(r13)
            goto L_0x0ec7
        L_0x0e0f:
            java.lang.String r13 = "BITWISE_NOT"
            x3.u0.F(r13, r6, r15)
            java.lang.Object r13 = r15.get(r4)
            com.google.android.gms.internal.measurement.n r13 = (com.google.android.gms.internal.measurement.C2083n) r13
            java.lang.Object r15 = r14.f18113s
            com.google.android.gms.internal.measurement.t r15 = (com.google.android.gms.internal.measurement.C2112t) r15
            com.google.android.gms.internal.measurement.n r13 = r15.c(r14, r13)
            java.lang.Double r13 = r13.h()
            double r13 = r13.doubleValue()
            int r13 = x3.u0.L(r13)
            int r13 = ~r13
            double r13 = (double) r13
            com.google.android.gms.internal.measurement.g r15 = new com.google.android.gms.internal.measurement.g
            java.lang.Double r13 = java.lang.Double.valueOf(r13)
            r15.<init>(r13)
            goto L_0x0ec7
        L_0x0e3b:
            java.lang.String r13 = "BITWISE_LEFT_SHIFT"
            x3.u0.F(r13, r5, r15)
            java.lang.Object r13 = r15.get(r4)
            com.google.android.gms.internal.measurement.n r13 = (com.google.android.gms.internal.measurement.C2083n) r13
            java.lang.Object r0 = r14.f18113s
            com.google.android.gms.internal.measurement.t r0 = (com.google.android.gms.internal.measurement.C2112t) r0
            com.google.android.gms.internal.measurement.n r13 = r0.c(r14, r13)
            java.lang.Double r13 = r13.h()
            double r3 = r13.doubleValue()
            int r13 = x3.u0.L(r3)
            java.lang.Object r15 = r15.get(r6)
            com.google.android.gms.internal.measurement.n r15 = (com.google.android.gms.internal.measurement.C2083n) r15
            java.lang.Object r0 = r14.f18113s
            com.google.android.gms.internal.measurement.t r0 = (com.google.android.gms.internal.measurement.C2112t) r0
            com.google.android.gms.internal.measurement.n r14 = r0.c(r14, r15)
            java.lang.Double r14 = r14.h()
            double r14 = r14.doubleValue()
            int r14 = x3.u0.L(r14)
            long r14 = (long) r14
            long r14 = r14 & r1
            int r14 = (int) r14
            int r13 = r13 << r14
            double r13 = (double) r13
            com.google.android.gms.internal.measurement.g r15 = new com.google.android.gms.internal.measurement.g
            java.lang.Double r13 = java.lang.Double.valueOf(r13)
            r15.<init>(r13)
            goto L_0x0ec7
        L_0x0e83:
            java.lang.String r13 = "BITWISE_AND"
            x3.u0.F(r13, r5, r15)
            java.lang.Object r13 = r15.get(r4)
            com.google.android.gms.internal.measurement.n r13 = (com.google.android.gms.internal.measurement.C2083n) r13
            java.lang.Object r0 = r14.f18113s
            com.google.android.gms.internal.measurement.t r0 = (com.google.android.gms.internal.measurement.C2112t) r0
            com.google.android.gms.internal.measurement.n r13 = r0.c(r14, r13)
            java.lang.Double r13 = r13.h()
            double r0 = r13.doubleValue()
            int r13 = x3.u0.L(r0)
            java.lang.Object r15 = r15.get(r6)
            com.google.android.gms.internal.measurement.n r15 = (com.google.android.gms.internal.measurement.C2083n) r15
            java.lang.Object r0 = r14.f18113s
            com.google.android.gms.internal.measurement.t r0 = (com.google.android.gms.internal.measurement.C2112t) r0
            com.google.android.gms.internal.measurement.n r14 = r0.c(r14, r15)
            java.lang.Double r14 = r14.h()
            double r14 = r14.doubleValue()
            int r14 = x3.u0.L(r14)
            r13 = r13 & r14
            double r13 = (double) r13
            com.google.android.gms.internal.measurement.g r15 = new com.google.android.gms.internal.measurement.g
            java.lang.Double r13 = java.lang.Double.valueOf(r13)
            r15.<init>(r13)
        L_0x0ec7:
            return r15
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.measurement.C2107s.a(java.lang.String, com.google.android.gms.internal.measurement.D0, java.util.ArrayList):com.google.android.gms.internal.measurement.n");
    }

    public final void b(String str) {
        if (this.f18524a.contains(u0.J(str))) {
            throw new UnsupportedOperationException("Command not implemented: ".concat(String.valueOf(str)));
        }
        throw new IllegalArgumentException("Command not supported");
    }
}
