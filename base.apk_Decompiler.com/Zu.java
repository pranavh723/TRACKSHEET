package com.google.android.gms.internal.ads;

import java.io.Serializable;

public final class Zu extends C0915av implements Serializable {

    /* renamed from: s  reason: collision with root package name */
    public static final Zu f13117s = new Zu(0);

    /* renamed from: t  reason: collision with root package name */
    public static final Zu f13118t = new Zu(1);

    /* renamed from: r  reason: collision with root package name */
    public final /* synthetic */ int f13119r;

    public /* synthetic */ Zu(int i6) {
        this.f13119r = i6;
    }

    public final /* bridge */ /* synthetic */ int compare(Object obj, Object obj2) {
        switch (this.f13119r) {
            case 0:
                Comparable comparable = (Comparable) obj;
                Comparable comparable2 = (Comparable) obj2;
                comparable.getClass();
                comparable2.getClass();
                return comparable.compareTo(comparable2);
            default:
                Comparable comparable3 = (Comparable) obj;
                Comparable comparable4 = (Comparable) obj2;
                comparable3.getClass();
                if (comparable3 == comparable4) {
                    return 0;
                }
                return comparable4.compareTo(comparable3);
        }
    }

    public final String toString() {
        switch (this.f13119r) {
            case 0:
                return "Ordering.natural()";
            default:
                return "Ordering.natural().reverse()";
        }
    }
}
