package com.google.android.gms.internal.ads;

/* renamed from: com.google.android.gms.internal.ads.xp  reason: case insensitive filesystem */
public abstract class C1919xp {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f17651a = 1;

    /* renamed from: b  reason: collision with root package name */
    public int f17652b;

    public /* synthetic */ C1919xp() {
    }

    public static String b(int i6) {
        StringBuilder sb = new StringBuilder();
        sb.append((char) ((i6 >> 24) & 255));
        sb.append((char) ((i6 >> 16) & 255));
        sb.append((char) ((i6 >> 8) & 255));
        sb.append((char) (i6 & 255));
        return sb.toString();
    }

    public boolean a(int i6) {
        if ((this.f17652b & i6) == i6) {
            return true;
        }
        return false;
    }

    public boolean c() {
        return a(1);
    }

    public String toString() {
        switch (this.f17651a) {
            case 0:
                return b(this.f17652b);
            default:
                return super.toString();
        }
    }

    public /* synthetic */ C1919xp(int i6) {
        this.f17652b = i6;
    }
}
