package com.google.android.gms.internal.ads;

import L1.m;
import M1.C0159q;
import M1.r;
import P1.K;
import Q1.e;
import Q1.j;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.util.DisplayMetrics;
import android.view.Display;
import android.view.WindowManager;
import java.util.Map;
import o2.C2503b;
import org.json.JSONException;
import org.json.JSONObject;
import q2.C2600e;

/* renamed from: com.google.android.gms.internal.ads.Ab  reason: case insensitive filesystem */
public final class C0694Ab extends C0841Vb implements C1852w9 {

    /* renamed from: A  reason: collision with root package name */
    public float f8753A;

    /* renamed from: B  reason: collision with root package name */
    public int f8754B = -1;

    /* renamed from: C  reason: collision with root package name */
    public int f8755C = -1;

    /* renamed from: D  reason: collision with root package name */
    public int f8756D;
    public int E = -1;

    /* renamed from: F  reason: collision with root package name */
    public int f8757F = -1;

    /* renamed from: G  reason: collision with root package name */
    public int f8758G = -1;

    /* renamed from: H  reason: collision with root package name */
    public int f8759H = -1;

    /* renamed from: v  reason: collision with root package name */
    public final C0816Re f8760v;

    /* renamed from: w  reason: collision with root package name */
    public final Context f8761w;

    /* renamed from: x  reason: collision with root package name */
    public final WindowManager f8762x;

    /* renamed from: y  reason: collision with root package name */
    public final B7 f8763y;

    /* renamed from: z  reason: collision with root package name */
    public DisplayMetrics f8764z;

    public C0694Ab(C0816Re re, Context context, B7 b7) {
        super(9, re, "");
        this.f8760v = re;
        this.f8761w = context;
        this.f8763y = b7;
        this.f8762x = (WindowManager) context.getSystemService("window");
    }

    public final void b(Object obj, Map map) {
        boolean z3;
        JSONObject jSONObject;
        C0767Ke ke = (C0767Ke) obj;
        this.f8764z = new DisplayMetrics();
        Display defaultDisplay = this.f8762x.getDefaultDisplay();
        defaultDisplay.getMetrics(this.f8764z);
        this.f8753A = this.f8764z.density;
        this.f8756D = defaultDisplay.getRotation();
        e eVar = C0159q.f3029f.f3030a;
        DisplayMetrics displayMetrics = this.f8764z;
        this.f8754B = Math.round(((float) displayMetrics.widthPixels) / displayMetrics.density);
        DisplayMetrics displayMetrics2 = this.f8764z;
        this.f8755C = Math.round(((float) displayMetrics2.heightPixels) / displayMetrics2.density);
        C0816Re re = this.f8760v;
        Activity d6 = re.d();
        if (d6 == null || d6.getWindow() == null) {
            this.E = this.f8754B;
            this.f8757F = this.f8755C;
        } else {
            K k5 = m.f2706B.f2710c;
            int[] m6 = K.m(d6);
            this.E = Math.round(((float) m6[0]) / this.f8764z.density);
            this.f8757F = Math.round(((float) m6[1]) / this.f8764z.density);
        }
        C0837Ue ue = re.f11636r;
        if (ue.P().b()) {
            this.f8758G = this.f8754B;
            this.f8759H = this.f8755C;
        } else {
            re.measure(0, 0);
        }
        u(this.f8754B, this.f8755C, this.E, this.f8757F, this.f8753A, this.f8756D);
        Intent intent = new Intent("android.intent.action.DIAL");
        intent.setData(Uri.parse("tel:"));
        B7 b7 = this.f8763y;
        boolean c2 = b7.c(intent);
        Intent intent2 = new Intent("android.intent.action.VIEW");
        intent2.setData(Uri.parse("sms:"));
        boolean c6 = b7.c(intent2);
        boolean c7 = b7.c(new Intent("android.intent.action.INSERT").setType("vnd.android.cursor.dir/event"));
        A7 a7 = new A7(0);
        Context context = b7.f8948r;
        if (!((Boolean) C2600e.n(context, a7)).booleanValue() || C2503b.a(context).f967a.checkCallingOrSelfPermission("android.permission.WRITE_EXTERNAL_STORAGE") != 0) {
            z3 = false;
        } else {
            z3 = true;
        }
        try {
            jSONObject = new JSONObject().put("sms", c6).put("tel", c2).put("calendar", c7).put("storePicture", z3).put("inlineVideo", true);
        } catch (JSONException e4) {
            j.g("Error occurred while obtaining the MRAID capabilities.", e4);
            jSONObject = null;
        }
        re.j("onDeviceFeaturesReceived", jSONObject);
        int[] iArr = new int[2];
        re.getLocationOnScreen(iArr);
        C0159q qVar = C0159q.f3029f;
        e eVar2 = qVar.f3030a;
        int i6 = iArr[0];
        Context context2 = this.f8761w;
        y(eVar2.f(context2, i6), qVar.f3030a.f(context2, iArr[1]));
        if (j.l(2)) {
            j.h("Dispatching Ready Event.");
        }
        try {
            ((C0767Ke) this.f12405s).j("onReadyEventReceived", new JSONObject().put("js", ue.f12252v.f5011r));
        } catch (JSONException e6) {
            j.g("Error occurred while dispatching ready Event.", e6);
        }
    }

    public final void y(int i6, int i7) {
        int i8;
        Context context = this.f8761w;
        int i9 = 0;
        if (context instanceof Activity) {
            K k5 = m.f2706B.f2710c;
            i8 = K.n((Activity) context)[0];
        } else {
            i8 = 0;
        }
        C0816Re re = this.f8760v;
        C0837Ue ue = re.f11636r;
        if (ue.P() == null || !ue.P().b()) {
            int width = re.getWidth();
            int height = re.getHeight();
            if (((Boolean) r.f3035d.f3038c.a(H7.f9967W)).booleanValue()) {
                if (width == 0) {
                    if (ue.P() != null) {
                        width = ue.P().f13335c;
                    } else {
                        width = 0;
                    }
                }
                if (height == 0) {
                    if (ue.P() != null) {
                        i9 = ue.P().f13334b;
                    }
                    C0159q qVar = C0159q.f3029f;
                    this.f8758G = qVar.f3030a.f(context, width);
                    this.f8759H = qVar.f3030a.f(context, i9);
                }
            }
            i9 = height;
            C0159q qVar2 = C0159q.f3029f;
            this.f8758G = qVar2.f3030a.f(context, width);
            this.f8759H = qVar2.f3030a.f(context, i9);
        }
        int i10 = i7 - i8;
        try {
            ((C0767Ke) this.f12405s).j("onDefaultPositionReceived", new JSONObject().put("x", i6).put("y", i10).put("width", this.f8758G).put("height", this.f8759H));
        } catch (JSONException e4) {
            j.g("Error occurred while dispatching default position.", e4);
        }
        C1905xb xbVar = ue.E.f12903O;
        if (xbVar != null) {
            xbVar.f17585x = i6;
            xbVar.f17586y = i7;
        }
    }
}
