package j$.time.chrono;

import j$.time.DayOfWeek;
import j$.time.c;
import j$.time.format.y;
import j$.time.temporal.a;
import j$.time.temporal.b;
import j$.time.temporal.o;
import j$.time.temporal.p;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* renamed from: j$.time.chrono.a  reason: case insensitive filesystem */
public abstract class C2967a implements l {

    /* renamed from: a  reason: collision with root package name */
    private static final ConcurrentHashMap f23289a = new ConcurrentHashMap();

    /* renamed from: b  reason: collision with root package name */
    private static final ConcurrentHashMap f23290b = new ConcurrentHashMap();

    /* renamed from: c  reason: collision with root package name */
    public static final /* synthetic */ int f23291c = 0;

    public final int compareTo(Object obj) {
        return s().compareTo(((l) obj).s());
    }

    static {
        new Locale("ja", "JP", "JP");
    }

    static l C(C2967a aVar, String str) {
        String R6;
        l lVar = (l) f23289a.putIfAbsent(str, aVar);
        if (lVar == null && (R6 = aVar.R()) != null) {
            f23290b.putIfAbsent(R6, aVar);
        }
        return lVar;
    }

    /* JADX WARNING: Removed duplicated region for block: B:23:0x0094  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    static j$.time.chrono.l r(java.lang.String r4) {
        /*
            java.lang.String r0 = "id"
            java.util.Objects.requireNonNull(r4, r0)
        L_0x0005:
            java.util.concurrent.ConcurrentHashMap r0 = f23289a
            java.lang.Object r1 = r0.get(r4)
            j$.time.chrono.l r1 = (j$.time.chrono.l) r1
            if (r1 != 0) goto L_0x0017
            java.util.concurrent.ConcurrentHashMap r1 = f23290b
            java.lang.Object r1 = r1.get(r4)
            j$.time.chrono.l r1 = (j$.time.chrono.l) r1
        L_0x0017:
            if (r1 == 0) goto L_0x001a
            return r1
        L_0x001a:
            java.lang.String r1 = "ISO"
            java.lang.Object r0 = r0.get(r1)
            if (r0 != 0) goto L_0x0084
            j$.time.chrono.o r0 = j$.time.chrono.o.f23307m
            java.lang.String r2 = r0.s()
            C(r0, r2)
            j$.time.chrono.v r0 = j$.time.chrono.v.f23325d
            java.lang.String r2 = r0.s()
            C(r0, r2)
            j$.time.chrono.A r0 = j$.time.chrono.A.f23278d
            java.lang.String r2 = r0.s()
            C(r0, r2)
            j$.time.chrono.G r0 = j$.time.chrono.G.f23285d
            java.lang.String r2 = r0.s()
            C(r0, r2)
            r0 = 0
            j$.time.chrono.a[] r0 = new j$.time.chrono.C2967a[r0]     // Catch:{ all -> 0x0079 }
            java.util.List r0 = java.util.Arrays.asList(r0)     // Catch:{ all -> 0x0079 }
            java.util.Iterator r0 = r0.iterator()     // Catch:{ all -> 0x0079 }
        L_0x0051:
            boolean r2 = r0.hasNext()
            if (r2 == 0) goto L_0x006f
            java.lang.Object r2 = r0.next()
            j$.time.chrono.a r2 = (j$.time.chrono.C2967a) r2
            java.lang.String r3 = r2.s()
            boolean r3 = r3.equals(r1)
            if (r3 != 0) goto L_0x0051
            java.lang.String r3 = r2.s()
            C(r2, r3)
            goto L_0x0051
        L_0x006f:
            j$.time.chrono.s r0 = j$.time.chrono.s.f23322d
            java.lang.String r1 = r0.s()
            C(r0, r1)
            goto L_0x0005
        L_0x0079:
            r4 = move-exception
            java.util.ServiceConfigurationError r0 = new java.util.ServiceConfigurationError
            java.lang.String r1 = r4.getMessage()
            r0.<init>(r1, r4)
            throw r0
        L_0x0084:
            java.lang.Class<j$.time.chrono.l> r0 = j$.time.chrono.l.class
            java.util.ServiceLoader r0 = java.util.ServiceLoader.load(r0)
            java.util.Iterator r0 = r0.iterator()
        L_0x008e:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L_0x00af
            java.lang.Object r1 = r0.next()
            j$.time.chrono.l r1 = (j$.time.chrono.l) r1
            java.lang.String r2 = r1.s()
            boolean r2 = r4.equals(r2)
            if (r2 != 0) goto L_0x00ae
            java.lang.String r2 = r1.R()
            boolean r2 = r4.equals(r2)
            if (r2 == 0) goto L_0x008e
        L_0x00ae:
            return r1
        L_0x00af:
            j$.time.c r0 = new j$.time.c
            java.lang.String r1 = "Unknown chronology: "
            java.lang.String r4 = r1.concat(r4)
            r0.<init>(r4)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: j$.time.chrono.C2967a.r(java.lang.String):j$.time.chrono.l");
    }

    protected C2967a() {
    }

    public C2968b P(Map map, y yVar) {
        Map map2 = map;
        y yVar2 = yVar;
        a aVar = a.EPOCH_DAY;
        if (map2.containsKey(aVar)) {
            return q(((Long) map2.remove(aVar)).longValue());
        }
        S(map, yVar);
        C2968b W6 = W(map, yVar);
        if (W6 != null) {
            return W6;
        }
        a aVar2 = a.YEAR;
        if (!map2.containsKey(aVar2)) {
            return null;
        }
        a aVar3 = a.MONTH_OF_YEAR;
        if (map2.containsKey(aVar3)) {
            if (map2.containsKey(a.DAY_OF_MONTH)) {
                return T(map, yVar);
            }
            a aVar4 = a.ALIGNED_WEEK_OF_MONTH;
            if (map2.containsKey(aVar4)) {
                a aVar5 = a.ALIGNED_DAY_OF_WEEK_IN_MONTH;
                if (map2.containsKey(aVar5)) {
                    int a6 = U(aVar2).a(((Long) map2.remove(aVar2)).longValue(), aVar2);
                    if (yVar2 == y.LENIENT) {
                        long subtractExact = Math.subtractExact(((Long) map2.remove(aVar3)).longValue(), 1);
                        long subtractExact2 = Math.subtractExact(((Long) map2.remove(aVar4)).longValue(), 1);
                        return G(a6, 1, 1).d(subtractExact, b.MONTHS).d(subtractExact2, b.WEEKS).d(Math.subtractExact(((Long) map2.remove(aVar5)).longValue(), 1), b.DAYS);
                    }
                    int a7 = U(aVar3).a(((Long) map2.remove(aVar3)).longValue(), aVar3);
                    int a8 = U(aVar4).a(((Long) map2.remove(aVar4)).longValue(), aVar4);
                    C2968b d6 = G(a6, a7, 1).d((long) ((U(aVar5).a(((Long) map2.remove(aVar5)).longValue(), aVar5) - 1) + ((a8 - 1) * 7)), b.DAYS);
                    if (yVar2 != y.STRICT || d6.i(aVar3) == a7) {
                        return d6;
                    }
                    throw new RuntimeException("Strict mode rejected resolved date as it is in a different month");
                }
                a aVar6 = a.DAY_OF_WEEK;
                if (map2.containsKey(aVar6)) {
                    int a9 = U(aVar2).a(((Long) map2.remove(aVar2)).longValue(), aVar2);
                    if (yVar2 == y.LENIENT) {
                        return J(G(a9, 1, 1), Math.subtractExact(((Long) map2.remove(aVar3)).longValue(), 1), Math.subtractExact(((Long) map2.remove(aVar4)).longValue(), 1), Math.subtractExact(((Long) map2.remove(aVar6)).longValue(), 1));
                    }
                    int a10 = U(aVar3).a(((Long) map2.remove(aVar3)).longValue(), aVar3);
                    C2968b m6 = G(a9, a10, 1).d((long) ((U(aVar4).a(((Long) map2.remove(aVar4)).longValue(), aVar4) - 1) * 7), b.DAYS).m(new o(DayOfWeek.r(U(aVar6).a(((Long) map2.remove(aVar6)).longValue(), aVar6)).p(), 0));
                    if (yVar2 != y.STRICT || m6.i(aVar3) == a10) {
                        return m6;
                    }
                    throw new RuntimeException("Strict mode rejected resolved date as it is in a different month");
                }
            }
        }
        a aVar7 = a.DAY_OF_YEAR;
        if (map2.containsKey(aVar7)) {
            int a11 = U(aVar2).a(((Long) map2.remove(aVar2)).longValue(), aVar2);
            if (yVar2 != y.LENIENT) {
                return A(a11, U(aVar7).a(((Long) map2.remove(aVar7)).longValue(), aVar7));
            }
            return A(a11, 1).d(Math.subtractExact(((Long) map2.remove(aVar7)).longValue(), 1), b.DAYS);
        }
        a aVar8 = a.ALIGNED_WEEK_OF_YEAR;
        if (!map2.containsKey(aVar8)) {
            return null;
        }
        a aVar9 = a.ALIGNED_DAY_OF_WEEK_IN_YEAR;
        if (map2.containsKey(aVar9)) {
            int a12 = U(aVar2).a(((Long) map2.remove(aVar2)).longValue(), aVar2);
            if (yVar2 == y.LENIENT) {
                long subtractExact3 = Math.subtractExact(((Long) map2.remove(aVar8)).longValue(), 1);
                return A(a12, 1).d(subtractExact3, b.WEEKS).d(Math.subtractExact(((Long) map2.remove(aVar9)).longValue(), 1), b.DAYS);
            }
            int a13 = U(aVar8).a(((Long) map2.remove(aVar8)).longValue(), aVar8);
            C2968b d7 = A(a12, 1).d((long) ((U(aVar9).a(((Long) map2.remove(aVar9)).longValue(), aVar9) - 1) + ((a13 - 1) * 7)), b.DAYS);
            if (yVar2 != y.STRICT || d7.i(aVar2) == a12) {
                return d7;
            }
            throw new RuntimeException("Strict mode rejected resolved date as it is in a different year");
        }
        a aVar10 = a.DAY_OF_WEEK;
        if (!map2.containsKey(aVar10)) {
            return null;
        }
        int a14 = U(aVar2).a(((Long) map2.remove(aVar2)).longValue(), aVar2);
        if (yVar2 == y.LENIENT) {
            return J(A(a14, 1), 0, Math.subtractExact(((Long) map2.remove(aVar8)).longValue(), 1), Math.subtractExact(((Long) map2.remove(aVar10)).longValue(), 1));
        }
        C2968b m7 = A(a14, 1).d((long) ((U(aVar8).a(((Long) map2.remove(aVar8)).longValue(), aVar8) - 1) * 7), b.DAYS).m(new o(DayOfWeek.r(U(aVar10).a(((Long) map2.remove(aVar10)).longValue(), aVar10)).p(), 0));
        if (yVar2 != y.STRICT || m7.i(aVar2) == a14) {
            return m7;
        }
        throw new RuntimeException("Strict mode rejected resolved date as it is in a different year");
    }

    /* access modifiers changed from: package-private */
    public void S(Map map, y yVar) {
        a aVar = a.PROLEPTIC_MONTH;
        Long l5 = (Long) map.remove(aVar);
        if (l5 != null) {
            if (yVar != y.LENIENT) {
                aVar.a0(l5.longValue());
            }
            C2968b b6 = L().b(1, a.DAY_OF_MONTH).b(l5.longValue(), aVar);
            a aVar2 = a.MONTH_OF_YEAR;
            p(map, aVar2, (long) b6.i(aVar2));
            a aVar3 = a.YEAR;
            p(map, aVar3, (long) b6.i(aVar3));
        }
    }

    /* access modifiers changed from: package-private */
    public C2968b W(Map map, y yVar) {
        int i6;
        a aVar = a.YEAR_OF_ERA;
        Long l5 = (Long) map.remove(aVar);
        if (l5 != null) {
            a aVar2 = a.ERA;
            Long l6 = (Long) map.remove(aVar2);
            if (yVar != y.LENIENT) {
                i6 = U(aVar).a(l5.longValue(), aVar);
            } else {
                i6 = Math.toIntExact(l5.longValue());
            }
            if (l6 != null) {
                p(map, a.YEAR, (long) w(N(U(aVar2).a(l6.longValue(), aVar2)), i6));
                return null;
            }
            a aVar3 = a.YEAR;
            if (map.containsKey(aVar3)) {
                p(map, aVar3, (long) w(A(U(aVar3).a(((Long) map.get(aVar3)).longValue(), aVar3), 1).u(), i6));
                return null;
            } else if (yVar == y.STRICT) {
                map.put(aVar, l5);
                return null;
            } else {
                List D5 = D();
                if (D5.isEmpty()) {
                    p(map, aVar3, (long) i6);
                    return null;
                }
                p(map, aVar3, (long) w((m) D5.get(D5.size() - 1), i6));
                return null;
            }
        } else {
            a aVar4 = a.ERA;
            if (!map.containsKey(aVar4)) {
                return null;
            }
            U(aVar4).b(((Long) map.get(aVar4)).longValue(), aVar4);
            return null;
        }
    }

    /* access modifiers changed from: package-private */
    public C2968b T(Map map, y yVar) {
        a aVar = a.YEAR;
        int a6 = U(aVar).a(((Long) map.remove(aVar)).longValue(), aVar);
        if (yVar == y.LENIENT) {
            long subtractExact = Math.subtractExact(((Long) map.remove(a.MONTH_OF_YEAR)).longValue(), 1);
            return G(a6, 1, 1).d(subtractExact, b.MONTHS).d(Math.subtractExact(((Long) map.remove(a.DAY_OF_MONTH)).longValue(), 1), b.DAYS);
        }
        a aVar2 = a.MONTH_OF_YEAR;
        int a7 = U(aVar2).a(((Long) map.remove(aVar2)).longValue(), aVar2);
        a aVar3 = a.DAY_OF_MONTH;
        int a8 = U(aVar3).a(((Long) map.remove(aVar3)).longValue(), aVar3);
        if (yVar != y.SMART) {
            return G(a6, a7, a8);
        }
        try {
            return G(a6, a7, a8);
        } catch (c unused) {
            return G(a6, a7, 1).m(new p(0));
        }
    }

    static C2968b J(C2968b bVar, long j, long j5, long j6) {
        long j7;
        C2968b d6 = bVar.d(j, b.MONTHS);
        b bVar2 = b.WEEKS;
        C2968b d7 = d6.d(j5, bVar2);
        if (j6 > 7) {
            long j8 = j6 - 1;
            d7 = d7.d(j8 / 7, bVar2);
            j7 = j8 % 7;
        } else {
            if (j6 < 1) {
                d7 = d7.d(Math.subtractExact(j6, 7) / 7, bVar2);
                j7 = (j6 + 6) % 7;
            }
            return d7.m(new o(DayOfWeek.r((int) j6).p(), 0));
        }
        j6 = j7 + 1;
        return d7.m(new o(DayOfWeek.r((int) j6).p(), 0));
    }

    static void p(Map map, a aVar, long j) {
        Long l5 = (Long) map.get(aVar);
        if (l5 == null || l5.longValue() == j) {
            map.put(aVar, Long.valueOf(j));
            return;
        }
        throw new RuntimeException("Conflict found: " + aVar + " " + l5 + " differs from " + aVar + " " + j);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C2967a) && s().compareTo(((C2967a) obj).s()) == 0;
    }

    public final int hashCode() {
        return getClass().hashCode() ^ s().hashCode();
    }

    public final String toString() {
        return s();
    }
}
