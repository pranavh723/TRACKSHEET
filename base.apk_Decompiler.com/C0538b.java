package androidx.fragment.app;

import android.os.Parcel;
import android.os.Parcelable;
import android.support.v4.media.session.a;
import android.text.TextUtils;
import java.util.ArrayList;

/* renamed from: androidx.fragment.app.b  reason: case insensitive filesystem */
public final class C0538b implements Parcelable {
    public static final Parcelable.Creator<C0538b> CREATOR = new a(3);

    /* renamed from: A  reason: collision with root package name */
    public final int f7879A;

    /* renamed from: B  reason: collision with root package name */
    public final CharSequence f7880B;

    /* renamed from: C  reason: collision with root package name */
    public final ArrayList f7881C;

    /* renamed from: D  reason: collision with root package name */
    public final ArrayList f7882D;
    public final boolean E;

    /* renamed from: r  reason: collision with root package name */
    public final int[] f7883r;

    /* renamed from: s  reason: collision with root package name */
    public final ArrayList f7884s;

    /* renamed from: t  reason: collision with root package name */
    public final int[] f7885t;

    /* renamed from: u  reason: collision with root package name */
    public final int[] f7886u;

    /* renamed from: v  reason: collision with root package name */
    public final int f7887v;

    /* renamed from: w  reason: collision with root package name */
    public final String f7888w;

    /* renamed from: x  reason: collision with root package name */
    public final int f7889x;

    /* renamed from: y  reason: collision with root package name */
    public final int f7890y;

    /* renamed from: z  reason: collision with root package name */
    public final CharSequence f7891z;

    public C0538b(C0536a aVar) {
        int size = aVar.f7860a.size();
        this.f7883r = new int[(size * 6)];
        if (aVar.f7866g) {
            this.f7884s = new ArrayList(size);
            this.f7885t = new int[size];
            this.f7886u = new int[size];
            int i6 = 0;
            for (int i7 = 0; i7 < size; i7++) {
                r0 r0Var = (r0) aVar.f7860a.get(i7);
                int i8 = i6 + 1;
                this.f7883r[i6] = r0Var.f8023a;
                ArrayList arrayList = this.f7884s;
                H h6 = r0Var.f8024b;
                arrayList.add(h6 != null ? h6.mWho : null);
                int[] iArr = this.f7883r;
                iArr[i8] = r0Var.f8025c;
                iArr[i6 + 2] = r0Var.f8026d;
                iArr[i6 + 3] = r0Var.f8027e;
                int i9 = i6 + 5;
                iArr[i6 + 4] = r0Var.f8028f;
                i6 += 6;
                iArr[i9] = r0Var.f8029g;
                this.f7885t[i7] = r0Var.f8030h.ordinal();
                this.f7886u[i7] = r0Var.f8031i.ordinal();
            }
            this.f7887v = aVar.f7865f;
            this.f7888w = aVar.f7867h;
            this.f7889x = aVar.f7876r;
            this.f7890y = aVar.f7868i;
            this.f7891z = aVar.j;
            this.f7879A = aVar.f7869k;
            this.f7880B = aVar.f7870l;
            this.f7881C = aVar.f7871m;
            this.f7882D = aVar.f7872n;
            this.E = aVar.f7873o;
            return;
        }
        throw new IllegalStateException("Not on back stack");
    }

    public final int describeContents() {
        return 0;
    }

    public final void writeToParcel(Parcel parcel, int i6) {
        parcel.writeIntArray(this.f7883r);
        parcel.writeStringList(this.f7884s);
        parcel.writeIntArray(this.f7885t);
        parcel.writeIntArray(this.f7886u);
        parcel.writeInt(this.f7887v);
        parcel.writeString(this.f7888w);
        parcel.writeInt(this.f7889x);
        parcel.writeInt(this.f7890y);
        TextUtils.writeToParcel(this.f7891z, parcel, 0);
        parcel.writeInt(this.f7879A);
        TextUtils.writeToParcel(this.f7880B, parcel, 0);
        parcel.writeStringList(this.f7881C);
        parcel.writeStringList(this.f7882D);
        parcel.writeInt(this.E ? 1 : 0);
    }

    public C0538b(Parcel parcel) {
        this.f7883r = parcel.createIntArray();
        this.f7884s = parcel.createStringArrayList();
        this.f7885t = parcel.createIntArray();
        this.f7886u = parcel.createIntArray();
        this.f7887v = parcel.readInt();
        this.f7888w = parcel.readString();
        this.f7889x = parcel.readInt();
        this.f7890y = parcel.readInt();
        Parcelable.Creator creator = TextUtils.CHAR_SEQUENCE_CREATOR;
        this.f7891z = (CharSequence) creator.createFromParcel(parcel);
        this.f7879A = parcel.readInt();
        this.f7880B = (CharSequence) creator.createFromParcel(parcel);
        this.f7881C = parcel.createStringArrayList();
        this.f7882D = parcel.createStringArrayList();
        this.E = parcel.readInt() != 0;
    }
}
