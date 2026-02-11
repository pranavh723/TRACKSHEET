package o4;

import K3.d;
import N0.h;
import android.app.Application;
import android.content.Context;
import android.content.pm.PackageInfo;
import android.os.Build;
import android.os.Process;
import f3.C2274g;
import java.util.Iterator;
import m2.b;

/* renamed from: o4.O  reason: case insensitive filesystem */
public final class C2521O {

    /* renamed from: a  reason: collision with root package name */
    public static final C2521O f20953a = new Object();

    /* renamed from: b  reason: collision with root package name */
    public static final h f20954b;

    /* JADX WARNING: type inference failed for: r0v0, types: [o4.O, java.lang.Object] */
    static {
        d dVar = new d();
        dVar.a(C2520N.class, C2544g.f21036a);
        dVar.a(C2528W.class, C2545h.f21040a);
        dVar.a(C2548k.class, C2540e.f21025a);
        dVar.a(C2534b.class, C2538d.f21015a);
        dVar.a(C2532a.class, C2536c.f21007a);
        dVar.a(C2510D.class, C2542f.f21030a);
        dVar.f2611d = true;
        f20954b = new h(dVar);
    }

    public static C2534b a(C2274g gVar) {
        String str;
        Object obj;
        String str2;
        gVar.a();
        Context context = gVar.f19463a;
        n5.h.d("firebaseApp.applicationContext", context);
        String packageName = context.getPackageName();
        PackageInfo packageInfo = context.getPackageManager().getPackageInfo(packageName, 0);
        if (Build.VERSION.SDK_INT >= 28) {
            str = String.valueOf(packageInfo.getLongVersionCode());
        } else {
            str = String.valueOf(packageInfo.versionCode);
        }
        gVar.a();
        String str3 = gVar.f19465c.f19478b;
        n5.h.d("firebaseApp.options.applicationId", str3);
        n5.h.d("MODEL", Build.MODEL);
        n5.h.d("RELEASE", Build.VERSION.RELEASE);
        n5.h.d("packageName", packageName);
        String str4 = packageInfo.versionName;
        if (str4 == null) {
            str4 = str;
        }
        n5.h.d("MANUFACTURER", Build.MANUFACTURER);
        gVar.a();
        int myPid = Process.myPid();
        Iterator it = C2559v.a(context).iterator();
        while (true) {
            if (!it.hasNext()) {
                obj = null;
                break;
            }
            obj = it.next();
            if (((C2510D) obj).f20924b == myPid) {
                break;
            }
        }
        C2510D d6 = (C2510D) obj;
        if (d6 == null) {
            int i6 = Build.VERSION.SDK_INT;
            if (i6 > 33) {
                str2 = Process.myProcessName();
                n5.h.d("myProcessName()", str2);
            } else if ((i6 < 28 || (str2 = Application.getProcessName()) == null) && (str2 = b.f()) == null) {
                str2 = "";
            }
            d6 = new C2510D(myPid, 0, str2, false);
        }
        gVar.a();
        String str5 = str;
        return new C2534b(str3, new C2532a(packageName, str4, str5, d6, C2559v.a(context)));
    }
}
