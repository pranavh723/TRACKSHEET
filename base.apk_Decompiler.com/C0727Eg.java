package com.google.android.gms.internal.ads;

import L1.m;
import M1.C0159q;
import Q1.e;
import android.content.Context;
import android.content.res.Resources;
import android.util.DisplayMetrics;
import android.view.View;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import java.lang.ref.WeakReference;
import java.util.List;
import org.json.JSONObject;

/* renamed from: com.google.android.gms.internal.ads.Eg  reason: case insensitive filesystem */
public final class C0727Eg extends FrameLayout implements ViewTreeObserver.OnScrollChangedListener, ViewTreeObserver.OnGlobalLayoutListener {

    /* renamed from: r  reason: collision with root package name */
    public final Context f9495r;

    /* renamed from: s  reason: collision with root package name */
    public View f9496s;

    public C0727Eg(Context context) {
        super(context);
        this.f9495r = context;
    }

    public static C0727Eg a(Context context, View view, C1700sq sqVar) {
        ViewTreeObserver viewTreeObserver;
        ViewTreeObserver viewTreeObserver2;
        Resources resources;
        DisplayMetrics displayMetrics;
        C0727Eg eg = new C0727Eg(context);
        List list = sqVar.f16632u;
        boolean isEmpty = list.isEmpty();
        Context context2 = eg.f9495r;
        if (!(isEmpty || (resources = context2.getResources()) == null || (displayMetrics = resources.getDisplayMetrics()) == null)) {
            C1744tq tqVar = (C1744tq) list.get(0);
            float f6 = displayMetrics.density;
            eg.setLayoutParams(new FrameLayout.LayoutParams((int) (((float) tqVar.f16797a) * f6), (int) (((float) tqVar.f16798b) * f6)));
        }
        eg.f9496s = view;
        eg.addView(view);
        C1509oa oaVar = m.f2706B.f2707A;
        C0759Jd jd = new C0759Jd(eg, eg);
        View view2 = (View) ((WeakReference) jd.f15191r).get();
        ViewTreeObserver viewTreeObserver3 = null;
        if (view2 == null || (viewTreeObserver = view2.getViewTreeObserver()) == null || !viewTreeObserver.isAlive()) {
            viewTreeObserver = null;
        }
        if (viewTreeObserver != null) {
            jd.m1(viewTreeObserver);
        }
        C0752Id id = new C0752Id(eg, eg);
        View view3 = (View) ((WeakReference) id.f15191r).get();
        if (!(view3 == null || (viewTreeObserver2 = view3.getViewTreeObserver()) == null || !viewTreeObserver2.isAlive())) {
            viewTreeObserver3 = viewTreeObserver2;
        }
        if (viewTreeObserver3 != null) {
            id.m1(viewTreeObserver3);
        }
        RelativeLayout relativeLayout = new RelativeLayout(context2);
        JSONObject jSONObject = sqVar.f16610h0;
        JSONObject optJSONObject = jSONObject.optJSONObject("header");
        if (optJSONObject != null) {
            eg.b(optJSONObject, relativeLayout, 10);
        }
        JSONObject optJSONObject2 = jSONObject.optJSONObject("footer");
        if (optJSONObject2 != null) {
            eg.b(optJSONObject2, relativeLayout, 12);
        }
        eg.addView(relativeLayout);
        return eg;
    }

    public final void b(JSONObject jSONObject, RelativeLayout relativeLayout, int i6) {
        Context context = this.f9495r;
        TextView textView = new TextView(context);
        textView.setTextColor(-1);
        textView.setBackgroundColor(-16777216);
        textView.setGravity(17);
        textView.setText(jSONObject.optString("text", ""));
        textView.setTextSize((float) jSONObject.optDouble("text_size", 11.0d));
        double optDouble = jSONObject.optDouble("padding", 0.0d);
        C0159q qVar = C0159q.f3029f;
        e eVar = qVar.f3030a;
        int o6 = e.o(context, (int) optDouble);
        textView.setPadding(0, o6, 0, o6);
        double optDouble2 = jSONObject.optDouble("height", 15.0d);
        e eVar2 = qVar.f3030a;
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, e.o(context, (int) optDouble2));
        layoutParams.addRule(i6);
        relativeLayout.addView(textView, layoutParams);
    }

    public final void onGlobalLayout() {
        int[] iArr = new int[2];
        getLocationInWindow(iArr);
        this.f9496s.setY((float) (-iArr[1]));
    }

    public final void onScrollChanged() {
        int[] iArr = new int[2];
        getLocationInWindow(iArr);
        this.f9496s.setY((float) (-iArr[1]));
    }
}
