package N;

import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeProvider;
import i4.c;

/* renamed from: N.a  reason: case insensitive filesystem */
public final class C0203a extends View.AccessibilityDelegate {

    /* renamed from: a  reason: collision with root package name */
    public final C0204b f3292a;

    public C0203a(C0204b bVar) {
        this.f3292a = bVar;
    }

    public final boolean dispatchPopulateAccessibilityEvent(View view, AccessibilityEvent accessibilityEvent) {
        return this.f3292a.f3294a.dispatchPopulateAccessibilityEvent(view, accessibilityEvent);
    }

    public final AccessibilityNodeProvider getAccessibilityNodeProvider(View view) {
        c cVar;
        AccessibilityNodeProvider accessibilityNodeProvider = this.f3292a.f3294a.getAccessibilityNodeProvider(view);
        if (accessibilityNodeProvider != null) {
            cVar = new c(17, (Object) accessibilityNodeProvider);
        } else {
            cVar = null;
        }
        if (cVar != null) {
            return (AccessibilityNodeProvider) cVar.f19947s;
        }
        return null;
    }

    public final void onInitializeAccessibilityEvent(View view, AccessibilityEvent accessibilityEvent) {
        this.f3292a.a(view, accessibilityEvent);
    }

    /* JADX WARNING: type inference failed for: r2v9, types: [java.lang.Object[]] */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void onInitializeAccessibilityNodeInfo(android.view.View r19, android.view.accessibility.AccessibilityNodeInfo r20) {
        /*
            r18 = this;
            r0 = r19
            r1 = r20
            O.d r3 = new O.d
            r3.<init>(r1)
            java.lang.reflect.Field r4 = N.H.f3262a
            int r4 = android.os.Build.VERSION.SDK_INT
            r5 = 28
            r6 = 0
            java.lang.Class<java.lang.Boolean> r7 = java.lang.Boolean.class
            if (r4 < r5) goto L_0x001d
            boolean r8 = N.D.c(r0)
            java.lang.Boolean r8 = java.lang.Boolean.valueOf(r8)
            goto L_0x002c
        L_0x001d:
            r8 = 2131231663(0x7f0803af, float:1.8079413E38)
            java.lang.Object r8 = r0.getTag(r8)
            boolean r9 = r7.isInstance(r8)
            if (r9 == 0) goto L_0x002b
            goto L_0x002c
        L_0x002b:
            r8 = r6
        L_0x002c:
            java.lang.Boolean r8 = (java.lang.Boolean) r8
            r9 = 0
            if (r8 == 0) goto L_0x0039
            boolean r8 = r8.booleanValue()
            if (r8 == 0) goto L_0x0039
            r8 = 1
            goto L_0x003a
        L_0x0039:
            r8 = r9
        L_0x003a:
            java.lang.String r10 = "androidx.view.accessibility.AccessibilityNodeInfoCompat.BOOLEAN_PROPERTY_KEY"
            if (r4 < r5) goto L_0x0042
            r1.setScreenReaderFocusable(r8)
            goto L_0x0052
        L_0x0042:
            android.os.Bundle r11 = r1.getExtras()
            if (r11 == 0) goto L_0x0052
            int r12 = r11.getInt(r10, r9)
            r12 = r12 & -2
            r8 = r8 | r12
            r11.putInt(r10, r8)
        L_0x0052:
            if (r4 < r5) goto L_0x005d
            boolean r7 = N.D.b(r0)
            java.lang.Boolean r7 = java.lang.Boolean.valueOf(r7)
            goto L_0x006d
        L_0x005d:
            r8 = 2131231657(0x7f0803a9, float:1.8079401E38)
            java.lang.Object r8 = r0.getTag(r8)
            boolean r7 = r7.isInstance(r8)
            if (r7 == 0) goto L_0x006c
            r7 = r8
            goto L_0x006d
        L_0x006c:
            r7 = r6
        L_0x006d:
            java.lang.Boolean r7 = (java.lang.Boolean) r7
            if (r7 == 0) goto L_0x0079
            boolean r7 = r7.booleanValue()
            if (r7 == 0) goto L_0x0079
            r7 = 1
            goto L_0x007a
        L_0x0079:
            r7 = r9
        L_0x007a:
            if (r4 < r5) goto L_0x0080
            r1.setHeading(r7)
            goto L_0x0095
        L_0x0080:
            android.os.Bundle r8 = r1.getExtras()
            if (r8 == 0) goto L_0x0095
            int r11 = r8.getInt(r10, r9)
            r11 = r11 & -3
            if (r7 == 0) goto L_0x0090
            r7 = 2
            goto L_0x0091
        L_0x0090:
            r7 = r9
        L_0x0091:
            r7 = r7 | r11
            r8.putInt(r10, r7)
        L_0x0095:
            java.lang.Class<java.lang.CharSequence> r7 = java.lang.CharSequence.class
            if (r4 < r5) goto L_0x009e
            java.lang.CharSequence r8 = N.D.a(r0)
            goto L_0x00ad
        L_0x009e:
            r8 = 2131231658(0x7f0803aa, float:1.8079403E38)
            java.lang.Object r8 = r0.getTag(r8)
            boolean r10 = r7.isInstance(r8)
            if (r10 == 0) goto L_0x00ac
            goto L_0x00ad
        L_0x00ac:
            r8 = r6
        L_0x00ad:
            java.lang.CharSequence r8 = (java.lang.CharSequence) r8
            if (r4 < r5) goto L_0x00b5
            r1.setPaneTitle(r8)
            goto L_0x00be
        L_0x00b5:
            android.os.Bundle r5 = r1.getExtras()
            java.lang.String r10 = "androidx.view.accessibility.AccessibilityNodeInfoCompat.PANE_TITLE_KEY"
            r5.putCharSequence(r10, r8)
        L_0x00be:
            int r5 = android.os.Build.VERSION.SDK_INT
            r8 = 30
            if (r5 < r8) goto L_0x00c9
            java.lang.CharSequence r5 = N.F.b(r0)
            goto L_0x00d8
        L_0x00c9:
            r5 = 2131231664(0x7f0803b0, float:1.8079415E38)
            java.lang.Object r5 = r0.getTag(r5)
            boolean r7 = r7.isInstance(r5)
            if (r7 == 0) goto L_0x00d7
            goto L_0x00d8
        L_0x00d7:
            r5 = r6
        L_0x00d8:
            java.lang.CharSequence r5 = (java.lang.CharSequence) r5
            if (r4 < r8) goto L_0x00e2
            H.a.g(r1, r5)
        L_0x00df:
            r5 = r18
            goto L_0x00ec
        L_0x00e2:
            android.os.Bundle r7 = r1.getExtras()
            java.lang.String r8 = "androidx.view.accessibility.AccessibilityNodeInfoCompat.STATE_DESCRIPTION_KEY"
            r7.putCharSequence(r8, r5)
            goto L_0x00df
        L_0x00ec:
            N.b r7 = r5.f3292a
            r7.b(r0, r3)
            java.lang.CharSequence r7 = r1.getText()
            r8 = 26
            if (r4 >= r8) goto L_0x0212
            android.os.Bundle r4 = r1.getExtras()
            java.lang.String r8 = "androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_START_KEY"
            r4.remove(r8)
            android.os.Bundle r4 = r1.getExtras()
            java.lang.String r10 = "androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_END_KEY"
            r4.remove(r10)
            android.os.Bundle r4 = r1.getExtras()
            java.lang.String r11 = "androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_FLAGS_KEY"
            r4.remove(r11)
            android.os.Bundle r4 = r1.getExtras()
            java.lang.String r12 = "androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_ID_KEY"
            r4.remove(r12)
            r4 = 2131231656(0x7f0803a8, float:1.80794E38)
            java.lang.Object r13 = r0.getTag(r4)
            android.util.SparseArray r13 = (android.util.SparseArray) r13
            if (r13 == 0) goto L_0x0163
            java.util.ArrayList r14 = new java.util.ArrayList
            r14.<init>()
            r15 = r9
            r16 = 1
        L_0x0130:
            int r2 = r13.size()
            if (r15 >= r2) goto L_0x014c
            java.lang.Object r2 = r13.valueAt(r15)
            java.lang.ref.WeakReference r2 = (java.lang.ref.WeakReference) r2
            java.lang.Object r2 = r2.get()
            if (r2 != 0) goto L_0x0149
            java.lang.Integer r2 = java.lang.Integer.valueOf(r15)
            r14.add(r2)
        L_0x0149:
            int r15 = r15 + 1
            goto L_0x0130
        L_0x014c:
            r2 = r9
        L_0x014d:
            int r15 = r14.size()
            if (r2 >= r15) goto L_0x0165
            java.lang.Object r15 = r14.get(r2)
            java.lang.Integer r15 = (java.lang.Integer) r15
            int r15 = r15.intValue()
            r13.remove(r15)
            int r2 = r2 + 1
            goto L_0x014d
        L_0x0163:
            r16 = 1
        L_0x0165:
            boolean r2 = r7 instanceof android.text.Spanned
            if (r2 == 0) goto L_0x0179
            r2 = r7
            android.text.Spanned r2 = (android.text.Spanned) r2
            int r6 = r7.length()
            java.lang.Class<android.text.style.ClickableSpan> r13 = android.text.style.ClickableSpan.class
            java.lang.Object[] r2 = r2.getSpans(r9, r6, r13)
            r6 = r2
            android.text.style.ClickableSpan[] r6 = (android.text.style.ClickableSpan[]) r6
        L_0x0179:
            if (r6 == 0) goto L_0x0214
            int r2 = r6.length
            if (r2 <= 0) goto L_0x0214
            android.os.Bundle r1 = r1.getExtras()
            java.lang.String r2 = "androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_ACTION_ID_KEY"
            r13 = 2131230731(0x7f08000b, float:1.8077523E38)
            r1.putInt(r2, r13)
            java.lang.Object r1 = r0.getTag(r4)
            android.util.SparseArray r1 = (android.util.SparseArray) r1
            if (r1 != 0) goto L_0x019a
            android.util.SparseArray r1 = new android.util.SparseArray
            r1.<init>()
            r0.setTag(r4, r1)
        L_0x019a:
            r2 = r9
        L_0x019b:
            int r4 = r6.length
            if (r2 >= r4) goto L_0x0214
            r4 = r6[r2]
            r13 = r9
        L_0x01a1:
            int r14 = r1.size()
            if (r13 >= r14) goto L_0x01c1
            java.lang.Object r14 = r1.valueAt(r13)
            java.lang.ref.WeakReference r14 = (java.lang.ref.WeakReference) r14
            java.lang.Object r14 = r14.get()
            android.text.style.ClickableSpan r14 = (android.text.style.ClickableSpan) r14
            boolean r14 = r4.equals(r14)
            if (r14 == 0) goto L_0x01be
            int r4 = r1.keyAt(r13)
            goto L_0x01c7
        L_0x01be:
            int r13 = r13 + 1
            goto L_0x01a1
        L_0x01c1:
            int r4 = O.d.f3573b
            int r13 = r4 + 1
            O.d.f3573b = r13
        L_0x01c7:
            java.lang.ref.WeakReference r13 = new java.lang.ref.WeakReference
            r14 = r6[r2]
            r13.<init>(r14)
            r1.put(r4, r13)
            r13 = r6[r2]
            r14 = r7
            android.text.Spanned r14 = (android.text.Spanned) r14
            java.util.ArrayList r15 = r3.a(r8)
            int r17 = r14.getSpanStart(r13)
            java.lang.Integer r9 = java.lang.Integer.valueOf(r17)
            r15.add(r9)
            java.util.ArrayList r9 = r3.a(r10)
            int r15 = r14.getSpanEnd(r13)
            java.lang.Integer r15 = java.lang.Integer.valueOf(r15)
            r9.add(r15)
            java.util.ArrayList r9 = r3.a(r11)
            int r13 = r14.getSpanFlags(r13)
            java.lang.Integer r13 = java.lang.Integer.valueOf(r13)
            r9.add(r13)
            java.util.ArrayList r9 = r3.a(r12)
            java.lang.Integer r4 = java.lang.Integer.valueOf(r4)
            r9.add(r4)
            int r2 = r2 + 1
            r9 = 0
            goto L_0x019b
        L_0x0212:
            r16 = 1
        L_0x0214:
            r1 = 2131231655(0x7f0803a7, float:1.8079397E38)
            java.lang.Object r0 = r0.getTag(r1)
            java.util.List r0 = (java.util.List) r0
            if (r0 != 0) goto L_0x0221
            java.util.List r0 = java.util.Collections.EMPTY_LIST
        L_0x0221:
            r9 = 0
        L_0x0222:
            int r1 = r0.size()
            if (r9 >= r1) goto L_0x023a
            java.lang.Object r1 = r0.get(r9)
            O.c r1 = (O.c) r1
            java.lang.Object r1 = r1.f3571a
            android.view.accessibility.AccessibilityNodeInfo$AccessibilityAction r1 = (android.view.accessibility.AccessibilityNodeInfo.AccessibilityAction) r1
            android.view.accessibility.AccessibilityNodeInfo r2 = r3.f3574a
            r2.addAction(r1)
            int r9 = r9 + 1
            goto L_0x0222
        L_0x023a:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: N.C0203a.onInitializeAccessibilityNodeInfo(android.view.View, android.view.accessibility.AccessibilityNodeInfo):void");
    }

    public final void onPopulateAccessibilityEvent(View view, AccessibilityEvent accessibilityEvent) {
        this.f3292a.f3294a.onPopulateAccessibilityEvent(view, accessibilityEvent);
    }

    public final boolean onRequestSendAccessibilityEvent(ViewGroup viewGroup, View view, AccessibilityEvent accessibilityEvent) {
        return this.f3292a.f3294a.onRequestSendAccessibilityEvent(viewGroup, view, accessibilityEvent);
    }

    public final boolean performAccessibilityAction(View view, int i6, Bundle bundle) {
        return this.f3292a.c(view, i6, bundle);
    }

    public final void sendAccessibilityEvent(View view, int i6) {
        this.f3292a.f3294a.sendAccessibilityEvent(view, i6);
    }

    public final void sendAccessibilityEventUnchecked(View view, AccessibilityEvent accessibilityEvent) {
        this.f3292a.f3294a.sendAccessibilityEventUnchecked(view, accessibilityEvent);
    }
}
