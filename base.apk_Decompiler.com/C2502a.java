package o2;

import B2.C0044k0;
import B5.t;
import M1.C0159q;
import M1.r;
import P1.K;
import Q1.e;
import Q1.j;
import Q3.C;
import Q3.C0372j;
import Q3.C0373k;
import T3.d;
import android.app.KeyguardManager;
import android.content.Context;
import android.graphics.Point;
import android.graphics.Rect;
import android.os.Build;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.WindowManager;
import android.widget.AdapterView;
import android.widget.ImageView;
import android.widget.ScrollView;
import android.widget.TextView;
import c5.C0689f;
import c5.C0690g;
import c5.C0691h;
import c5.C0692i;
import com.google.android.gms.internal.ads.C0914au;
import com.google.android.gms.internal.ads.C1262iq;
import com.google.android.gms.internal.ads.C1700sq;
import com.google.android.gms.internal.ads.D7;
import com.google.android.gms.internal.ads.F7;
import com.google.android.gms.internal.ads.H7;
import com.google.android.gms.internal.ads.Ot;
import com.google.android.gms.internal.ads.Zt;
import com.google.firebase.messaging.u;
import d5.a;
import f5.C2281b;
import g5.C2314a;
import h5.C2334a;
import io.flutter.plugins.firebase.crashlytics.Constants;
import java.lang.ref.WeakReference;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;
import java.util.regex.Matcher;
import m5.p;
import n.N0;
import n.P0;
import n5.h;
import n5.s;
import org.json.JSONException;
import org.json.JSONObject;
import v.C2717e;
import v5.m;
import x5.A;
import x5.C2925o;
import x5.C2931v;
import x5.m0;

/* renamed from: o2.a  reason: case insensitive filesystem */
public abstract class C2502a {

    /* renamed from: a  reason: collision with root package name */
    public static Context f20861a;

    /* renamed from: b  reason: collision with root package name */
    public static Boolean f20862b;

    public static boolean A(Context context, C1700sq sqVar) {
        Zt zt;
        if (!sqVar.f16583N) {
            return false;
        }
        D7 d7 = H7.K7;
        r rVar = r.f3035d;
        boolean booleanValue = ((Boolean) rVar.f3038c.a(d7)).booleanValue();
        F7 f7 = rVar.f3038c;
        if (booleanValue) {
            return ((Boolean) f7.a(H7.N7)).booleanValue();
        }
        String str = (String) f7.a(H7.L7);
        if (str.isEmpty() || context == null) {
            return false;
        }
        String packageName = context.getPackageName();
        C1262iq d6 = C1262iq.d(new Ot(';'));
        Iterator b6 = ((C0914au) d6.f14604s).b(d6, str);
        do {
            zt = (Zt) b6;
            if (!zt.hasNext()) {
                return false;
            }
        } while (!((String) zt.next()).equals(packageName));
        return true;
    }

    public static boolean B(int i6) {
        D7 d7 = H7.f10144x3;
        r rVar = r.f3035d;
        if (!((Boolean) rVar.f3038c.a(d7)).booleanValue()) {
            return true;
        }
        if (((Boolean) rVar.f3038c.a(H7.f10149y3)).booleanValue() || i6 <= 15299999) {
            return true;
        }
        return false;
    }

    public static JSONObject C(Context context, Rect rect) {
        JSONObject jSONObject = new JSONObject();
        int i6 = rect.right - rect.left;
        C0159q qVar = C0159q.f3029f;
        jSONObject.put("width", qVar.f3030a.f(context, i6));
        e eVar = qVar.f3030a;
        jSONObject.put("height", eVar.f(context, rect.bottom - rect.top));
        jSONObject.put("x", eVar.f(context, rect.left));
        jSONObject.put("y", eVar.f(context, rect.top));
        jSONObject.put("relative_to", "self");
        return jSONObject;
    }

    public static int D(int i6) {
        if (i6 == -2) {
            return 4;
        }
        if (i6 != -1) {
            return 2;
        }
        return 3;
    }

    public static void a(Throwable th, Throwable th2) {
        h.e("<this>", th);
        h.e(Constants.EXCEPTION, th2);
        if (th != th2) {
            Integer num = C2334a.f19778a;
            if (num == null || num.intValue() >= 19) {
                th.addSuppressed(th2);
                return;
            }
            Method method = C2314a.f19636a;
            if (method != null) {
                method.invoke(th, new Object[]{th2});
            }
        }
    }

    public static final C2281b d(Enum[] enumArr) {
        h.e("entries", enumArr);
        return new C2281b(enumArr);
    }

    public static H5.r e(String str) {
        h.e("<this>", str);
        Matcher matcher = H5.r.f2268c.matcher(str);
        if (matcher.lookingAt()) {
            String group = matcher.group(1);
            h.d("typeSubtype.group(1)", group);
            Locale locale = Locale.US;
            h.d("US", locale);
            h.d("this as java.lang.String).toLowerCase(locale)", group.toLowerCase(locale));
            String group2 = matcher.group(2);
            h.d("typeSubtype.group(2)", group2);
            h.d("this as java.lang.String).toLowerCase(locale)", group2.toLowerCase(locale));
            ArrayList arrayList = new ArrayList();
            Matcher matcher2 = H5.r.f2269d.matcher(str);
            int end = matcher.end();
            while (end < str.length()) {
                matcher2.region(end, str.length());
                if (matcher2.lookingAt()) {
                    String group3 = matcher2.group(1);
                    if (group3 == null) {
                        end = matcher2.end();
                    } else {
                        String group4 = matcher2.group(2);
                        if (group4 == null) {
                            group4 = matcher2.group(3);
                        } else if (m.T(group4, "'", false) && m.O(group4, "'") && group4.length() > 2) {
                            group4 = group4.substring(1, group4.length() - 1);
                            h.d("this as java.lang.String…ing(startIndex, endIndex)", group4);
                        }
                        arrayList.add(group3);
                        arrayList.add(group4);
                        end = matcher2.end();
                    }
                } else {
                    StringBuilder sb = new StringBuilder("Parameter is not formatted correctly: \"");
                    String substring = str.substring(end);
                    h.d("this as java.lang.String).substring(startIndex)", substring);
                    sb.append(substring);
                    sb.append("\" for: \"");
                    sb.append(str);
                    sb.append('\"');
                    throw new IllegalArgumentException(sb.toString().toString());
                }
            }
            return new H5.r(str, (String[]) arrayList.toArray(new String[0]));
        }
        throw new IllegalArgumentException(("No subtype found for: \"" + str + '\"').toString());
    }

    public static C0689f f(C0689f fVar, C0690g gVar) {
        h.e(Constants.KEY, gVar);
        if (h.a(fVar.getKey(), gVar)) {
            return fVar;
        }
        return null;
    }

    /* JADX WARNING: Can't wrap try/catch for region: R(4:18|19|20|21) */
    /* JADX WARNING: Missing exception handler attribute for start block: B:20:0x0040 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static synchronized boolean g(android.content.Context r4) {
        /*
            java.lang.Class<o2.a> r0 = o2.C2502a.class
            monitor-enter(r0)
            android.content.Context r1 = r4.getApplicationContext()     // Catch:{ all -> 0x0018 }
            android.content.Context r2 = f20861a     // Catch:{ all -> 0x0018 }
            if (r2 == 0) goto L_0x001a
            java.lang.Boolean r3 = f20862b     // Catch:{ all -> 0x0018 }
            if (r3 == 0) goto L_0x001a
            if (r2 == r1) goto L_0x0012
            goto L_0x001a
        L_0x0012:
            boolean r4 = r3.booleanValue()     // Catch:{ all -> 0x0018 }
            monitor-exit(r0)
            return r4
        L_0x0018:
            r4 = move-exception
            goto L_0x004e
        L_0x001a:
            r2 = 0
            f20862b = r2     // Catch:{ all -> 0x0018 }
            boolean r2 = m2.b.h()     // Catch:{ all -> 0x0018 }
            if (r2 == 0) goto L_0x0032
            android.content.pm.PackageManager r4 = r1.getPackageManager()     // Catch:{ all -> 0x0018 }
            boolean r4 = r4.isInstantApp()     // Catch:{ all -> 0x0018 }
            java.lang.Boolean r4 = java.lang.Boolean.valueOf(r4)     // Catch:{ all -> 0x0018 }
            f20862b = r4     // Catch:{ all -> 0x0018 }
            goto L_0x0044
        L_0x0032:
            java.lang.ClassLoader r4 = r4.getClassLoader()     // Catch:{ ClassNotFoundException -> 0x0040 }
            java.lang.String r2 = "com.google.android.instantapps.supervisor.InstantAppsRuntime"
            r4.loadClass(r2)     // Catch:{ ClassNotFoundException -> 0x0040 }
            java.lang.Boolean r4 = java.lang.Boolean.TRUE     // Catch:{ ClassNotFoundException -> 0x0040 }
            f20862b = r4     // Catch:{ ClassNotFoundException -> 0x0040 }
            goto L_0x0044
        L_0x0040:
            java.lang.Boolean r4 = java.lang.Boolean.FALSE     // Catch:{ all -> 0x0018 }
            f20862b = r4     // Catch:{ all -> 0x0018 }
        L_0x0044:
            f20861a = r1     // Catch:{ all -> 0x0018 }
            java.lang.Boolean r4 = f20862b     // Catch:{ all -> 0x0018 }
            boolean r4 = r4.booleanValue()     // Catch:{ all -> 0x0018 }
            monitor-exit(r0)
            return r4
        L_0x004e:
            monitor-exit(r0)     // Catch:{ all -> 0x0018 }
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: o2.C2502a.g(android.content.Context):boolean");
    }

    public static boolean h(C0373k kVar, d dVar) {
        boolean z3;
        if (kVar != null) {
            if (kVar.f5235c.equals(dVar.f5897r)) {
                C0372j jVar = C0372j.ARRAY_CONTAINS;
                C0372j jVar2 = kVar.f5233a;
                if (jVar2.equals(jVar) || jVar2.equals(C0372j.ARRAY_CONTAINS_ANY)) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (C2717e.b(dVar.f5898s, 3) == z3) {
                    return true;
                }
            }
        }
        return false;
    }

    public static boolean i(C c2, d dVar) {
        if (!c2.f5117b.equals(dVar.f5897r)) {
            return false;
        }
        int i6 = dVar.f5898s;
        boolean b6 = C2717e.b(i6, 1);
        int i7 = c2.f5116a;
        if ((!b6 || !C2717e.b(i7, 1)) && (!C2717e.b(i6, 2) || !C2717e.b(i7, 2))) {
            return false;
        }
        return true;
    }

    public static C0691h j(C0689f fVar, C0690g gVar) {
        h.e(Constants.KEY, gVar);
        if (h.a(fVar.getKey(), gVar)) {
            return C0692i.f8569r;
        }
        return fVar;
    }

    public static C0691h n(C0689f fVar, C0691h hVar) {
        h.e("context", hVar);
        if (hVar == C0692i.f8569r) {
            return fVar;
        }
        return (C0691h) hVar.p(fVar, new t(5));
    }

    public static void q(View view, CharSequence charSequence) {
        if (Build.VERSION.SDK_INT >= 26) {
            N0.a(view, charSequence);
            return;
        }
        P0 p02 = P0.f20631B;
        if (p02 != null && p02.f20634r == view) {
            P0.b((P0) null);
        }
        if (TextUtils.isEmpty(charSequence)) {
            P0 p03 = P0.f20632C;
            if (p03 != null && p03.f20634r == view) {
                p03.a();
            }
            view.setOnLongClickListener((View.OnLongClickListener) null);
            view.setLongClickable(false);
            view.setOnHoverListener((View.OnHoverListener) null);
            return;
        }
        new P0(view, charSequence);
    }

    public static final Object r(C5.r rVar, boolean z3, C5.r rVar2, p pVar) {
        Object obj;
        Object O6;
        try {
            s.b(2, pVar);
            obj = pVar.invoke(rVar2, rVar);
        } catch (A e4) {
            Throwable th = e4.f22973r;
            rVar.N(new C2925o(th, false));
            throw th;
        } catch (Throwable th2) {
            obj = new C2925o(th2, false);
        }
        a aVar = a.f19221r;
        if (obj == aVar || (O6 = rVar.O(obj)) == C2931v.f23063e) {
            return aVar;
        }
        rVar.f0();
        if (!(O6 instanceof C2925o)) {
            return C2931v.w(O6);
        }
        if (!z3) {
            Throwable th3 = ((C2925o) O6).f23042a;
            if ((th3 instanceof m0) && ((m0) th3).f23034r == rVar) {
                if (!(obj instanceof C2925o)) {
                    return obj;
                }
                throw ((C2925o) obj).f23042a;
            }
        }
        throw ((C2925o) O6).f23042a;
    }

    public static C0044k0 s(Object obj) {
        return new C0044k0(obj.getClass().getSimpleName());
    }

    public static WindowManager.LayoutParams u() {
        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams(-2, -2, 0, 0, -2);
        layoutParams.flags = ((Integer) r.f3035d.f3038c.a(H7.M7)).intValue();
        layoutParams.type = 2;
        layoutParams.gravity = 8388659;
        return layoutParams;
    }

    public static JSONObject v(String str, Context context, Point point, Point point2) {
        JSONObject jSONObject = null;
        try {
            JSONObject jSONObject2 = new JSONObject();
            try {
                JSONObject jSONObject3 = new JSONObject();
                try {
                    int i6 = point2.x;
                    C0159q qVar = C0159q.f3029f;
                    jSONObject3.put("x", qVar.f3030a.f(context, i6));
                    jSONObject3.put("y", qVar.f3030a.f(context, point2.y));
                    jSONObject3.put("start_x", qVar.f3030a.f(context, point.x));
                    jSONObject3.put("start_y", qVar.f3030a.f(context, point.y));
                    jSONObject = jSONObject3;
                } catch (JSONException e4) {
                    j.g("Error occurred while putting signals into JSON object.", e4);
                }
                jSONObject2.put("click_point", jSONObject);
                jSONObject2.put("asset_id", str);
                return jSONObject2;
            } catch (Exception e6) {
                e = e6;
                jSONObject = jSONObject2;
                j.g("Error occurred while grabbing click signals.", e);
                return jSONObject;
            }
        } catch (Exception e7) {
            e = e7;
            j.g("Error occurred while grabbing click signals.", e);
            return jSONObject;
        }
    }

    public static JSONObject w(Context context, Map map, Map map2, View view, ImageView.ScaleType scaleType) {
        int[] iArr;
        String str;
        JSONObject jSONObject;
        boolean z3;
        Context context2 = context;
        Map map3 = map2;
        View view2 = view;
        String str2 = "ad_view";
        JSONObject jSONObject2 = new JSONObject();
        if (!(map == null || view2 == null)) {
            int i6 = 2;
            int[] iArr2 = new int[2];
            view2.getLocationOnScreen(iArr2);
            Iterator it = map.entrySet().iterator();
            while (it.hasNext()) {
                Map.Entry entry = (Map.Entry) it.next();
                View view3 = (View) ((WeakReference) entry.getValue()).get();
                if (view3 != null) {
                    int[] iArr3 = new int[i6];
                    view3.getLocationOnScreen(iArr3);
                    JSONObject jSONObject3 = new JSONObject();
                    JSONObject jSONObject4 = new JSONObject();
                    Iterator it2 = it;
                    try {
                        int measuredWidth = view3.getMeasuredWidth();
                        iArr = iArr2;
                        try {
                            C0159q qVar = C0159q.f3029f;
                            Map.Entry entry2 = entry;
                            e eVar = qVar.f3030a;
                            e eVar2 = qVar.f3030a;
                            jSONObject4.put("width", eVar.f(context2, measuredWidth));
                            jSONObject4.put("height", eVar2.f(context2, view3.getMeasuredHeight()));
                            jSONObject4.put("x", eVar2.f(context2, iArr3[0] - iArr[0]));
                            jSONObject4.put("y", eVar2.f(context2, iArr3[1] - iArr[1]));
                            jSONObject4.put("relative_to", str2);
                            jSONObject3.put("frame", jSONObject4);
                            Rect rect = new Rect();
                            if (view3.getLocalVisibleRect(rect)) {
                                jSONObject = C(context2, rect);
                            } else {
                                jSONObject = new JSONObject();
                                jSONObject.put("width", 0);
                                jSONObject.put("height", 0);
                                jSONObject.put("x", eVar2.f(context2, iArr3[0] - iArr[0]));
                                jSONObject.put("y", eVar2.f(context2, iArr3[1] - iArr[1]));
                                jSONObject.put("relative_to", str2);
                            }
                            jSONObject3.put("visible_bounds", jSONObject);
                            if (((String) entry2.getKey()).equals("3010")) {
                                D7 d7 = H7.H7;
                                r rVar = r.f3035d;
                                F7 f7 = rVar.f3038c;
                                F7 f72 = rVar.f3038c;
                                if (((Boolean) f7.a(d7)).booleanValue()) {
                                    jSONObject3.put("mediaview_graphics_matrix", view3.getMatrix().toShortString());
                                }
                                if (((Boolean) f72.a(H7.I7)).booleanValue()) {
                                    ViewGroup.LayoutParams layoutParams = view3.getLayoutParams();
                                    jSONObject3.put("view_width_layout_type", D(layoutParams.width) - 1);
                                    jSONObject3.put("view_height_layout_type", D(layoutParams.height) - 1);
                                }
                                if (((Boolean) f72.a(H7.J7)).booleanValue()) {
                                    ArrayList arrayList = new ArrayList();
                                    arrayList.add(Integer.valueOf(view3.getId()));
                                    for (ViewParent parent = view3.getParent(); parent instanceof View; parent = parent.getParent()) {
                                        arrayList.add(Integer.valueOf(((View) parent).getId()));
                                    }
                                    jSONObject3.put("view_path", TextUtils.join("/", arrayList));
                                }
                                if (scaleType != null) {
                                    jSONObject3.put("mediaview_scale_type", scaleType.ordinal());
                                }
                            }
                            if (view3 instanceof TextView) {
                                TextView textView = (TextView) view3;
                                jSONObject3.put("text_color", textView.getCurrentTextColor());
                                str = str2;
                                try {
                                    jSONObject3.put("font_size", (double) textView.getTextSize());
                                    jSONObject3.put("text", textView.getText());
                                } catch (JSONException unused) {
                                    j.i("Unable to get asset views information");
                                    it = it2;
                                    str2 = str;
                                    iArr2 = iArr;
                                    i6 = 2;
                                }
                            } else {
                                str = str2;
                            }
                            if (map3 == null || !map3.containsKey(entry2.getKey()) || !view3.isClickable()) {
                                z3 = false;
                            } else {
                                z3 = true;
                            }
                            jSONObject3.put("is_clickable", z3);
                            jSONObject2.put((String) entry2.getKey(), jSONObject3);
                        } catch (JSONException unused2) {
                            str = str2;
                            j.i("Unable to get asset views information");
                            it = it2;
                            str2 = str;
                            iArr2 = iArr;
                            i6 = 2;
                        }
                    } catch (JSONException unused3) {
                        str = str2;
                        iArr = iArr2;
                        j.i("Unable to get asset views information");
                        it = it2;
                        str2 = str;
                        iArr2 = iArr;
                        i6 = 2;
                    }
                    it = it2;
                    str2 = str;
                    iArr2 = iArr;
                    i6 = 2;
                }
            }
        }
        return jSONObject2;
    }

    public static JSONObject x(Context context, View view) {
        KeyguardManager keyguardManager;
        JSONObject jSONObject = new JSONObject();
        if (view != null) {
            try {
                K k5 = L1.m.f2706B.f2710c;
                jSONObject.put("can_show_on_lock_screen", K.D(view));
                boolean z3 = false;
                if (context != null) {
                    Object systemService = context.getSystemService("keyguard");
                    if (systemService == null || !(systemService instanceof KeyguardManager)) {
                        keyguardManager = null;
                    } else {
                        keyguardManager = (KeyguardManager) systemService;
                    }
                    if (keyguardManager != null && keyguardManager.isKeyguardLocked()) {
                        z3 = true;
                    }
                }
                jSONObject.put("is_keyguard_locked", z3);
                return jSONObject;
            } catch (JSONException unused) {
                j.i("Unable to get lock screen information");
            }
        }
        return jSONObject;
    }

    public static JSONObject y(View view) {
        int i6;
        JSONObject jSONObject = new JSONObject();
        if (view != null) {
            try {
                boolean z3 = true;
                if (((Boolean) r.f3035d.f3038c.a(H7.G7)).booleanValue()) {
                    K k5 = L1.m.f2706B.f2710c;
                    ViewParent parent = view.getParent();
                    while (parent != null && !(parent instanceof ScrollView)) {
                        parent = parent.getParent();
                    }
                    if (parent == null) {
                        z3 = false;
                    }
                    jSONObject.put("contained_in_scroll_view", z3);
                    return jSONObject;
                }
                K k6 = L1.m.f2706B.f2710c;
                ViewParent parent2 = view.getParent();
                while (parent2 != null && !(parent2 instanceof AdapterView)) {
                    parent2 = parent2.getParent();
                }
                if (parent2 == null) {
                    i6 = -1;
                } else {
                    i6 = ((AdapterView) parent2).getPositionForView(view);
                }
                if (i6 == -1) {
                    z3 = false;
                }
                jSONObject.put("contained_in_scroll_view", z3);
            } catch (Exception unused) {
            }
        }
        return jSONObject;
    }

    /* JADX WARNING: Removed duplicated region for block: B:25:0x00f5 A[SYNTHETIC, Splitter:B:25:0x00f5] */
    /* JADX WARNING: Removed duplicated region for block: B:36:0x0120  */
    /* JADX WARNING: Removed duplicated region for block: B:41:0x0131  */
    /* JADX WARNING: Removed duplicated region for block: B:47:0x0140  */
    /* JADX WARNING: Removed duplicated region for block: B:54:0x014f A[Catch:{ JSONException -> 0x0148 }] */
    /* JADX WARNING: Removed duplicated region for block: B:58:0x016c A[SYNTHETIC, Splitter:B:58:0x016c] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static org.json.JSONObject z(android.content.Context r17, android.view.View r18) {
        /*
            r0 = r17
            r1 = r18
            java.lang.String r2 = "window"
            java.lang.String r3 = "relative_to"
            java.lang.String r4 = "y"
            java.lang.String r5 = "x"
            java.lang.String r6 = "height"
            java.lang.String r7 = "width"
            org.json.JSONObject r8 = new org.json.JSONObject
            r8.<init>()
            if (r1 != 0) goto L_0x0019
            goto L_0x018e
        L_0x0019:
            r9 = 2
            r10 = 1
            r11 = 0
            int[] r12 = new int[r9]     // Catch:{ Exception -> 0x005c }
            r1.getLocationOnScreen(r12)     // Catch:{ Exception -> 0x005c }
            int[] r13 = new int[r9]     // Catch:{ Exception -> 0x005c }
            int r14 = r1.getMeasuredWidth()     // Catch:{ Exception -> 0x005c }
            r13[r11] = r14     // Catch:{ Exception -> 0x005c }
            int r14 = r1.getMeasuredHeight()     // Catch:{ Exception -> 0x005c }
            r13[r10] = r14     // Catch:{ Exception -> 0x005c }
            android.view.ViewParent r14 = r1.getParent()     // Catch:{ Exception -> 0x005c }
        L_0x0033:
            boolean r15 = r14 instanceof android.view.ViewGroup     // Catch:{ Exception -> 0x005c }
            if (r15 == 0) goto L_0x0060
            r15 = r14
            android.view.ViewGroup r15 = (android.view.ViewGroup) r15     // Catch:{ Exception -> 0x005c }
            int r9 = r15.getMeasuredWidth()     // Catch:{ Exception -> 0x005c }
            r16 = r10
            r10 = r13[r11]     // Catch:{ Exception -> 0x00ea }
            int r9 = java.lang.Math.min(r9, r10)     // Catch:{ Exception -> 0x00ea }
            r13[r11] = r9     // Catch:{ Exception -> 0x00ea }
            int r9 = r15.getMeasuredHeight()     // Catch:{ Exception -> 0x00ea }
            r10 = r13[r16]     // Catch:{ Exception -> 0x00ea }
            int r9 = java.lang.Math.min(r9, r10)     // Catch:{ Exception -> 0x00ea }
            r13[r16] = r9     // Catch:{ Exception -> 0x00ea }
            android.view.ViewParent r14 = r14.getParent()     // Catch:{ Exception -> 0x00ea }
            r10 = r16
            r9 = 2
            goto L_0x0033
        L_0x005c:
            r16 = r10
            goto L_0x00ea
        L_0x0060:
            r16 = r10
            org.json.JSONObject r9 = new org.json.JSONObject     // Catch:{ Exception -> 0x00ea }
            r9.<init>()     // Catch:{ Exception -> 0x00ea }
            int r10 = r1.getMeasuredWidth()     // Catch:{ Exception -> 0x00ea }
            M1.q r14 = M1.C0159q.f3029f     // Catch:{ Exception -> 0x00ea }
            Q1.e r15 = r14.f3030a     // Catch:{ Exception -> 0x00ea }
            Q1.e r14 = r14.f3030a
            int r10 = r15.f(r0, r10)     // Catch:{ Exception -> 0x00ea }
            r9.put(r7, r10)     // Catch:{ Exception -> 0x00ea }
            int r10 = r1.getMeasuredHeight()     // Catch:{ Exception -> 0x00ea }
            int r10 = r14.f(r0, r10)     // Catch:{ Exception -> 0x00ea }
            r9.put(r6, r10)     // Catch:{ Exception -> 0x00ea }
            r10 = r12[r11]     // Catch:{ Exception -> 0x00ea }
            int r10 = r14.f(r0, r10)     // Catch:{ Exception -> 0x00ea }
            r9.put(r5, r10)     // Catch:{ Exception -> 0x00ea }
            r10 = r12[r16]     // Catch:{ Exception -> 0x00ea }
            int r10 = r14.f(r0, r10)     // Catch:{ Exception -> 0x00ea }
            r9.put(r4, r10)     // Catch:{ Exception -> 0x00ea }
            java.lang.String r10 = "maximum_visible_width"
            r15 = r13[r11]     // Catch:{ Exception -> 0x00ea }
            int r15 = r14.f(r0, r15)     // Catch:{ Exception -> 0x00ea }
            r9.put(r10, r15)     // Catch:{ Exception -> 0x00ea }
            java.lang.String r10 = "maximum_visible_height"
            r13 = r13[r16]     // Catch:{ Exception -> 0x00ea }
            int r13 = r14.f(r0, r13)     // Catch:{ Exception -> 0x00ea }
            r9.put(r10, r13)     // Catch:{ Exception -> 0x00ea }
            r9.put(r3, r2)     // Catch:{ Exception -> 0x00ea }
            java.lang.String r10 = "frame"
            r8.put(r10, r9)     // Catch:{ Exception -> 0x00ea }
            android.graphics.Rect r9 = new android.graphics.Rect     // Catch:{ Exception -> 0x00ea }
            r9.<init>()     // Catch:{ Exception -> 0x00ea }
            boolean r10 = r1.getGlobalVisibleRect(r9)     // Catch:{ Exception -> 0x00ea }
            if (r10 == 0) goto L_0x00c3
            org.json.JSONObject r0 = C(r0, r9)     // Catch:{ Exception -> 0x00ea }
            goto L_0x00e4
        L_0x00c3:
            org.json.JSONObject r9 = new org.json.JSONObject     // Catch:{ Exception -> 0x00ea }
            r9.<init>()     // Catch:{ Exception -> 0x00ea }
            r9.put(r7, r11)     // Catch:{ Exception -> 0x00ea }
            r9.put(r6, r11)     // Catch:{ Exception -> 0x00ea }
            r6 = r12[r11]     // Catch:{ Exception -> 0x00ea }
            int r6 = r14.f(r0, r6)     // Catch:{ Exception -> 0x00ea }
            r9.put(r5, r6)     // Catch:{ Exception -> 0x00ea }
            r5 = r12[r16]     // Catch:{ Exception -> 0x00ea }
            int r0 = r14.f(r0, r5)     // Catch:{ Exception -> 0x00ea }
            r9.put(r4, r0)     // Catch:{ Exception -> 0x00ea }
            r9.put(r3, r2)     // Catch:{ Exception -> 0x00ea }
            r0 = r9
        L_0x00e4:
            java.lang.String r2 = "visible_bounds"
            r8.put(r2, r0)     // Catch:{ Exception -> 0x00ea }
            goto L_0x00ef
        L_0x00ea:
            java.lang.String r0 = "Unable to get native ad view bounding box"
            Q1.j.i(r0)
        L_0x00ef:
            android.view.ViewParent r0 = r1.getParent()
            if (r0 == 0) goto L_0x0114
            java.lang.Class r2 = r0.getClass()     // Catch:{ NoSuchMethodException -> 0x0114, SecurityException -> 0x010e, IllegalAccessException -> 0x010c, InvocationTargetException -> 0x010a }
            java.lang.String r3 = "getTemplateTypeName"
            java.lang.Class[] r4 = new java.lang.Class[r11]     // Catch:{ NoSuchMethodException -> 0x0114, SecurityException -> 0x010e, IllegalAccessException -> 0x010c, InvocationTargetException -> 0x010a }
            java.lang.reflect.Method r2 = r2.getMethod(r3, r4)     // Catch:{ NoSuchMethodException -> 0x0114, SecurityException -> 0x010e, IllegalAccessException -> 0x010c, InvocationTargetException -> 0x010a }
            java.lang.Object[] r3 = new java.lang.Object[r11]     // Catch:{ NoSuchMethodException -> 0x0114, SecurityException -> 0x010e, IllegalAccessException -> 0x010c, InvocationTargetException -> 0x010a }
            java.lang.Object r0 = r2.invoke(r0, r3)     // Catch:{ NoSuchMethodException -> 0x0114, SecurityException -> 0x010e, IllegalAccessException -> 0x010c, InvocationTargetException -> 0x010a }
            java.lang.String r0 = (java.lang.String) r0     // Catch:{ NoSuchMethodException -> 0x0114, SecurityException -> 0x010e, IllegalAccessException -> 0x010c, InvocationTargetException -> 0x010a }
            goto L_0x0116
        L_0x010a:
            r0 = move-exception
            goto L_0x010f
        L_0x010c:
            r0 = move-exception
            goto L_0x010f
        L_0x010e:
            r0 = move-exception
        L_0x010f:
            java.lang.String r2 = "Cannot access method getTemplateTypeName: "
            Q1.j.g(r2, r0)
        L_0x0114:
            java.lang.String r0 = ""
        L_0x0116:
            r2 = -1
            int r3 = r0.hashCode()     // Catch:{ JSONException -> 0x0148 }
            r4 = -2066603854(0xffffffff84d220b2, float:-4.940079E-36)
            if (r3 == r4) goto L_0x0131
            r4 = 2019754500(0x78630204, float:1.8417067E34)
            if (r3 == r4) goto L_0x0126
            goto L_0x013b
        L_0x0126:
            java.lang.String r3 = "medium_template"
            boolean r0 = r0.equals(r3)
            if (r0 == 0) goto L_0x013b
            r0 = r16
            goto L_0x013c
        L_0x0131:
            java.lang.String r3 = "small_template"
            boolean r0 = r0.equals(r3)
            if (r0 == 0) goto L_0x013b
            r0 = r11
            goto L_0x013c
        L_0x013b:
            r0 = r2
        L_0x013c:
            java.lang.String r3 = "native_template_type"
            if (r0 == 0) goto L_0x014f
            r4 = r16
            if (r0 == r4) goto L_0x014a
            r8.put(r3, r11)     // Catch:{ JSONException -> 0x0148 }
            goto L_0x015a
        L_0x0148:
            r0 = move-exception
            goto L_0x0155
        L_0x014a:
            r4 = 2
            r8.put(r3, r4)     // Catch:{ JSONException -> 0x0148 }
            goto L_0x015a
        L_0x014f:
            r4 = r16
            r8.put(r3, r4)     // Catch:{ JSONException -> 0x0148 }
            goto L_0x015a
        L_0x0155:
            java.lang.String r3 = "Could not log native template signal to JSON"
            Q1.j.g(r3, r0)
        L_0x015a:
            com.google.android.gms.internal.ads.D7 r0 = com.google.android.gms.internal.ads.H7.I7
            M1.r r3 = M1.r.f3035d
            com.google.android.gms.internal.ads.F7 r3 = r3.f3038c
            java.lang.Object r0 = r3.a(r0)
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto L_0x018e
            android.view.ViewGroup$LayoutParams r0 = r1.getLayoutParams()     // Catch:{ Exception -> 0x0189 }
            java.lang.String r1 = "view_width_layout_type"
            int r3 = r0.width     // Catch:{ Exception -> 0x0189 }
            int r3 = D(r3)     // Catch:{ Exception -> 0x0189 }
            int r3 = r3 + r2
            r8.put(r1, r3)     // Catch:{ Exception -> 0x0189 }
            java.lang.String r1 = "view_height_layout_type"
            int r0 = r0.height     // Catch:{ Exception -> 0x0189 }
            int r0 = D(r0)     // Catch:{ Exception -> 0x0189 }
            int r0 = r0 + r2
            r8.put(r1, r0)     // Catch:{ Exception -> 0x0189 }
            goto L_0x018e
        L_0x0189:
            java.lang.String r0 = "Unable to get native ad view layout types"
            P1.F.m(r0)
        L_0x018e:
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: o2.C2502a.z(android.content.Context, android.view.View):org.json.JSONObject");
    }

    public abstract String b(byte[] bArr, int i6, int i7);

    public abstract int c(String str, byte[] bArr, int i6, int i7);

    public abstract void k(Throwable th);

    public abstract void l(u uVar);

    public abstract int m(byte[] bArr, int i6, int i7);

    public abstract void p(boolean z3);

    public abstract void t(byte[] bArr, int i6, int i7);

    public void o(boolean z3) {
    }
}
