package M1;

import android.content.Context;
import com.google.android.gms.internal.ads.C0742Ha;
import p2.C2574b;

/* renamed from: M1.j  reason: case insensitive filesystem */
public final class C0145j extends C0157p {

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Context f3006b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ e1 f3007c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ String f3008d;

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ C0742Ha f3009e;

    /* renamed from: f  reason: collision with root package name */
    public final /* synthetic */ C0153n f3010f;

    public C0145j(C0153n nVar, Context context, e1 e1Var, String str, C0742Ha ha) {
        this.f3006b = context;
        this.f3007c = e1Var;
        this.f3008d = str;
        this.f3009e = ha;
        this.f3010f = nVar;
    }

    public final Object a() {
        C0153n.x(this.f3006b, "interstitial");
        return new J();
    }

    public final Object b(T t4) {
        return t4.x3(new C2574b(this.f3006b), this.f3007c, this.f3008d, this.f3009e, 250930000);
    }

    public final /* bridge */ /* synthetic */ Object c() {
        C0742Ha ha = this.f3009e;
        return ((M0) this.f3010f.f3022s).l(this.f3006b, this.f3007c, this.f3008d, ha, 2);
    }
}
