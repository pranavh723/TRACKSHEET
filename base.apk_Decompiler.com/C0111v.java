package C;

import android.app.Notification;

/* renamed from: C.v  reason: case insensitive filesystem */
public final class C0111v extends I {

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ int f1648e;

    public /* synthetic */ C0111v(int i6) {
        this.f1648e = i6;
    }

    public final void c(N n6) {
        switch (this.f1648e) {
            case 0:
                ((Notification.Builder) n6.f1545c).setStyle(C0110u.a());
                return;
            default:
                ((Notification.Builder) n6.f1545c).setStyle(new Notification.MediaStyle());
                return;
        }
    }

    public String f() {
        switch (this.f1648e) {
            case 0:
                return "androidx.core.app.NotificationCompat$DecoratedCustomViewStyle";
            default:
                return super.f();
        }
    }
}
