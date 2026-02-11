package n;

import android.transition.Transition;
import android.widget.PopupWindow;

/* renamed from: n.f0  reason: case insensitive filesystem */
public abstract class C2452f0 {
    public static void a(PopupWindow popupWindow, Transition transition) {
        popupWindow.setEnterTransition(transition);
    }

    public static void b(PopupWindow popupWindow, Transition transition) {
        popupWindow.setExitTransition(transition);
    }
}
