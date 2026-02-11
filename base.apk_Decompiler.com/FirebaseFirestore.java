package com.google.firebase.firestore;

import A.d;
import A4.b;
import B2.C0035h0;
import G2.i;
import G2.k;
import G2.r;
import N0.h;
import N3.C0236i;
import N3.C0243p;
import N3.E;
import N3.K;
import N3.L;
import N3.U;
import N3.Y;
import N3.b0;
import O3.a;
import Q3.C0364b;
import Q3.D;
import Q3.u;
import T3.f;
import T3.m;
import W3.j;
import W3.o;
import Y0.P;
import android.content.Context;
import f3.C2274g;
import i4.c;
import java.util.ArrayList;
import java.util.List;
import o3.n;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import s2.e;

public class FirebaseFirestore {

    /* renamed from: a  reason: collision with root package name */
    public final b f18782a;

    /* renamed from: b  reason: collision with root package name */
    public final Context f18783b;

    /* renamed from: c  reason: collision with root package name */
    public final f f18784c;

    /* renamed from: d  reason: collision with root package name */
    public final String f18785d;

    /* renamed from: e  reason: collision with root package name */
    public final O3.b f18786e;

    /* renamed from: f  reason: collision with root package name */
    public final a f18787f;

    /* renamed from: g  reason: collision with root package name */
    public final C2274g f18788g;

    /* renamed from: h  reason: collision with root package name */
    public final h f18789h;

    /* renamed from: i  reason: collision with root package name */
    public final L f18790i;
    public K j;

    /* renamed from: k  reason: collision with root package name */
    public final e f18791k = new e(new E(this));

    /* renamed from: l  reason: collision with root package name */
    public final j f18792l;

    /* renamed from: m  reason: collision with root package name */
    public c f18793m;

    public FirebaseFirestore(Context context, f fVar, String str, O3.b bVar, a aVar, b bVar2, C2274g gVar, L l5, j jVar) {
        context.getClass();
        this.f18783b = context;
        this.f18784c = fVar;
        this.f18789h = new h(fVar);
        str.getClass();
        this.f18785d = str;
        this.f18786e = bVar;
        this.f18787f = aVar;
        this.f18782a = bVar2;
        this.f18788g = gVar;
        this.f18790i = l5;
        this.f18792l = jVar;
        this.j = new C0035h0().a();
    }

    /* JADX INFO: finally extract failed */
    public static FirebaseFirestore e(C2274g gVar, String str) {
        FirebaseFirestore firebaseFirestore;
        P.d("Provided database name must not be null.", str);
        L l5 = (L) gVar.c(L.class);
        P.d("Firestore component is not present.", l5);
        synchronized (l5) {
            try {
                firebaseFirestore = (FirebaseFirestore) l5.f3413a.get(str);
                if (firebaseFirestore == null) {
                    String str2 = str;
                    firebaseFirestore = g(l5.f3415c, l5.f3414b, l5.f3416d, l5.f3417e, str2, l5, l5.f3418f);
                    l5.f3413a.put(str2, firebaseFirestore);
                }
            } catch (Throwable th) {
                while (true) {
                    throw th;
                }
            }
        }
        return firebaseFirestore;
    }

    /* JADX WARNING: type inference failed for: r4v0, types: [java.lang.Object, O3.b] */
    /* JADX WARNING: type inference failed for: r5v0, types: [O3.a, java.lang.Object] */
    public static FirebaseFirestore g(Context context, C2274g gVar, n nVar, n nVar2, String str, L l5, j jVar) {
        gVar.a();
        String str2 = gVar.f19465c.f19483g;
        if (str2 != null) {
            f fVar = new f(str2, str);
            ? obj = new Object();
            nVar.a(new A1.h(10, obj));
            ? obj2 = new Object();
            nVar2.a(new A1.h(9, obj2));
            gVar.a();
            return new FirebaseFirestore(context, fVar, gVar.f19464b, obj, obj2, new b(15), gVar, l5, jVar);
        }
        throw new IllegalArgumentException("FirebaseOptions.getProjectId() cannot be null");
    }

    public static void setClientLanguage(String str) {
        o.j = str;
    }

    /* JADX WARNING: CFG modification limit reached, blocks count: 137 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final G2.r a() {
        /*
            r6 = this;
            s2.e r0 = r6.f18791k
            monitor-enter(r0)
            java.lang.Object r1 = r0.f21361t     // Catch:{ all -> 0x0055 }
            Q3.u r1 = (Q3.u) r1     // Catch:{ all -> 0x0055 }
            if (r1 == 0) goto L_0x0026
            X3.f r1 = r1.f5265d     // Catch:{ all -> 0x0055 }
            X3.d r1 = r1.f6715a     // Catch:{ all -> 0x0055 }
            monitor-enter(r1)     // Catch:{ all -> 0x0055 }
            boolean r2 = r1.f6701s     // Catch:{ all -> 0x0023 }
            monitor-exit(r1)     // Catch:{ all -> 0x0055 }
            if (r2 == 0) goto L_0x0014
            goto L_0x0026
        L_0x0014:
            N3.J r1 = new N3.J     // Catch:{ all -> 0x0055 }
            N3.I r2 = N3.I.FAILED_PRECONDITION     // Catch:{ all -> 0x0055 }
            java.lang.String r3 = "Persistence cannot be cleared while the firestore instance is running."
            r1.<init>(r3, r2)     // Catch:{ all -> 0x0055 }
            G2.r r1 = W5.b.o(r1)     // Catch:{ all -> 0x0055 }
            monitor-exit(r0)
            return r1
        L_0x0023:
            r2 = move-exception
            monitor-exit(r1)     // Catch:{ all -> 0x0023 }
            throw r2     // Catch:{ all -> 0x0055 }
        L_0x0026:
            G2.j r1 = new G2.j     // Catch:{ all -> 0x0055 }
            r1.<init>()     // Catch:{ all -> 0x0055 }
            A1.e r2 = new A1.e     // Catch:{ all -> 0x0055 }
            r3 = 3
            r2.<init>(r3, r6, r1)     // Catch:{ all -> 0x0055 }
            java.lang.Object r3 = r0.f21362u     // Catch:{ all -> 0x0055 }
            X3.f r3 = (X3.f) r3     // Catch:{ all -> 0x0055 }
            X3.d r3 = r3.f6715a     // Catch:{ all -> 0x0055 }
            r3.getClass()     // Catch:{ all -> 0x0055 }
            X3.b r3 = r3.f6700r     // Catch:{ RejectedExecutionException -> 0x0040 }
            r3.execute(r2)     // Catch:{ RejectedExecutionException -> 0x0040 }
            goto L_0x004f
        L_0x0040:
            java.lang.Class<X3.f> r2 = X3.f.class
            java.lang.String r2 = r2.getSimpleName()     // Catch:{ all -> 0x0055 }
            r3 = 0
            java.lang.Object[] r3 = new java.lang.Object[r3]     // Catch:{ all -> 0x0055 }
            java.lang.String r4 = "Refused to enqueue task after panic"
            r5 = 2
            P5.m.t(r5, r2, r4, r3)     // Catch:{ all -> 0x0055 }
        L_0x004f:
            G2.r r1 = r1.f2110a     // Catch:{ all -> 0x0055 }
            monitor-exit(r0)
            return r1
        L_0x0053:
            monitor-exit(r0)     // Catch:{ all -> 0x0055 }
            throw r1
        L_0x0055:
            r1 = move-exception
            goto L_0x0053
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.firestore.FirebaseFirestore.a():G2.r");
    }

    /* JADX WARNING: type inference failed for: r0v2, types: [N3.b0, N3.i] */
    public final C0236i b(String str) {
        P.d("Provided collection path must not be null.", str);
        this.f18791k.S();
        m l5 = m.l(str);
        ? b0Var = new b0(new D(l5, (String) null), this);
        List list = l5.f5899r;
        if (list.size() % 2 == 1) {
            return b0Var;
        }
        throw new IllegalArgumentException("Invalid collection reference. Collection references must have an odd number of segments, but " + l5.c() + " has " + list.size());
    }

    public final b0 c(String str) {
        P.d("Provided collection ID must not be null.", str);
        if (!str.contains("/")) {
            this.f18791k.S();
            return new b0(new D(m.f5918s, str), this);
        }
        throw new IllegalArgumentException(d.k("Invalid collectionId '", str, "'. Collection IDs must not contain '/'."));
    }

    public final C0243p d(String str) {
        P.d("Provided document path must not be null.", str);
        this.f18791k.S();
        m l5 = m.l(str);
        List list = l5.f5899r;
        if (list.size() % 2 == 0) {
            return new C0243p(new T3.h(l5), this);
        }
        throw new IllegalArgumentException("Invalid document reference. Document references must have an even number of segments, but " + l5.c() + " has " + list.size());
    }

    public final i f(String str) {
        r rVar;
        e eVar = this.f18791k;
        synchronized (eVar) {
            eVar.S();
            u uVar = (u) eVar.f21361t;
            uVar.e();
            G2.j jVar = new G2.j();
            uVar.f5265d.a(new C0364b(uVar, str, jVar, 2));
            rVar = jVar.f2110a;
        }
        E e4 = new E(this);
        rVar.getClass();
        return rVar.f(k.f2111a, e4);
    }

    public final void h(K k5) {
        boolean z3;
        P.d("Provided settings must not be null.", k5);
        synchronized (this.f18784c) {
            try {
                if (((u) this.f18791k.f21361t) != null) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (z3) {
                    if (!this.j.equals(k5)) {
                        throw new IllegalStateException("FirebaseFirestore has already been started and its settings can no longer be changed. You can only call setFirestoreSettings() before calling any other methods on a FirebaseFirestore object.");
                    }
                }
                this.j = k5;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final r i(String str) {
        boolean z3;
        r a6;
        this.f18791k.S();
        K k5 = this.j;
        U u6 = k5.f3412e;
        if (u6 != null) {
            z3 = u6 instanceof Y;
        } else {
            z3 = k5.f3410c;
        }
        if (z3) {
            ArrayList arrayList = new ArrayList();
            try {
                JSONObject jSONObject = new JSONObject(str);
                if (jSONObject.has("indexes")) {
                    JSONArray jSONArray = jSONObject.getJSONArray("indexes");
                    for (int i6 = 0; i6 < jSONArray.length(); i6++) {
                        JSONObject jSONObject2 = jSONArray.getJSONObject(i6);
                        String string = jSONObject2.getString("collectionGroup");
                        ArrayList arrayList2 = new ArrayList();
                        JSONArray optJSONArray = jSONObject2.optJSONArray("fields");
                        int i7 = 0;
                        while (optJSONArray != null && i7 < optJSONArray.length()) {
                            JSONObject jSONObject3 = optJSONArray.getJSONObject(i7);
                            T3.j l5 = T3.j.l(jSONObject3.getString("fieldPath"));
                            if ("CONTAINS".equals(jSONObject3.optString("arrayConfig"))) {
                                arrayList2.add(new T3.d(3, l5));
                            } else if ("ASCENDING".equals(jSONObject3.optString("order"))) {
                                arrayList2.add(new T3.d(1, l5));
                            } else {
                                arrayList2.add(new T3.d(2, l5));
                            }
                            i7++;
                        }
                        arrayList.add(new T3.a(-1, string, arrayList2, T3.a.f5884e));
                    }
                }
                e eVar = this.f18791k;
                synchronized (eVar) {
                    eVar.S();
                    u uVar = (u) eVar.f21361t;
                    uVar.e();
                    a6 = uVar.f5265d.a(new A1.e(5, uVar, arrayList));
                }
                return a6;
            } catch (JSONException e4) {
                throw new IllegalArgumentException("Failed to parse index configuration", e4);
            }
        } else {
            throw new IllegalStateException("Cannot enable indexes when persistence is disabled");
        }
    }

    public final r j() {
        r d6;
        L l5 = this.f18790i;
        String str = this.f18784c.f5901s;
        synchronized (l5) {
            l5.f3413a.remove(str);
        }
        e eVar = this.f18791k;
        synchronized (eVar) {
            eVar.S();
            d6 = ((u) eVar.f21361t).d();
            ((X3.f) eVar.f21362u).f6715a.f6700r.setCorePoolSize(0);
        }
        return d6;
    }

    public final void k(C0243p pVar) {
        if (pVar.f3525b != this) {
            throw new IllegalArgumentException("Provided document reference is from a different Cloud Firestore instance.");
        }
    }

    public final r l() {
        r rVar;
        e eVar = this.f18791k;
        synchronized (eVar) {
            eVar.S();
            u uVar = (u) eVar.f21361t;
            uVar.e();
            G2.j jVar = new G2.j();
            uVar.f5265d.a(new A1.e(8, uVar, jVar));
            rVar = jVar.f2110a;
        }
        return rVar;
    }
}
