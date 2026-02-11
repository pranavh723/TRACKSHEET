package g1;

import D0.c;
import Y0.C0458a;
import Y0.C0462e;
import Y0.C0466i;
import Y0.C0468k;
import Y0.I;
import Y4.l;
import android.support.v4.media.session.b;
import d5.a;
import e5.C2250c;
import n5.h;
import v0.u;
import x3.u0;

/* renamed from: g1.c  reason: case insensitive filesystem */
public final class C2296c {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f19524a;

    public /* synthetic */ C2296c(int i6) {
        this.f19524a = i6;
    }

    public static final Object b(u uVar, String str, C2250c cVar) {
        Object a6 = uVar.a(str, new C0466i(15), cVar);
        if (a6 == a.f19221r) {
            return a6;
        }
        return l.f6971a;
    }

    public final void a(c cVar, Object obj) {
        int i6;
        Integer num;
        int i7 = 1;
        switch (this.f19524a) {
            case 0:
                C2294a aVar = (C2294a) obj;
                h.e("statement", cVar);
                h.e("entity", aVar);
                cVar.G(1, aVar.f19520a);
                cVar.G(2, aVar.f19521b);
                return;
            case 1:
                C2298e eVar = (C2298e) obj;
                h.e("statement", cVar);
                h.e("entity", eVar);
                cVar.G(1, eVar.f19527a);
                cVar.d(eVar.f19528b.longValue(), 2);
                return;
            case 2:
                h hVar = (h) obj;
                h.e("statement", cVar);
                h.e("entity", hVar);
                cVar.G(1, hVar.f19531a);
                cVar.d((long) hVar.f19532b, 2);
                cVar.d((long) hVar.f19533c, 3);
                return;
            case 3:
                l lVar = (l) obj;
                h.e("statement", cVar);
                h.e("entity", lVar);
                cVar.G(1, lVar.f19541a);
                cVar.G(2, lVar.f19542b);
                return;
            case 4:
                n nVar = (n) obj;
                h.e("statement", cVar);
                h.e("entity", nVar);
                cVar.G(1, nVar.f19545a);
                C0468k kVar = C0468k.f6836b;
                cVar.g(2, b.L(nVar.f19546b));
                return;
            case 5:
                r rVar = (r) obj;
                h.e("statement", cVar);
                h.e("entity", rVar);
                cVar.G(1, rVar.f19569a);
                cVar.d((long) u0.C(rVar.f19570b), 2);
                cVar.G(3, rVar.f19571c);
                cVar.G(4, rVar.f19572d);
                C0468k kVar2 = C0468k.f6836b;
                cVar.g(5, b.L(rVar.f19573e));
                cVar.g(6, b.L(rVar.f19574f));
                cVar.d(rVar.f19575g, 7);
                cVar.d(rVar.f19576h, 8);
                cVar.d(rVar.f19577i, 9);
                cVar.d((long) rVar.f19578k, 10);
                C0458a aVar2 = rVar.f19579l;
                h.e("backoffPolicy", aVar2);
                int ordinal = aVar2.ordinal();
                if (ordinal == 0) {
                    i6 = 0;
                } else if (ordinal == 1) {
                    i6 = 1;
                } else {
                    throw new RuntimeException();
                }
                cVar.d((long) i6, 11);
                cVar.d(rVar.f19580m, 12);
                cVar.d(rVar.f19581n, 13);
                cVar.d(rVar.f19582o, 14);
                cVar.d(rVar.f19583p, 15);
                cVar.d(rVar.f19584q ? 1 : 0, 16);
                I i8 = rVar.f19585r;
                h.e("policy", i8);
                int ordinal2 = i8.ordinal();
                if (ordinal2 == 0) {
                    i7 = 0;
                } else if (ordinal2 != 1) {
                    throw new RuntimeException();
                }
                cVar.d((long) i7, 17);
                cVar.d((long) rVar.f19586s, 18);
                cVar.d((long) rVar.f19587t, 19);
                cVar.d(rVar.f19588u, 20);
                cVar.d((long) rVar.f19589v, 21);
                cVar.d((long) rVar.f19590w, 22);
                String str = rVar.f19591x;
                if (str == null) {
                    cVar.c(23);
                } else {
                    cVar.G(23, str);
                }
                Boolean bool = rVar.f19592y;
                if (bool != null) {
                    num = Integer.valueOf(bool.booleanValue() ? 1 : 0);
                } else {
                    num = null;
                }
                if (num == null) {
                    cVar.c(24);
                } else {
                    cVar.d((long) num.intValue(), 24);
                }
                C0462e eVar2 = rVar.j;
                cVar.d((long) u0.w(eVar2.f6819a), 25);
                cVar.g(26, u0.i(eVar2.f6820b));
                cVar.d(eVar2.f6821c ? 1 : 0, 27);
                cVar.d(eVar2.f6822d ? 1 : 0, 28);
                cVar.d(eVar2.f6823e ? 1 : 0, 29);
                cVar.d(eVar2.f6824f ? 1 : 0, 30);
                cVar.d(eVar2.f6825g, 31);
                cVar.d(eVar2.f6826h, 32);
                cVar.g(33, u0.B(eVar2.f6827i));
                return;
            default:
                x xVar = (x) obj;
                h.e("statement", cVar);
                h.e("entity", xVar);
                cVar.G(1, xVar.f19604a);
                cVar.G(2, xVar.f19605b);
                return;
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:20:0x0031, code lost:
        r0 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:21:0x0032, code lost:
        com.google.android.gms.internal.measurement.M1.d(r2, r3);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:22:0x0035, code lost:
        throw r0;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void c(D0.a r2, java.lang.Object r3) {
        /*
            r1 = this;
            java.lang.String r0 = "connection"
            n5.h.e(r0, r2)
            if (r3 != 0) goto L_0x0008
            return
        L_0x0008:
            int r0 = r1.f19524a
            switch(r0) {
                case 0: goto L_0x001f;
                case 1: goto L_0x001c;
                case 2: goto L_0x0019;
                case 3: goto L_0x0016;
                case 4: goto L_0x0013;
                case 5: goto L_0x0010;
                default: goto L_0x000d;
            }
        L_0x000d:
            java.lang.String r0 = "INSERT OR IGNORE INTO `WorkTag` (`tag`,`work_spec_id`) VALUES (?,?)"
            goto L_0x0021
        L_0x0010:
            java.lang.String r0 = "INSERT OR IGNORE INTO `WorkSpec` (`id`,`state`,`worker_class_name`,`input_merger_class_name`,`input`,`output`,`initial_delay`,`interval_duration`,`flex_duration`,`run_attempt_count`,`backoff_policy`,`backoff_delay_duration`,`last_enqueue_time`,`minimum_retention_duration`,`schedule_requested_at`,`run_in_foreground`,`out_of_quota_policy`,`period_count`,`generation`,`next_schedule_time_override`,`next_schedule_time_override_generation`,`stop_reason`,`trace_tag`,`backoff_on_system_interruptions`,`required_network_type`,`required_network_request`,`requires_charging`,`requires_device_idle`,`requires_battery_not_low`,`requires_storage_not_low`,`trigger_content_update_delay`,`trigger_max_content_delay`,`content_uri_triggers`) VALUES (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)"
            goto L_0x0021
        L_0x0013:
            java.lang.String r0 = "INSERT OR REPLACE INTO `WorkProgress` (`work_spec_id`,`progress`) VALUES (?,?)"
            goto L_0x0021
        L_0x0016:
            java.lang.String r0 = "INSERT OR IGNORE INTO `WorkName` (`name`,`work_spec_id`) VALUES (?,?)"
            goto L_0x0021
        L_0x0019:
            java.lang.String r0 = "INSERT OR REPLACE INTO `SystemIdInfo` (`work_spec_id`,`generation`,`system_id`) VALUES (?,?,?)"
            goto L_0x0021
        L_0x001c:
            java.lang.String r0 = "INSERT OR REPLACE INTO `Preference` (`key`,`long_value`) VALUES (?,?)"
            goto L_0x0021
        L_0x001f:
            java.lang.String r0 = "INSERT OR IGNORE INTO `Dependency` (`work_spec_id`,`prerequisite_id`) VALUES (?,?)"
        L_0x0021:
            D0.c r2 = r2.V(r0)
            r1.a(r2, r3)     // Catch:{ all -> 0x002f }
            r2.O()     // Catch:{ all -> 0x002f }
            r2.close()
            return
        L_0x002f:
            r3 = move-exception
            throw r3     // Catch:{ all -> 0x0031 }
        L_0x0031:
            r0 = move-exception
            com.google.android.gms.internal.measurement.M1.d(r2, r3)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: g1.C2296c.c(D0.a, java.lang.Object):void");
    }
}
