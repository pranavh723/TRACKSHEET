package w5;

import A.d;
import W5.b;
import n5.h;

/* renamed from: w5.a  reason: case insensitive filesystem */
public final class C2843a implements Comparable {

    /* renamed from: s  reason: collision with root package name */
    public static final long f22367s = b.n(4611686018427387903L);

    /* renamed from: t  reason: collision with root package name */
    public static final long f22368t = b.n(-4611686018427387903L);

    /* renamed from: u  reason: collision with root package name */
    public static final /* synthetic */ int f22369u = 0;

    /* renamed from: r  reason: collision with root package name */
    public final long f22370r;

    static {
        int i6 = C2844b.f22371a;
    }

    public /* synthetic */ C2843a(long j) {
        this.f22370r = j;
    }

    public static final long a(long j, long j5) {
        long j6 = (long) 1000000;
        long j7 = j5 / j6;
        long j8 = j + j7;
        if (-4611686018426L > j8 || j8 >= 4611686018427L) {
            return b.n(android.support.v4.media.session.b.d(j8, -4611686018427387903L, 4611686018427387903L));
        }
        long j9 = ((j8 * j6) + (j5 - (j7 * j6))) << 1;
        int i6 = C2844b.f22371a;
        return j9;
    }

    public static final void b(StringBuilder sb, int i6, int i7, int i8, String str) {
        CharSequence charSequence;
        sb.append(i6);
        if (i7 != 0) {
            sb.append('.');
            String valueOf = String.valueOf(i7);
            h.e("<this>", valueOf);
            if (i8 >= 0) {
                if (i8 <= valueOf.length()) {
                    charSequence = valueOf.subSequence(0, valueOf.length());
                } else {
                    StringBuilder sb2 = new StringBuilder(i8);
                    int length = i8 - valueOf.length();
                    int i9 = 1;
                    if (1 <= length) {
                        while (true) {
                            sb2.append('0');
                            if (i9 == length) {
                                break;
                            }
                            i9++;
                        }
                    }
                    sb2.append(valueOf);
                    charSequence = sb2;
                }
                String obj = charSequence.toString();
                int i10 = -1;
                int length2 = obj.length() - 1;
                if (length2 >= 0) {
                    while (true) {
                        int i11 = length2 - 1;
                        if (obj.charAt(length2) != '0') {
                            i10 = length2;
                            break;
                        } else if (i11 < 0) {
                            break;
                        } else {
                            length2 = i11;
                        }
                    }
                }
                int i12 = i10 + 1;
                if (i12 < 3) {
                    sb.append(obj, 0, i12);
                } else {
                    sb.append(obj, 0, ((i10 + 3) / 3) * 3);
                }
            } else {
                throw new IllegalArgumentException(d.h(i8, "Desired length ", " is less than zero."));
            }
        }
        sb.append(str);
    }

    public static final boolean c(long j) {
        if (j == f22367s || j == f22368t) {
            return true;
        }
        return false;
    }

    public static final long d(long j, c cVar) {
        c cVar2;
        h.e("unit", cVar);
        if (j == f22367s) {
            return Long.MAX_VALUE;
        }
        if (j == f22368t) {
            return Long.MIN_VALUE;
        }
        long j5 = j >> 1;
        if ((((int) j) & 1) == 0) {
            cVar2 = c.NANOSECONDS;
        } else {
            cVar2 = c.MILLISECONDS;
        }
        h.e("sourceUnit", cVar2);
        return cVar.f22379r.convert(j5, cVar2.f22379r);
    }

    public final int compareTo(Object obj) {
        long j = ((C2843a) obj).f22370r;
        long j5 = this.f22370r;
        long j6 = j5 ^ j;
        if (j6 < 0 || (((int) j6) & 1) == 0) {
            int i6 = (j5 > j ? 1 : (j5 == j ? 0 : -1));
            if (i6 < 0) {
                return -1;
            }
            if (i6 == 0) {
                return 0;
            }
            return 1;
        }
        int i7 = (((int) j5) & 1) - (((int) j) & 1);
        if (j5 < 0) {
            return -i7;
        }
        return i7;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C2843a)) {
            return false;
        }
        if (this.f22370r != ((C2843a) obj).f22370r) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return Long.hashCode(this.f22370r);
    }

    public final String toString() {
        boolean z3;
        boolean z6;
        long j;
        int i6;
        boolean z7;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        long j5 = this.f22370r;
        int i16 = (j5 > 0 ? 1 : (j5 == 0 ? 0 : -1));
        if (i16 == 0) {
            return "0s";
        }
        if (j5 == f22367s) {
            return "Infinity";
        }
        if (j5 == f22368t) {
            return "-Infinity";
        }
        if (i16 < 0) {
            z3 = true;
        } else {
            z3 = false;
        }
        StringBuilder sb = new StringBuilder();
        if (z3) {
            sb.append('-');
        }
        if (i16 < 0) {
            z6 = true;
        } else {
            z6 = false;
        }
        if (z6) {
            j5 = ((long) (((int) j5) & 1)) + ((-(j5 >> 1)) << 1);
            int i17 = C2844b.f22371a;
        }
        long d6 = d(j5, c.DAYS);
        if (c(j5)) {
            j = 0;
            i6 = 0;
        } else {
            j = 0;
            i6 = (int) (d(j5, c.HOURS) % ((long) 24));
        }
        if (c(j5)) {
            z7 = z3;
            i7 = 0;
        } else {
            z7 = z3;
            i7 = (int) (d(j5, c.MINUTES) % ((long) 60));
        }
        if (c(j5)) {
            i8 = 0;
        } else {
            i8 = (int) (d(j5, c.SECONDS) % ((long) 60));
        }
        if (c(j5)) {
            i9 = 1;
            i10 = 0;
        } else if ((((int) j5) & 1) == 1) {
            i9 = 1;
            i10 = (int) (((j5 >> 1) % ((long) 1000)) * ((long) 1000000));
        } else {
            i9 = 1;
            i10 = (int) ((j5 >> 1) % ((long) 1000000000));
        }
        if (d6 != j) {
            i11 = i9;
        } else {
            i11 = 0;
        }
        if (i6 != 0) {
            i12 = i9;
        } else {
            i12 = 0;
        }
        if (i7 != 0) {
            i13 = i9;
        } else {
            i13 = 0;
        }
        if (i8 == 0 && i10 == 0) {
            i14 = 0;
        } else {
            i14 = i9;
        }
        if (i11 != 0) {
            sb.append(d6);
            sb.append('d');
            i15 = i9;
        } else {
            i15 = 0;
        }
        if (!(i12 == 0 && (i11 == 0 || (i13 == 0 && i14 == 0)))) {
            int i18 = i15 + 1;
            if (i15 > 0) {
                sb.append(' ');
            }
            sb.append(i6);
            sb.append('h');
            i15 = i18;
        }
        if (!(i13 == 0 && (i14 == 0 || (i12 == 0 && i11 == 0)))) {
            int i19 = i15 + 1;
            if (i15 > 0) {
                sb.append(' ');
            }
            sb.append(i7);
            sb.append('m');
            i15 = i19;
        }
        if (i14 != 0) {
            int i20 = i15 + 1;
            if (i15 > 0) {
                sb.append(' ');
            }
            if (i8 != 0 || i11 != 0 || i12 != 0 || i13 != 0) {
                b(sb, i8, i10, 9, "s");
            } else if (i10 >= 1000000) {
                b(sb, i10 / 1000000, i10 % 1000000, 6, "ms");
            } else if (i10 >= 1000) {
                b(sb, i10 / 1000, i10 % 1000, 3, "us");
            } else {
                sb.append(i10);
                sb.append("ns");
            }
            i15 = i20;
        }
        if (z7 && i15 > i9) {
            sb.insert(i9, '(').append(')');
        }
        return sb.toString();
    }
}
