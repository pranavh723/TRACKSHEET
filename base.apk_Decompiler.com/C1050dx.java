package com.google.android.gms.internal.ads;

import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import io.flutter.plugins.firebase.crashlytics.Constants;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Map;

/* renamed from: com.google.android.gms.internal.ads.dx  reason: case insensitive filesystem */
public final class C1050dx implements Xu {

    /* renamed from: A  reason: collision with root package name */
    public C1003cu f13951A;

    /* renamed from: B  reason: collision with root package name */
    public Xu f13952B;

    /* renamed from: r  reason: collision with root package name */
    public final Context f13953r;

    /* renamed from: s  reason: collision with root package name */
    public final ArrayList f13954s = new ArrayList();

    /* renamed from: t  reason: collision with root package name */
    public final C1313jy f13955t;

    /* renamed from: u  reason: collision with root package name */
    public Hy f13956u;

    /* renamed from: v  reason: collision with root package name */
    public C1352kt f13957v;

    /* renamed from: w  reason: collision with root package name */
    public C1003cu f13958w;

    /* renamed from: x  reason: collision with root package name */
    public Xu f13959x;

    /* renamed from: y  reason: collision with root package name */
    public WB f13960y;

    /* renamed from: z  reason: collision with root package name */
    public C1748tu f13961z;

    public C1050dx(Context context, C1313jy jyVar) {
        this.f13953r = context.getApplicationContext();
        this.f13955t = jyVar;
    }

    public static final void g(Xu xu, C1810vB vBVar) {
        if (xu != null) {
            xu.d(vBVar);
        }
    }

    /* JADX WARNING: type inference failed for: r0v6, types: [com.google.android.gms.internal.ads.st, com.google.android.gms.internal.ads.Hy, com.google.android.gms.internal.ads.Xu] */
    /* JADX WARNING: type inference failed for: r0v14, types: [com.google.android.gms.internal.ads.st, com.google.android.gms.internal.ads.tu, com.google.android.gms.internal.ads.Xu] */
    public final long a(Dw dw) {
        boolean z3;
        if (this.f13952B == null) {
            z3 = true;
        } else {
            z3 = false;
        }
        C7.k0(z3);
        String scheme = dw.f9395a.getScheme();
        int i6 = So.f11890a;
        Uri uri = dw.f9395a;
        String scheme2 = uri.getScheme();
        boolean isEmpty = TextUtils.isEmpty(scheme2);
        Context context = this.f13953r;
        if (isEmpty || Constants.FILE.equals(scheme2)) {
            String path = uri.getPath();
            if (path == null || !path.startsWith("/android_asset/")) {
                if (this.f13956u == null) {
                    ? stVar = new C1703st(false);
                    this.f13956u = stVar;
                    f(stVar);
                }
                this.f13952B = this.f13956u;
            } else {
                if (this.f13957v == null) {
                    C1352kt ktVar = new C1352kt(context);
                    this.f13957v = ktVar;
                    f(ktVar);
                }
                this.f13952B = this.f13957v;
            }
        } else if ("asset".equals(scheme)) {
            if (this.f13957v == null) {
                C1352kt ktVar2 = new C1352kt(context);
                this.f13957v = ktVar2;
                f(ktVar2);
            }
            this.f13952B = this.f13957v;
        } else if ("content".equals(scheme)) {
            if (this.f13958w == null) {
                C1003cu cuVar = new C1003cu(context, 0);
                this.f13958w = cuVar;
                f(cuVar);
            }
            this.f13952B = this.f13958w;
        } else {
            boolean equals = "rtmp".equals(scheme);
            C1313jy jyVar = this.f13955t;
            if (equals) {
                if (this.f13959x == null) {
                    try {
                        Xu xu = (Xu) Class.forName("androidx.media3.datasource.rtmp.RtmpDataSource").getConstructor(new Class[0]).newInstance(new Object[0]);
                        this.f13959x = xu;
                        f(xu);
                    } catch (ClassNotFoundException unused) {
                        Ih.M("DefaultDataSource", "Attempting to play RTMP stream without depending on the RTMP extension");
                    } catch (Exception e4) {
                        throw new RuntimeException("Error instantiating RTMP extension", e4);
                    }
                    if (this.f13959x == null) {
                        this.f13959x = jyVar;
                    }
                }
                this.f13952B = this.f13959x;
            } else if ("udp".equals(scheme)) {
                if (this.f13960y == null) {
                    WB wb = new WB();
                    this.f13960y = wb;
                    f(wb);
                }
                this.f13952B = this.f13960y;
            } else if ("data".equals(scheme)) {
                if (this.f13961z == null) {
                    ? stVar2 = new C1703st(false);
                    this.f13961z = stVar2;
                    f(stVar2);
                }
                this.f13952B = this.f13961z;
            } else if ("rawresource".equals(scheme) || "android.resource".equals(scheme)) {
                if (this.f13951A == null) {
                    C1003cu cuVar2 = new C1003cu(context, 1);
                    this.f13951A = cuVar2;
                    f(cuVar2);
                }
                this.f13952B = this.f13951A;
            } else {
                this.f13952B = jyVar;
            }
        }
        return this.f13952B.a(dw);
    }

    public final Map b() {
        Xu xu = this.f13952B;
        if (xu == null) {
            return Collections.EMPTY_MAP;
        }
        return xu.b();
    }

    public final void d(C1810vB vBVar) {
        vBVar.getClass();
        this.f13955t.d(vBVar);
        this.f13954s.add(vBVar);
        g(this.f13956u, vBVar);
        g(this.f13957v, vBVar);
        g(this.f13958w, vBVar);
        g(this.f13959x, vBVar);
        g(this.f13960y, vBVar);
        g(this.f13961z, vBVar);
        g(this.f13951A, vBVar);
    }

    public final int e(byte[] bArr, int i6, int i7) {
        Xu xu = this.f13952B;
        xu.getClass();
        return xu.e(bArr, i6, i7);
    }

    public final void f(Xu xu) {
        int i6 = 0;
        while (true) {
            ArrayList arrayList = this.f13954s;
            if (i6 < arrayList.size()) {
                xu.d((C1810vB) arrayList.get(i6));
                i6++;
            } else {
                return;
            }
        }
    }

    public final void h() {
        Xu xu = this.f13952B;
        if (xu != null) {
            try {
                xu.h();
            } finally {
                this.f13952B = null;
            }
        }
    }

    public final Uri j() {
        Xu xu = this.f13952B;
        if (xu == null) {
            return null;
        }
        return xu.j();
    }
}
