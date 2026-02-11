package x3;

import I3.c;
import I3.d;
import I3.e;
import io.flutter.plugins.firebase.analytics.Constants;

/* renamed from: x3.l  reason: case insensitive filesystem */
public final class C2892l implements d {

    /* renamed from: a  reason: collision with root package name */
    public static final C2892l f22888a = new Object();

    /* renamed from: b  reason: collision with root package name */
    public static final c f22889b = c.a("baseAddress");

    /* renamed from: c  reason: collision with root package name */
    public static final c f22890c = c.a("size");

    /* renamed from: d  reason: collision with root package name */
    public static final c f22891d = c.a(Constants.NAME);

    /* renamed from: e  reason: collision with root package name */
    public static final c f22892e = c.a("uuid");

    public final void a(Object obj, Object obj2) {
        byte[] bArr;
        e eVar = (e) obj2;
        T t4 = (T) ((x0) obj);
        eVar.b(f22889b, t4.f22745a);
        eVar.b(f22890c, t4.f22746b);
        eVar.g(f22891d, t4.f22747c);
        String str = t4.f22748d;
        if (str != null) {
            bArr = str.getBytes(O0.f22726a);
        } else {
            bArr = null;
        }
        eVar.g(f22892e, bArr);
    }
}
