package C;

import Y0.A;
import android.app.ForegroundServiceStartNotAllowedException;
import android.app.Notification;
import android.app.RemoteInput;
import android.content.Context;
import android.graphics.Insets;
import android.util.Log;
import androidx.work.impl.foreground.SystemForegroundService;

/* renamed from: C.c  reason: case insensitive filesystem */
public abstract class C0093c {
    public static String a(Context context) {
        return context.getOpPackageName();
    }

    public static Insets b(int i6, int i7, int i8, int i9) {
        return Insets.of(i6, i7, i8, i9);
    }

    public static void c(Notification.Builder builder, boolean z3) {
        builder.setAllowSystemGeneratedContextualActions(z3);
    }

    public static void d(Notification.Builder builder) {
        builder.setBubbleMetadata((Notification.BubbleMetadata) null);
    }

    public static void e(Notification.Action.Builder builder, boolean z3) {
        builder.setContextual(z3);
    }

    public static void f(RemoteInput.Builder builder) {
        builder.setEditChoicesBeforeSending(0);
    }

    public static void g(SystemForegroundService systemForegroundService, int i6, Notification notification, int i7) {
        systemForegroundService.startForeground(i6, notification, i7);
    }

    public static void h(SystemForegroundService systemForegroundService, int i6, Notification notification, int i7) {
        try {
            systemForegroundService.startForeground(i6, notification, i7);
        } catch (ForegroundServiceStartNotAllowedException e4) {
            A e6 = A.e();
            String str = SystemForegroundService.f8407v;
            if (e6.f6748a <= 5) {
                Log.w(str, "Unable to start foreground service", e4);
            }
        } catch (SecurityException e7) {
            A e8 = A.e();
            String str2 = SystemForegroundService.f8407v;
            if (e8.f6748a <= 5) {
                Log.w(str2, "Unable to start foreground service", e7);
            }
        }
    }
}
