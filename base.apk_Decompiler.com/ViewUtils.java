package io.flutter.util;

import A.d;
import A4.b;
import N.K;
import N.L;
import N.M;
import N.N;
import N.O;
import N.P;
import N.b0;
import S0.n;
import S0.o;
import W0.a;
import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.graphics.Point;
import android.graphics.Rect;
import android.os.Build;
import android.view.Display;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import n5.h;

public final class ViewUtils {

    public interface DisplayUpdater {
        void updateDisplayMetrics(float f6, float f7, float f8);
    }

    public interface ViewVisitor {
        boolean run(View view);
    }

    public static void calculateMaximumDisplayMetrics(Context context, DisplayUpdater displayUpdater) {
        Rect rect;
        b0 b0Var;
        P p6;
        Activity activity = getActivity(context);
        if (activity != null) {
            n.f5486a.getClass();
            int i6 = o.f5487b;
            int i7 = Build.VERSION.SDK_INT;
            if (i7 >= 30) {
                rect = ((WindowManager) activity.getSystemService(WindowManager.class)).getMaximumWindowMetrics().getBounds();
                h.d("wm.maximumWindowMetrics.bounds", rect);
            } else {
                Object systemService = activity.getSystemService("window");
                h.c("null cannot be cast to non-null type android.view.WindowManager", systemService);
                Display defaultDisplay = ((WindowManager) systemService).getDefaultDisplay();
                h.d("display", defaultDisplay);
                Point point = new Point();
                defaultDisplay.getRealSize(point);
                rect = new Rect(0, 0, point.x, point.y);
            }
            if (i7 < 30) {
                if (i7 >= 34) {
                    p6 = new O();
                } else if (i7 >= 31) {
                    p6 = new N();
                } else if (i7 >= 30) {
                    p6 = new M();
                } else if (i7 >= 29) {
                    p6 = new L();
                } else {
                    p6 = new K();
                }
                b0Var = p6.b();
                h.d("{\n            WindowInse…ilder().build()\n        }", b0Var);
            } else if (i7 >= 30) {
                b0Var = a.f6221a.a(activity);
            } else {
                throw new Exception("Incompatible SDK version");
            }
            int i8 = rect.left;
            int i9 = rect.top;
            int i10 = rect.right;
            int i11 = rect.bottom;
            if (i8 > i10) {
                throw new IllegalArgumentException(d.g(i8, i10, "Left must be less than or equal to right, left: ", ", right: ").toString());
            } else if (i9 <= i11) {
                h.e("_windowInsetsCompat", b0Var);
                displayUpdater.updateDisplayMetrics((float) new Rect(i8, i9, i10, i11).width(), (float) new Rect(i8, i9, i10, i11).height(), context.getResources().getDisplayMetrics().density);
            } else {
                throw new IllegalArgumentException(d.g(i9, i11, "top must be less than or equal to bottom, top: ", ", bottom: ").toString());
            }
        }
    }

    public static boolean childHasFocus(View view) {
        return traverseHierarchy(view, new b(12));
    }

    public static Activity getActivity(Context context) {
        if (context == null) {
            return null;
        }
        if (context instanceof Activity) {
            return (Activity) context;
        }
        if (context instanceof ContextWrapper) {
            return getActivity(((ContextWrapper) context).getBaseContext());
        }
        return null;
    }

    public static boolean hasChildViewOfType(View view, Class<? extends View>[] clsArr) {
        return traverseHierarchy(view, new A1.h(5, clsArr));
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ boolean lambda$hasChildViewOfType$1(Class[] clsArr, View view) {
        for (Class isInstance : clsArr) {
            if (isInstance.isInstance(view)) {
                return true;
            }
        }
        return false;
    }

    public static boolean traverseHierarchy(View view, ViewVisitor viewVisitor) {
        if (view != null) {
            if (viewVisitor.run(view)) {
                return true;
            }
            if (view instanceof ViewGroup) {
                ViewGroup viewGroup = (ViewGroup) view;
                for (int i6 = 0; i6 < viewGroup.getChildCount(); i6++) {
                    if (traverseHierarchy(viewGroup.getChildAt(i6), viewVisitor)) {
                        return true;
                    }
                }
            }
        }
        return false;
    }
}
