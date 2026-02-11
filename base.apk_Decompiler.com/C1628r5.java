package com.google.android.gms.internal.ads;

import M1.r;
import android.provider.Settings;
import java.lang.reflect.InvocationTargetException;
import java.util.HashMap;

/* renamed from: com.google.android.gms.internal.ads.r5  reason: case insensitive filesystem */
public final class C1628r5 extends C1980z5 {

    /* renamed from: i  reason: collision with root package name */
    public static volatile Long f16219i;
    public static final Object j = new Object();

    /* renamed from: k  reason: collision with root package name */
    public static volatile Long f16220k;

    /* renamed from: l  reason: collision with root package name */
    public static final Object f16221l = new Object();

    /* renamed from: m  reason: collision with root package name */
    public static volatile String f16222m;

    /* renamed from: n  reason: collision with root package name */
    public static final Object f16223n = new Object();

    /* renamed from: o  reason: collision with root package name */
    public static volatile Long f16224o;

    /* renamed from: p  reason: collision with root package name */
    public static final Object f16225p = new Object();

    /* renamed from: h  reason: collision with root package name */
    public final /* synthetic */ int f16226h;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C1628r5(C1191h5 h5Var, String str, String str2, C1190h4 h4Var, int i6, int i7) {
        super(h5Var, str, str2, h4Var, i6, i7);
        this.f16226h = 7;
    }

    private final void b() {
        C1190h4 h4Var = this.f17969d;
        h4Var.d();
        C1627r4.A0((C1627r4) h4Var.f17338s, -1);
        C1190h4 h4Var2 = this.f17969d;
        h4Var2.d();
        C1627r4.z0((C1627r4) h4Var2.f17338s, -1);
        int[] iArr = (int[]) this.f17970e.invoke((Object) null, new Object[]{this.f17966a.f14368a});
        synchronized (this.f17969d) {
            try {
                C1190h4 h4Var3 = this.f17969d;
                h4Var3.d();
                C1627r4.A0((C1627r4) h4Var3.f17338s, (long) iArr[0]);
                C1190h4 h4Var4 = this.f17969d;
                h4Var4.d();
                C1627r4.z0((C1627r4) h4Var4.f17338s, (long) iArr[1]);
                int i6 = iArr[2];
                if (i6 != Integer.MIN_VALUE) {
                    C1190h4 h4Var5 = this.f17969d;
                    h4Var5.d();
                    C1627r4.y0((C1627r4) h4Var5.f17338s, (long) i6);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private final void c() {
        if (f16220k == null) {
            synchronized (f16221l) {
                try {
                    if (f16220k == null) {
                        f16220k = (Long) this.f17970e.invoke((Object) null, new Object[0]);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        synchronized (this.f17969d) {
            C1190h4 h4Var = this.f17969d;
            long longValue = f16220k.longValue();
            h4Var.d();
            C1627r4.z((C1627r4) h4Var.f17338s, longValue);
        }
    }

    private final void d() {
        C1190h4 h4Var = this.f17969d;
        h4Var.d();
        C1627r4.C((C1627r4) h4Var.f17338s, "E");
        if (f16222m == null) {
            synchronized (f16223n) {
                try {
                    if (f16222m == null) {
                        f16222m = (String) this.f17970e.invoke((Object) null, new Object[0]);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        synchronized (this.f17969d) {
            C1190h4 h4Var2 = this.f17969d;
            String str = f16222m;
            h4Var2.d();
            C1627r4.C((C1627r4) h4Var2.f17338s, str);
        }
    }

    /* JADX WARNING: type inference failed for: r1v3, types: [com.google.android.gms.internal.ads.pb, com.google.android.gms.internal.ads.Z4] */
    private final void e() {
        Boolean bool = (Boolean) r.f3035d.f3038c.a(H7.f9937R2);
        bool.getClass();
        ? pbVar = new C1554pb();
        pbVar.f13040F = -1;
        pbVar.f13041G = -1;
        HashMap d6 = C1554pb.d((String) this.f17970e.invoke((Object) null, new Object[]{this.f17966a.f14368a, bool}));
        if (d6 != null) {
            pbVar.f13040F = ((Long) d6.get(0)).longValue();
            pbVar.f13041G = ((Long) d6.get(1)).longValue();
        }
        synchronized (this.f17969d) {
            C1190h4 h4Var = this.f17969d;
            long j5 = pbVar.f13040F;
            h4Var.d();
            C1627r4.x0((C1627r4) h4Var.f17338s, j5);
            C1190h4 h4Var2 = this.f17969d;
            long j6 = pbVar.f13041G;
            h4Var2.d();
            C1627r4.D((C1627r4) h4Var2.f17338s, j6);
        }
    }

    /* JADX WARNING: type inference failed for: r3v1, types: [com.google.android.gms.internal.ads.pb, com.google.android.gms.internal.ads.e5] */
    private final void f() {
        synchronized (this.f17969d) {
            ? pbVar = new C1554pb();
            HashMap d6 = C1554pb.d((String) this.f17970e.invoke((Object) null, new Object[0]));
            if (d6 != null) {
                pbVar.f13989F = (Long) d6.get(0);
                pbVar.f13990G = (Long) d6.get(1);
            }
            C1190h4 h4Var = this.f17969d;
            long longValue = pbVar.f13989F.longValue();
            h4Var.d();
            C1627r4.D0((C1627r4) h4Var.f17338s, longValue);
            C1190h4 h4Var2 = this.f17969d;
            long longValue2 = pbVar.f13990G.longValue();
            h4Var2.d();
            C1627r4.E0((C1627r4) h4Var2.f17338s, longValue2);
        }
    }

    private final void g() {
        if (f16224o == null) {
            synchronized (f16225p) {
                try {
                    if (f16224o == null) {
                        f16224o = (Long) this.f17970e.invoke((Object) null, new Object[0]);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        synchronized (this.f17969d) {
            C1190h4 h4Var = this.f17969d;
            long longValue = f16224o.longValue();
            h4Var.d();
            C1627r4.X((C1627r4) h4Var.f17338s, longValue);
        }
    }

    public final void a() {
        switch (this.f16226h) {
            case 0:
                if (f16219i == null) {
                    synchronized (j) {
                        try {
                            if (f16219i == null) {
                                f16219i = (Long) this.f17970e.invoke((Object) null, new Object[0]);
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                }
                synchronized (this.f17969d) {
                    C1190h4 h4Var = this.f17969d;
                    long longValue = f16219i.longValue();
                    h4Var.d();
                    C1627r4.C0((C1627r4) h4Var.f17338s, longValue);
                }
                return;
            case 1:
                c();
                return;
            case 2:
                d();
                return;
            case 3:
                g();
                return;
            case 4:
                String str = (String) this.f17970e.invoke((Object) null, new Object[0]);
                synchronized (this.f17969d) {
                    C1190h4 h4Var2 = this.f17969d;
                    h4Var2.d();
                    C1627r4.u0((C1627r4) h4Var2.f17338s, str);
                }
                return;
            case 5:
                C1190h4 h4Var3 = this.f17969d;
                h4Var3.d();
                C1627r4.e0((C1627r4) h4Var3.f17338s, 3);
                try {
                    int i6 = 1;
                    if (true == ((Boolean) this.f17970e.invoke((Object) null, new Object[]{this.f17966a.f14368a})).booleanValue()) {
                        i6 = 2;
                    }
                    h4Var3.d();
                    C1627r4.e0((C1627r4) h4Var3.f17338s, i6);
                    return;
                } catch (InvocationTargetException e4) {
                    if (!(e4.getTargetException() instanceof Settings.SettingNotFoundException)) {
                        throw e4;
                    }
                    return;
                }
            case 6:
                b();
                return;
            case 7:
                int i7 = 1;
                if (true == ((Boolean) this.f17970e.invoke((Object) null, new Object[]{this.f17966a.f14368a})).booleanValue()) {
                    i7 = 2;
                }
                C1190h4 h4Var4 = this.f17969d;
                h4Var4.d();
                C1627r4.g0((C1627r4) h4Var4.f17338s, i7);
                return;
            case 8:
                C1190h4 h4Var5 = this.f17969d;
                h4Var5.d();
                C1627r4.B((C1627r4) h4Var5.f17338s, -1);
                long longValue2 = ((Long) this.f17970e.invoke((Object) null, new Object[]{this.f17966a.f14368a})).longValue();
                h4Var5.d();
                C1627r4.B((C1627r4) h4Var5.f17338s, longValue2);
                return;
            case 9:
                e();
                return;
            case 10:
                C1190h4 h4Var6 = this.f17969d;
                try {
                    int i8 = 1;
                    if (true == ((Boolean) this.f17970e.invoke((Object) null, new Object[]{this.f17966a.f14368a})).booleanValue()) {
                        i8 = 2;
                    }
                    h4Var6.d();
                    C1627r4.i0((C1627r4) h4Var6.f17338s, i8);
                    return;
                } catch (InvocationTargetException unused) {
                    h4Var6.d();
                    C1627r4.i0((C1627r4) h4Var6.f17338s, 3);
                    return;
                }
            case 11:
                f();
                return;
            default:
                C1190h4 h4Var7 = this.f17969d;
                h4Var7.d();
                C1627r4.j0((C1627r4) h4Var7.f17338s, 3);
                boolean booleanValue = ((Boolean) this.f17970e.invoke((Object) null, new Object[]{this.f17966a.f14368a})).booleanValue();
                synchronized (this.f17969d) {
                    if (booleanValue) {
                        try {
                            C1190h4 h4Var8 = this.f17969d;
                            h4Var8.d();
                            C1627r4.j0((C1627r4) h4Var8.f17338s, 2);
                        } catch (Throwable th2) {
                            throw th2;
                        }
                    } else {
                        C1190h4 h4Var9 = this.f17969d;
                        h4Var9.d();
                        C1627r4.j0((C1627r4) h4Var9.f17338s, 1);
                    }
                }
                return;
        }
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public C1628r5(C1191h5 h5Var, C1190h4 h4Var, int i6, int i7) {
        super(h5Var, "rg86u8Eiqxk6VzSfgrKDoC73JsO3wASlPs0PLBruSPSI51JFquvfLwP4MA3jyAkS", "9xZbPfpRHpBIYpyLBUW5yIyQeOU6mHT//sEzHeVaxyc=", h4Var, i6, 44);
        this.f16226h = i7;
        switch (i7) {
            case 1:
                super(h5Var, "lCB1qsaFUgDlpQrt2rxj7m3A5YhpggpEdNl1gJJq1my0pJeHpAUzwbqaBzvZY/fJ", "bxqysg92iiyTrXcgOUndsxm+L6ljg9XZlLWW9ddD2SQ=", h4Var, i6, 22);
                return;
            case 2:
                super(h5Var, "496dpPiVBlKLJl+6GqQcdxxWKnNUTzi6YOwAhFFFD6beVSeyQO/1LvIZEYZZJ0Qz", "c4v1i/raIY0Ei0Tuq9iaU99feAhkgfxr3x1mgUKZTmQ=", h4Var, i6, 1);
                return;
            case 3:
                super(h5Var, "dA064m2ZUYG0yhXwELrkTlzdvl2eO4aE5sy5cB8j/bTSuEue0U48dVh9pkXbFiE1", "F2M5z4XeTn27F5LKy6wt7Gr39E0q7FeQyL+BvA48crs=", h4Var, i6, 33);
                return;
            case 4:
                super(h5Var, "PLWAGuc9eGGkB7fEv1NSIajm88gMwmW2vJ/BB7MwKDlAJ1VFMqlNlChGdi0N36Sv", "5Fpil0dFD8MdA8flm91gm9c/in15QVcQqRGYAh4ho8A=", h4Var, i6, 89);
                return;
            case 5:
                super(h5Var, "paWE2wqxriEOnjKmZda4l7aMFrHfqXX/fY1F1oJ1dgH9mE52a/hg9qIyflHpJMem", "tie4Nx2Rx4mPGYaXTS6CVbCX9qOpzvyYTYhXBAGWcg8=", h4Var, i6, 49);
                return;
            case 6:
                super(h5Var, "4Zf4Tomu37/6FX0mX97agkSMasRCdYamHdKukE8saU8mPNW4t6cVjcP7DSXNReFp", "eWfhPdiS5v8GxFs0Hf2vsL2scmctLu9oVNuwcH5ilps=", h4Var, i6, 5);
                return;
            case 8:
                super(h5Var, "8+bnXO0i9kO3xwCEHXMjyf9ln6VuKyoHadWIYgHrTDSR3502XIoOPihKg4JaPkpy", "29l8g2/DuOCfkwwmtU7hAHVUPxWQHPSz3q8jo0Ypjjw=", h4Var, i6, 12);
                return;
            case 9:
                super(h5Var, "+jpQfteoKsU8e0zyijBR7fCe8dkksM9fUkUT9joGU+rL3xYgFRn32AvsBncipL+0", "R4HkotAAh59bRbUUwmdsoAeKcxVOJxYSFLLWUd6Flbw=", h4Var, i6, 3);
                return;
            case 10:
                super(h5Var, "ZQuMSqLu1gdm/gMzUvHWBkU0Sn7gMow0arYusmUfoGeG+b5t8M6fSL0HewVMmbAc", "fXma+90wsiayVNPFngiOIHN3H33XPFacSJs09CpdE6Q=", h4Var, i6, 73);
                return;
            case 11:
                super(h5Var, "9izW6FUFLtk62QdjeeyIqMl6xfXLTARD/lNnuQcL/Hc/sSg4XbTVIcokF7QF16TK", "RjTdzEksaRWw8AKKv6gPwS/gYbKt5UcAWH2+r4IISBo=", h4Var, i6, 51);
                return;
            case 12:
                super(h5Var, "qcIEHLTfCREySmhTcfhBykVOucbCVf1J7ci0US35SgegClSZdV4T0wPo3J98WqQi", "bWwqZRSWUz53lqOJOzvFWLzapmrfK2QHVsSIKaZ59UU=", h4Var, i6, 48);
                return;
            default:
                return;
        }
    }
}
