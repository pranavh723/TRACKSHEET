package com.google.android.gms.internal.ads;

import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.WeakHashMap;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

public final class Bs {

    /* renamed from: g  reason: collision with root package name */
    public static final Bs f9034g = new Bs();

    /* renamed from: h  reason: collision with root package name */
    public static final Handler f9035h = new Handler(Looper.getMainLooper());

    /* renamed from: i  reason: collision with root package name */
    public static Handler f9036i = null;
    public static final C1097f j = new C1097f(7);

    /* renamed from: k  reason: collision with root package name */
    public static final C1097f f9037k = new C1097f(8);

    /* renamed from: a  reason: collision with root package name */
    public final ArrayList f9038a = new ArrayList();

    /* renamed from: b  reason: collision with root package name */
    public final ArrayList f9039b = new ArrayList();

    /* renamed from: c  reason: collision with root package name */
    public final Xr f9040c = new Xr(1);

    /* renamed from: d  reason: collision with root package name */
    public final C0862Yb f9041d = new C0862Yb();

    /* renamed from: e  reason: collision with root package name */
    public final C0956br f9042e = new C0956br(new Kq(26));

    /* renamed from: f  reason: collision with root package name */
    public long f9043f;

    public static void b() {
        if (f9036i == null) {
            Handler handler = new Handler(Looper.getMainLooper());
            f9036i = handler;
            handler.post(j);
            f9036i.postDelayed(f9037k, 200);
        }
    }

    public final void a(View view, C1528ot otVar, JSONObject jSONObject, boolean z3) {
        char c2;
        String str;
        boolean z6;
        boolean z7;
        int i6;
        if (J7.j(view) == null) {
            C0862Yb yb = this.f9041d;
            boolean z8 = true;
            if (((HashSet) yb.f12873s).contains(view)) {
                c2 = 1;
            } else if (yb.f12874t) {
                c2 = 2;
            } else {
                c2 = 3;
            }
            if (c2 != 3) {
                JSONObject f6 = otVar.f(view);
                C1966ys.b(jSONObject, f6);
                HashMap hashMap = (HashMap) yb.f12875u;
                if (hashMap.size() == 0) {
                    str = null;
                } else {
                    String str2 = (String) hashMap.get(view);
                    if (str2 != null) {
                        hashMap.remove(view);
                    }
                    str = str2;
                }
                boolean z9 = false;
                if (str != null) {
                    try {
                        f6.put("adSessionId", str);
                    } catch (JSONException e4) {
                        C7.r("Error with setting ad session id", e4);
                    }
                    WeakHashMap weakHashMap = (WeakHashMap) yb.f12876v;
                    if (weakHashMap.containsKey(view)) {
                        weakHashMap.put(view, Boolean.TRUE);
                    } else {
                        z9 = true;
                    }
                    try {
                        f6.put("hasWindowFocus", Boolean.valueOf(z9));
                    } catch (JSONException e6) {
                        C7.r("Error with setting has window focus", e6);
                    }
                    boolean contains = ((HashSet) yb.f12871A).contains(str);
                    Boolean valueOf = Boolean.valueOf(contains);
                    if (contains) {
                        try {
                            f6.put("isPipActive", valueOf);
                        } catch (JSONException e7) {
                            C7.r("Error with setting is picture-in-picture active", e7);
                        }
                    }
                    yb.f12874t = true;
                    return;
                }
                HashMap hashMap2 = (HashMap) yb.f12872r;
                As as = (As) hashMap2.get(view);
                if (as != null) {
                    hashMap2.remove(view);
                }
                if (as != null) {
                    C1615qs qsVar = as.f8902a;
                    JSONArray jSONArray = new JSONArray();
                    ArrayList arrayList = as.f8903b;
                    int size = arrayList.size();
                    for (int i7 = 0; i7 < size; i7++) {
                        jSONArray.put((String) arrayList.get(i7));
                    }
                    try {
                        f6.put("isFriendlyObstructionFor", jSONArray);
                        f6.put("friendlyObstructionClass", qsVar.f16179b);
                        f6.put("friendlyObstructionPurpose", qsVar.f16180c);
                        f6.put("friendlyObstructionReason", qsVar.f16181d);
                    } catch (JSONException e8) {
                        C7.r("Error with setting friendly obstruction", e8);
                    }
                    z6 = true;
                } else {
                    z6 = false;
                }
                if (z3 || z6) {
                    z7 = true;
                } else {
                    z7 = false;
                }
                if (c2 != 1) {
                    z8 = false;
                }
                otVar.getClass();
                if (view instanceof ViewGroup) {
                    ViewGroup viewGroup = (ViewGroup) view;
                    if (z8) {
                        HashMap hashMap3 = new HashMap();
                        for (int i8 = 0; i8 < viewGroup.getChildCount(); i8++) {
                            View childAt = viewGroup.getChildAt(i8);
                            ArrayList arrayList2 = (ArrayList) hashMap3.get(Float.valueOf(childAt.getZ()));
                            if (arrayList2 == null) {
                                arrayList2 = new ArrayList();
                                hashMap3.put(Float.valueOf(childAt.getZ()), arrayList2);
                            }
                            arrayList2.add(childAt);
                        }
                        ArrayList arrayList3 = new ArrayList(hashMap3.keySet());
                        Collections.sort(arrayList3);
                        int size2 = arrayList3.size();
                        int i9 = 0;
                        while (i9 < size2) {
                            ArrayList arrayList4 = (ArrayList) hashMap3.get((Float) arrayList3.get(i9));
                            int size3 = arrayList4.size();
                            int i10 = 0;
                            while (true) {
                                i6 = i9 + 1;
                                if (i10 >= size3) {
                                    break;
                                }
                                a((View) arrayList4.get(i10), otVar, f6, z7);
                                i10++;
                            }
                            i9 = i6;
                        }
                        return;
                    }
                    for (int i11 = 0; i11 < viewGroup.getChildCount(); i11++) {
                        a(viewGroup.getChildAt(i11), otVar, f6, z7);
                    }
                }
            }
        }
    }
}
