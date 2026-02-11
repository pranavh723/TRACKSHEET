package C;

import android.app.Notification;
import android.app.PendingIntent;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import androidx.core.graphics.drawable.IconCompat;
import com.stoopidideas.attendex.R;
import java.util.ArrayList;

/* renamed from: C.n  reason: case insensitive filesystem */
public final class C0104n {

    /* renamed from: A  reason: collision with root package name */
    public int f1607A = 0;

    /* renamed from: B  reason: collision with root package name */
    public String f1608B;

    /* renamed from: C  reason: collision with root package name */
    public String f1609C;

    /* renamed from: D  reason: collision with root package name */
    public long f1610D;
    public int E = 0;

    /* renamed from: F  reason: collision with root package name */
    public final boolean f1611F;

    /* renamed from: G  reason: collision with root package name */
    public final Notification f1612G;

    /* renamed from: H  reason: collision with root package name */
    public boolean f1613H;
    public final ArrayList I;

    /* renamed from: a  reason: collision with root package name */
    public final Context f1614a;

    /* renamed from: b  reason: collision with root package name */
    public final ArrayList f1615b = new ArrayList();

    /* renamed from: c  reason: collision with root package name */
    public final ArrayList f1616c = new ArrayList();

    /* renamed from: d  reason: collision with root package name */
    public final ArrayList f1617d = new ArrayList();

    /* renamed from: e  reason: collision with root package name */
    public CharSequence f1618e;

    /* renamed from: f  reason: collision with root package name */
    public CharSequence f1619f;

    /* renamed from: g  reason: collision with root package name */
    public PendingIntent f1620g;

    /* renamed from: h  reason: collision with root package name */
    public PendingIntent f1621h;

    /* renamed from: i  reason: collision with root package name */
    public IconCompat f1622i;
    public int j;

    /* renamed from: k  reason: collision with root package name */
    public int f1623k;

    /* renamed from: l  reason: collision with root package name */
    public boolean f1624l = true;

    /* renamed from: m  reason: collision with root package name */
    public boolean f1625m;

    /* renamed from: n  reason: collision with root package name */
    public I f1626n;

    /* renamed from: o  reason: collision with root package name */
    public CharSequence f1627o;

    /* renamed from: p  reason: collision with root package name */
    public int f1628p;

    /* renamed from: q  reason: collision with root package name */
    public int f1629q;

    /* renamed from: r  reason: collision with root package name */
    public boolean f1630r;

    /* renamed from: s  reason: collision with root package name */
    public String f1631s;

    /* renamed from: t  reason: collision with root package name */
    public boolean f1632t;

    /* renamed from: u  reason: collision with root package name */
    public boolean f1633u = false;

    /* renamed from: v  reason: collision with root package name */
    public boolean f1634v;

    /* renamed from: w  reason: collision with root package name */
    public boolean f1635w;

    /* renamed from: x  reason: collision with root package name */
    public String f1636x;

    /* renamed from: y  reason: collision with root package name */
    public Bundle f1637y;

    /* renamed from: z  reason: collision with root package name */
    public int f1638z = 0;

    public C0104n(Context context, String str) {
        Notification notification = new Notification();
        this.f1612G = notification;
        this.f1614a = context;
        this.f1608B = str;
        notification.when = System.currentTimeMillis();
        notification.audioStreamType = -1;
        this.f1623k = 0;
        this.I = new ArrayList();
        this.f1611F = true;
    }

    public static CharSequence b(CharSequence charSequence) {
        if (charSequence != null && charSequence.length() > 5120) {
            return charSequence.subSequence(0, 5120);
        }
        return charSequence;
    }

    public final Notification a() {
        Notification notification;
        Bundle bundle;
        N n6 = new N(this);
        C0104n nVar = (C0104n) n6.f1546d;
        I i6 = nVar.f1626n;
        if (i6 != null) {
            i6.c(n6);
        }
        int i7 = Build.VERSION.SDK_INT;
        Notification.Builder builder = (Notification.Builder) n6.f1545c;
        if (i7 >= 26) {
            notification = builder.build();
        } else {
            Notification build = builder.build();
            int i8 = n6.f1543a;
            if (i8 != 0) {
                if (!(build.getGroup() == null || (build.flags & 512) == 0 || i8 != 2)) {
                    build.sound = null;
                    build.vibrate = null;
                    build.defaults &= -4;
                }
                if (build.getGroup() != null && (build.flags & 512) == 0 && i8 == 1) {
                    build.sound = null;
                    build.vibrate = null;
                    build.defaults &= -4;
                }
            }
            notification = build;
        }
        if (i6 != null) {
            nVar.f1626n.getClass();
        }
        if (!(i6 == null || (bundle = notification.extras) == null)) {
            i6.a(bundle);
        }
        return notification;
    }

    public final void c(int i6, boolean z3) {
        Notification notification = this.f1612G;
        if (z3) {
            notification.flags = i6 | notification.flags;
            return;
        }
        notification.flags = (~i6) & notification.flags;
    }

    public final void d(Bitmap bitmap) {
        IconCompat iconCompat;
        if (bitmap == null) {
            iconCompat = null;
        } else {
            if (Build.VERSION.SDK_INT < 27) {
                Resources resources = this.f1614a.getResources();
                int dimensionPixelSize = resources.getDimensionPixelSize(R.dimen.compat_notification_large_icon_max_width);
                int dimensionPixelSize2 = resources.getDimensionPixelSize(R.dimen.compat_notification_large_icon_max_height);
                if (bitmap.getWidth() > dimensionPixelSize || bitmap.getHeight() > dimensionPixelSize2) {
                    double min = Math.min(((double) dimensionPixelSize) / ((double) Math.max(1, bitmap.getWidth())), ((double) dimensionPixelSize2) / ((double) Math.max(1, bitmap.getHeight())));
                    bitmap = Bitmap.createScaledBitmap(bitmap, (int) Math.ceil(((double) bitmap.getWidth()) * min), (int) Math.ceil(((double) bitmap.getHeight()) * min), true);
                }
            }
            iconCompat = IconCompat.d(bitmap);
        }
        this.f1622i = iconCompat;
    }

    public final void e(Uri uri) {
        Notification notification = this.f1612G;
        notification.sound = uri;
        notification.audioStreamType = -1;
        notification.audioAttributes = C0103m.a(C0103m.d(C0103m.c(C0103m.b(), 4), 5));
    }

    public final void f(I i6) {
        if (this.f1626n != i6) {
            this.f1626n = i6;
            if (i6 != null && ((C0104n) i6.f1540b) != this) {
                i6.f1540b = this;
                f(i6);
            }
        }
    }
}
