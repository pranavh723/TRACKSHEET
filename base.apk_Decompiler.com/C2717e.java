package v;

/* renamed from: v.e  reason: case insensitive filesystem */
public abstract /* synthetic */ class C2717e {

    /* renamed from: a  reason: collision with root package name */
    public static final /* synthetic */ int[] f21896a = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, 16, 17, 18, 19, 20, 21, 22, 23, 24, 25, 26, 27, 28, 29, 30, 31, 32, 33, 34, 35, 36, 37};

    public static /* synthetic */ int a(int i6, int i7) {
        if (i6 != 0 && i7 != 0) {
            return i6 - i7;
        }
        throw null;
    }

    public static /* synthetic */ boolean b(int i6, int i7) {
        if (i6 != 0) {
            return i6 == i7;
        }
        throw null;
    }

    public static StringBuilder c(String str) {
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        return sb;
    }

    public static /* synthetic */ int d(int i6) {
        if (i6 != 0) {
            return i6 - 1;
        }
        throw null;
    }

    public static /* synthetic */ int[] e(int i6) {
        int[] iArr = new int[i6];
        System.arraycopy(f21896a, 0, iArr, 0, i6);
        return iArr;
    }
}
