package B2;

import A.d;
import L1.m;
import M1.r;
import android.os.Bundle;
import com.google.android.gms.internal.ads.C1306jr;
import com.google.android.gms.internal.ads.C1389lm;
import com.google.android.gms.internal.ads.C1423mc;
import com.google.android.gms.internal.ads.C1467nc;
import com.google.android.gms.internal.ads.C1521om;
import com.google.android.gms.internal.ads.H7;
import java.util.Objects;
import java.util.concurrent.Callable;
import org.json.JSONObject;

public final class E0 implements Callable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f614a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Object f615b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ Object f616c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ Object f617d;

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ Object f618e;

    public /* synthetic */ E0(C1423mc mcVar, C1306jr jrVar, C1306jr jrVar2, C1306jr jrVar3) {
        this.f614a = 4;
        this.f615b = mcVar;
        this.f616c = jrVar;
        this.f617d = jrVar2;
        this.f618e = jrVar3;
    }

    public final Object call() {
        Bundle bundle;
        switch (this.f614a) {
            case 0:
                I0 i02 = (I0) this.f618e;
                i02.f761r.A();
                C0055o oVar = i02.f761r.f948t;
                Z1.S(oVar);
                return oVar.p0((String) this.f615b, (String) this.f616c, (String) this.f617d);
            case 1:
                I0 i03 = (I0) this.f618e;
                i03.f761r.A();
                C0055o oVar2 = i03.f761r.f948t;
                Z1.S(oVar2);
                return oVar2.p0((String) this.f615b, (String) this.f616c, (String) this.f617d);
            case 2:
                I0 i04 = (I0) this.f618e;
                i04.f761r.A();
                C0055o oVar3 = i04.f761r.f948t;
                Z1.S(oVar3);
                return oVar3.t0((String) this.f615b, (String) this.f616c, (String) this.f617d);
            case 3:
                I0 i05 = (I0) this.f618e;
                i05.f761r.A();
                C0055o oVar4 = i05.f761r.f948t;
                Z1.S(oVar4);
                return oVar4.t0((String) this.f615b, (String) this.f616c, (String) this.f617d);
            default:
                if (((Boolean) r.f3035d.f3038c.a(H7.f10026f2)).booleanValue() && (bundle = ((C1423mc) this.f615b).f15204D) != null) {
                    d.p(m.f2706B.j, bundle, "http-response-ready");
                }
                return new C1389lm((C1521om) ((C1306jr) this.f616c).f14729t.get(), (JSONObject) ((C1306jr) this.f617d).f14729t.get(), (C1467nc) ((C1306jr) this.f618e).f14729t.get());
        }
    }

    public E0(I0 i02, String str, String str2, String str3, int i6) {
        this.f614a = i6;
        switch (i6) {
            case 1:
                this.f615b = str;
                this.f616c = str2;
                this.f617d = str3;
                Objects.requireNonNull(i02);
                this.f618e = i02;
                return;
            case 2:
                this.f615b = str;
                this.f616c = str2;
                this.f617d = str3;
                Objects.requireNonNull(i02);
                this.f618e = i02;
                return;
            case 3:
                this.f615b = str;
                this.f616c = str2;
                this.f617d = str3;
                Objects.requireNonNull(i02);
                this.f618e = i02;
                return;
            default:
                this.f615b = str;
                this.f616c = str2;
                this.f617d = str3;
                Objects.requireNonNull(i02);
                this.f618e = i02;
                return;
        }
    }
}
