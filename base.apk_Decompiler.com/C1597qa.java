package com.google.android.gms.internal.ads;

import android.util.Pair;

/* renamed from: com.google.android.gms.internal.ads.qa  reason: case insensitive filesystem */
public abstract class C1597qa {

    /* renamed from: a  reason: collision with root package name */
    public static final H9 f16093a = new Object();

    /* JADX WARNING: type inference failed for: r0v0, types: [com.google.android.gms.internal.ads.H9, java.lang.Object] */
    static {
        int i6 = So.f11890a;
        Integer.toString(0, 36);
        Integer.toString(1, 36);
        Integer.toString(2, 36);
    }

    public abstract int a(Object obj);

    public abstract int b();

    public abstract int c();

    public abstract Q9 d(int i6, Q9 q9, boolean z3);

    public abstract C1115fa e(int i6, C1115fa faVar, long j);

    public final boolean equals(Object obj) {
        int h6;
        if (this != obj) {
            if (obj instanceof C1597qa) {
                C1597qa qaVar = (C1597qa) obj;
                if (qaVar.c() == c() && qaVar.b() == b()) {
                    C1115fa faVar = new C1115fa();
                    Q9 q9 = new Q9();
                    C1115fa faVar2 = new C1115fa();
                    Q9 q92 = new Q9();
                    int i6 = 0;
                    while (true) {
                        if (i6 >= c()) {
                            int i7 = 0;
                            while (true) {
                                if (i7 >= b()) {
                                    int g6 = g(true);
                                    if (g6 == qaVar.g(true) && (h6 = h(true)) == qaVar.h(true)) {
                                        while (g6 != h6) {
                                            int j = j(g6, true, 0);
                                            if (j == qaVar.j(g6, true, 0)) {
                                                g6 = j;
                                            }
                                        }
                                    }
                                } else if (!d(i7, q9, true).equals(qaVar.d(i7, q92, true))) {
                                    break;
                                } else {
                                    i7++;
                                }
                            }
                        } else if (!e(i6, faVar, 0).equals(qaVar.e(i6, faVar2, 0))) {
                            break;
                        } else {
                            i6++;
                        }
                    }
                }
            }
            return false;
        }
        return true;
    }

    public abstract Object f(int i6);

    public int g(boolean z3) {
        if (o()) {
            return -1;
        }
        return 0;
    }

    public int h(boolean z3) {
        if (o()) {
            return -1;
        }
        return c() - 1;
    }

    public final int hashCode() {
        int i6;
        C1115fa faVar = new C1115fa();
        Q9 q9 = new Q9();
        int c2 = c() + 217;
        int i7 = 0;
        while (true) {
            i6 = c2 * 31;
            if (i7 >= c()) {
                break;
            }
            c2 = i6 + e(i7, faVar, 0).hashCode();
            i7++;
        }
        int b6 = b() + i6;
        for (int i8 = 0; i8 < b(); i8++) {
            b6 = (b6 * 31) + d(i8, q9, true).hashCode();
        }
        int g6 = g(true);
        while (g6 != -1) {
            b6 = (b6 * 31) + g6;
            g6 = j(g6, true, 0);
        }
        return b6;
    }

    public final int i(int i6, Q9 q9, C1115fa faVar, int i7, boolean z3) {
        int i8 = d(i6, q9, false).f11488c;
        if (e(i8, faVar, 0).f14152l != i6) {
            return i6 + 1;
        }
        int j = j(i8, z3, i7);
        if (j == -1) {
            return -1;
        }
        return e(j, faVar, 0).f14151k;
    }

    public int j(int i6, boolean z3, int i7) {
        if (i7 != 0) {
            if (i7 == 1) {
                return i6;
            }
            if (i7 != 2) {
                throw new IllegalStateException();
            } else if (i6 == h(z3)) {
                return g(z3);
            } else {
                return i6 + 1;
            }
        } else if (i6 == h(z3)) {
            return -1;
        } else {
            return i6 + 1;
        }
    }

    public int k(int i6) {
        if (i6 == g(false)) {
            return -1;
        }
        return i6 - 1;
    }

    public final Pair l(C1115fa faVar, Q9 q9, int i6, long j) {
        Pair m6 = m(faVar, q9, i6, j, 0);
        m6.getClass();
        return m6;
    }

    public final Pair m(C1115fa faVar, Q9 q9, int i6, long j, long j5) {
        C7.m(i6, c());
        e(i6, faVar, j5);
        if (j == -9223372036854775807L) {
            faVar.getClass();
            j = 0;
        }
        int i7 = faVar.f14151k;
        d(i7, q9, false);
        while (i7 < faVar.f14152l) {
            q9.getClass();
            int i8 = (j > 0 ? 1 : (j == 0 ? 0 : -1));
            if (i8 == 0) {
                break;
            }
            int i9 = i7 + 1;
            d(i9, q9, false).getClass();
            if (i8 < 0) {
                break;
            }
            i7 = i9;
        }
        d(i7, q9, true);
        q9.getClass();
        long j6 = q9.f11489d;
        if (j6 != -9223372036854775807L) {
            j = Math.min(j, j6 - 1);
        }
        long max = Math.max(0, j);
        Object obj = q9.f11487b;
        obj.getClass();
        return Pair.create(obj, Long.valueOf(max));
    }

    public Q9 n(Object obj, Q9 q9) {
        return d(a(obj), q9, true);
    }

    public final boolean o() {
        if (c() == 0) {
            return true;
        }
        return false;
    }
}
