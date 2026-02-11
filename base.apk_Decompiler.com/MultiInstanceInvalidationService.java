package androidx.room;

import android.app.Service;
import android.content.Intent;
import android.os.IBinder;
import java.util.LinkedHashMap;
import n5.h;
import v0.C2746p;
import v0.C2747q;

public final class MultiInstanceInvalidationService extends Service {

    /* renamed from: r  reason: collision with root package name */
    public int f8369r;

    /* renamed from: s  reason: collision with root package name */
    public final LinkedHashMap f8370s = new LinkedHashMap();

    /* renamed from: t  reason: collision with root package name */
    public final C2747q f8371t = new C2747q(this);

    /* renamed from: u  reason: collision with root package name */
    public final C2746p f8372u = new C2746p(this);

    public final IBinder onBind(Intent intent) {
        h.e("intent", intent);
        return this.f8372u;
    }
}
