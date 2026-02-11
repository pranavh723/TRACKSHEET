package androidx.appcompat.view.menu;

import Y0.V;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ListView;
import m.h;
import m.j;

public final class ExpandedMenuView extends ListView implements h, AdapterView.OnItemClickListener {

    /* renamed from: r  reason: collision with root package name */
    public static final int[] f7335r = {16842964, 16843049};

    public ExpandedMenuView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        setOnItemClickListener(this);
        V x6 = V.x(context, attributeSet, f7335r, 16842868);
        TypedArray typedArray = (TypedArray) x6.f6798t;
        if (typedArray.hasValue(0)) {
            setBackgroundDrawable(x6.p(0));
        }
        if (typedArray.hasValue(1)) {
            setDivider(x6.p(1));
        }
        x6.z();
    }

    public final boolean a(j jVar) {
        throw null;
    }

    public int getWindowAnimations() {
        return 0;
    }

    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        setChildrenDrawingCacheEnabled(false);
    }

    public final void onItemClick(AdapterView adapterView, View view, int i6, long j) {
        j jVar = (j) getAdapter().getItem(i6);
        throw null;
    }
}
