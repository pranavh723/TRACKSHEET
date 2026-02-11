package W1;

import Q1.j;
import com.google.android.gms.internal.ads.Pt;
import java.util.ArrayList;
import org.json.JSONObject;

/* renamed from: W1.h  reason: case insensitive filesystem */
public final /* synthetic */ class C0434h implements Pt {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f6292a;

    public /* synthetic */ C0434h(int i6) {
        this.f6292a = i6;
    }

    public final Object apply(Object obj) {
        switch (this.f6292a) {
            case 0:
                ArrayList arrayList = C0436j.f6297Y;
                return ((JSONObject) obj).optString("nas");
            default:
                ArrayList arrayList2 = C0436j.f6297Y;
                j.g("", (Exception) obj);
                return null;
        }
    }
}
