package N;

import O.c;
import O.d;
import android.os.Bundle;
import android.text.Spanned;
import android.text.style.ClickableSpan;
import android.util.SparseArray;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import com.stoopidideas.attendex.R;
import java.lang.ref.WeakReference;
import java.util.Collections;
import java.util.List;

/* renamed from: N.b  reason: case insensitive filesystem */
public class C0204b {

    /* renamed from: c  reason: collision with root package name */
    public static final View.AccessibilityDelegate f3293c = new View.AccessibilityDelegate();

    /* renamed from: a  reason: collision with root package name */
    public final View.AccessibilityDelegate f3294a;

    /* renamed from: b  reason: collision with root package name */
    public final C0203a f3295b;

    public C0204b() {
        this(f3293c);
    }

    public void a(View view, AccessibilityEvent accessibilityEvent) {
        this.f3294a.onInitializeAccessibilityEvent(view, accessibilityEvent);
    }

    public void b(View view, d dVar) {
        this.f3294a.onInitializeAccessibilityNodeInfo(view, dVar.f3574a);
    }

    public boolean c(View view, int i6, Bundle bundle) {
        WeakReference weakReference;
        ClickableSpan clickableSpan;
        ClickableSpan[] clickableSpanArr;
        List list = (List) view.getTag(R.id.tag_accessibility_actions);
        if (list == null) {
            list = Collections.EMPTY_LIST;
        }
        int i7 = 0;
        while (i7 < list.size() && ((AccessibilityNodeInfo.AccessibilityAction) ((c) list.get(i7)).f3571a).getId() != i6) {
            i7++;
        }
        boolean performAccessibilityAction = this.f3294a.performAccessibilityAction(view, i6, bundle);
        if (performAccessibilityAction || i6 != R.id.accessibility_action_clickable_span || bundle == null) {
            return performAccessibilityAction;
        }
        int i8 = bundle.getInt("ACCESSIBILITY_CLICKABLE_SPAN_ID", -1);
        SparseArray sparseArray = (SparseArray) view.getTag(R.id.tag_accessibility_clickable_spans);
        if (!(sparseArray == null || (weakReference = (WeakReference) sparseArray.get(i8)) == null || (clickableSpan = (ClickableSpan) weakReference.get()) == null)) {
            CharSequence text = view.createAccessibilityNodeInfo().getText();
            if (text instanceof Spanned) {
                clickableSpanArr = (ClickableSpan[]) ((Spanned) text).getSpans(0, text.length(), ClickableSpan.class);
            } else {
                clickableSpanArr = null;
            }
            int i9 = 0;
            while (clickableSpanArr != null && i9 < clickableSpanArr.length) {
                if (clickableSpan.equals(clickableSpanArr[i9])) {
                    clickableSpan.onClick(view);
                    return true;
                }
                i9++;
            }
        }
        return false;
    }

    public C0204b(View.AccessibilityDelegate accessibilityDelegate) {
        this.f3294a = accessibilityDelegate;
        this.f3295b = new C0203a(this);
    }
}
