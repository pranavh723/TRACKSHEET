package com.google.android.gms.internal.ads;

import Q1.j;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebView;
import androidx.fragment.app.C0564w;
import androidx.recyclerview.widget.RecyclerView;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.UUID;
import n.C2477s;
import u0.y;

public final /* synthetic */ class Gm {

    /* renamed from: a  reason: collision with root package name */
    public int f9778a;

    /* renamed from: b  reason: collision with root package name */
    public int f9779b;

    /* renamed from: c  reason: collision with root package name */
    public final Serializable f9780c;

    /* renamed from: d  reason: collision with root package name */
    public final Serializable f9781d;

    /* renamed from: e  reason: collision with root package name */
    public Object f9782e;

    /* renamed from: f  reason: collision with root package name */
    public final /* synthetic */ ViewGroup f9783f;

    public /* synthetic */ Gm(int i6, int i7, WebView webView, String str, String str2, String str3) {
        this.f9780c = str;
        this.f9778a = i6;
        this.f9781d = str2;
        this.f9783f = webView;
        this.f9782e = str3;
        this.f9779b = i7;
    }

    public void a(int i6) {
        RecyclerView recyclerView = (RecyclerView) this.f9783f;
        y yVar = recyclerView.f8339o0;
        if (i6 < 0 || i6 >= yVar.a()) {
            StringBuilder k5 = C2477s.k("Invalid item position ", i6, "(", i6, "). Item count:");
            k5.append(yVar.a());
            k5.append(recyclerView.h());
            throw new IndexOutOfBoundsException(k5.toString());
        }
        boolean z3 = yVar.f21657c;
        ArrayList arrayList = (ArrayList) this.f9780c;
        if (arrayList.size() <= 0) {
            ArrayList arrayList2 = (ArrayList) recyclerView.f8348u.f6799u;
            if (arrayList2.size() <= 0) {
                ArrayList arrayList3 = (ArrayList) this.f9781d;
                if (arrayList3.size() <= 0) {
                    int m6 = recyclerView.f8346t.m(i6, 0);
                    if (m6 >= 0) {
                        throw null;
                    }
                    StringBuilder k6 = C2477s.k("Inconsistency detected. Invalid item position ", i6, "(offset:", m6, ").state:");
                    k6.append(yVar.a());
                    k6.append(recyclerView.h());
                    throw new IndexOutOfBoundsException(k6.toString());
                }
                arrayList3.get(0).getClass();
                throw new ClassCastException();
            }
            RecyclerView.j((View) arrayList2.get(0));
            throw null;
        }
        arrayList.get(0).getClass();
        throw new ClassCastException();
    }

    public void b() {
        this.f9779b = this.f9778a;
        ArrayList arrayList = (ArrayList) this.f9781d;
        int size = arrayList.size() - 1;
        if (size >= 0 && arrayList.size() > this.f9779b) {
            if (arrayList.get(size) == null) {
                int[] iArr = RecyclerView.f8305y0;
                throw null;
            }
            throw new ClassCastException();
        }
    }

    public Object c() {
        C1605qi a6 = C1605qi.a("Google", (String) this.f9780c);
        C1307js s6 = Fi.s("javascript");
        int i6 = this.f9778a;
        C1177gs q6 = Fi.q(C0564w.d(i6));
        C1307js jsVar = C1307js.NONE;
        if (s6 == jsVar) {
            j.i("Omid html session error; Unable to parse impression owner: javascript");
            return null;
        } else if (q6 == null) {
            j.i("Omid html session error; Unable to parse creative type: ".concat(C0564w.z(i6)));
            return null;
        } else {
            String str = (String) this.f9781d;
            C1307js s7 = Fi.s(str);
            if (q6 == C1177gs.VIDEO && s7 == jsVar) {
                j.i("Omid html session error; Video events owner unknown for video creative: ".concat(String.valueOf(str)));
                return null;
            }
            C0967c2 c2Var = new C0967c2(a6, (WebView) this.f9783f, (String) this.f9782e, "", C1089es.HTML);
            C0913at a7 = C0913at.a(q6, Fi.r(C0564w.e(this.f9779b)), s6, s7, true);
            if (C1766uB.f16902x.f19456s) {
                return new Mm(new C1133fs(a7, c2Var, UUID.randomUUID().toString()), c2Var);
            }
            throw new IllegalStateException("Method called before OM SDK activation");
        }
    }

    public Gm(RecyclerView recyclerView) {
        this.f9783f = recyclerView;
        ArrayList arrayList = new ArrayList();
        this.f9780c = arrayList;
        this.f9781d = new ArrayList();
        Collections.unmodifiableList(arrayList);
        this.f9778a = 2;
        this.f9779b = 2;
    }
}
