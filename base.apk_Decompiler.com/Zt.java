package com.google.android.gms.internal.ads;

import java.util.Iterator;
import java.util.NoSuchElementException;

public abstract class Zt implements Iterator {

    /* renamed from: r  reason: collision with root package name */
    public String f13112r;

    /* renamed from: s  reason: collision with root package name */
    public int f13113s = 2;

    /* renamed from: t  reason: collision with root package name */
    public final CharSequence f13114t;

    /* renamed from: u  reason: collision with root package name */
    public int f13115u = 0;

    /* renamed from: v  reason: collision with root package name */
    public int f13116v = Integer.MAX_VALUE;

    public Zt(CharSequence charSequence) {
        this.f13114t = charSequence;
    }

    public abstract int a(int i6);

    public abstract int b(int i6);

    public final boolean hasNext() {
        int i6;
        int i7 = this.f13113s;
        if (i7 != 4) {
            int i8 = i7 - 1;
            String str = null;
            if (i7 == 0) {
                throw null;
            } else if (i8 == 0) {
                return true;
            } else {
                if (i8 != 2) {
                    this.f13113s = 4;
                    int i9 = this.f13115u;
                    while (true) {
                        int i10 = this.f13115u;
                        if (i10 == -1) {
                            this.f13113s = 3;
                            break;
                        }
                        int b6 = b(i10);
                        CharSequence charSequence = this.f13114t;
                        if (b6 == -1) {
                            b6 = charSequence.length();
                            this.f13115u = -1;
                            i6 = -1;
                        } else {
                            i6 = a(b6);
                            this.f13115u = i6;
                        }
                        if (i6 == i9) {
                            int i11 = i6 + 1;
                            this.f13115u = i11;
                            if (i11 > charSequence.length()) {
                                this.f13115u = -1;
                            }
                        } else {
                            if (i9 < b6) {
                                charSequence.charAt(i9);
                            }
                            if (i9 < b6) {
                                charSequence.charAt(b6 - 1);
                            }
                            int i12 = this.f13116v;
                            if (i12 == 1) {
                                b6 = charSequence.length();
                                this.f13115u = -1;
                                if (b6 > i9) {
                                    charSequence.charAt(b6 - 1);
                                }
                            } else {
                                this.f13116v = i12 - 1;
                            }
                            str = charSequence.subSequence(i9, b6).toString();
                        }
                    }
                    this.f13112r = str;
                    if (this.f13113s != 3) {
                        this.f13113s = 1;
                        return true;
                    }
                }
                return false;
            }
        } else {
            throw new IllegalStateException();
        }
    }

    public final Object next() {
        if (hasNext()) {
            this.f13113s = 2;
            String str = this.f13112r;
            this.f13112r = null;
            return str;
        }
        throw new NoSuchElementException();
    }

    public final void remove() {
        throw new UnsupportedOperationException();
    }
}
