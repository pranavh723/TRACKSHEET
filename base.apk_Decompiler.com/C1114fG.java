package com.google.android.gms.internal.ads;

import android.os.Handler;
import android.os.Looper;
import androidx.datastore.preferences.protobuf.C0522l;
import java.io.IOException;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;

/* renamed from: com.google.android.gms.internal.ads.fG  reason: case insensitive filesystem */
public final class C1114fG extends JF {

    /* renamed from: r  reason: collision with root package name */
    public static final B3 f14132r = new B3("MergingMediaSource", new C1623r0(), (X1) null, new Object(), C1979z4.f17939B);

    /* renamed from: k  reason: collision with root package name */
    public final DF[] f14133k;

    /* renamed from: l  reason: collision with root package name */
    public final ArrayList f14134l;

    /* renamed from: m  reason: collision with root package name */
    public final C1597qa[] f14135m;

    /* renamed from: n  reason: collision with root package name */
    public final ArrayList f14136n;

    /* renamed from: o  reason: collision with root package name */
    public int f14137o = -1;

    /* renamed from: p  reason: collision with root package name */
    public long[][] f14138p;

    /* renamed from: q  reason: collision with root package name */
    public C0522l f14139q;

    /* JADX WARNING: type inference failed for: r3v0, types: [com.google.android.gms.internal.ads.I0, com.google.android.gms.internal.ads.r0] */
    /* JADX WARNING: type inference failed for: r5v0, types: [java.lang.Object, com.google.android.gms.internal.ads.H1] */
    static {
        Ku ku = Mu.f10874s;
        C0960bv bvVar = C0960bv.f13573v;
        List list = Collections.EMPTY_LIST;
        J2 j22 = J2.f10385a;
    }

    public C1114fG(C1945yE yEVar, DF... dfArr) {
        this.f14133k = dfArr;
        this.f14136n = new ArrayList(Arrays.asList(dfArr));
        this.f14134l = new ArrayList(dfArr.length);
        int i6 = 0;
        while (true) {
            int length = dfArr.length;
            if (i6 < length) {
                this.f14134l.add(new ArrayList());
                i6++;
            } else {
                this.f14135m = new C1597qa[length];
                this.f14138p = new long[0][];
                new HashMap();
                I7.N(new Au().isEmpty());
                return;
            }
        }
    }

    public final void a(VF vf) {
        C1026dG dGVar = (C1026dG) vf;
        int i6 = 0;
        while (true) {
            DF[] dfArr = this.f14133k;
            if (i6 < dfArr.length) {
                List list = (List) this.f14134l.get(i6);
                int i7 = 0;
                while (true) {
                    if (i7 >= list.size()) {
                        break;
                    } else if (((C1070eG) list.get(i7)).f14009b.equals(vf)) {
                        list.remove(i7);
                        break;
                    } else {
                        i7++;
                    }
                }
                DF df = dfArr[i6];
                VF vf2 = dGVar.f13869r[i6];
                if (vf2 instanceof C1859wG) {
                    vf2 = ((C1859wG) vf2).f17351r;
                }
                df.a(vf2);
                i6++;
            } else {
                return;
            }
        }
    }

    public final VF b(WF wf, TG tg, long j) {
        DF[] dfArr = this.f14133k;
        int length = dfArr.length;
        VF[] vfArr = new VF[length];
        C1597qa[] qaVarArr = this.f14135m;
        int a6 = qaVarArr[0].a(wf.f12527a);
        for (int i6 = 0; i6 < length; i6++) {
            WF a7 = wf.a(qaVarArr[i6].f(a6));
            vfArr[i6] = dfArr[i6].b(a7, tg, j - this.f14138p[a6][i6]);
            ((List) this.f14134l.get(i6)).add(new C1070eG(a7, vfArr[i6]));
        }
        return new C1026dG(this.f14138p[a6], vfArr);
    }

    public final B3 c() {
        DF[] dfArr = this.f14133k;
        if (dfArr.length > 0) {
            return dfArr[0].c();
        }
        return f14132r;
    }

    public final void j(VG vg) {
        this.j = vg;
        int i6 = So.f11890a;
        Looper myLooper = Looper.myLooper();
        C7.I(myLooper);
        this.f10430i = new Handler(myLooper, (Handler.Callback) null);
        int i7 = 0;
        while (true) {
            DF[] dfArr = this.f14133k;
            if (i7 < dfArr.length) {
                t(Integer.valueOf(i7), dfArr[i7]);
                i7++;
            } else {
                return;
            }
        }
    }

    public final void m() {
        super.m();
        Arrays.fill(this.f14135m, (Object) null);
        this.f14137o = -1;
        this.f14139q = null;
        ArrayList arrayList = this.f14136n;
        arrayList.clear();
        Collections.addAll(arrayList, this.f14133k);
    }

    public final void p(B3 b32) {
        this.f14133k[0].p(b32);
    }

    public final void r() {
        C0522l lVar = this.f14139q;
        if (lVar == null) {
            for (IF ifR : this.f10429h.values()) {
                ifR.f10269a.r();
            }
            return;
        }
        throw lVar;
    }

    /* JADX WARNING: type inference failed for: r7v4, types: [androidx.datastore.preferences.protobuf.l, java.io.IOException] */
    public final void s(Integer num, DF df, C1597qa qaVar) {
        int i6;
        if (this.f14139q == null) {
            if (this.f14137o == -1) {
                i6 = qaVar.b();
                this.f14137o = i6;
            } else {
                int b6 = qaVar.b();
                int i7 = this.f14137o;
                if (b6 != i7) {
                    this.f14139q = new IOException();
                    return;
                }
                i6 = i7;
            }
            int length = this.f14138p.length;
            C1597qa[] qaVarArr = this.f14135m;
            if (length == 0) {
                int[] iArr = new int[2];
                iArr[1] = qaVarArr.length;
                iArr[0] = i6;
                this.f14138p = (long[][]) Array.newInstance(Long.TYPE, iArr);
            }
            ArrayList arrayList = this.f14136n;
            arrayList.remove(df);
            qaVarArr[num.intValue()] = qaVar;
            if (arrayList.isEmpty()) {
                k(qaVarArr[0]);
            }
        }
    }

    public final /* bridge */ /* synthetic */ WF w(Integer num, WF wf) {
        int intValue = num.intValue();
        ArrayList arrayList = this.f14134l;
        List list = (List) arrayList.get(intValue);
        for (int i6 = 0; i6 < list.size(); i6++) {
            if (((C1070eG) list.get(i6)).f14008a.equals(wf)) {
                return ((C1070eG) ((List) arrayList.get(0)).get(i6)).f14008a;
            }
        }
        return null;
    }
}
