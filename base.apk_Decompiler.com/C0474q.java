package Y0;

import android.app.Notification;

/* renamed from: Y0.q  reason: case insensitive filesystem */
public final class C0474q {

    /* renamed from: a  reason: collision with root package name */
    public final int f6850a;

    /* renamed from: b  reason: collision with root package name */
    public final int f6851b;

    /* renamed from: c  reason: collision with root package name */
    public final Notification f6852c;

    public C0474q(int i6, Notification notification, int i7) {
        this.f6850a = i6;
        this.f6852c = notification;
        this.f6851b = i7;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C0474q.class != obj.getClass()) {
            return false;
        }
        C0474q qVar = (C0474q) obj;
        if (this.f6850a == qVar.f6850a && this.f6851b == qVar.f6851b) {
            return this.f6852c.equals(qVar.f6852c);
        }
        return false;
    }

    public final int hashCode() {
        return this.f6852c.hashCode() + (((this.f6850a * 31) + this.f6851b) * 31);
    }

    public final String toString() {
        return "ForegroundInfo{mNotificationId=" + this.f6850a + ", mForegroundServiceType=" + this.f6851b + ", mNotification=" + this.f6852c + '}';
    }
}
