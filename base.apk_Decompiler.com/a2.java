package B2;

import A.j;
import B1.e;
import M1.C0153n;
import N0.h;
import X4.a;
import Y0.V;
import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.os.Binder;
import android.os.Process;
import com.google.android.gms.internal.ads.C0986cd;
import h.C2315a;
import m2.b;
import o2.C2502a;
import p1.C2570a;
import u1.k;
import u1.m;
import u3.C2694i;
import w1.C2764a;

public final class a2 {

    /* renamed from: a  reason: collision with root package name */
    public Context f967a;

    /* JADX WARNING: type inference failed for: r1v2, types: [java.lang.Object, u1.k] */
    public k a() {
        Context context = this.f967a;
        if (context != null) {
            ? obj = new Object();
            obj.f21701r = C2764a.a(m.f21709a);
            C2315a aVar = new C2315a(context);
            obj.f21702s = aVar;
            obj.f21703t = C2764a.a(new C2694i(aVar, new e(aVar, 1), 8, false));
            C2315a aVar2 = obj.f21702s;
            obj.f21704u = new h(aVar2);
            a a6 = C2764a.a(new j(1, obj.f21704u, C2764a.a(new e(aVar2, 0))));
            obj.f21705v = a6;
            C2570a aVar3 = new C2570a(12);
            C2315a aVar4 = obj.f21702s;
            V v6 = new V(aVar4, a6, aVar3, 25);
            a aVar5 = obj.f21701r;
            a aVar6 = a6;
            a aVar7 = obj.f21703t;
            C0153n nVar = new C0153n(aVar5, aVar7, v6, aVar6, aVar6, 28);
            a aVar8 = aVar6;
            a aVar9 = aVar6;
            a aVar10 = aVar6;
            V v7 = v6;
            a aVar11 = aVar10;
            a aVar12 = aVar5;
            A3.e eVar = new A3.e(aVar4, aVar7, aVar11, v7, aVar12, aVar8, aVar9);
            V v8 = v7;
            a aVar13 = aVar11;
            obj.f21706w = C2764a.a(new V(nVar, eVar, new C0986cd(aVar12, aVar13, v8, aVar13, 1), 17));
            return obj;
        }
        throw new IllegalStateException(Context.class.getCanonicalName() + " must be set");
    }

    public ApplicationInfo b(int i6, String str) {
        return this.f967a.getPackageManager().getApplicationInfo(str, i6);
    }

    public CharSequence c(String str) {
        Context context = this.f967a;
        return context.getPackageManager().getApplicationLabel(context.getPackageManager().getApplicationInfo(str, 0));
    }

    public PackageInfo d(int i6, String str) {
        return this.f967a.getPackageManager().getPackageInfo(str, i6);
    }

    public boolean e() {
        String nameForUid;
        int callingUid = Binder.getCallingUid();
        int myUid = Process.myUid();
        Context context = this.f967a;
        if (callingUid == myUid) {
            return C2502a.g(context);
        }
        if (!b.h() || (nameForUid = context.getPackageManager().getNameForUid(Binder.getCallingUid())) == null) {
            return false;
        }
        return context.getPackageManager().isInstantApp(nameForUid);
    }
}
