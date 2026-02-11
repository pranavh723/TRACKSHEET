package com.google.firebase.messaging;

import I3.c;
import I3.d;
import L3.a;
import L3.e;
import h4.C2333a;
import n.C2477s;

/* renamed from: com.google.firebase.messaging.a  reason: case insensitive filesystem */
public final class C2172a implements d {

    /* renamed from: a  reason: collision with root package name */
    public static final C2172a f18840a = new Object();

    /* renamed from: b  reason: collision with root package name */
    public static final c f18841b;

    /* renamed from: c  reason: collision with root package name */
    public static final c f18842c;

    /* renamed from: d  reason: collision with root package name */
    public static final c f18843d;

    /* renamed from: e  reason: collision with root package name */
    public static final c f18844e;

    /* renamed from: f  reason: collision with root package name */
    public static final c f18845f;

    /* renamed from: g  reason: collision with root package name */
    public static final c f18846g;

    /* renamed from: h  reason: collision with root package name */
    public static final c f18847h;

    /* renamed from: i  reason: collision with root package name */
    public static final c f18848i;
    public static final c j;

    /* renamed from: k  reason: collision with root package name */
    public static final c f18849k;

    /* renamed from: l  reason: collision with root package name */
    public static final c f18850l;

    /* renamed from: m  reason: collision with root package name */
    public static final c f18851m;

    /* renamed from: n  reason: collision with root package name */
    public static final c f18852n;

    /* renamed from: o  reason: collision with root package name */
    public static final c f18853o;

    /* renamed from: p  reason: collision with root package name */
    public static final c f18854p;

    /* JADX WARNING: type inference failed for: r0v0, types: [com.google.firebase.messaging.a, java.lang.Object] */
    static {
        Class<e> cls = e.class;
        f18841b = new c("projectNumber", C2477s.m(C2477s.l(cls, new a(1))));
        f18842c = new c("messageId", C2477s.m(C2477s.l(cls, new a(2))));
        f18843d = new c("instanceId", C2477s.m(C2477s.l(cls, new a(3))));
        f18844e = new c("messageType", C2477s.m(C2477s.l(cls, new a(4))));
        f18845f = new c("sdkPlatform", C2477s.m(C2477s.l(cls, new a(5))));
        f18846g = new c("packageName", C2477s.m(C2477s.l(cls, new a(6))));
        f18847h = new c("collapseKey", C2477s.m(C2477s.l(cls, new a(7))));
        f18848i = new c("priority", C2477s.m(C2477s.l(cls, new a(8))));
        j = new c("ttl", C2477s.m(C2477s.l(cls, new a(9))));
        f18849k = new c("topic", C2477s.m(C2477s.l(cls, new a(10))));
        f18850l = new c("bulkId", C2477s.m(C2477s.l(cls, new a(11))));
        f18851m = new c("event", C2477s.m(C2477s.l(cls, new a(12))));
        f18852n = new c("analyticsLabel", C2477s.m(C2477s.l(cls, new a(13))));
        f18853o = new c("campaignId", C2477s.m(C2477s.l(cls, new a(14))));
        f18854p = new c("composerLabel", C2477s.m(C2477s.l(cls, new a(15))));
    }

    public final void a(Object obj, Object obj2) {
        h4.d dVar = (h4.d) obj;
        I3.e eVar = (I3.e) obj2;
        eVar.b(f18841b, dVar.f19767a);
        eVar.g(f18842c, dVar.f19768b);
        eVar.g(f18843d, dVar.f19769c);
        eVar.g(f18844e, dVar.f19770d);
        eVar.g(f18845f, h4.c.ANDROID);
        eVar.g(f18846g, dVar.f19771e);
        eVar.g(f18847h, dVar.f19772f);
        eVar.a(f18848i, dVar.f19773g);
        eVar.a(j, dVar.f19774h);
        eVar.g(f18849k, dVar.f19775i);
        eVar.b(f18850l, 0);
        eVar.g(f18851m, C2333a.MESSAGE_DELIVERED);
        eVar.g(f18852n, dVar.j);
        eVar.b(f18853o, 0);
        eVar.g(f18854p, dVar.f19776k);
    }
}
