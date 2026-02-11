package g2;

import B2.B;
import V4.i;
import Y0.V;
import android.content.Context;
import android.os.Build;
import com.google.android.gms.internal.ads.C1440mt;
import h2.C2321a;
import h2.C2324d;
import i2.y;
import java.util.Collections;
import java.util.Set;
import s.f;

/* renamed from: g2.f  reason: case insensitive filesystem */
public abstract class C2305f {

    /* renamed from: r  reason: collision with root package name */
    public final Context f19612r;

    /* renamed from: s  reason: collision with root package name */
    public final String f19613s;

    /* renamed from: t  reason: collision with root package name */
    public final i f19614t;

    /* renamed from: u  reason: collision with root package name */
    public final C2301b f19615u;

    /* renamed from: v  reason: collision with root package name */
    public final C2321a f19616v;

    /* renamed from: w  reason: collision with root package name */
    public final int f19617w;

    /* renamed from: x  reason: collision with root package name */
    public final B f19618x;

    /* renamed from: y  reason: collision with root package name */
    public final C2324d f19619y;

    public C2305f(Context context, i iVar, C2301b bVar, C2304e eVar) {
        String str;
        y.i("Null context is not permitted.", context);
        y.i("Api must not be null.", iVar);
        y.i("Settings must not be null; use Settings.DEFAULT_SETTINGS instead.", eVar);
        Context applicationContext = context.getApplicationContext();
        y.i("The provided context did not have an application context.", applicationContext);
        this.f19612r = applicationContext;
        if (Build.VERSION.SDK_INT >= 30) {
            str = context.getAttributionTag();
        } else {
            str = null;
        }
        this.f19613s = str;
        this.f19614t = iVar;
        this.f19615u = bVar;
        this.f19616v = new C2321a(iVar, bVar, str);
        C2324d e4 = C2324d.e(applicationContext);
        this.f19619y = e4;
        this.f19617w = e4.f19712y.getAndIncrement();
        this.f19618x = eVar.f19611a;
        C1440mt mtVar = e4.f19704D;
        mtVar.sendMessage(mtVar.obtainMessage(7, this));
    }

    public final V a() {
        V v6 = new V(9, false);
        Set set = Collections.EMPTY_SET;
        if (((f) v6.f6797s) == null) {
            v6.f6797s = new f(0);
        }
        ((f) v6.f6797s).addAll(set);
        Context context = this.f19612r;
        v6.f6799u = context.getClass().getName();
        v6.f6798t = context.getPackageName();
        return v6;
    }

    /* JADX WARNING: Removed duplicated region for block: B:29:0x0072  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final G2.r b(int r14, Q.h r15) {
        /*
            r13 = this;
            G2.j r0 = new G2.j
            r0.<init>()
            h2.d r2 = r13.f19619y
            r2.getClass()
            int r3 = r15.f4992b
            com.google.android.gms.internal.ads.mt r9 = r2.f19704D
            G2.r r10 = r0.f2110a
            if (r3 == 0) goto L_0x007e
            boolean r1 = r2.a()
            if (r1 != 0) goto L_0x0019
            goto L_0x0057
        L_0x0019:
            i2.k r1 = i2.C2347k.b()
            java.lang.Object r1 = r1.f19894r
            i2.l r1 = (i2.C2348l) r1
            h2.a r4 = r13.f19616v
            r5 = 1
            if (r1 == 0) goto L_0x0059
            boolean r6 = r1.f19896s
            if (r6 == 0) goto L_0x0057
            java.util.concurrent.ConcurrentHashMap r6 = r2.f19701A
            java.lang.Object r6 = r6.get(r4)
            h2.k r6 = (h2.C2331k) r6
            if (r6 == 0) goto L_0x0054
            g2.c r7 = r6.f19720s
            boolean r8 = r7 instanceof i2.C2341e
            if (r8 == 0) goto L_0x0057
            i2.e r7 = (i2.C2341e) r7
            i2.F r8 = r7.f19850M
            if (r8 == 0) goto L_0x0054
            boolean r8 = r7.g()
            if (r8 != 0) goto L_0x0054
            i2.f r1 = h2.o.a(r6, r7, r3)
            if (r1 == 0) goto L_0x0057
            int r7 = r6.f19717C
            int r7 = r7 + r5
            r6.f19717C = r7
            boolean r5 = r1.f19863t
            goto L_0x0059
        L_0x0054:
            boolean r5 = r1.f19897t
            goto L_0x0059
        L_0x0057:
            r1 = 0
            goto L_0x0070
        L_0x0059:
            h2.o r1 = new h2.o
            r6 = 0
            if (r5 == 0) goto L_0x0064
            long r11 = java.lang.System.currentTimeMillis()
            goto L_0x0065
        L_0x0064:
            r11 = r6
        L_0x0065:
            if (r5 == 0) goto L_0x006b
            long r6 = android.os.SystemClock.elapsedRealtime()
        L_0x006b:
            r7 = r6
            r5 = r11
            r1.<init>(r2, r3, r4, r5, r7)
        L_0x0070:
            if (r1 == 0) goto L_0x007e
            r9.getClass()
            B2.V0 r3 = new B2.V0
            r4 = 2
            r3.<init>(r4, r9)
            r10.c(r3, r1)
        L_0x007e:
            h2.s r1 = new h2.s
            B2.B r3 = r13.f19618x
            r1.<init>(r14, r15, r0, r3)
            java.util.concurrent.atomic.AtomicInteger r14 = r2.f19713z
            h2.q r15 = new h2.q
            int r14 = r14.get()
            r15.<init>(r1, r14, r13)
            r14 = 4
            android.os.Message r14 = r9.obtainMessage(r14, r15)
            r9.sendMessage(r14)
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: g2.C2305f.b(int, Q.h):G2.r");
    }
}
