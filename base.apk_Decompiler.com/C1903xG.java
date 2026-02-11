package com.google.android.gms.internal.ads;

/* renamed from: com.google.android.gms.internal.ads.xG  reason: case insensitive filesystem */
public final class C1903xG {

    /* renamed from: d  reason: collision with root package name */
    public static final C1903xG f17566d = new C1903xG(new C0707Ca[0]);

    /* renamed from: a  reason: collision with root package name */
    public final int f17567a;

    /* renamed from: b  reason: collision with root package name */
    public final C0960bv f17568b;

    /* renamed from: c  reason: collision with root package name */
    public int f17569c;

    static {
        int i6 = So.f11890a;
        Integer.toString(0, 36);
    }

    public C1903xG(C0707Ca... caArr) {
        this.f17568b = Mu.q(caArr);
        this.f17567a = caArr.length;
        int i6 = 0;
        while (i6 < this.f17568b.f13575u) {
            int i7 = i6 + 1;
            int i8 = i7;
            while (true) {
                C0960bv bvVar = this.f17568b;
                if (i8 >= bvVar.f13575u) {
                    break;
                }
                if (((C0707Ca) bvVar.get(i6)).equals(this.f17568b.get(i8))) {
                    Ih.B("TrackGroupArray", "", new IllegalArgumentException("Multiple identical TrackGroups added to one TrackGroupArray."));
                }
                i8++;
            }
            i6 = i7;
        }
    }

    public final C0707Ca a(int i6) {
        return (C0707Ca) this.f17568b.get(i6);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C1903xG.class != obj.getClass()) {
            return false;
        }
        C1903xG xGVar = (C1903xG) obj;
        if (this.f17567a != xGVar.f17567a || !this.f17568b.equals(xGVar.f17568b)) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        int i6 = this.f17569c;
        if (i6 != 0) {
            return i6;
        }
        int hashCode = this.f17568b.hashCode();
        this.f17569c = hashCode;
        return hashCode;
    }
}
