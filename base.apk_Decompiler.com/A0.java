package B2;

import L1.e;
import M1.r;
import P1.F;
import P1.G;
import P1.K;
import W1.C0427a;
import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import android.webkit.WebSettings;
import com.google.android.gms.internal.ads.H7;
import i2.y;
import java.util.Objects;
import java.util.concurrent.Callable;

public final class A0 implements Callable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f544a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Object f545b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ Object f546c;

    public /* synthetic */ A0(C0427a aVar, String str) {
        this.f544a = 6;
        this.f545b = aVar;
        this.f546c = str;
    }

    public final Object call() {
        SharedPreferences sharedPreferences;
        boolean z3 = false;
        Object obj = this.f546c;
        Object obj2 = this.f545b;
        switch (this.f544a) {
            case 0:
                I0 i02 = (I0) obj2;
                i02.f761r.A();
                C0055o oVar = i02.f761r.f948t;
                Z1.S(oVar);
                return oVar.o0((String) obj);
            case 1:
                I0 i03 = (I0) obj2;
                i03.f761r.A();
                return new C0040j(i03.f761r.o0(((h2) obj).f1142r));
            case 2:
                h2 h2Var = (h2) obj;
                String str = h2Var.f1142r;
                y.h(str);
                Z1 z12 = (Z1) obj2;
                P0 b6 = z12.b(str);
                O0 o02 = O0.ANALYTICS_STORAGE;
                if (b6.i(o02) && P0.c(100, h2Var.f1130J).i(o02)) {
                    return z12.a0(h2Var).E();
                }
                z12.a().f906F.f("Analytics storage consent denied. Returning null app instance id");
                return null;
            case 3:
                return ((e) obj).j((Context) obj2);
            case 4:
                Context context = (Context) obj;
                Context context2 = (Context) obj2;
                if (context != null) {
                    F.m("Attempting to read user agent from Google Play Services.");
                    sharedPreferences = context.getSharedPreferences("admob_user_agent", 0);
                } else {
                    F.m("Attempting to read user agent from local cache.");
                    sharedPreferences = context2.getSharedPreferences("admob_user_agent", 0);
                    z3 = true;
                }
                String string = sharedPreferences.getString("user_agent", "");
                if (TextUtils.isEmpty(string)) {
                    F.m("Reading user agent from WebSettings");
                    string = WebSettings.getDefaultUserAgent(context2);
                    if (z3) {
                        sharedPreferences.edit().putString("user_agent", string).apply();
                        F.m("Persisting user agent.");
                    }
                }
                return string;
            case 5:
                G g6 = K.f4520l;
                WebSettings webSettings = (WebSettings) obj;
                webSettings.setDatabasePath(((Context) obj2).getDatabasePath("com.google.android.gms.ads.db").getAbsolutePath());
                webSettings.setDatabaseEnabled(true);
                webSettings.setDomStorageEnabled(true);
                webSettings.setDisplayZoomControls(false);
                webSettings.setBuiltInZoomControls(true);
                webSettings.setSupportZoom(true);
                if (((Boolean) r.f3035d.f3038c.a(H7.f9921P0)).booleanValue()) {
                    webSettings.setTextZoom(100);
                }
                webSettings.setAllowContentAccess(false);
                return Boolean.TRUE;
            default:
                return ((C0427a) obj2).getClickSignals((String) obj);
        }
    }

    public /* synthetic */ A0(Context context, int i6, Object obj) {
        this.f544a = i6;
        this.f546c = obj;
        this.f545b = context;
    }

    public A0(I0 i02, h2 h2Var) {
        this.f544a = 1;
        this.f546c = h2Var;
        Objects.requireNonNull(i02);
        this.f545b = i02;
    }

    public A0(I0 i02, String str) {
        this.f544a = 0;
        this.f546c = str;
        Objects.requireNonNull(i02);
        this.f545b = i02;
    }

    public A0(Z1 z12, h2 h2Var) {
        this.f544a = 2;
        this.f546c = h2Var;
        Objects.requireNonNull(z12);
        this.f545b = z12;
    }
}
