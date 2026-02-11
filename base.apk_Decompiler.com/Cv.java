package com.google.android.gms.internal.ads;

import java.io.Serializable;
import java.util.AbstractList;
import java.util.Collections;
import java.util.List;
import java.util.RandomAccess;
import java.util.Spliterator;
import java.util.Spliterators;

public final class Cv extends AbstractList implements RandomAccess, Serializable {

    /* renamed from: r  reason: collision with root package name */
    public final int[] f9238r;

    /* renamed from: s  reason: collision with root package name */
    public final int f9239s;

    /* renamed from: t  reason: collision with root package name */
    public final int f9240t;

    public Cv(int i6, int i7, int[] iArr) {
        this.f9238r = iArr;
        this.f9239s = i6;
        this.f9240t = i7;
    }

    public final boolean contains(Object obj) {
        if (!(obj instanceof Integer)) {
            return false;
        }
        int intValue = ((Integer) obj).intValue();
        int i6 = this.f9239s;
        while (true) {
            if (i6 >= this.f9240t) {
                i6 = -1;
                break;
            } else if (this.f9238r[i6] == intValue) {
                break;
            } else {
                i6++;
            }
        }
        if (i6 != -1) {
            return true;
        }
        return false;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof Cv)) {
            return super.equals(obj);
        }
        Cv cv = (Cv) obj;
        int i6 = cv.f9240t;
        int i7 = cv.f9239s;
        int i8 = i6 - i7;
        int i9 = this.f9240t;
        int i10 = this.f9239s;
        int i11 = i9 - i10;
        if (i8 != i11) {
            return false;
        }
        for (int i12 = 0; i12 < i11; i12++) {
            if (this.f9238r[i10 + i12] != cv.f9238r[i7 + i12]) {
                return false;
            }
        }
        return true;
    }

    public final /* bridge */ /* synthetic */ Object get(int i6) {
        int i7 = this.f9240t;
        int i8 = this.f9239s;
        I7.i(i6, i7 - i8);
        return Integer.valueOf(this.f9238r[i8 + i6]);
    }

    public final int hashCode() {
        int i6 = 1;
        for (int i7 = this.f9239s; i7 < this.f9240t; i7++) {
            i6 = (i6 * 31) + this.f9238r[i7];
        }
        return i6;
    }

    public final int indexOf(Object obj) {
        if (obj instanceof Integer) {
            int intValue = ((Integer) obj).intValue();
            int i6 = this.f9239s;
            int i7 = i6;
            while (true) {
                if (i7 >= this.f9240t) {
                    i7 = -1;
                    break;
                } else if (this.f9238r[i7] == intValue) {
                    break;
                } else {
                    i7++;
                }
            }
            if (i7 >= 0) {
                return i7 - i6;
            }
        }
        return -1;
    }

    public final boolean isEmpty() {
        return false;
    }

    public final int lastIndexOf(Object obj) {
        int i6;
        if (obj instanceof Integer) {
            int intValue = ((Integer) obj).intValue();
            int i7 = this.f9240t - 1;
            while (true) {
                i6 = this.f9239s;
                if (i7 < i6) {
                    i7 = -1;
                    break;
                } else if (this.f9238r[i7] == intValue) {
                    break;
                } else {
                    i7--;
                }
            }
            if (i7 >= 0) {
                return i7 - i6;
            }
        }
        return -1;
    }

    public final /* bridge */ /* synthetic */ Object set(int i6, Object obj) {
        int i7 = this.f9240t;
        int i8 = this.f9239s;
        Integer num = (Integer) obj;
        I7.i(i6, i7 - i8);
        int i9 = i8 + i6;
        int[] iArr = this.f9238r;
        int i10 = iArr[i9];
        num.getClass();
        iArr[i9] = num.intValue();
        return Integer.valueOf(i10);
    }

    public final int size() {
        return this.f9240t - this.f9239s;
    }

    public final /* bridge */ /* synthetic */ Spliterator spliterator() {
        return Spliterators.spliterator(this.f9238r, this.f9239s, this.f9240t, 0);
    }

    public final List subList(int i6, int i7) {
        int i8 = this.f9240t;
        int i9 = this.f9239s;
        I7.Q(i6, i7, i8 - i9);
        if (i6 == i7) {
            return Collections.EMPTY_LIST;
        }
        return new Cv(i9 + i6, i7 + i9, this.f9238r);
    }

    public final String toString() {
        int i6 = this.f9240t;
        int i7 = this.f9239s;
        StringBuilder sb = new StringBuilder((i6 - i7) * 5);
        sb.append('[');
        int[] iArr = this.f9238r;
        sb.append(iArr[i7]);
        while (true) {
            i7++;
            if (i7 < i6) {
                sb.append(", ");
                sb.append(iArr[i7]);
            } else {
                sb.append(']');
                return sb.toString();
            }
        }
    }
}
