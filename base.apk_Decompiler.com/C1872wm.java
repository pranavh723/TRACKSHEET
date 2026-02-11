package com.google.android.gms.internal.ads;

import android.graphics.drawable.Drawable;

/* renamed from: com.google.android.gms.internal.ads.wm  reason: case insensitive filesystem */
public final class C1872wm {

    /* renamed from: a  reason: collision with root package name */
    public final String f17415a;

    /* renamed from: b  reason: collision with root package name */
    public final String f17416b;

    /* renamed from: c  reason: collision with root package name */
    public final Drawable f17417c;

    public C1872wm(String str, String str2, Drawable drawable) {
        this.f17415a = str;
        if (str2 != null) {
            this.f17416b = str2;
            this.f17417c = drawable;
            return;
        }
        throw new NullPointerException("Null imageUrl");
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof C1872wm) {
            C1872wm wmVar = (C1872wm) obj;
            String str = this.f17415a;
            if (str != null ? str.equals(wmVar.f17415a) : wmVar.f17415a == null) {
                if (this.f17416b.equals(wmVar.f17416b)) {
                    Drawable drawable = wmVar.f17417c;
                    Drawable drawable2 = this.f17417c;
                    if (drawable2 != null ? drawable2.equals(drawable) : drawable == null) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        int i6;
        int i7 = 0;
        String str = this.f17415a;
        if (str == null) {
            i6 = 0;
        } else {
            i6 = str.hashCode();
        }
        int hashCode = ((i6 ^ 1000003) * 1000003) ^ this.f17416b.hashCode();
        Drawable drawable = this.f17417c;
        if (drawable != null) {
            i7 = drawable.hashCode();
        }
        return i7 ^ (hashCode * 1000003);
    }

    public final String toString() {
        String valueOf = String.valueOf(this.f17417c);
        return "OfflineAdAssets{advertiserName=" + this.f17415a + ", imageUrl=" + this.f17416b + ", icon=" + valueOf + "}";
    }
}
