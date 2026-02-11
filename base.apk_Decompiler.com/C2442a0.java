package n;

import android.graphics.Rect;
import android.widget.PopupWindow;

/* renamed from: n.a0  reason: case insensitive filesystem */
public abstract class C2442a0 {
    public static void a(PopupWindow popupWindow, Rect rect) {
        popupWindow.setEpicenterBounds(rect);
    }

    public static void b(PopupWindow popupWindow, boolean z3) {
        popupWindow.setIsClippedToScreen(z3);
    }
}
