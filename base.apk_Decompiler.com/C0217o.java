package N;

/* renamed from: N.o  reason: case insensitive filesystem */
public final class C0217o {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f3326a;

    /* renamed from: b  reason: collision with root package name */
    public int f3327b;

    /* renamed from: c  reason: collision with root package name */
    public int f3328c;

    public /* synthetic */ C0217o(int i6) {
        this.f3326a = i6;
    }

    public int a() {
        int i6 = this.f3328c;
        if (i6 == 2) {
            return 10;
        }
        if (i6 == 5) {
            return 11;
        }
        if (i6 == 29) {
            return 12;
        }
        if (i6 == 42) {
            return 16;
        }
        if (i6 == 22) {
            return 1073741824;
        }
        if (i6 != 23) {
            return 0;
        }
        return 15;
    }

    public String toString() {
        switch (this.f3326a) {
            case 6:
                return "LayoutState{mAvailable=" + 0 + ", mCurrentPosition=" + 0 + ", mItemDirection=" + 0 + ", mLayoutDirection=" + 0 + ", mStartLine=" + this.f3327b + ", mEndLine=" + this.f3328c + '}';
            default:
                return super.toString();
        }
    }

    public /* synthetic */ C0217o(int i6, int i7, int i8) {
        this.f3326a = i8;
        this.f3327b = i6;
        this.f3328c = i7;
    }
}
