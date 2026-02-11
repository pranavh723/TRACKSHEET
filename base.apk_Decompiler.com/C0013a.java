package B2;

import i2.y;
import java.util.Objects;
import s.e;

/* renamed from: B2.a  reason: case insensitive filesystem */
public final class C0013a implements Runnable {

    /* renamed from: r  reason: collision with root package name */
    public final /* synthetic */ int f955r;

    /* renamed from: s  reason: collision with root package name */
    public final /* synthetic */ String f956s;

    /* renamed from: t  reason: collision with root package name */
    public final /* synthetic */ long f957t;

    /* renamed from: u  reason: collision with root package name */
    public final /* synthetic */ A f958u;

    public C0013a(A a6, String str, long j, int i6) {
        this.f955r = i6;
        switch (i6) {
            case 1:
                this.f956s = str;
                this.f957t = j;
                Objects.requireNonNull(a6);
                this.f958u = a6;
                return;
            default:
                this.f956s = str;
                this.f957t = j;
                Objects.requireNonNull(a6);
                this.f958u = a6;
                return;
        }
    }

    public final void run() {
        switch (this.f955r) {
            case 0:
                A a6 = this.f958u;
                a6.r();
                String str = this.f956s;
                y.e(str);
                e eVar = a6.f542u;
                boolean isEmpty = eVar.isEmpty();
                long j = this.f957t;
                if (isEmpty) {
                    a6.f543v = j;
                }
                Integer num = (Integer) eVar.get(str);
                if (num != null) {
                    eVar.put(str, Integer.valueOf(num.intValue() + 1));
                    return;
                } else if (eVar.f21306t >= 100) {
                    Z z3 = ((C0088z0) a6.f768s).f1414w;
                    C0088z0.l(z3);
                    z3.f902A.f("Too many ads visible");
                    return;
                } else {
                    eVar.put(str, 1);
                    a6.f541t.put(str, Long.valueOf(j));
                    return;
                }
            default:
                A a7 = this.f958u;
                a7.r();
                String str2 = this.f956s;
                y.e(str2);
                e eVar2 = a7.f542u;
                Integer num2 = (Integer) eVar2.get(str2);
                C0088z0 z0Var = (C0088z0) a7.f768s;
                if (num2 != null) {
                    C0068s1 s1Var = z0Var.f1393C;
                    C0088z0.k(s1Var);
                    C0057o1 x6 = s1Var.x(false);
                    int intValue = num2.intValue() - 1;
                    if (intValue == 0) {
                        eVar2.remove(str2);
                        e eVar3 = a7.f541t;
                        Long l5 = (Long) eVar3.get(str2);
                        long j5 = this.f957t;
                        Z z6 = z0Var.f1414w;
                        if (l5 == null) {
                            C0088z0.l(z6);
                            z6.f910x.f("First ad unit exposure time was never set");
                        } else {
                            eVar3.remove(str2);
                            a7.w(str2, j5 - l5.longValue(), x6);
                        }
                        if (eVar2.isEmpty()) {
                            long j6 = a7.f543v;
                            if (j6 == 0) {
                                C0088z0.l(z6);
                                z6.f910x.f("First ad exposure time was never set");
                                return;
                            }
                            a7.v(j5 - j6, x6);
                            a7.f543v = 0;
                            return;
                        }
                        return;
                    }
                    eVar2.put(str2, Integer.valueOf(intValue));
                    return;
                }
                Z z7 = z0Var.f1414w;
                C0088z0.l(z7);
                z7.f910x.g("Call to endAdUnitExposure for unknown ad unit id", str2);
                return;
        }
    }
}
