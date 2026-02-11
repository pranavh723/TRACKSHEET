package a5;

import N.C0226y;
import java.util.Iterator;
import java.util.NoSuchElementException;
import n5.h;
import o5.C2564a;

/* renamed from: a5.d  reason: case insensitive filesystem */
public final class C0505d extends C0226y implements Iterator, C2564a {

    /* renamed from: v  reason: collision with root package name */
    public final /* synthetic */ int f7265v;

    public C0505d(C0507f fVar, int i6) {
        this.f7265v = i6;
        h.e("map", fVar);
        this.f3345u = fVar;
        this.f3343s = -1;
        this.f3344t = fVar.f7280y;
        e();
    }

    public final Object next() {
        switch (this.f7265v) {
            case 0:
                b();
                int i6 = this.f3342r;
                C0507f fVar = (C0507f) this.f3345u;
                if (i6 < fVar.f7278w) {
                    this.f3342r = i6 + 1;
                    this.f3343s = i6;
                    C0506e eVar = new C0506e(fVar, i6);
                    e();
                    return eVar;
                }
                throw new NoSuchElementException();
            case 1:
                b();
                int i7 = this.f3342r;
                C0507f fVar2 = (C0507f) this.f3345u;
                if (i7 < fVar2.f7278w) {
                    this.f3342r = i7 + 1;
                    this.f3343s = i7;
                    Object obj = fVar2.f7273r[i7];
                    e();
                    return obj;
                }
                throw new NoSuchElementException();
            default:
                b();
                int i8 = this.f3342r;
                C0507f fVar3 = (C0507f) this.f3345u;
                if (i8 < fVar3.f7278w) {
                    this.f3342r = i8 + 1;
                    this.f3343s = i8;
                    Object[] objArr = fVar3.f7274s;
                    h.b(objArr);
                    Object obj2 = objArr[this.f3343s];
                    e();
                    return obj2;
                }
                throw new NoSuchElementException();
        }
    }
}
