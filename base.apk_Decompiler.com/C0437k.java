package W1;

import M1.r;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import com.google.android.gms.internal.ads.C0710Cd;
import com.google.android.gms.internal.ads.C0724Ed;
import com.google.android.gms.internal.ads.C0790Ng;
import com.google.android.gms.internal.ads.C0950bl;
import com.google.android.gms.internal.ads.C1294jf;
import com.google.android.gms.internal.ads.C1297ji;
import com.google.android.gms.internal.ads.C1338kf;
import com.google.android.gms.internal.ads.C1417mD;
import com.google.android.gms.internal.ads.C1428mh;
import com.google.android.gms.internal.ads.C1438mr;
import com.google.android.gms.internal.ads.C1461nD;
import com.google.android.gms.internal.ads.C1505oD;
import com.google.android.gms.internal.ads.C1558pf;
import com.google.android.gms.internal.ads.C1559pg;
import com.google.android.gms.internal.ads.C1604qh;
import com.google.android.gms.internal.ads.C1636rD;
import com.google.android.gms.internal.ads.C1745tr;
import com.google.android.gms.internal.ads.C1867wh;
import com.google.android.gms.internal.ads.Cif;
import com.google.android.gms.internal.ads.Cn;
import com.google.android.gms.internal.ads.D7;
import com.google.android.gms.internal.ads.Eq;
import com.google.android.gms.internal.ads.Fn;
import com.google.android.gms.internal.ads.H7;
import com.google.android.gms.internal.ads.I7;
import com.google.android.gms.internal.ads.Mq;
import com.google.android.gms.internal.ads.Or;
import com.google.android.gms.internal.ads.Qr;
import com.google.android.gms.internal.ads.T4;
import com.google.android.gms.internal.ads.Tm;
import com.google.android.gms.internal.ads.Wk;
import java.util.concurrent.ScheduledExecutorService;

/* renamed from: W1.k  reason: case insensitive filesystem */
public final class C0437k implements C1461nD {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f6330a = 2;

    /* renamed from: b  reason: collision with root package name */
    public final C1417mD f6331b;

    /* renamed from: c  reason: collision with root package name */
    public final C1461nD f6332c;

    /* renamed from: d  reason: collision with root package name */
    public final C1417mD f6333d;

    /* renamed from: e  reason: collision with root package name */
    public final C1417mD f6334e;

    /* renamed from: f  reason: collision with root package name */
    public final C1417mD f6335f;

    /* renamed from: g  reason: collision with root package name */
    public final C1417mD f6336g;

    /* renamed from: h  reason: collision with root package name */
    public final C1417mD f6337h;

    /* renamed from: i  reason: collision with root package name */
    public final C1417mD f6338i;
    public final C1636rD j;

    /* renamed from: k  reason: collision with root package name */
    public final C1461nD f6339k;

    /* renamed from: l  reason: collision with root package name */
    public final C1636rD f6340l;

    /* renamed from: m  reason: collision with root package name */
    public final C1636rD f6341m;

    public C0437k(C1338kf kfVar, C1417mD mDVar, C1417mD mDVar2, C1417mD mDVar3, C1417mD mDVar4, C1417mD mDVar5, C1417mD mDVar6, C1417mD mDVar7, C1417mD mDVar8, C1417mD mDVar9, K k5, C1417mD mDVar10) {
        this.f6339k = kfVar;
        this.f6331b = mDVar;
        this.f6333d = mDVar2;
        this.f6334e = mDVar3;
        this.f6335f = mDVar4;
        this.f6336g = mDVar5;
        this.f6337h = mDVar6;
        this.f6338i = mDVar7;
        this.f6340l = mDVar8;
        this.j = mDVar9;
        this.f6332c = k5;
        this.f6341m = mDVar10;
    }

    public C1428mh a() {
        String packageName = ((C1294jf) this.j).f14687b.b().getPackageName();
        I7.A(packageName);
        D7 d7 = H7.f9990a;
        return new C1428mh((C1438mr) this.f6331b.e(), ((C1338kf) this.f6332c).a(), (ApplicationInfo) this.f6333d.e(), packageName, r.f3035d.f3036a.l(), (PackageInfo) this.f6334e.e(), C1417mD.a(this.f6335f), ((Cif) this.f6339k).a(), (String) this.f6336g.e(), ((C1559pg) this.f6340l).b(), ((C1604qh) this.f6341m).a(), (C1297ji) this.f6337h.e(), ((Integer) this.f6338i.e()).intValue());
    }

    public Fn b() {
        C0710Cd cd = C0724Ed.f9481a;
        I7.A(cd);
        return new Fn(((C1338kf) this.f6339k).b(), (C1438mr) this.f6331b.e(), (Cn) this.f6333d.e(), (C1867wh) this.f6334e.e(), (Or) this.f6335f.e(), (Qr) this.f6336g.e(), (C0790Ng) this.f6337h.e(), cd, (ScheduledExecutorService) this.f6338i.e(), (Tm) ((C1417mD) this.f6340l).e(), (C1745tr) ((C1417mD) this.j).e(), ((K) this.f6332c).a(), (Wk) ((C1417mD) this.f6341m).e());
    }

    public final Object e() {
        switch (this.f6330a) {
            case 0:
                C0710Cd cd = C0724Ed.f9481a;
                I7.A(cd);
                return new C0436j((C1558pf) ((C1505oD) this.j).f15523a, ((C1338kf) this.f6339k).b(), (T4) this.f6331b.e(), (Mq) this.f6333d.e(), cd, (ScheduledExecutorService) this.f6334e.e(), (C0950bl) this.f6335f.e(), (Qr) this.f6336g.e(), ((C1338kf) this.f6332c).a(), ((K) this.f6341m).b(), (Eq) this.f6337h.e(), (D) this.f6338i.e(), (z) ((C1417mD) this.f6340l).e());
            case 1:
                return a();
            default:
                return b();
        }
    }

    public C0437k(C1417mD mDVar, C1338kf kfVar, C1417mD mDVar2, C1294jf jfVar, C1417mD mDVar3, C1417mD mDVar4, Cif ifVar, C1417mD mDVar5, C1559pg pgVar, C1604qh qhVar, C1417mD mDVar6, C1417mD mDVar7) {
        this.f6331b = mDVar;
        this.f6332c = kfVar;
        this.f6333d = mDVar2;
        this.j = jfVar;
        this.f6334e = mDVar3;
        this.f6335f = mDVar4;
        this.f6339k = ifVar;
        this.f6336g = mDVar5;
        this.f6340l = pgVar;
        this.f6341m = qhVar;
        this.f6337h = mDVar6;
        this.f6338i = mDVar7;
    }

    public C0437k(C1505oD oDVar, C1338kf kfVar, C1417mD mDVar, C1417mD mDVar2, C1417mD mDVar3, C1417mD mDVar4, C1417mD mDVar5, C1338kf kfVar2, K k5, C1417mD mDVar6, C1417mD mDVar7, C1417mD mDVar8) {
        this.j = oDVar;
        this.f6339k = kfVar;
        this.f6331b = mDVar;
        this.f6333d = mDVar2;
        this.f6334e = mDVar3;
        this.f6335f = mDVar4;
        this.f6336g = mDVar5;
        this.f6332c = kfVar2;
        this.f6341m = k5;
        this.f6337h = mDVar6;
        this.f6338i = mDVar7;
        this.f6340l = mDVar8;
    }
}
