package W1;

import android.net.Uri;
import android.text.TextUtils;
import com.google.android.gms.internal.ads.Pt;

/* renamed from: W1.f  reason: case insensitive filesystem */
public final /* synthetic */ class C0432f implements Pt {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Uri f6291a;

    public /* synthetic */ C0432f(C0436j jVar, Uri uri) {
        this.f6291a = uri;
    }

    public final Object apply(Object obj) {
        String str = (String) obj;
        boolean isEmpty = TextUtils.isEmpty(str);
        Uri uri = this.f6291a;
        if (!isEmpty) {
            return C0436j.k4(uri, "nas", str);
        }
        return uri;
    }
}
