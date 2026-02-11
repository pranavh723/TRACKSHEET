package N3;

import android.util.SparseArray;

public enum I {
    OK(0),
    CANCELLED(1),
    UNKNOWN(2),
    INVALID_ARGUMENT(3),
    DEADLINE_EXCEEDED(4),
    ALREADY_EXISTS(6),
    FAILED_PRECONDITION(9),
    ABORTED(10),
    INTERNAL(13),
    UNAVAILABLE(14),
    UNAUTHENTICATED(16);
    

    /* renamed from: D  reason: collision with root package name */
    public static final SparseArray f3397D = null;

    /* renamed from: r  reason: collision with root package name */
    public final int f3406r;

    static {
        int i6;
        SparseArray sparseArray = new SparseArray();
        I[] values = values();
        int length = values.length;
        while (i6 < length) {
            I i7 = values[i6];
            I i8 = (I) sparseArray.get(i7.f3406r);
            if (i8 == null) {
                sparseArray.put(i7.f3406r, i7);
                i6++;
            } else {
                throw new IllegalStateException("Code value duplication between " + i8 + "&" + i7.name());
            }
        }
        f3397D = sparseArray;
    }

    /* access modifiers changed from: public */
    I(int i6) {
        this.f3406r = i6;
    }
}
