package M1;

import android.content.Context;
import com.google.android.gms.internal.ads.C0756Ja;
import p2.C2574b;

/* renamed from: M1.h  reason: case insensitive filesystem */
public final class C0141h extends C0157p {

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Context f2996b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ e1 f2997c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ String f2998d;

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ C0756Ja f2999e;

    /* renamed from: f  reason: collision with root package name */
    public final /* synthetic */ C0153n f3000f;

    public C0141h(C0153n nVar, Context context, e1 e1Var, String str, C0756Ja ja) {
        this.f2996b = context;
        this.f2997c = e1Var;
        this.f2998d = str;
        this.f2999e = ja;
        this.f3000f = nVar;
    }

    public final Object a() {
        C0153n.x(this.f2996b, "app_open");
        return new J();
    }

    public final Object b(T t4) {
        return t4.i1(new C2574b(this.f2996b), this.f2997c, this.f2998d, this.f2999e, 250930000);
    }

    public final /* bridge */ /* synthetic */ Object c() {
        return ((M0) this.f3000f.f3022s).l(this.f2996b, this.f2997c, this.f2998d, this.f2999e, 4);
    }
}
