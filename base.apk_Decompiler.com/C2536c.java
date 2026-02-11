package o4;

import I3.c;
import I3.d;
import I3.e;
import android.os.Build;

/* renamed from: o4.c  reason: case insensitive filesystem */
public final class C2536c implements d {

    /* renamed from: a  reason: collision with root package name */
    public static final C2536c f21007a = new Object();

    /* renamed from: b  reason: collision with root package name */
    public static final c f21008b = c.a("packageName");

    /* renamed from: c  reason: collision with root package name */
    public static final c f21009c = c.a("versionName");

    /* renamed from: d  reason: collision with root package name */
    public static final c f21010d = c.a("appBuildVersion");

    /* renamed from: e  reason: collision with root package name */
    public static final c f21011e = c.a("deviceManufacturer");

    /* renamed from: f  reason: collision with root package name */
    public static final c f21012f = c.a("currentProcessDetails");

    /* renamed from: g  reason: collision with root package name */
    public static final c f21013g = c.a("appProcessDetails");

    public final void a(Object obj, Object obj2) {
        C2532a aVar = (C2532a) obj;
        e eVar = (e) obj2;
        eVar.g(f21008b, aVar.f20995a);
        eVar.g(f21009c, aVar.f20996b);
        eVar.g(f21010d, aVar.f20997c);
        eVar.g(f21011e, Build.MANUFACTURER);
        eVar.g(f21012f, aVar.f20998d);
        eVar.g(f21013g, aVar.f20999e);
    }
}
