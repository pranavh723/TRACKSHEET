package W1;

import android.net.Uri;
import android.text.TextUtils;
import com.google.android.gms.internal.ads.Pt;
import java.util.ArrayList;

/* renamed from: W1.b  reason: case insensitive filesystem */
public final /* synthetic */ class C0428b implements Pt {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ C0436j f6280a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ ArrayList f6281b;

    public /* synthetic */ C0428b(C0436j jVar, ArrayList arrayList) {
        this.f6280a = jVar;
        this.f6281b = arrayList;
    }

    public final Object apply(Object obj) {
        String str = (String) obj;
        ArrayList arrayList = new ArrayList();
        for (Uri uri : this.f6281b) {
            C0436j jVar = this.f6280a;
            if (!C0436j.i4(uri, jVar.f6315Q, jVar.f6316R) || TextUtils.isEmpty(str)) {
                arrayList.add(uri);
            } else {
                arrayList.add(C0436j.k4(uri, "nas", str));
            }
        }
        return arrayList;
    }
}
