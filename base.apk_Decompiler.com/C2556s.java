package o4;

import Y0.P;
import android.content.Context;
import m5.C2402a;
import n5.i;

/* renamed from: o4.s  reason: case insensitive filesystem */
public final class C2556s extends i implements C2402a {

    /* renamed from: s  reason: collision with root package name */
    public final /* synthetic */ int f21083s;

    /* renamed from: t  reason: collision with root package name */
    public final /* synthetic */ Context f21084t;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C2556s(Context context, int i6) {
        super(0);
        this.f21083s = i6;
        this.f21084t = context;
    }

    public final Object a() {
        switch (this.f21083s) {
            case 0:
                return P.s(this.f21084t, C2511E.f20928b);
            default:
                return P.s(this.f21084t, C2511E.f20927a);
        }
    }
}
