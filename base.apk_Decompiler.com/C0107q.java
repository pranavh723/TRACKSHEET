package C;

import android.app.Notification;
import android.graphics.drawable.Icon;
import android.os.Parcelable;

/* renamed from: C.q  reason: case insensitive filesystem */
public abstract class C0107q {
    public static void b(Notification.Builder builder, Icon icon) {
        builder.setLargeIcon(icon);
    }

    public static Parcelable a(Icon icon) {
        return icon;
    }
}
