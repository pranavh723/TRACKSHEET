package W1;

import M1.C0159q;
import N2.c;
import android.net.Uri;
import android.util.JsonReader;
import com.google.android.gms.internal.ads.C1093ew;
import com.google.android.gms.internal.ads.C1171gm;
import com.google.android.gms.internal.ads.C1423mc;
import com.google.android.gms.internal.ads.C7;
import java.io.InputStreamReader;
import java.util.ArrayList;
import org.json.JSONException;

/* renamed from: W1.e  reason: case insensitive filesystem */
public final /* synthetic */ class C0431e implements C1093ew {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f6289a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Object f6290b;

    public /* synthetic */ C0431e(int i6, Object obj) {
        this.f6289a = i6;
        this.f6290b = obj;
    }

    public final c k(Object obj) {
        switch (this.f6289a) {
            case 0:
                C0436j jVar = (C0436j) this.f6290b;
                return C7.C0(jVar.d4("google.afma.nativeAds.getPublisherCustomRenderedClickSignals"), new C0432f(jVar, (Uri) obj), jVar.f6327x);
            case 1:
                C0436j jVar2 = (C0436j) this.f6290b;
                return C7.C0(jVar2.d4("google.afma.nativeAds.getPublisherCustomRenderedImpressionSignals"), new C0428b(jVar2, (ArrayList) obj), jVar2.f6327x);
            default:
                C1171gm gmVar = (C1171gm) obj;
                t tVar = new t(new JsonReader(new InputStreamReader(gmVar.f14298a)), gmVar.f14299b);
                C1423mc mcVar = (C1423mc) this.f6290b;
                try {
                    tVar.f6372b = C0159q.f3029f.f3030a.i(mcVar.f15205r).toString();
                } catch (JSONException unused) {
                    tVar.f6372b = "{}";
                }
                if (!mcVar.E.isEmpty()) {
                    try {
                        tVar.f6373c = C0159q.f3029f.f3030a.i(mcVar.E).toString();
                    } catch (JSONException unused2) {
                    }
                }
                return C7.t0(tVar);
        }
    }
}
