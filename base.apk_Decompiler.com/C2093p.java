package com.google.android.gms.internal.measurement;

import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.Objects;

/* renamed from: com.google.android.gms.internal.measurement.p  reason: case insensitive filesystem */
public final class C2093p implements Iterator {

    /* renamed from: r  reason: collision with root package name */
    public final /* synthetic */ int f18510r;

    /* renamed from: s  reason: collision with root package name */
    public int f18511s;

    /* renamed from: t  reason: collision with root package name */
    public final /* synthetic */ Object f18512t;

    public /* synthetic */ C2093p(int i6, Object obj) {
        this.f18510r = i6;
        this.f18512t = obj;
        this.f18511s = 0;
    }

    public final boolean hasNext() {
        switch (this.f18510r) {
            case 0:
                if (this.f18511s < ((C2098q) this.f18512t).f18517r.length()) {
                    return true;
                }
                return false;
            case 1:
                if (this.f18511s < ((C2098q) this.f18512t).f18517r.length()) {
                    return true;
                }
                return false;
            default:
                if (this.f18511s < ((C2033d) this.f18512t).r()) {
                    return true;
                }
                return false;
        }
    }

    public final /* synthetic */ Object next() {
        switch (this.f18510r) {
            case 0:
                String str = ((C2098q) this.f18512t).f18517r;
                int i6 = this.f18511s;
                if (i6 < str.length()) {
                    this.f18511s = i6 + 1;
                    return new C2098q(String.valueOf(i6));
                }
                throw new NoSuchElementException();
            case 1:
                C2098q qVar = (C2098q) this.f18512t;
                String str2 = qVar.f18517r;
                int i7 = this.f18511s;
                if (i7 < str2.length()) {
                    this.f18511s = i7 + 1;
                    return new C2098q(String.valueOf(qVar.f18517r.charAt(i7)));
                }
                throw new NoSuchElementException();
            default:
                int i8 = this.f18511s;
                C2033d dVar = (C2033d) this.f18512t;
                if (i8 < dVar.r()) {
                    int i9 = this.f18511s;
                    this.f18511s = i9 + 1;
                    return dVar.s(i9);
                }
                int i10 = this.f18511s;
                StringBuilder sb = new StringBuilder(String.valueOf(i10).length() + 21);
                sb.append("Out of bounds index: ");
                sb.append(i10);
                throw new NoSuchElementException(sb.toString());
        }
    }

    public C2093p(C2098q qVar) {
        this.f18510r = 0;
        Objects.requireNonNull(qVar);
        this.f18512t = qVar;
        this.f18511s = 0;
    }
}
