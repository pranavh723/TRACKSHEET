package s1;

import D1.a;
import K3.d;
import N0.h;
import android.content.Context;
import android.net.ConnectivityManager;
import java.net.MalformedURLException;
import java.net.URL;
import t1.C2649A;
import t1.C2650B;
import t1.C2651C;
import t1.C2652D;
import t1.C2653a;
import t1.C2654b;
import t1.C2655c;
import t1.C2656d;
import t1.C2657e;
import t1.C2658f;
import t1.C2659g;
import t1.C2660h;
import t1.C2661i;
import t1.C2662j;
import t1.E;
import t1.F;
import t1.I;
import t1.k;
import t1.l;
import t1.m;
import t1.n;
import t1.o;
import t1.p;
import t1.q;
import t1.r;
import t1.s;
import t1.t;
import t1.v;
import t1.w;
import t1.y;
import v1.f;

/* renamed from: s1.b  reason: case insensitive filesystem */
public final class C2642b implements f {

    /* renamed from: a  reason: collision with root package name */
    public final h f21348a;

    /* renamed from: b  reason: collision with root package name */
    public final ConnectivityManager f21349b;

    /* renamed from: c  reason: collision with root package name */
    public final Context f21350c;

    /* renamed from: d  reason: collision with root package name */
    public final URL f21351d = b(C2641a.f21342c);

    /* renamed from: e  reason: collision with root package name */
    public final a f21352e;

    /* renamed from: f  reason: collision with root package name */
    public final a f21353f;

    /* renamed from: g  reason: collision with root package name */
    public final int f21354g;

    public C2642b(Context context, a aVar, a aVar2) {
        d dVar = new d();
        C2655c cVar = C2655c.f21448a;
        dVar.a(w.class, cVar);
        dVar.a(m.class, cVar);
        C2662j jVar = C2662j.f21472a;
        dVar.a(F.class, jVar);
        dVar.a(t.class, jVar);
        C2656d dVar2 = C2656d.f21450a;
        dVar.a(y.class, dVar2);
        dVar.a(n.class, dVar2);
        C2654b bVar = C2654b.f21436a;
        dVar.a(C2653a.class, bVar);
        dVar.a(l.class, bVar);
        C2661i iVar = C2661i.f21463a;
        dVar.a(E.class, iVar);
        dVar.a(s.class, iVar);
        C2657e eVar = C2657e.f21453a;
        dVar.a(C2649A.class, eVar);
        dVar.a(o.class, eVar);
        C2660h hVar = C2660h.f21461a;
        dVar.a(C2652D.class, hVar);
        dVar.a(r.class, hVar);
        C2659g gVar = C2659g.f21459a;
        dVar.a(C2651C.class, gVar);
        dVar.a(q.class, gVar);
        k kVar = k.f21480a;
        dVar.a(I.class, kVar);
        dVar.a(v.class, kVar);
        C2658f fVar = C2658f.f21456a;
        dVar.a(C2650B.class, fVar);
        dVar.a(p.class, fVar);
        dVar.f2611d = true;
        this.f21348a = new h(dVar);
        this.f21350c = context;
        this.f21349b = (ConnectivityManager) context.getSystemService("connectivity");
        this.f21352e = aVar2;
        this.f21353f = aVar;
        this.f21354g = 130000;
    }

    public static URL b(String str) {
        try {
            return new URL(str);
        } catch (MalformedURLException e4) {
            throw new IllegalArgumentException(A.d.j("Invalid url: ", str), e4);
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:18:0x00a1, code lost:
        if (((t1.G) t1.G.f21430r.get(r0)) != null) goto L_0x00a3;
     */
    /* JADX WARNING: Removed duplicated region for block: B:21:0x00a7  */
    /* JADX WARNING: Removed duplicated region for block: B:31:0x0107  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final u1.i a(u1.i r7) {
        /*
            r6 = this;
            android.net.ConnectivityManager r0 = r6.f21349b
            android.net.NetworkInfo r0 = r0.getActiveNetworkInfo()
            u1.h r7 = r7.c()
            int r1 = android.os.Build.VERSION.SDK_INT
            java.util.HashMap r2 = r7.f21685f
            java.lang.String r3 = "Property \"autoMetadata\" has not been set"
            if (r2 == 0) goto L_0x0119
            java.lang.String r1 = java.lang.String.valueOf(r1)
            java.lang.String r4 = "sdk-version"
            r2.put(r4, r1)
            java.lang.String r1 = "model"
            java.lang.String r2 = android.os.Build.MODEL
            r7.a(r1, r2)
            java.lang.String r1 = "hardware"
            java.lang.String r2 = android.os.Build.HARDWARE
            r7.a(r1, r2)
            java.lang.String r1 = "device"
            java.lang.String r2 = android.os.Build.DEVICE
            r7.a(r1, r2)
            java.lang.String r1 = "product"
            java.lang.String r2 = android.os.Build.PRODUCT
            r7.a(r1, r2)
            java.lang.String r1 = "os-uild"
            java.lang.String r2 = android.os.Build.ID
            r7.a(r1, r2)
            java.lang.String r1 = "manufacturer"
            java.lang.String r2 = android.os.Build.MANUFACTURER
            r7.a(r1, r2)
            java.lang.String r1 = "fingerprint"
            java.lang.String r2 = android.os.Build.FINGERPRINT
            r7.a(r1, r2)
            java.util.Calendar.getInstance()
            java.util.TimeZone r1 = java.util.TimeZone.getDefault()
            java.util.Calendar r2 = java.util.Calendar.getInstance()
            long r4 = r2.getTimeInMillis()
            int r1 = r1.getOffset(r4)
            int r1 = r1 / 1000
            long r1 = (long) r1
            java.util.HashMap r4 = r7.f21685f
            if (r4 == 0) goto L_0x0113
            java.lang.String r1 = java.lang.String.valueOf(r1)
            java.lang.String r2 = "tz-offset"
            r4.put(r2, r1)
            r1 = -1
            if (r0 != 0) goto L_0x0076
            android.util.SparseArray r2 = t1.H.f21432r
            r2 = r1
            goto L_0x007a
        L_0x0076:
            int r2 = r0.getType()
        L_0x007a:
            java.util.HashMap r4 = r7.f21685f
            if (r4 == 0) goto L_0x010d
            java.lang.String r2 = java.lang.String.valueOf(r2)
            java.lang.String r5 = "net-type"
            r4.put(r5, r2)
            r2 = 0
            if (r0 != 0) goto L_0x008e
            android.util.SparseArray r0 = t1.G.f21430r
        L_0x008c:
            r0 = r2
            goto L_0x00a3
        L_0x008e:
            int r0 = r0.getSubtype()
            if (r0 != r1) goto L_0x0099
            android.util.SparseArray r0 = t1.G.f21430r
            r0 = 100
            goto L_0x00a3
        L_0x0099:
            android.util.SparseArray r4 = t1.G.f21430r
            java.lang.Object r4 = r4.get(r0)
            t1.G r4 = (t1.G) r4
            if (r4 == 0) goto L_0x008c
        L_0x00a3:
            java.util.HashMap r4 = r7.f21685f
            if (r4 == 0) goto L_0x0107
            java.lang.String r0 = java.lang.String.valueOf(r0)
            java.lang.String r3 = "mobile-subtype"
            r4.put(r3, r0)
            java.util.Locale r0 = java.util.Locale.getDefault()
            java.lang.String r0 = r0.getCountry()
            java.lang.String r3 = "country"
            r7.a(r3, r0)
            java.util.Locale r0 = java.util.Locale.getDefault()
            java.lang.String r0 = r0.getLanguage()
            java.lang.String r3 = "locale"
            r7.a(r3, r0)
            android.content.Context r0 = r6.f21350c
            java.lang.String r3 = "phone"
            java.lang.Object r3 = r0.getSystemService(r3)
            android.telephony.TelephonyManager r3 = (android.telephony.TelephonyManager) r3
            java.lang.String r3 = r3.getSimOperator()
            if (r3 == 0) goto L_0x00db
            goto L_0x00dd
        L_0x00db:
            java.lang.String r3 = ""
        L_0x00dd:
            java.lang.String r4 = "mcc_mnc"
            r7.a(r4, r3)
            android.content.pm.PackageManager r3 = r0.getPackageManager()     // Catch:{ NameNotFoundException -> 0x00f1 }
            java.lang.String r0 = r0.getPackageName()     // Catch:{ NameNotFoundException -> 0x00f1 }
            android.content.pm.PackageInfo r0 = r3.getPackageInfo(r0, r2)     // Catch:{ NameNotFoundException -> 0x00f1 }
            int r1 = r0.versionCode     // Catch:{ NameNotFoundException -> 0x00f1 }
            goto L_0x00f9
        L_0x00f1:
            r0 = move-exception
            java.lang.String r2 = "CctTransportBackend"
            java.lang.String r3 = "Unable to find version code for package"
            android.support.v4.media.session.b.o(r2, r3, r0)
        L_0x00f9:
            java.lang.String r0 = java.lang.Integer.toString(r1)
            java.lang.String r1 = "application_build"
            r7.a(r1, r0)
            u1.i r7 = r7.b()
            return r7
        L_0x0107:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            r7.<init>(r3)
            throw r7
        L_0x010d:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            r7.<init>(r3)
            throw r7
        L_0x0113:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            r7.<init>(r3)
            throw r7
        L_0x0119:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            r7.<init>(r3)
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: s1.C2642b.a(u1.i):u1.i");
    }
}
