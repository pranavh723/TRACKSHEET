package x3;

import I3.c;
import I3.d;
import I3.e;
import io.flutter.plugins.firebase.crashlytics.Constants;

/* renamed from: x3.b  reason: case insensitive filesystem */
public final class C2872b implements d {

    /* renamed from: a  reason: collision with root package name */
    public static final C2872b f22784a = new Object();

    /* renamed from: b  reason: collision with root package name */
    public static final c f22785b = c.a("pid");

    /* renamed from: c  reason: collision with root package name */
    public static final c f22786c = c.a("processName");

    /* renamed from: d  reason: collision with root package name */
    public static final c f22787d = c.a("reasonCode");

    /* renamed from: e  reason: collision with root package name */
    public static final c f22788e = c.a("importance");

    /* renamed from: f  reason: collision with root package name */
    public static final c f22789f = c.a("pss");

    /* renamed from: g  reason: collision with root package name */
    public static final c f22790g = c.a("rss");

    /* renamed from: h  reason: collision with root package name */
    public static final c f22791h = c.a(Constants.TIMESTAMP);

    /* renamed from: i  reason: collision with root package name */
    public static final c f22792i = c.a("traceFile");
    public static final c j = c.a("buildIdMappingForArch");

    public final void a(Object obj, Object obj2) {
        e eVar = (e) obj2;
        C2856D d6 = (C2856D) ((q0) obj);
        eVar.a(f22785b, d6.f22654a);
        eVar.g(f22786c, d6.f22655b);
        eVar.a(f22787d, d6.f22656c);
        eVar.a(f22788e, d6.f22657d);
        eVar.b(f22789f, d6.f22658e);
        eVar.b(f22790g, d6.f22659f);
        eVar.b(f22791h, d6.f22660g);
        eVar.g(f22792i, d6.f22661h);
        eVar.g(j, d6.f22662i);
    }
}
