package M1;

import android.content.Context;
import com.google.android.gms.internal.ads.C0756Ja;
import p2.C2574b;

/* renamed from: M1.i  reason: case insensitive filesystem */
public final class C0143i extends C0157p {

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Context f3002b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ e1 f3003c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ String f3004d;

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ C0153n f3005e;

    public C0143i(C0153n nVar, Context context, e1 e1Var, String str) {
        this.f3002b = context;
        this.f3003c = e1Var;
        this.f3004d = str;
        this.f3005e = nVar;
    }

    public final Object a() {
        C0153n.x(this.f3002b, "search");
        return new J();
    }

    public final Object b(T t4) {
        return t4.B1(new C2574b(this.f3002b), this.f3003c, this.f3004d, 250930000);
    }

    public final /* bridge */ /* synthetic */ Object c() {
        return ((M0) this.f3005e.f3022s).l(this.f3002b, this.f3003c, this.f3004d, (C0756Ja) null, 3);
    }
}
