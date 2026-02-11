package u0;

import A.d;
import java.util.ArrayList;

/* renamed from: u0.b  reason: case insensitive filesystem */
public final class C2676b extends p {

    /* renamed from: e  reason: collision with root package name */
    public ArrayList f21584e;

    /* renamed from: f  reason: collision with root package name */
    public ArrayList f21585f;

    /* renamed from: g  reason: collision with root package name */
    public ArrayList f21586g;

    /* renamed from: h  reason: collision with root package name */
    public ArrayList f21587h;

    /* renamed from: i  reason: collision with root package name */
    public ArrayList f21588i;
    public ArrayList j;

    /* renamed from: k  reason: collision with root package name */
    public ArrayList f21589k;

    /* renamed from: l  reason: collision with root package name */
    public ArrayList f21590l;

    /* renamed from: m  reason: collision with root package name */
    public ArrayList f21591m;

    /* renamed from: n  reason: collision with root package name */
    public ArrayList f21592n;

    /* renamed from: o  reason: collision with root package name */
    public ArrayList f21593o;

    public static void c(ArrayList arrayList) {
        int size = arrayList.size() - 1;
        if (size >= 0) {
            arrayList.get(size).getClass();
            throw new ClassCastException();
        }
    }

    public final void a() {
        ArrayList arrayList = this.f21586g;
        int size = arrayList.size() - 1;
        if (size < 0) {
            ArrayList arrayList2 = this.f21584e;
            int size2 = arrayList2.size() - 1;
            while (size2 >= 0) {
                if (arrayList2.get(size2) != null) {
                    throw new ClassCastException();
                } else if (this.f21639a == null) {
                    arrayList2.remove(size2);
                    size2--;
                } else {
                    throw null;
                }
            }
            ArrayList arrayList3 = this.f21585f;
            int size3 = arrayList3.size() - 1;
            if (size3 < 0) {
                ArrayList arrayList4 = this.f21587h;
                int size4 = arrayList4.size() - 1;
                if (size4 < 0) {
                    arrayList4.clear();
                    if (b()) {
                        ArrayList arrayList5 = this.j;
                        int size5 = arrayList5.size() - 1;
                        while (size5 >= 0) {
                            ArrayList arrayList6 = (ArrayList) arrayList5.get(size5);
                            int size6 = arrayList6.size() - 1;
                            if (size6 < 0) {
                                size5--;
                            } else {
                                d.o(arrayList6.get(size6));
                                throw null;
                            }
                        }
                        ArrayList arrayList7 = this.f21588i;
                        int size7 = arrayList7.size() - 1;
                        while (size7 >= 0) {
                            ArrayList arrayList8 = (ArrayList) arrayList7.get(size7);
                            int size8 = arrayList8.size() - 1;
                            if (size8 < 0) {
                                size7--;
                            } else {
                                arrayList8.get(size8).getClass();
                                throw new ClassCastException();
                            }
                        }
                        ArrayList arrayList9 = this.f21589k;
                        int size9 = arrayList9.size() - 1;
                        while (size9 >= 0) {
                            ArrayList arrayList10 = (ArrayList) arrayList9.get(size9);
                            int size10 = arrayList10.size() - 1;
                            if (size10 < 0) {
                                size9--;
                            } else {
                                d.o(arrayList10.get(size10));
                                throw null;
                            }
                        }
                        c(this.f21592n);
                        c(this.f21591m);
                        c(this.f21590l);
                        c(this.f21593o);
                        ArrayList arrayList11 = this.f21640b;
                        if (arrayList11.size() <= 0) {
                            arrayList11.clear();
                        } else {
                            arrayList11.get(0).getClass();
                            throw new ClassCastException();
                        }
                    }
                } else {
                    d.o(arrayList4.get(size4));
                    throw null;
                }
            } else {
                arrayList3.get(size3).getClass();
                throw new ClassCastException();
            }
        } else {
            d.o(arrayList.get(size));
            throw null;
        }
    }

    public final boolean b() {
        if (!this.f21585f.isEmpty() || !this.f21587h.isEmpty() || !this.f21586g.isEmpty() || !this.f21584e.isEmpty() || !this.f21591m.isEmpty() || !this.f21592n.isEmpty() || !this.f21590l.isEmpty() || !this.f21593o.isEmpty() || !this.j.isEmpty() || !this.f21588i.isEmpty() || !this.f21589k.isEmpty()) {
            return true;
        }
        return false;
    }
}
