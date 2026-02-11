package W1;

import N2.c;
import android.content.Context;
import android.widget.ImageView;
import com.google.android.gms.internal.ads.C0848Wb;
import com.google.android.gms.internal.ads.C1093ew;
import com.google.android.gms.internal.ads.C1563pk;
import java.util.Map;
import o2.C2502a;
import org.json.JSONObject;

/* renamed from: W1.c  reason: case insensitive filesystem */
public final /* synthetic */ class C0429c implements C1093ew {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ C0436j f6282a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ C1563pk[] f6283b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ String f6284c;

    public /* synthetic */ C0429c(C0436j jVar, C1563pk[] pkVarArr, String str) {
        this.f6282a = jVar;
        this.f6283b = pkVarArr;
        this.f6284c = str;
    }

    public final c k(Object obj) {
        C1563pk pkVar = (C1563pk) obj;
        this.f6283b[0] = pkVar;
        C0436j jVar = this.f6282a;
        Context context = jVar.f6323t;
        C0848Wb wb = jVar.f6329z;
        Map map = wb.f12571s;
        JSONObject w6 = C2502a.w(context, map, map, wb.f12570r, (ImageView.ScaleType) null);
        JSONObject z3 = C2502a.z(jVar.f6323t, jVar.f6329z.f12570r);
        JSONObject y2 = C2502a.y(jVar.f6329z.f12570r);
        JSONObject x6 = C2502a.x(jVar.f6323t, jVar.f6329z.f12570r);
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("asset_view_signal", w6);
        jSONObject.put("ad_view_signal", z3);
        jSONObject.put("scroll_view_signal", y2);
        jSONObject.put("lock_screen_signal", x6);
        String str = this.f6284c;
        if ("google.afma.nativeAds.getPublisherCustomRenderedClickSignals".equals(str)) {
            jSONObject.put("click_signal", C2502a.v((String) null, jVar.f6323t, jVar.f6302B, jVar.f6301A));
        }
        return pkVar.a(str, jSONObject);
    }
}
