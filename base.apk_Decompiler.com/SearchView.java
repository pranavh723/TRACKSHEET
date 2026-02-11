package androidx.appcompat.widget;

import N.H;
import Q5.i;
import R.c;
import Y0.V;
import android.app.PendingIntent;
import android.app.SearchableInfo;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.database.Cursor;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcelable;
import android.text.Editable;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.style.ImageSpan;
import android.util.AttributeSet;
import android.util.Log;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.view.inputmethod.InputMethodManager;
import android.widget.AutoCompleteTextView;
import android.widget.ImageView;
import com.stoopidideas.attendex.R;
import i.a;
import java.lang.reflect.Method;
import java.util.WeakHashMap;
import l.C2383a;
import n.C2413B0;
import n.C2438X;
import n.C2439Y;
import n.C2463l;
import n.C2472p0;
import n.C2474q0;
import n.C2476r0;
import n.C2478s0;
import n.C2480t0;
import n.u0;
import n.v0;
import n.w0;
import n.x0;
import n.y0;
import n.z0;
import o2.C2502a;

public class SearchView extends C2438X implements C2383a {

    /* renamed from: x0  reason: collision with root package name */
    public static final i f7419x0;

    /* renamed from: G  reason: collision with root package name */
    public final SearchAutoComplete f7420G;

    /* renamed from: H  reason: collision with root package name */
    public final View f7421H;
    public final View I;

    /* renamed from: J  reason: collision with root package name */
    public final View f7422J;

    /* renamed from: K  reason: collision with root package name */
    public final ImageView f7423K;

    /* renamed from: L  reason: collision with root package name */
    public final ImageView f7424L;

    /* renamed from: M  reason: collision with root package name */
    public final ImageView f7425M;

    /* renamed from: N  reason: collision with root package name */
    public final ImageView f7426N;

    /* renamed from: O  reason: collision with root package name */
    public final View f7427O;

    /* renamed from: P  reason: collision with root package name */
    public z0 f7428P;

    /* renamed from: Q  reason: collision with root package name */
    public final Rect f7429Q;

    /* renamed from: R  reason: collision with root package name */
    public final Rect f7430R;

    /* renamed from: S  reason: collision with root package name */
    public final int[] f7431S;

    /* renamed from: T  reason: collision with root package name */
    public final int[] f7432T;
    public final ImageView U;

    /* renamed from: V  reason: collision with root package name */
    public final Drawable f7433V;

    /* renamed from: W  reason: collision with root package name */
    public final int f7434W;

    /* renamed from: a0  reason: collision with root package name */
    public final int f7435a0;

    /* renamed from: b0  reason: collision with root package name */
    public final Intent f7436b0;

    /* renamed from: c0  reason: collision with root package name */
    public final Intent f7437c0;

    /* renamed from: d0  reason: collision with root package name */
    public final CharSequence f7438d0;

    /* renamed from: e0  reason: collision with root package name */
    public View.OnFocusChangeListener f7439e0;

    /* renamed from: f0  reason: collision with root package name */
    public View.OnClickListener f7440f0;

    /* renamed from: g0  reason: collision with root package name */
    public boolean f7441g0;

    /* renamed from: h0  reason: collision with root package name */
    public boolean f7442h0;

    /* renamed from: i0  reason: collision with root package name */
    public c f7443i0;

    /* renamed from: j0  reason: collision with root package name */
    public boolean f7444j0;
    public CharSequence k0;

    /* renamed from: l0  reason: collision with root package name */
    public boolean f7445l0;

    /* renamed from: m0  reason: collision with root package name */
    public boolean f7446m0;
    public int n0;

    /* renamed from: o0  reason: collision with root package name */
    public boolean f7447o0;

    /* renamed from: p0  reason: collision with root package name */
    public CharSequence f7448p0;

    /* renamed from: q0  reason: collision with root package name */
    public boolean f7449q0;

    /* renamed from: r0  reason: collision with root package name */
    public int f7450r0;

    /* renamed from: s0  reason: collision with root package name */
    public SearchableInfo f7451s0;

    /* renamed from: t0  reason: collision with root package name */
    public Bundle f7452t0;

    /* renamed from: u0  reason: collision with root package name */
    public final C2474q0 f7453u0;

    /* renamed from: v0  reason: collision with root package name */
    public final C2474q0 f7454v0;

    /* renamed from: w0  reason: collision with root package name */
    public final WeakHashMap f7455w0;

    public static class SearchAutoComplete extends C2463l {

        /* renamed from: v  reason: collision with root package name */
        public int f7456v = getThreshold();

        /* renamed from: w  reason: collision with root package name */
        public SearchView f7457w;

        /* renamed from: x  reason: collision with root package name */
        public boolean f7458x;

        /* renamed from: y  reason: collision with root package name */
        public final d f7459y = new d(this);

        public SearchAutoComplete(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
        }

        private int getSearchViewTextMinWidthDp() {
            Configuration configuration = getResources().getConfiguration();
            int i6 = configuration.screenWidthDp;
            int i7 = configuration.screenHeightDp;
            if (i6 >= 960 && i7 >= 720 && configuration.orientation == 2) {
                return 256;
            }
            if (i6 >= 600) {
                return 192;
            }
            if (i6 < 640 || i7 < 480) {
                return 160;
            }
            return 192;
        }

        public final void a() {
            if (Build.VERSION.SDK_INT >= 29) {
                c.b(this, 1);
                if (enoughToFilter()) {
                    showDropDown();
                    return;
                }
                return;
            }
            i iVar = SearchView.f7419x0;
            iVar.getClass();
            i.a();
            Method method = iVar.f5360c;
            if (method != null) {
                try {
                    method.invoke(this, new Object[]{Boolean.TRUE});
                } catch (Exception unused) {
                }
            }
        }

        public final boolean enoughToFilter() {
            if (this.f7456v <= 0 || super.enoughToFilter()) {
                return true;
            }
            return false;
        }

        public final InputConnection onCreateInputConnection(EditorInfo editorInfo) {
            InputConnection onCreateInputConnection = super.onCreateInputConnection(editorInfo);
            if (this.f7458x) {
                d dVar = this.f7459y;
                removeCallbacks(dVar);
                post(dVar);
            }
            return onCreateInputConnection;
        }

        public final void onFinishInflate() {
            super.onFinishInflate();
            setMinWidth((int) TypedValue.applyDimension(1, (float) getSearchViewTextMinWidthDp(), getResources().getDisplayMetrics()));
        }

        public final void onFocusChanged(boolean z3, int i6, Rect rect) {
            super.onFocusChanged(z3, i6, rect);
            SearchView searchView = this.f7457w;
            searchView.u(searchView.f7442h0);
            searchView.post(searchView.f7453u0);
            if (searchView.f7420G.hasFocus()) {
                searchView.j();
            }
        }

        public final boolean onKeyPreIme(int i6, KeyEvent keyEvent) {
            if (i6 == 4) {
                if (keyEvent.getAction() == 0 && keyEvent.getRepeatCount() == 0) {
                    KeyEvent.DispatcherState keyDispatcherState = getKeyDispatcherState();
                    if (keyDispatcherState != null) {
                        keyDispatcherState.startTracking(keyEvent, this);
                    }
                    return true;
                } else if (keyEvent.getAction() == 1) {
                    KeyEvent.DispatcherState keyDispatcherState2 = getKeyDispatcherState();
                    if (keyDispatcherState2 != null) {
                        keyDispatcherState2.handleUpEvent(keyEvent);
                    }
                    if (keyEvent.isTracking() && !keyEvent.isCanceled()) {
                        this.f7457w.clearFocus();
                        setImeVisibility(false);
                        return true;
                    }
                }
            }
            return super.onKeyPreIme(i6, keyEvent);
        }

        public final void onWindowFocusChanged(boolean z3) {
            super.onWindowFocusChanged(z3);
            if (z3 && this.f7457w.hasFocus() && getVisibility() == 0) {
                this.f7458x = true;
                Context context = getContext();
                i iVar = SearchView.f7419x0;
                if (context.getResources().getConfiguration().orientation == 2) {
                    a();
                }
            }
        }

        public final void performCompletion() {
        }

        public final void replaceText(CharSequence charSequence) {
        }

        public void setImeVisibility(boolean z3) {
            InputMethodManager inputMethodManager = (InputMethodManager) getContext().getSystemService("input_method");
            d dVar = this.f7459y;
            if (!z3) {
                this.f7458x = false;
                removeCallbacks(dVar);
                inputMethodManager.hideSoftInputFromWindow(getWindowToken(), 0);
            } else if (inputMethodManager.isActive(this)) {
                this.f7458x = false;
                removeCallbacks(dVar);
                inputMethodManager.showSoftInput(this, 0);
            } else {
                this.f7458x = true;
            }
        }

        public void setSearchView(SearchView searchView) {
            this.f7457w = searchView;
        }

        public void setThreshold(int i6) {
            super.setThreshold(i6);
            this.f7456v = i6;
        }
    }

    /* JADX WARNING: type inference failed for: r0v1, types: [java.lang.Object, Q5.i] */
    static {
        i iVar = null;
        if (Build.VERSION.SDK_INT < 29) {
            Class<AutoCompleteTextView> cls = AutoCompleteTextView.class;
            ? obj = new Object();
            obj.f5358a = null;
            obj.f5359b = null;
            obj.f5360c = null;
            i.a();
            try {
                Method declaredMethod = cls.getDeclaredMethod("doBeforeTextChanged", new Class[0]);
                obj.f5358a = declaredMethod;
                declaredMethod.setAccessible(true);
            } catch (NoSuchMethodException unused) {
            }
            try {
                Method declaredMethod2 = cls.getDeclaredMethod("doAfterTextChanged", new Class[0]);
                obj.f5359b = declaredMethod2;
                declaredMethod2.setAccessible(true);
            } catch (NoSuchMethodException unused2) {
            }
            try {
                Method method = cls.getMethod("ensureImeVisible", new Class[]{Boolean.TYPE});
                obj.f5360c = method;
                method.setAccessible(true);
            } catch (NoSuchMethodException unused3) {
            }
            iVar = obj;
        }
        f7419x0 = iVar;
    }

    public SearchView(Context context) {
        this(context, (AttributeSet) null);
    }

    private int getPreferredHeight() {
        return getContext().getResources().getDimensionPixelSize(R.dimen.abc_search_view_preferred_height);
    }

    private int getPreferredWidth() {
        return getContext().getResources().getDimensionPixelSize(R.dimen.abc_search_view_preferred_width);
    }

    private void setQuery(CharSequence charSequence) {
        int i6;
        SearchAutoComplete searchAutoComplete = this.f7420G;
        searchAutoComplete.setText(charSequence);
        if (TextUtils.isEmpty(charSequence)) {
            i6 = 0;
        } else {
            i6 = charSequence.length();
        }
        searchAutoComplete.setSelection(i6);
    }

    public final void clearFocus() {
        this.f7446m0 = true;
        super.clearFocus();
        SearchAutoComplete searchAutoComplete = this.f7420G;
        searchAutoComplete.clearFocus();
        searchAutoComplete.setImeVisibility(false);
        this.f7446m0 = false;
    }

    public int getImeOptions() {
        return this.f7420G.getImeOptions();
    }

    public int getInputType() {
        return this.f7420G.getInputType();
    }

    public int getMaxWidth() {
        return this.n0;
    }

    public CharSequence getQuery() {
        return this.f7420G.getText();
    }

    public CharSequence getQueryHint() {
        CharSequence charSequence = this.k0;
        if (charSequence != null) {
            return charSequence;
        }
        SearchableInfo searchableInfo = this.f7451s0;
        if (searchableInfo == null || searchableInfo.getHintId() == 0) {
            return this.f7438d0;
        }
        return getContext().getText(this.f7451s0.getHintId());
    }

    public int getSuggestionCommitIconResId() {
        return this.f7435a0;
    }

    public int getSuggestionRowLayout() {
        return this.f7434W;
    }

    public c getSuggestionsAdapter() {
        return this.f7443i0;
    }

    public final Intent h(String str, Uri uri, String str2, String str3) {
        Intent intent = new Intent(str);
        intent.addFlags(268435456);
        if (uri != null) {
            intent.setData(uri);
        }
        intent.putExtra("user_query", this.f7448p0);
        if (str3 != null) {
            intent.putExtra("query", str3);
        }
        if (str2 != null) {
            intent.putExtra("intent_extra_data_key", str2);
        }
        Bundle bundle = this.f7452t0;
        if (bundle != null) {
            intent.putExtra("app_data", bundle);
        }
        intent.setComponent(this.f7451s0.getSearchActivity());
        return intent;
    }

    public final Intent i(Intent intent, SearchableInfo searchableInfo) {
        String str;
        String str2;
        String str3;
        int i6;
        ComponentName searchActivity = searchableInfo.getSearchActivity();
        Intent intent2 = new Intent("android.intent.action.SEARCH");
        intent2.setComponent(searchActivity);
        PendingIntent activity = PendingIntent.getActivity(getContext(), 0, intent2, 1107296256);
        Bundle bundle = new Bundle();
        Bundle bundle2 = this.f7452t0;
        if (bundle2 != null) {
            bundle.putParcelable("app_data", bundle2);
        }
        Intent intent3 = new Intent(intent);
        Resources resources = getResources();
        if (searchableInfo.getVoiceLanguageModeId() != 0) {
            str = resources.getString(searchableInfo.getVoiceLanguageModeId());
        } else {
            str = "free_form";
        }
        String str4 = null;
        if (searchableInfo.getVoicePromptTextId() != 0) {
            str2 = resources.getString(searchableInfo.getVoicePromptTextId());
        } else {
            str2 = null;
        }
        if (searchableInfo.getVoiceLanguageId() != 0) {
            str3 = resources.getString(searchableInfo.getVoiceLanguageId());
        } else {
            str3 = null;
        }
        if (searchableInfo.getVoiceMaxResults() != 0) {
            i6 = searchableInfo.getVoiceMaxResults();
        } else {
            i6 = 1;
        }
        intent3.putExtra("android.speech.extra.LANGUAGE_MODEL", str);
        intent3.putExtra("android.speech.extra.PROMPT", str2);
        intent3.putExtra("android.speech.extra.LANGUAGE", str3);
        intent3.putExtra("android.speech.extra.MAX_RESULTS", i6);
        if (searchActivity != null) {
            str4 = searchActivity.flattenToShortString();
        }
        intent3.putExtra("calling_package", str4);
        intent3.putExtra("android.speech.extra.RESULTS_PENDINGINTENT", activity);
        intent3.putExtra("android.speech.extra.RESULTS_PENDINGINTENT_BUNDLE", bundle);
        return intent3;
    }

    public final void j() {
        int i6 = Build.VERSION.SDK_INT;
        SearchAutoComplete searchAutoComplete = this.f7420G;
        if (i6 >= 29) {
            c.a(searchAutoComplete);
            return;
        }
        i iVar = f7419x0;
        iVar.getClass();
        i.a();
        Method method = iVar.f5358a;
        if (method != null) {
            try {
                method.invoke(searchAutoComplete, new Object[0]);
            } catch (Exception unused) {
            }
        }
        iVar.getClass();
        i.a();
        Method method2 = iVar.f5359b;
        if (method2 != null) {
            try {
                method2.invoke(searchAutoComplete, new Object[0]);
            } catch (Exception unused2) {
            }
        }
    }

    public final void k() {
        SearchAutoComplete searchAutoComplete = this.f7420G;
        if (!TextUtils.isEmpty(searchAutoComplete.getText())) {
            searchAutoComplete.setText("");
            searchAutoComplete.requestFocus();
            searchAutoComplete.setImeVisibility(true);
        } else if (this.f7441g0) {
            clearFocus();
            u(true);
        }
    }

    public final void l(int i6) {
        int i7;
        Uri uri;
        String q6;
        Cursor cursor = this.f7443i0.f5370t;
        if (cursor != null && cursor.moveToPosition(i6)) {
            Intent intent = null;
            try {
                int i8 = C2413B0.f20560O;
                String q7 = C2413B0.q(cursor, cursor.getColumnIndex("suggest_intent_action"));
                if (q7 == null) {
                    q7 = this.f7451s0.getSuggestIntentAction();
                }
                if (q7 == null) {
                    q7 = "android.intent.action.SEARCH";
                }
                String q8 = C2413B0.q(cursor, cursor.getColumnIndex("suggest_intent_data"));
                if (q8 == null) {
                    q8 = this.f7451s0.getSuggestIntentData();
                }
                if (!(q8 == null || (q6 = C2413B0.q(cursor, cursor.getColumnIndex("suggest_intent_data_id"))) == null)) {
                    q8 = q8 + "/" + Uri.encode(q6);
                }
                if (q8 == null) {
                    uri = null;
                } else {
                    uri = Uri.parse(q8);
                }
                intent = h(q7, uri, C2413B0.q(cursor, cursor.getColumnIndex("suggest_intent_extra_data")), C2413B0.q(cursor, cursor.getColumnIndex("suggest_intent_query")));
            } catch (RuntimeException e4) {
                try {
                    i7 = cursor.getPosition();
                } catch (RuntimeException unused) {
                    i7 = -1;
                }
                Log.w("SearchView", "Search suggestions cursor at row " + i7 + " returned exception.", e4);
            }
            if (intent != null) {
                try {
                    getContext().startActivity(intent);
                } catch (RuntimeException e6) {
                    Log.e("SearchView", "Failed launch activity: " + intent, e6);
                }
            }
        }
        SearchAutoComplete searchAutoComplete = this.f7420G;
        searchAutoComplete.setImeVisibility(false);
        searchAutoComplete.dismissDropDown();
    }

    public final void m(int i6) {
        Editable text = this.f7420G.getText();
        Cursor cursor = this.f7443i0.f5370t;
        if (cursor != null) {
            if (cursor.moveToPosition(i6)) {
                String f6 = this.f7443i0.f(cursor);
                if (f6 != null) {
                    setQuery(f6);
                } else {
                    setQuery(text);
                }
            } else {
                setQuery(text);
            }
        }
    }

    public final void n(CharSequence charSequence) {
        setQuery(charSequence);
    }

    public final void o() {
        SearchAutoComplete searchAutoComplete = this.f7420G;
        Editable text = searchAutoComplete.getText();
        if (text != null && TextUtils.getTrimmedLength(text) > 0) {
            if (this.f7451s0 != null) {
                getContext().startActivity(h("android.intent.action.SEARCH", (Uri) null, (String) null, text.toString()));
            }
            searchAutoComplete.setImeVisibility(false);
            searchAutoComplete.dismissDropDown();
        }
    }

    public final void onDetachedFromWindow() {
        removeCallbacks(this.f7453u0);
        post(this.f7454v0);
        super.onDetachedFromWindow();
    }

    public final void onLayout(boolean z3, int i6, int i7, int i8, int i9) {
        super.onLayout(z3, i6, i7, i8, i9);
        boolean z6 = z3;
        if (z6) {
            int[] iArr = this.f7431S;
            SearchAutoComplete searchAutoComplete = this.f7420G;
            searchAutoComplete.getLocationInWindow(iArr);
            int[] iArr2 = this.f7432T;
            getLocationInWindow(iArr2);
            int i10 = iArr[1] - iArr2[1];
            int i11 = iArr[0] - iArr2[0];
            Rect rect = this.f7429Q;
            rect.set(i11, i10, searchAutoComplete.getWidth() + i11, searchAutoComplete.getHeight() + i10);
            int i12 = rect.left;
            int i13 = rect.right;
            int i14 = i9 - i7;
            Rect rect2 = this.f7430R;
            rect2.set(i12, 0, i13, i14);
            z0 z0Var = this.f7428P;
            if (z0Var == null) {
                z0 z0Var2 = new z0(rect2, rect, searchAutoComplete);
                this.f7428P = z0Var2;
                setTouchDelegate(z0Var2);
                return;
            }
            z0Var.f20793b.set(rect2);
            Rect rect3 = z0Var.f20795d;
            rect3.set(rect2);
            int i15 = -z0Var.f20796e;
            rect3.inset(i15, i15);
            z0Var.f20794c.set(rect);
        }
    }

    public final void onMeasure(int i6, int i7) {
        int i8;
        if (this.f7442h0) {
            super.onMeasure(i6, i7);
            return;
        }
        int mode = View.MeasureSpec.getMode(i6);
        int size = View.MeasureSpec.getSize(i6);
        if (mode == Integer.MIN_VALUE) {
            int i9 = this.n0;
            size = i9 > 0 ? Math.min(i9, size) : Math.min(getPreferredWidth(), size);
        } else if (mode == 0) {
            size = this.n0;
            if (size <= 0) {
                size = getPreferredWidth();
            }
        } else if (mode == 1073741824 && (i8 = this.n0) > 0) {
            size = Math.min(i8, size);
        }
        int mode2 = View.MeasureSpec.getMode(i7);
        int size2 = View.MeasureSpec.getSize(i7);
        if (mode2 == Integer.MIN_VALUE) {
            size2 = Math.min(getPreferredHeight(), size2);
        } else if (mode2 == 0) {
            size2 = getPreferredHeight();
        }
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(size2, 1073741824));
    }

    public final void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof y0)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        y0 y0Var = (y0) parcelable;
        super.onRestoreInstanceState(y0Var.f5450r);
        u(y0Var.f20790t);
        requestLayout();
    }

    /* JADX WARNING: type inference failed for: r1v0, types: [android.os.Parcelable, n.y0, S.c] */
    public final Parcelable onSaveInstanceState() {
        ? cVar = new S.c(super.onSaveInstanceState());
        cVar.f20790t = this.f7442h0;
        return cVar;
    }

    public final void onWindowFocusChanged(boolean z3) {
        super.onWindowFocusChanged(z3);
        post(this.f7453u0);
    }

    public final void p() {
        int i6;
        int[] iArr;
        boolean isEmpty = TextUtils.isEmpty(this.f7420G.getText());
        if (!isEmpty || (this.f7441g0 && !this.f7449q0)) {
            i6 = 0;
        } else {
            i6 = 8;
        }
        ImageView imageView = this.f7425M;
        imageView.setVisibility(i6);
        Drawable drawable = imageView.getDrawable();
        if (drawable != null) {
            if (!isEmpty) {
                iArr = ViewGroup.ENABLED_STATE_SET;
            } else {
                iArr = ViewGroup.EMPTY_STATE_SET;
            }
            drawable.setState(iArr);
        }
    }

    public final void q() {
        int[] iArr;
        if (this.f7420G.hasFocus()) {
            iArr = ViewGroup.FOCUSED_STATE_SET;
        } else {
            iArr = ViewGroup.EMPTY_STATE_SET;
        }
        Drawable background = this.I.getBackground();
        if (background != null) {
            background.setState(iArr);
        }
        Drawable background2 = this.f7422J.getBackground();
        if (background2 != null) {
            background2.setState(iArr);
        }
        invalidate();
    }

    public final void r() {
        Drawable drawable;
        SpannableStringBuilder queryHint = getQueryHint();
        if (queryHint == null) {
            queryHint = "";
        }
        boolean z3 = this.f7441g0;
        SearchAutoComplete searchAutoComplete = this.f7420G;
        if (z3 && (drawable = this.f7433V) != null) {
            int textSize = (int) (((double) searchAutoComplete.getTextSize()) * 1.25d);
            drawable.setBounds(0, 0, textSize, textSize);
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("   ");
            spannableStringBuilder.setSpan(new ImageSpan(drawable), 1, 2, 33);
            spannableStringBuilder.append(queryHint);
            queryHint = spannableStringBuilder;
        }
        searchAutoComplete.setHint(queryHint);
    }

    public final boolean requestFocus(int i6, Rect rect) {
        if (this.f7446m0 || !isFocusable()) {
            return false;
        }
        if (this.f7442h0) {
            return super.requestFocus(i6, rect);
        }
        boolean requestFocus = this.f7420G.requestFocus(i6, rect);
        if (requestFocus) {
            u(false);
        }
        return requestFocus;
    }

    public final void s() {
        int i6;
        if ((this.f7444j0 || this.f7447o0) && !this.f7442h0 && (this.f7424L.getVisibility() == 0 || this.f7426N.getVisibility() == 0)) {
            i6 = 0;
        } else {
            i6 = 8;
        }
        this.f7422J.setVisibility(i6);
    }

    public void setAppSearchData(Bundle bundle) {
        this.f7452t0 = bundle;
    }

    public void setIconified(boolean z3) {
        if (z3) {
            k();
            return;
        }
        u(false);
        SearchAutoComplete searchAutoComplete = this.f7420G;
        searchAutoComplete.requestFocus();
        searchAutoComplete.setImeVisibility(true);
        View.OnClickListener onClickListener = this.f7440f0;
        if (onClickListener != null) {
            onClickListener.onClick(this);
        }
    }

    public void setIconifiedByDefault(boolean z3) {
        if (this.f7441g0 != z3) {
            this.f7441g0 = z3;
            u(z3);
            r();
        }
    }

    public void setImeOptions(int i6) {
        this.f7420G.setImeOptions(i6);
    }

    public void setInputType(int i6) {
        this.f7420G.setInputType(i6);
    }

    public void setMaxWidth(int i6) {
        this.n0 = i6;
        requestLayout();
    }

    public void setOnQueryTextFocusChangeListener(View.OnFocusChangeListener onFocusChangeListener) {
        this.f7439e0 = onFocusChangeListener;
    }

    public void setOnSearchClickListener(View.OnClickListener onClickListener) {
        this.f7440f0 = onClickListener;
    }

    public void setQueryHint(CharSequence charSequence) {
        this.k0 = charSequence;
        r();
    }

    public void setQueryRefinementEnabled(boolean z3) {
        int i6;
        this.f7445l0 = z3;
        c cVar = this.f7443i0;
        if (cVar instanceof C2413B0) {
            C2413B0 b02 = (C2413B0) cVar;
            if (z3) {
                i6 = 2;
            } else {
                i6 = 1;
            }
            b02.f20566G = i6;
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:30:0x0095, code lost:
        if (getContext().getPackageManager().resolveActivity(r0, 65536) != null) goto L_0x0099;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void setSearchableInfo(android.app.SearchableInfo r7) {
        /*
            r6 = this;
            r6.f7451s0 = r7
            r0 = 0
            r1 = 1
            androidx.appcompat.widget.SearchView$SearchAutoComplete r2 = r6.f7420G
            if (r7 == 0) goto L_0x0065
            int r7 = r7.getSuggestThreshold()
            r2.setThreshold(r7)
            android.app.SearchableInfo r7 = r6.f7451s0
            int r7 = r7.getImeOptions()
            r2.setImeOptions(r7)
            android.app.SearchableInfo r7 = r6.f7451s0
            int r7 = r7.getInputType()
            r3 = r7 & 15
            if (r3 != r1) goto L_0x0031
            r3 = -65537(0xfffffffffffeffff, float:NaN)
            r7 = r7 & r3
            android.app.SearchableInfo r3 = r6.f7451s0
            java.lang.String r3 = r3.getSuggestAuthority()
            if (r3 == 0) goto L_0x0031
            r3 = 589824(0x90000, float:8.2652E-40)
            r7 = r7 | r3
        L_0x0031:
            r2.setInputType(r7)
            R.c r7 = r6.f7443i0
            if (r7 == 0) goto L_0x003b
            r7.e(r0)
        L_0x003b:
            android.app.SearchableInfo r7 = r6.f7451s0
            java.lang.String r7 = r7.getSuggestAuthority()
            if (r7 == 0) goto L_0x0062
            n.B0 r7 = new n.B0
            android.content.Context r3 = r6.getContext()
            android.app.SearchableInfo r4 = r6.f7451s0
            java.util.WeakHashMap r5 = r6.f7455w0
            r7.<init>(r3, r6, r4, r5)
            r6.f7443i0 = r7
            r2.setAdapter(r7)
            R.c r7 = r6.f7443i0
            n.B0 r7 = (n.C2413B0) r7
            boolean r3 = r6.f7445l0
            if (r3 == 0) goto L_0x005f
            r3 = 2
            goto L_0x0060
        L_0x005f:
            r3 = r1
        L_0x0060:
            r7.f20566G = r3
        L_0x0062:
            r6.r()
        L_0x0065:
            android.app.SearchableInfo r7 = r6.f7451s0
            r3 = 0
            if (r7 == 0) goto L_0x0098
            boolean r7 = r7.getVoiceSearchEnabled()
            if (r7 == 0) goto L_0x0098
            android.app.SearchableInfo r7 = r6.f7451s0
            boolean r7 = r7.getVoiceSearchLaunchWebSearch()
            if (r7 == 0) goto L_0x007b
            android.content.Intent r0 = r6.f7436b0
            goto L_0x0085
        L_0x007b:
            android.app.SearchableInfo r7 = r6.f7451s0
            boolean r7 = r7.getVoiceSearchLaunchRecognizer()
            if (r7 == 0) goto L_0x0085
            android.content.Intent r0 = r6.f7437c0
        L_0x0085:
            if (r0 == 0) goto L_0x0098
            android.content.Context r7 = r6.getContext()
            android.content.pm.PackageManager r7 = r7.getPackageManager()
            r4 = 65536(0x10000, float:9.18355E-41)
            android.content.pm.ResolveInfo r7 = r7.resolveActivity(r0, r4)
            if (r7 == 0) goto L_0x0098
            goto L_0x0099
        L_0x0098:
            r1 = r3
        L_0x0099:
            r6.f7447o0 = r1
            if (r1 == 0) goto L_0x00a2
            java.lang.String r7 = "nm"
            r2.setPrivateImeOptions(r7)
        L_0x00a2:
            boolean r7 = r6.f7442h0
            r6.u(r7)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.widget.SearchView.setSearchableInfo(android.app.SearchableInfo):void");
    }

    public void setSubmitButtonEnabled(boolean z3) {
        this.f7444j0 = z3;
        u(this.f7442h0);
    }

    public void setSuggestionsAdapter(c cVar) {
        this.f7443i0 = cVar;
        this.f7420G.setAdapter(cVar);
    }

    public final void t(boolean z3) {
        int i6;
        boolean z6 = this.f7444j0;
        if (!z6 || ((!z6 && !this.f7447o0) || this.f7442h0 || !hasFocus() || (!z3 && this.f7447o0))) {
            i6 = 8;
        } else {
            i6 = 0;
        }
        this.f7424L.setVisibility(i6);
    }

    public final void u(boolean z3) {
        int i6;
        int i7;
        int i8;
        this.f7442h0 = z3;
        int i9 = 8;
        if (z3) {
            i6 = 0;
        } else {
            i6 = 8;
        }
        boolean isEmpty = TextUtils.isEmpty(this.f7420G.getText());
        this.f7423K.setVisibility(i6);
        t(!isEmpty);
        if (z3) {
            i7 = 8;
        } else {
            i7 = 0;
        }
        this.f7421H.setVisibility(i7);
        ImageView imageView = this.U;
        if (imageView.getDrawable() == null || this.f7441g0) {
            i8 = 8;
        } else {
            i8 = 0;
        }
        imageView.setVisibility(i8);
        p();
        if (this.f7447o0 && !this.f7442h0 && isEmpty) {
            this.f7424L.setVisibility(8);
            i9 = 0;
        }
        this.f7426N.setVisibility(i9);
        s();
    }

    public SearchView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.searchViewStyle);
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public SearchView(Context context, AttributeSet attributeSet, int i6) {
        super(context, attributeSet, i6);
        Context context2 = context;
        this.f7429Q = new Rect();
        this.f7430R = new Rect();
        this.f7431S = new int[2];
        this.f7432T = new int[2];
        this.f7453u0 = new C2474q0(this, 0);
        this.f7454v0 = new C2474q0(this, 1);
        this.f7455w0 = new WeakHashMap();
        a aVar = new a(this);
        b bVar = new b(this);
        C2480t0 t0Var = new C2480t0(this);
        u0 u0Var = new u0(this);
        C2439Y y2 = new C2439Y(1, this);
        C2472p0 p0Var = new C2472p0(this);
        int[] iArr = a.f19794q;
        AttributeSet attributeSet2 = attributeSet;
        int i7 = i6;
        TypedArray obtainStyledAttributes = context2.obtainStyledAttributes(attributeSet2, iArr, i7, 0);
        V v6 = new V(context2, obtainStyledAttributes);
        H.d(this, context2, iArr, attributeSet2, obtainStyledAttributes, i7);
        LayoutInflater.from(context).inflate(obtainStyledAttributes.getResourceId(9, R.layout.abc_search_view), this, true);
        SearchAutoComplete searchAutoComplete = (SearchAutoComplete) findViewById(R.id.search_src_text);
        this.f7420G = searchAutoComplete;
        searchAutoComplete.setSearchView(this);
        this.f7421H = findViewById(R.id.search_edit_frame);
        View findViewById = findViewById(R.id.search_plate);
        this.I = findViewById;
        View findViewById2 = findViewById(R.id.submit_area);
        this.f7422J = findViewById2;
        ImageView imageView = (ImageView) findViewById(R.id.search_button);
        this.f7423K = imageView;
        ImageView imageView2 = (ImageView) findViewById(R.id.search_go_btn);
        this.f7424L = imageView2;
        ImageView imageView3 = (ImageView) findViewById(R.id.search_close_btn);
        this.f7425M = imageView3;
        ImageView imageView4 = (ImageView) findViewById(R.id.search_voice_btn);
        this.f7426N = imageView4;
        b bVar2 = bVar;
        ImageView imageView5 = (ImageView) findViewById(R.id.search_mag_icon);
        this.U = imageView5;
        findViewById.setBackground(v6.p(10));
        findViewById2.setBackground(v6.p(14));
        imageView.setImageDrawable(v6.p(13));
        imageView2.setImageDrawable(v6.p(7));
        imageView3.setImageDrawable(v6.p(4));
        imageView4.setImageDrawable(v6.p(16));
        imageView5.setImageDrawable(v6.p(13));
        this.f7433V = v6.p(12);
        C2502a.q(imageView, getResources().getString(R.string.abc_searchview_description_search));
        this.f7434W = obtainStyledAttributes.getResourceId(15, R.layout.abc_search_dropdown_item_icons_2line);
        this.f7435a0 = obtainStyledAttributes.getResourceId(5, 0);
        imageView.setOnClickListener(aVar);
        imageView3.setOnClickListener(aVar);
        imageView2.setOnClickListener(aVar);
        imageView4.setOnClickListener(aVar);
        searchAutoComplete.setOnClickListener(aVar);
        searchAutoComplete.addTextChangedListener(p0Var);
        searchAutoComplete.setOnEditorActionListener(t0Var);
        searchAutoComplete.setOnItemClickListener(u0Var);
        searchAutoComplete.setOnItemSelectedListener(y2);
        searchAutoComplete.setOnKeyListener(bVar2);
        searchAutoComplete.setOnFocusChangeListener(new C2476r0(this));
        setIconifiedByDefault(obtainStyledAttributes.getBoolean(8, true));
        int dimensionPixelSize = obtainStyledAttributes.getDimensionPixelSize(1, -1);
        if (dimensionPixelSize != -1) {
            setMaxWidth(dimensionPixelSize);
        }
        this.f7438d0 = obtainStyledAttributes.getText(6);
        this.k0 = obtainStyledAttributes.getText(11);
        int i8 = obtainStyledAttributes.getInt(3, -1);
        if (i8 != -1) {
            setImeOptions(i8);
        }
        int i9 = obtainStyledAttributes.getInt(2, -1);
        if (i9 != -1) {
            setInputType(i9);
        }
        setFocusable(obtainStyledAttributes.getBoolean(0, true));
        v6.z();
        Intent intent = new Intent("android.speech.action.WEB_SEARCH");
        this.f7436b0 = intent;
        intent.addFlags(268435456);
        intent.putExtra("android.speech.extra.LANGUAGE_MODEL", "web_search");
        Intent intent2 = new Intent("android.speech.action.RECOGNIZE_SPEECH");
        this.f7437c0 = intent2;
        intent2.addFlags(268435456);
        View findViewById3 = findViewById(searchAutoComplete.getDropDownAnchor());
        this.f7427O = findViewById3;
        if (findViewById3 != null) {
            findViewById3.addOnLayoutChangeListener(new C2478s0(this));
        }
        u(this.f7441g0);
        r();
    }

    public void setOnCloseListener(v0 v0Var) {
    }

    public void setOnQueryTextListener(w0 w0Var) {
    }

    public void setOnSuggestionListener(x0 x0Var) {
    }
}
