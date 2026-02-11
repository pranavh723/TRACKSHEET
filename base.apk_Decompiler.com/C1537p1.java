package com.google.android.gms.internal.ads;

import L1.m;
import Q1.g;
import android.os.Bundle;
import android.text.TextUtils;
import b2.C0624b;
import io.flutter.Build;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* renamed from: com.google.android.gms.internal.ads.p1  reason: case insensitive filesystem */
public final /* synthetic */ class C1537p1 implements Pt {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f15740a;

    public /* synthetic */ C1537p1(int i6) {
        this.f15740a = i6;
    }

    public final Object apply(Object obj) {
        ArrayList arrayList = null;
        switch (this.f15740a) {
            case 0:
                return (C1932y1) obj;
            case 1:
                return (C1932y1) obj;
            case 2:
                Throwable th = (Throwable) obj;
                C1676s9 s9Var = C1808v9.f17164a;
                if (((Boolean) C1238i8.f14529i.p()).booleanValue()) {
                    m.f2706B.f2714g.h("prepareClickUrl.attestation1", th);
                }
                return "failure_click_attok";
            case 3:
                String str = (String) obj;
                List list = C0835Uc.f12173l;
                return null;
            case 4:
                Throwable th2 = (Throwable) obj;
                return "failure_click_attok";
            case 5:
                return new C0804Pg((List) obj);
            case 6:
                return new C0804Pg((C0776Lg) obj);
            case 7:
                ArrayList arrayList2 = new ArrayList();
                for (B8 b8 : (List) obj) {
                    if (b8 != null) {
                        arrayList2.add(b8);
                    }
                }
                return arrayList2;
            case 8:
                ArrayList arrayList3 = new ArrayList();
                for (Vj vj : (List) obj) {
                    if (vj != null) {
                        arrayList3.add(vj);
                    }
                }
                return arrayList3;
            case 9:
                return Collections.singletonList(C7.t0((C1386lj) obj));
            case 10:
                ArrayList arrayList4 = (ArrayList) obj;
                if (true != arrayList4.isEmpty()) {
                    arrayList = arrayList4;
                }
                return new Ao(1, arrayList);
            case 11:
                C0624b bVar = (C0624b) obj;
                return new Io(bVar.f8430a, bVar.f8431b, 0);
            case 12:
                return new C1918xo((String) obj, 4);
            case 13:
                return new Co(4, (Bundle) obj);
            case 14:
                return new C1918xo((String) obj, 5);
            case 15:
                Exception exc = (Exception) obj;
                return null;
            case 16:
                return (Vp) obj;
            case 17:
                String str2 = ((C2008zq) obj).f18082a;
                if (TextUtils.isEmpty(str2)) {
                    return "";
                }
                if (g.c()) {
                    return "fakeForAdDebugLog";
                }
                return str2;
            case 18:
                String str3 = ((C2008zq) obj).f18083b;
                if (TextUtils.isEmpty(str3)) {
                    return "";
                }
                if (g.c()) {
                    return "fakeForAdDebugLog";
                }
                return str3;
            case 19:
                return new AE((An) obj);
            case 20:
                I i6 = (I) obj;
                i6.getClass();
                return i6.getClass().getSimpleName();
            case 21:
                C1903xG f6 = ((VF) obj).f();
                return Mu.p(C7.E(f6.f17568b, new C1537p1(23)));
            case Build.API_LEVELS.API_22 /*22*/:
                C1579q qVar = (C1579q) obj;
                int i7 = WG.f12532L;
                String str4 = qVar.f16017a;
                return str4 + ": " + qVar.f16018b;
            default:
                C1903xG xGVar = C1903xG.f17566d;
                return Integer.valueOf(((C0707Ca) obj).f9129c);
        }
    }
}
