package N3;

import v.C2717e;

public final class T {

    /* renamed from: g  reason: collision with root package name */
    public static final T f3431g = new T(0, 0, 0, 0, (J) null, 3);

    /* renamed from: a  reason: collision with root package name */
    public final int f3432a;

    /* renamed from: b  reason: collision with root package name */
    public final int f3433b;

    /* renamed from: c  reason: collision with root package name */
    public final long f3434c;

    /* renamed from: d  reason: collision with root package name */
    public final long f3435d;

    /* renamed from: e  reason: collision with root package name */
    public final int f3436e;

    /* renamed from: f  reason: collision with root package name */
    public final J f3437f;

    public T(int i6, int i7, long j, long j5, J j6, int i8) {
        this.f3432a = i6;
        this.f3433b = i7;
        this.f3434c = j;
        this.f3435d = j5;
        this.f3436e = i8;
        this.f3437f = j6;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || T.class != obj.getClass()) {
            return false;
        }
        T t4 = (T) obj;
        if (this.f3432a != t4.f3432a || this.f3433b != t4.f3433b || this.f3434c != t4.f3434c || this.f3435d != t4.f3435d || this.f3436e != t4.f3436e) {
            return false;
        }
        J j = t4.f3437f;
        J j5 = this.f3437f;
        if (j5 != null) {
            return j5.equals(j);
        }
        if (j == null) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int i6;
        long j = this.f3434c;
        long j5 = this.f3435d;
        int d6 = (C2717e.d(this.f3436e) + (((((((this.f3432a * 31) + this.f3433b) * 31) + ((int) (j ^ (j >>> 32)))) * 31) + ((int) (j5 ^ (j5 >>> 32)))) * 31)) * 31;
        J j6 = this.f3437f;
        if (j6 != null) {
            i6 = j6.hashCode();
        } else {
            i6 = 0;
        }
        return d6 + i6;
    }
}
