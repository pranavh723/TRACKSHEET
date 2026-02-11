package f5;

import A.d;
import Z4.e;
import java.io.Serializable;
import n5.h;

/* renamed from: f5.b  reason: case insensitive filesystem */
public final class C2281b extends e implements C2280a, Serializable {

    /* renamed from: r  reason: collision with root package name */
    public final Enum[] f19492r;

    public C2281b(Enum[] enumArr) {
        h.e("entries", enumArr);
        this.f19492r = enumArr;
    }

    public final int b() {
        return this.f19492r.length;
    }

    public final boolean contains(Object obj) {
        Enum enumR;
        if (!(obj instanceof Enum)) {
            return false;
        }
        Enum enumR2 = (Enum) obj;
        h.e("element", enumR2);
        int ordinal = enumR2.ordinal();
        Enum[] enumArr = this.f19492r;
        h.e("<this>", enumArr);
        if (ordinal < 0 || ordinal >= enumArr.length) {
            enumR = null;
        } else {
            enumR = enumArr[ordinal];
        }
        if (enumR == enumR2) {
            return true;
        }
        return false;
    }

    public final Object get(int i6) {
        Enum[] enumArr = this.f19492r;
        int length = enumArr.length;
        if (i6 >= 0 && i6 < length) {
            return enumArr[i6];
        }
        throw new IndexOutOfBoundsException(d.g(i6, length, "index: ", ", size: "));
    }

    public final int indexOf(Object obj) {
        Enum enumR;
        if (!(obj instanceof Enum)) {
            return -1;
        }
        Enum enumR2 = (Enum) obj;
        h.e("element", enumR2);
        int ordinal = enumR2.ordinal();
        Enum[] enumArr = this.f19492r;
        h.e("<this>", enumArr);
        if (ordinal < 0 || ordinal >= enumArr.length) {
            enumR = null;
        } else {
            enumR = enumArr[ordinal];
        }
        if (enumR == enumR2) {
            return ordinal;
        }
        return -1;
    }

    public final int lastIndexOf(Object obj) {
        Enum enumR;
        if (!(obj instanceof Enum)) {
            return -1;
        }
        Enum enumR2 = (Enum) obj;
        h.e("element", enumR2);
        int ordinal = enumR2.ordinal();
        Enum[] enumArr = this.f19492r;
        h.e("<this>", enumArr);
        if (ordinal < 0 || ordinal >= enumArr.length) {
            enumR = null;
        } else {
            enumR = enumArr[ordinal];
        }
        if (enumR == enumR2) {
            return ordinal;
        }
        return -1;
    }
}
