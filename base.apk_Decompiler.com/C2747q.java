package v0;

import android.os.IInterface;
import android.os.RemoteCallbackList;
import androidx.room.MultiInstanceInvalidationService;
import n5.h;

/* renamed from: v0.q  reason: case insensitive filesystem */
public final class C2747q extends RemoteCallbackList {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ MultiInstanceInvalidationService f22053a;

    public C2747q(MultiInstanceInvalidationService multiInstanceInvalidationService) {
        this.f22053a = multiInstanceInvalidationService;
    }

    public final void onCallbackDied(IInterface iInterface, Object obj) {
        h.e("callback", (C2734d) iInterface);
        h.e("cookie", obj);
        this.f22053a.f8370s.remove((Integer) obj);
    }
}
