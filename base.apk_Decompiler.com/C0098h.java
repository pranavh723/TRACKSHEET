package C;

import a.C0491a;
import android.app.PendingIntent;
import android.content.res.Resources;
import android.os.Bundle;
import androidx.core.graphics.drawable.IconCompat;

/* renamed from: C.h  reason: case insensitive filesystem */
public final class C0098h {

    /* renamed from: a  reason: collision with root package name */
    public final Bundle f1592a;

    /* renamed from: b  reason: collision with root package name */
    public IconCompat f1593b;

    /* renamed from: c  reason: collision with root package name */
    public final Y[] f1594c;

    /* renamed from: d  reason: collision with root package name */
    public final boolean f1595d;

    /* renamed from: e  reason: collision with root package name */
    public final boolean f1596e = true;

    /* renamed from: f  reason: collision with root package name */
    public final int f1597f;

    /* renamed from: g  reason: collision with root package name */
    public final boolean f1598g;

    /* renamed from: h  reason: collision with root package name */
    public final int f1599h;

    /* renamed from: i  reason: collision with root package name */
    public final CharSequence f1600i;
    public final PendingIntent j;

    public C0098h(IconCompat iconCompat, CharSequence charSequence, PendingIntent pendingIntent, Bundle bundle, Y[] yArr, Y[] yArr2, boolean z3, int i6, boolean z6, boolean z7) {
        this.f1593b = iconCompat;
        if (iconCompat != null) {
            int i7 = iconCompat.f7572a;
            if ((i7 == -1 ? C0491a.r(iconCompat.f7573b) : i7) == 2) {
                this.f1599h = iconCompat.f();
            }
        }
        this.f1600i = C0104n.b(charSequence);
        this.j = pendingIntent;
        this.f1592a = bundle == null ? new Bundle() : bundle;
        this.f1594c = yArr;
        this.f1595d = z3;
        this.f1597f = i6;
        this.f1596e = z6;
        this.f1598g = z7;
    }

    public final IconCompat a() {
        int i6;
        if (this.f1593b == null && (i6 = this.f1599h) != 0) {
            this.f1593b = IconCompat.e((Resources) null, "", i6);
        }
        return this.f1593b;
    }
}
