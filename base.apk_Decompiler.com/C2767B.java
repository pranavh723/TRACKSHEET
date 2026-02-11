package w2;

import java.util.Arrays;
import java.util.Objects;
import java.util.Set;
import n.C2477s;

/* renamed from: w2.B  reason: case insensitive filesystem */
public abstract class C2767B extends x implements Set {

    /* renamed from: s  reason: collision with root package name */
    public transient C2766A f22145s;

    public static int h(int i6) {
        int max = Math.max(i6, 2);
        if (max < 751619276) {
            int highestOneBit = Integer.highestOneBit(max - 1);
            do {
                highestOneBit += highestOneBit;
            } while (((double) highestOneBit) * 0.7d < ((double) max));
            return highestOneBit;
        } else if (max < 1073741824) {
            return 1073741824;
        } else {
            throw new IllegalArgumentException("collection too large");
        }
    }

    public static C2767B j(int i6, Object... objArr) {
        if (i6 == 0) {
            return E.f22152z;
        }
        if (i6 != 1) {
            int h6 = h(i6);
            Object[] objArr2 = new Object[h6];
            int i7 = h6 - 1;
            int i8 = 0;
            int i9 = 0;
            int i10 = 0;
            while (i8 < i6) {
                Object obj = objArr[i8];
                if (obj != null) {
                    int hashCode = obj.hashCode();
                    int rotateLeft = (int) (((long) Integer.rotateLeft((int) (((long) hashCode) * -862048943), 15)) * 461845907);
                    while (true) {
                        int i11 = rotateLeft & i7;
                        Object obj2 = objArr2[i11];
                        if (obj2 != null) {
                            if (obj2.equals(obj)) {
                                break;
                            }
                            rotateLeft++;
                        } else {
                            objArr[i10] = obj;
                            objArr2[i11] = obj;
                            i9 += hashCode;
                            i10++;
                            break;
                        }
                    }
                    i8++;
                } else {
                    throw new NullPointerException(C2477s.c(i8, "at index "));
                }
            }
            Arrays.fill(objArr, i10, i6, (Object) null);
            if (i10 == 1) {
                Object obj3 = objArr[0];
                Objects.requireNonNull(obj3);
                return new F(obj3);
            }
            if (h(i10) < h6 / 2) {
                return j(i10, objArr);
            }
            if (i10 < 3) {
                objArr = Arrays.copyOf(objArr, i10);
            }
            return new E(i9, i7, i10, objArr, objArr2);
        }
        Object obj4 = objArr[0];
        Objects.requireNonNull(obj4);
        return new F(obj4);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if ((obj instanceof C2767B) && (this instanceof E)) {
            C2767B b6 = (C2767B) obj;
            b6.getClass();
            if ((b6 instanceof E) && hashCode() != obj.hashCode()) {
                return false;
            }
        }
        if (obj == this) {
            return true;
        }
        if (obj instanceof Set) {
            Set set = (Set) obj;
            try {
                if (size() != set.size() || !containsAll(set)) {
                    return false;
                }
                return true;
            } catch (ClassCastException | NullPointerException unused) {
            }
        }
        return false;
    }

    public abstract int hashCode();
}
