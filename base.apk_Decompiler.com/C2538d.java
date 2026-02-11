package o4;

import I3.c;
import I3.d;
import I3.e;
import android.os.Build;

/* renamed from: o4.d  reason: case insensitive filesystem */
public final class C2538d implements d {

    /* renamed from: a  reason: collision with root package name */
    public static final C2538d f21015a = new Object();

    /* renamed from: b  reason: collision with root package name */
    public static final c f21016b = c.a("appId");

    /* renamed from: c  reason: collision with root package name */
    public static final c f21017c = c.a("deviceModel");

    /* renamed from: d  reason: collision with root package name */
    public static final c f21018d = c.a("sessionSdkVersion");

    /* renamed from: e  reason: collision with root package name */
    public static final c f21019e = c.a("osVersion");

    /* renamed from: f  reason: collision with root package name */
    public static final c f21020f = c.a("logEnvironment");

    /* renamed from: g  reason: collision with root package name */
    public static final c f21021g = c.a("androidAppInfo");

    public final void a(Object obj, Object obj2) {
        C2534b bVar = (C2534b) obj;
        e eVar = (e) obj2;
        eVar.g(f21016b, bVar.f21002a);
        eVar.g(f21017c, Build.MODEL);
        eVar.g(f21018d, "2.1.2");
        eVar.g(f21019e, Build.VERSION.RELEASE);
        eVar.g(f21020f, C2509C.LOG_ENVIRONMENT_PROD);
        eVar.g(f21021g, bVar.f21003b);
    }
}
