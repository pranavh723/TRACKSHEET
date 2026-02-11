package P1;

import M1.C0159q;
import M1.r;
import Q1.e;
import android.content.Context;
import com.google.android.gms.internal.ads.C1712t1;
import com.google.android.gms.internal.ads.C1978z3;
import com.google.android.gms.internal.ads.C3;
import com.google.android.gms.internal.ads.D3;
import com.google.android.gms.internal.ads.D7;
import com.google.android.gms.internal.ads.H7;
import com.google.android.gms.internal.ads.N3;
import com.google.android.gms.internal.ads.Xi;
import f2.f;
import f2.j;
import java.io.File;
import java.util.regex.Pattern;

/* renamed from: P1.n  reason: case insensitive filesystem */
public final class C0345n extends Xi {

    /* renamed from: u  reason: collision with root package name */
    public final Context f4579u;

    public C0345n(Context context, C1712t1 t1Var) {
        super(t1Var);
        this.f4579u = context;
    }

    public static D3 s(Context context) {
        D3 d32 = new D3(new N3(new File(new File(context.getCacheDir(), "admob_volley").getPath())), new C0345n(context, new C1712t1(22)));
        d32.c();
        return d32;
    }

    public final C1978z3 f(C3 c32) {
        if (c32.f9082s == 0) {
            D7 d7 = H7.t4;
            String str = c32.f9083t;
            if (Pattern.matches((String) r.f3035d.f3038c.a(d7), str)) {
                e eVar = C0159q.f3029f.f3030a;
                f fVar = f.f19415b;
                Context context = this.f4579u;
                if (fVar.c(context, 13400000) == 0) {
                    C1978z3 f6 = new j(context).f(c32);
                    if (f6 != null) {
                        F.m("Got gmscore asset response: ".concat(String.valueOf(str)));
                        return f6;
                    }
                    F.m("Failed to get gmscore asset response: ".concat(String.valueOf(str)));
                }
            }
        }
        return super.f(c32);
    }
}
