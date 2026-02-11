package C;

import a.C0491a;
import android.app.Notification;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.Icon;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcelable;
import androidx.core.graphics.drawable.IconCompat;

/* renamed from: C.k  reason: case insensitive filesystem */
public final class C0101k extends I {

    /* renamed from: e  reason: collision with root package name */
    public IconCompat f1601e;

    /* renamed from: f  reason: collision with root package name */
    public IconCompat f1602f;

    /* renamed from: g  reason: collision with root package name */
    public boolean f1603g;

    /* renamed from: h  reason: collision with root package name */
    public boolean f1604h;

    public static IconCompat k(Parcelable parcelable) {
        if (parcelable == null) {
            return null;
        }
        if (parcelable instanceof Icon) {
            return IconCompat.b((Icon) parcelable);
        }
        if (parcelable instanceof Bitmap) {
            return IconCompat.d((Bitmap) parcelable);
        }
        return null;
    }

    public final void c(N n6) {
        Bitmap bitmap;
        Notification.BigPictureStyle bigContentTitle = new Notification.BigPictureStyle((Notification.Builder) n6.f1545c).setBigContentTitle((CharSequence) this.f1541c);
        IconCompat iconCompat = this.f1601e;
        Context context = (Context) n6.f1544b;
        if (iconCompat != null) {
            if (Build.VERSION.SDK_INT >= 31) {
                C0100j.a(bigContentTitle, iconCompat.h(context));
            } else {
                int i6 = iconCompat.f7572a;
                if (i6 == -1) {
                    i6 = C0491a.r(iconCompat.f7573b);
                }
                if (i6 == 1) {
                    IconCompat iconCompat2 = this.f1601e;
                    int i7 = iconCompat2.f7572a;
                    if (i7 == -1) {
                        Object obj = iconCompat2.f7573b;
                        if (obj instanceof Bitmap) {
                            bitmap = (Bitmap) obj;
                        } else {
                            bitmap = null;
                        }
                    } else if (i7 == 1) {
                        bitmap = (Bitmap) iconCompat2.f7573b;
                    } else if (i7 == 5) {
                        bitmap = IconCompat.c((Bitmap) iconCompat2.f7573b, true);
                    } else {
                        throw new IllegalStateException("called getBitmap() on " + iconCompat2);
                    }
                    bigContentTitle = bigContentTitle.bigPicture(bitmap);
                }
            }
        }
        if (this.f1603g) {
            IconCompat iconCompat3 = this.f1602f;
            if (iconCompat3 == null) {
                bigContentTitle.bigLargeIcon((Bitmap) null);
            } else {
                C0099i.a(bigContentTitle, iconCompat3.h(context));
            }
        }
        if (this.f1539a) {
            bigContentTitle.setSummaryText((CharSequence) this.f1542d);
        }
        if (Build.VERSION.SDK_INT >= 31) {
            C0100j.c(bigContentTitle, this.f1604h);
            C0100j.b(bigContentTitle, (CharSequence) null);
        }
    }

    public final String f() {
        return "androidx.core.app.NotificationCompat$BigPictureStyle";
    }

    public final void h(Bundle bundle) {
        IconCompat iconCompat;
        super.h(bundle);
        if (bundle.containsKey("android.largeIcon.big")) {
            this.f1602f = k(bundle.getParcelable("android.largeIcon.big"));
            this.f1603g = true;
        }
        Parcelable parcelable = bundle.getParcelable("android.picture");
        if (parcelable != null) {
            iconCompat = k(parcelable);
        } else {
            iconCompat = k(bundle.getParcelable("android.pictureIcon"));
        }
        this.f1601e = iconCompat;
        this.f1604h = bundle.getBoolean("android.showBigPictureWhenCollapsed");
    }

    public final void l(Bitmap bitmap) {
        IconCompat iconCompat;
        if (bitmap == null) {
            iconCompat = null;
        } else {
            iconCompat = IconCompat.d(bitmap);
        }
        this.f1602f = iconCompat;
        this.f1603g = true;
    }
}
