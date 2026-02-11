package C;

import android.app.Notification;
import android.os.Bundle;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;

/* renamed from: C.l  reason: case insensitive filesystem */
public final class C0102l extends I {

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ int f1605e;

    /* renamed from: f  reason: collision with root package name */
    public Object f1606f;

    public C0102l(int i6) {
        this.f1605e = i6;
        switch (i6) {
            case 1:
                this.f1606f = new ArrayList();
                return;
            default:
                return;
        }
    }

    public final void c(N n6) {
        switch (this.f1605e) {
            case 0:
                Notification.BigTextStyle bigText = new Notification.BigTextStyle((Notification.Builder) n6.f1545c).setBigContentTitle((CharSequence) this.f1541c).bigText((CharSequence) this.f1606f);
                if (this.f1539a) {
                    bigText.setSummaryText((CharSequence) this.f1542d);
                    return;
                }
                return;
            default:
                Notification.InboxStyle bigContentTitle = new Notification.InboxStyle((Notification.Builder) n6.f1545c).setBigContentTitle((CharSequence) this.f1541c);
                if (this.f1539a) {
                    bigContentTitle.setSummaryText((CharSequence) this.f1542d);
                }
                Iterator it = ((ArrayList) this.f1606f).iterator();
                while (it.hasNext()) {
                    bigContentTitle.addLine((CharSequence) it.next());
                }
                return;
        }
    }

    public final String f() {
        switch (this.f1605e) {
            case 0:
                return "androidx.core.app.NotificationCompat$BigTextStyle";
            default:
                return "androidx.core.app.NotificationCompat$InboxStyle";
        }
    }

    public final void h(Bundle bundle) {
        switch (this.f1605e) {
            case 0:
                super.h(bundle);
                this.f1606f = bundle.getCharSequence("android.bigText");
                return;
            default:
                super.h(bundle);
                ArrayList arrayList = (ArrayList) this.f1606f;
                arrayList.clear();
                if (bundle.containsKey("android.textLines")) {
                    Collections.addAll(arrayList, bundle.getCharSequenceArray("android.textLines"));
                    return;
                }
                return;
        }
    }
}
