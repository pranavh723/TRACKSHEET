package o4;

import b4.e;
import c5.C0691h;
import f3.C2274g;
import n5.h;
import s4.j;

/* renamed from: o4.T  reason: case insensitive filesystem */
public final class C2525T implements C2522P {

    /* renamed from: f  reason: collision with root package name */
    public static final double f20968f = Math.random();

    /* renamed from: g  reason: collision with root package name */
    public static final /* synthetic */ int f20969g = 0;

    /* renamed from: a  reason: collision with root package name */
    public final C2274g f20970a;

    /* renamed from: b  reason: collision with root package name */
    public final e f20971b;

    /* renamed from: c  reason: collision with root package name */
    public final j f20972c;

    /* renamed from: d  reason: collision with root package name */
    public final C2549l f20973d;

    /* renamed from: e  reason: collision with root package name */
    public final C0691h f20974e;

    public C2525T(C2274g gVar, e eVar, j jVar, C2549l lVar, C0691h hVar) {
        h.e("firebaseApp", gVar);
        h.e("firebaseInstallations", eVar);
        h.e("sessionSettings", jVar);
        h.e("eventGDTLogger", lVar);
        h.e("backgroundDispatcher", hVar);
        this.f20970a = gVar;
        this.f20971b = eVar;
        this.f20972c = jVar;
        this.f20973d = lVar;
        this.f20974e = hVar;
    }

    /* JADX WARNING: Removed duplicated region for block: B:12:0x0033  */
    /* JADX WARNING: Removed duplicated region for block: B:17:0x0052  */
    /* JADX WARNING: Removed duplicated region for block: B:18:0x0057  */
    /* JADX WARNING: Removed duplicated region for block: B:22:0x0065  */
    /* JADX WARNING: Removed duplicated region for block: B:24:0x006d  */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0023  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final java.lang.Object a(o4.C2525T r5, e5.C2250c r6) {
        /*
            boolean r0 = r6 instanceof o4.C2524S
            if (r0 == 0) goto L_0x0013
            r0 = r6
            o4.S r0 = (o4.C2524S) r0
            int r1 = r0.f20967u
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.f20967u = r1
            goto L_0x0018
        L_0x0013:
            o4.S r0 = new o4.S
            r0.<init>(r5, r6)
        L_0x0018:
            java.lang.Object r6 = r0.f20965s
            d5.a r1 = d5.a.f19221r
            int r2 = r0.f20967u
            r3 = 1
            java.lang.String r4 = "SessionFirelogPublisher"
            if (r2 == 0) goto L_0x0033
            if (r2 != r3) goto L_0x002b
            o4.T r5 = r0.f20964r
            w4.C2801C.A(r6)
            goto L_0x0048
        L_0x002b:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L_0x0033:
            w4.C2801C.A(r6)
            java.lang.String r6 = "Data Collection is enabled for at least one Subscriber"
            android.util.Log.d(r4, r6)
            r0.f20964r = r5
            r0.f20967u = r3
            s4.j r6 = r5.f20972c
            java.lang.Object r6 = r6.b(r0)
            if (r6 != r1) goto L_0x0048
            return r1
        L_0x0048:
            s4.j r6 = r5.f20972c
            s4.o r0 = r6.f21400a
            java.lang.Boolean r0 = r0.a()
            if (r0 == 0) goto L_0x0057
            boolean r3 = r0.booleanValue()
            goto L_0x0063
        L_0x0057:
            s4.o r6 = r6.f21401b
            java.lang.Boolean r6 = r6.a()
            if (r6 == 0) goto L_0x0063
            boolean r3 = r6.booleanValue()
        L_0x0063:
            if (r3 != 0) goto L_0x006d
            java.lang.String r5 = "Sessions SDK disabled. Events will not be sent."
            android.util.Log.d(r4, r5)
            java.lang.Boolean r5 = java.lang.Boolean.FALSE
            return r5
        L_0x006d:
            s4.j r5 = r5.f20972c
            double r5 = r5.a()
            double r0 = f20968f
            int r5 = (r0 > r5 ? 1 : (r0 == r5 ? 0 : -1))
            if (r5 > 0) goto L_0x007c
            java.lang.Boolean r5 = java.lang.Boolean.TRUE
            return r5
        L_0x007c:
            java.lang.String r5 = "Sessions SDK has dropped this session due to sampling."
            android.util.Log.d(r4, r5)
            java.lang.Boolean r5 = java.lang.Boolean.FALSE
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: o4.C2525T.a(o4.T, e5.c):java.lang.Object");
    }
}
