package com.google.android.gms.internal.ads;

import A4.g;
import C.N;
import L1.m;
import M1.C0159q;
import M1.r;
import P1.F;
import P1.I;
import P1.K;
import P1.q;
import Q1.a;
import Q1.j;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.os.Bundle;
import android.preference.PreferenceManager;
import android.text.TextUtils;
import com.google.android.gms.internal.measurement.M1;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;
import s2.e;

/* renamed from: com.google.android.gms.internal.ads.Wd  reason: case insensitive filesystem */
public final class C0850Wd {

    /* renamed from: r  reason: collision with root package name */
    public static final boolean f12572r;

    /* renamed from: a  reason: collision with root package name */
    public final Context f12573a;

    /* renamed from: b  reason: collision with root package name */
    public final String f12574b;

    /* renamed from: c  reason: collision with root package name */
    public final a f12575c;

    /* renamed from: d  reason: collision with root package name */
    public final L7 f12576d;

    /* renamed from: e  reason: collision with root package name */
    public final N7 f12577e;

    /* renamed from: f  reason: collision with root package name */
    public final N f12578f;

    /* renamed from: g  reason: collision with root package name */
    public final long[] f12579g;

    /* renamed from: h  reason: collision with root package name */
    public final String[] f12580h;

    /* renamed from: i  reason: collision with root package name */
    public boolean f12581i = false;
    public boolean j = false;

    /* renamed from: k  reason: collision with root package name */
    public boolean f12582k = false;

    /* renamed from: l  reason: collision with root package name */
    public boolean f12583l = false;

    /* renamed from: m  reason: collision with root package name */
    public boolean f12584m;

    /* renamed from: n  reason: collision with root package name */
    public C0787Nd f12585n;

    /* renamed from: o  reason: collision with root package name */
    public boolean f12586o;

    /* renamed from: p  reason: collision with root package name */
    public boolean f12587p;

    /* renamed from: q  reason: collision with root package name */
    public long f12588q = -1;

    static {
        boolean z3;
        if (C0159q.f3029f.f3034e.nextInt(100) < ((Integer) r.f3035d.f3038c.a(H7.rc)).intValue()) {
            z3 = true;
        } else {
            z3 = false;
        }
        f12572r = z3;
    }

    public C0850Wd(Context context, a aVar, String str, N7 n7, L7 l7) {
        e eVar = new e();
        eVar.q0("min_1", Double.MIN_VALUE, 1.0d);
        eVar.q0("1_5", 1.0d, 5.0d);
        eVar.q0("5_10", 5.0d, 10.0d);
        eVar.q0("10_20", 10.0d, 20.0d);
        eVar.q0("20_30", 20.0d, 30.0d);
        eVar.q0("30_max", 30.0d, Double.MAX_VALUE);
        this.f12578f = new N(eVar);
        this.f12573a = context;
        this.f12575c = aVar;
        this.f12574b = str;
        this.f12577e = n7;
        this.f12576d = l7;
        String str2 = (String) r.f3035d.f3038c.a(H7.f9862G);
        if (str2 == null) {
            this.f12580h = new String[0];
            this.f12579g = new long[0];
            return;
        }
        String[] split = TextUtils.split(str2, ",");
        int length = split.length;
        this.f12580h = new String[length];
        this.f12579g = new long[length];
        for (int i6 = 0; i6 < split.length; i6++) {
            try {
                this.f12579g[i6] = Long.parseLong(split[i6]);
            } catch (NumberFormatException e4) {
                j.j("Unable to parse frame hash target time number.", e4);
                this.f12579g[i6] = -1;
            }
        }
    }

    public final void a(C0787Nd nd) {
        N7 n7 = this.f12577e;
        C7.p(n7, this.f12576d, "vpc2");
        this.f12581i = true;
        n7.b("vpn", nd.r());
        this.f12585n = nd;
    }

    public final void b() {
        this.f12584m = true;
        if (this.j && !this.f12582k) {
            C7.p(this.f12577e, this.f12576d, "vfp2");
            this.f12582k = true;
        }
    }

    public final void c() {
        Bundle bundle;
        if (f12572r && !this.f12586o) {
            Bundle bundle2 = new Bundle();
            bundle2.putString("type", "native-player-metrics");
            bundle2.putString("request", this.f12574b);
            bundle2.putString("player", this.f12585n.r());
            N n6 = this.f12578f;
            n6.getClass();
            String[] strArr = (String[]) n6.f1544b;
            ArrayList arrayList = new ArrayList(strArr.length);
            int i6 = 0;
            while (i6 < strArr.length) {
                String str = strArr[i6];
                double d6 = ((double[]) n6.f1546d)[i6];
                double d7 = ((double[]) n6.f1545c)[i6];
                int i7 = ((int[]) n6.f1547e)[i6];
                arrayList.add(new q(str, d6, d7, ((double) i7) / ((double) n6.f1543a), i7));
                i6++;
                bundle2 = bundle2;
            }
            Bundle bundle3 = bundle2;
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                q qVar = (q) it.next();
                String valueOf = String.valueOf(qVar.f4583a);
                Bundle bundle4 = bundle3;
                bundle4.putString("fps_c_".concat(valueOf), Integer.toString(qVar.f4587e));
                String valueOf2 = String.valueOf(qVar.f4583a);
                bundle4.putString("fps_p_".concat(valueOf2), Double.toString(qVar.f4586d));
            }
            Bundle bundle5 = bundle3;
            int i8 = 0;
            while (true) {
                long[] jArr = this.f12579g;
                if (i8 >= jArr.length) {
                    break;
                }
                String str2 = this.f12580h[i8];
                if (str2 != null) {
                    bundle5.putString("fh_".concat(Long.valueOf(jArr[i8]).toString()), str2);
                }
                i8++;
            }
            K k5 = m.f2706B.f2710c;
            String str3 = this.f12575c.f5011r;
            k5.getClass();
            bundle5.putString("device", K.H());
            D7 d72 = H7.f9990a;
            r rVar = r.f3035d;
            bundle5.putString("eids", TextUtils.join(",", rVar.f3036a.l()));
            boolean isEmpty = bundle5.isEmpty();
            Context context = this.f12573a;
            if (isEmpty) {
                j.d("Empty or null bundle.");
            } else {
                String str4 = (String) rVar.f3038c.a(H7.la);
                boolean andSet = k5.f4524d.getAndSet(true);
                AtomicReference atomicReference = k5.f4523c;
                if (!andSet) {
                    I i9 = new I(k5, context, str4);
                    if (TextUtils.isEmpty(str4)) {
                        bundle = Bundle.EMPTY;
                    } else {
                        PreferenceManager.getDefaultSharedPreferences(context).registerOnSharedPreferenceChangeListener(i9);
                        bundle = M1.r(context, str4);
                    }
                    atomicReference.set(bundle);
                }
                bundle5.putAll((Bundle) atomicReference.get());
            }
            Q1.e eVar = C0159q.f3029f.f3030a;
            Q1.e.n(context, str3, bundle5, new g(context, str3));
            this.f12586o = true;
        }
    }

    public final void d(C0787Nd nd) {
        long j5;
        if (this.f12582k && !this.f12583l) {
            if (F.o() && !this.f12583l) {
                F.m("VideoMetricsMixin first frame");
            }
            C7.p(this.f12577e, this.f12576d, "vff2");
            this.f12583l = true;
        }
        m.f2706B.j.getClass();
        long nanoTime = System.nanoTime();
        if (this.f12584m && this.f12587p && this.f12588q != -1) {
            double nanos = ((double) TimeUnit.SECONDS.toNanos(1)) / ((double) (nanoTime - this.f12588q));
            N n6 = this.f12578f;
            n6.f1543a++;
            int i6 = 0;
            while (true) {
                double[] dArr = (double[]) n6.f1546d;
                if (i6 >= dArr.length) {
                    break;
                }
                double d6 = dArr[i6];
                if (d6 <= nanos && nanos < ((double[]) n6.f1545c)[i6]) {
                    int[] iArr = (int[]) n6.f1547e;
                    iArr[i6] = iArr[i6] + 1;
                }
                if (nanos < d6) {
                    break;
                }
                i6++;
            }
        }
        this.f12587p = this.f12584m;
        this.f12588q = nanoTime;
        long longValue = ((Long) r.f3035d.f3038c.a(H7.f9869H)).longValue();
        long i7 = (long) nd.i();
        int i8 = 0;
        while (true) {
            String[] strArr = this.f12580h;
            if (i8 >= strArr.length) {
                return;
            }
            if (strArr[i8] == null && longValue > Math.abs(i7 - this.f12579g[i8])) {
                int i9 = 8;
                Bitmap bitmap = nd.getBitmap(8, 8);
                long j6 = 63;
                int i10 = 0;
                long j7 = 0;
                while (i10 < i9) {
                    int i11 = 0;
                    while (i11 < i9) {
                        int pixel = bitmap.getPixel(i11, i10);
                        if (Color.green(pixel) + Color.red(pixel) + Color.blue(pixel) > 128) {
                            j5 = 1;
                        } else {
                            j5 = 0;
                        }
                        j7 |= j5 << ((int) j6);
                        j6--;
                        i11++;
                        i9 = 8;
                    }
                    i10++;
                    i9 = 8;
                }
                strArr[i8] = String.format("%016X", new Object[]{Long.valueOf(j7)});
                return;
            }
            C0787Nd nd2 = nd;
            i8++;
        }
    }
}
