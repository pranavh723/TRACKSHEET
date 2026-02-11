package com.google.android.gms.internal.ads;

import com.google.firebase.messaging.u;
import java.security.GeneralSecurityException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;

/* renamed from: com.google.android.gms.internal.ads.fx  reason: case insensitive filesystem */
public final class C1138fx implements Sy {

    /* renamed from: b  reason: collision with root package name */
    public static final C1138fx f14220b = new C1138fx(0);

    /* renamed from: c  reason: collision with root package name */
    public static final Ny f14221c = new Ny(C1708sy.class, Iw.class, new Yw(7));

    /* renamed from: d  reason: collision with root package name */
    public static final C1138fx f14222d = new C1138fx(1);

    /* renamed from: e  reason: collision with root package name */
    public static final C1138fx f14223e = new C1138fx(2);

    /* renamed from: f  reason: collision with root package name */
    public static final Ny f14224f = new Ny(C1708sy.class, Qw.class, new Sx(29));

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f14225a;

    public /* synthetic */ C1138fx(int i6) {
        this.f14225a = i6;
    }

    public final Class a() {
        switch (this.f14225a) {
            case 0:
                return Iw.class;
            case 1:
                return C1140fz.class;
            default:
                return Qw.class;
        }
    }

    public final Object b(u uVar) {
        C0932bB bBVar;
        List list;
        List list2;
        List list3;
        switch (this.f14225a) {
            case 0:
                HashMap hashMap = new HashMap();
                for (Ry ry : Collections.unmodifiableList((ArrayList) uVar.f18909t)) {
                    I7 i7 = ry.f11696d;
                    if (i7 instanceof C0917ax) {
                        bBVar = ((C0917ax) i7).U();
                    } else if (i7 instanceof C1708sy) {
                        bBVar = ((C1708sy) i7).f16665d;
                    } else {
                        String name = i7.getClass().getName();
                        String valueOf = String.valueOf(i7.g());
                        throw new GeneralSecurityException("Cannot get output prefix for key of class " + name + " with parameters " + valueOf);
                    }
                    C1006cx cxVar = new C1006cx((Iw) ry.f11693a, ry.f11695c);
                    byte[] bArr = bBVar.f13419a;
                    if (bArr.length == 0 || bArr.length == 5) {
                        if (hashMap.containsKey(bBVar)) {
                            list = (List) hashMap.get(bBVar);
                        } else {
                            list = new ArrayList();
                            hashMap.put(bBVar, list);
                        }
                        list.add(cxVar);
                    } else {
                        throw new GeneralSecurityException("PrefixMap only supports 0 and 5 byte prefixes");
                    }
                }
                if (!((C1796uy) uVar.f18911v).f17118a.isEmpty()) {
                    C2016zy zyVar = (C2016zy) Ay.f8924b.f8926a.get();
                    if (zyVar == null) {
                        zyVar = Ay.f8925c;
                    }
                    C1554pb.e(uVar);
                    zyVar.getClass();
                }
                Iw iw = (Iw) ((Ry) uVar.f18910u).f11693a;
                return new C1094ex(new My(hashMap));
            case 1:
                Ry ry2 = (Ry) uVar.f18910u;
                if (ry2 != null) {
                    HashMap hashMap2 = new HashMap();
                    for (Ry ry3 : Collections.unmodifiableList((ArrayList) uVar.f18909t)) {
                        C0932bB bBVar2 = ry3.f11694b;
                        C1140fz fzVar = (C1140fz) ry3.f11693a;
                        byte[] bArr2 = bBVar2.f13419a;
                        if (bArr2.length == 0 || bArr2.length == 5) {
                            if (hashMap2.containsKey(bBVar2)) {
                                list2 = (List) hashMap2.get(bBVar2);
                            } else {
                                ArrayList arrayList = new ArrayList();
                                hashMap2.put(bBVar2, arrayList);
                                list2 = arrayList;
                            }
                            list2.add(fzVar);
                        } else {
                            throw new GeneralSecurityException("PrefixMap only supports 0 and 5 byte prefixes");
                        }
                    }
                    C1140fz fzVar2 = (C1140fz) ry2.f11693a;
                    return new Object();
                }
                throw new GeneralSecurityException("no primary in primitive set");
            default:
                HashMap hashMap3 = new HashMap();
                for (Ry ry4 : Collections.unmodifiableList((ArrayList) uVar.f18909t)) {
                    C0932bB bBVar3 = ry4.f11694b;
                    Qw qw = (Qw) ry4.f11693a;
                    C1578pz pzVar = new C1578pz(0);
                    byte[] bArr3 = bBVar3.f13419a;
                    if (bArr3.length == 0 || bArr3.length == 5) {
                        if (hashMap3.containsKey(bBVar3)) {
                            list3 = (List) hashMap3.get(bBVar3);
                        } else {
                            list3 = new ArrayList();
                            hashMap3.put(bBVar3, list3);
                        }
                        list3.add(pzVar);
                    } else {
                        throw new GeneralSecurityException("PrefixMap only supports 0 and 5 byte prefixes");
                    }
                }
                if (!((C1796uy) uVar.f18911v).f17118a.isEmpty()) {
                    C2016zy zyVar2 = (C2016zy) Ay.f8924b.f8926a.get();
                    if (zyVar2 == null) {
                        zyVar2 = Ay.f8925c;
                    }
                    C1554pb.e(uVar);
                    zyVar2.getClass();
                }
                Qw qw2 = (Qw) ((Ry) uVar.f18910u).f11693a;
                return new Object();
        }
    }

    public final Class e() {
        switch (this.f14225a) {
            case 0:
                return Iw.class;
            case 1:
                return C1140fz.class;
            default:
                return Qw.class;
        }
    }
}
