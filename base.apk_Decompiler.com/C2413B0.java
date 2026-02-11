package n;

import R.a;
import R.b;
import R.c;
import android.app.SearchableInfo;
import android.content.Context;
import android.content.pm.PackageManager;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.database.Cursor;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.appcompat.widget.SearchView;
import com.stoopidideas.attendex.R;
import java.io.FileNotFoundException;
import java.util.List;
import java.util.WeakHashMap;

/* renamed from: n.B0  reason: case insensitive filesystem */
public final class C2413B0 extends c implements View.OnClickListener {

    /* renamed from: O  reason: collision with root package name */
    public static final /* synthetic */ int f20560O = 0;

    /* renamed from: A  reason: collision with root package name */
    public final LayoutInflater f20561A;

    /* renamed from: B  reason: collision with root package name */
    public final SearchView f20562B;

    /* renamed from: C  reason: collision with root package name */
    public final SearchableInfo f20563C;

    /* renamed from: D  reason: collision with root package name */
    public final Context f20564D;
    public final WeakHashMap E;

    /* renamed from: F  reason: collision with root package name */
    public final int f20565F;

    /* renamed from: G  reason: collision with root package name */
    public int f20566G = 1;

    /* renamed from: H  reason: collision with root package name */
    public ColorStateList f20567H;
    public int I = -1;

    /* renamed from: J  reason: collision with root package name */
    public int f20568J = -1;

    /* renamed from: K  reason: collision with root package name */
    public int f20569K = -1;

    /* renamed from: L  reason: collision with root package name */
    public int f20570L = -1;

    /* renamed from: M  reason: collision with root package name */
    public int f20571M = -1;

    /* renamed from: N  reason: collision with root package name */
    public int f20572N = -1;

    /* renamed from: y  reason: collision with root package name */
    public final int f20573y;

    /* renamed from: z  reason: collision with root package name */
    public final int f20574z;

    public C2413B0(Context context, SearchView searchView, SearchableInfo searchableInfo, WeakHashMap weakHashMap) {
        int suggestionRowLayout = searchView.getSuggestionRowLayout();
        this.f5369s = true;
        this.f5370t = null;
        this.f5368r = false;
        this.f5371u = -1;
        this.f5372v = new a(this);
        this.f5373w = new b(0, this);
        this.f20574z = suggestionRowLayout;
        this.f20573y = suggestionRowLayout;
        this.f20561A = (LayoutInflater) context.getSystemService("layout_inflater");
        this.f20562B = searchView;
        this.f20563C = searchableInfo;
        this.f20565F = searchView.getSuggestionCommitIconResId();
        this.f20564D = context;
        this.E = weakHashMap;
    }

    public static String q(Cursor cursor, int i6) {
        if (i6 == -1) {
            return null;
        }
        try {
            return cursor.getString(i6);
        } catch (Exception e4) {
            Log.e("SuggestionsAdapter", "unexpected error retrieving valid column from cursor, did the remote process die?", e4);
            return null;
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r13v1, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r13v4, resolved type: android.text.SpannableString} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r13v8, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r13v9, resolved type: java.lang.String} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Removed duplicated region for block: B:55:0x012f  */
    /* JADX WARNING: Removed duplicated region for block: B:56:0x0131  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void b(android.view.View r21, android.database.Cursor r22) {
        /*
            r20 = this;
            r1 = r20
            r2 = r22
            java.lang.Object r0 = r21.getTag()
            r3 = r0
            n.A0 r3 = (n.C2411A0) r3
            int r0 = r1.f20572N
            r4 = 0
            r5 = -1
            if (r0 == r5) goto L_0x0017
            int r0 = r2.getInt(r0)
            r6 = r0
            goto L_0x0018
        L_0x0017:
            r6 = r4
        L_0x0018:
            android.widget.TextView r7 = r3.f20555a
            r8 = 8
            if (r7 == 0) goto L_0x0034
            int r0 = r1.I
            java.lang.String r0 = q(r2, r0)
            r7.setText(r0)
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            if (r0 == 0) goto L_0x0031
            r7.setVisibility(r8)
            goto L_0x0034
        L_0x0031:
            r7.setVisibility(r4)
        L_0x0034:
            r9 = 1
            r10 = 2
            android.content.Context r11 = r1.f20564D
            android.widget.TextView r0 = r3.f20556b
            if (r0 == 0) goto L_0x00af
            int r12 = r1.f20569K
            java.lang.String r12 = q(r2, r12)
            if (r12 == 0) goto L_0x0082
            android.content.res.ColorStateList r13 = r1.f20567H
            if (r13 != 0) goto L_0x0063
            android.util.TypedValue r13 = new android.util.TypedValue
            r13.<init>()
            android.content.res.Resources$Theme r14 = r11.getTheme()
            r15 = 2130903629(0x7f03024d, float:1.7414081E38)
            r14.resolveAttribute(r15, r13, r9)
            android.content.res.Resources r14 = r11.getResources()
            int r13 = r13.resourceId
            android.content.res.ColorStateList r13 = r14.getColorStateList(r13)
            r1.f20567H = r13
        L_0x0063:
            android.text.SpannableString r13 = new android.text.SpannableString
            r13.<init>(r12)
            android.text.style.TextAppearanceSpan r14 = new android.text.style.TextAppearanceSpan
            android.content.res.ColorStateList r15 = r1.f20567H
            r18 = r15
            r15 = 0
            r19 = 0
            r16 = 0
            r17 = 0
            r14.<init>(r15, r16, r17, r18, r19)
            int r12 = r12.length()
            r15 = 33
            r13.setSpan(r14, r4, r12, r15)
            goto L_0x0088
        L_0x0082:
            int r12 = r1.f20568J
            java.lang.String r13 = q(r2, r12)
        L_0x0088:
            boolean r12 = android.text.TextUtils.isEmpty(r13)
            if (r12 == 0) goto L_0x0097
            if (r7 == 0) goto L_0x009f
            r7.setSingleLine(r4)
            r7.setMaxLines(r10)
            goto L_0x009f
        L_0x0097:
            if (r7 == 0) goto L_0x009f
            r7.setSingleLine(r9)
            r7.setMaxLines(r9)
        L_0x009f:
            r0.setText(r13)
            boolean r12 = android.text.TextUtils.isEmpty(r13)
            if (r12 == 0) goto L_0x00ac
            r0.setVisibility(r8)
            goto L_0x00af
        L_0x00ac:
            r0.setVisibility(r4)
        L_0x00af:
            android.widget.ImageView r13 = r3.f20557c
            if (r13 == 0) goto L_0x0157
            int r0 = r1.f20570L
            if (r0 != r5) goto L_0x00ba
            r0 = 0
            goto L_0x0143
        L_0x00ba:
            java.lang.String r0 = r2.getString(r0)
            android.graphics.drawable.Drawable r0 = r1.o(r0)
            if (r0 == 0) goto L_0x00c6
            goto L_0x0143
        L_0x00c6:
            android.app.SearchableInfo r0 = r1.f20563C
            android.content.ComponentName r0 = r0.getSearchActivity()
            java.lang.String r14 = r0.flattenToShortString()
            java.util.WeakHashMap r15 = r1.E
            boolean r16 = r15.containsKey(r14)
            if (r16 == 0) goto L_0x00eb
            java.lang.Object r0 = r15.get(r14)
            android.graphics.drawable.Drawable$ConstantState r0 = (android.graphics.drawable.Drawable.ConstantState) r0
            if (r0 != 0) goto L_0x00e2
            r0 = 0
            goto L_0x0138
        L_0x00e2:
            android.content.res.Resources r14 = r11.getResources()
            android.graphics.drawable.Drawable r0 = r0.newDrawable(r14)
            goto L_0x0138
        L_0x00eb:
            java.lang.String r12 = "SuggestionsAdapter"
            android.content.pm.PackageManager r10 = r11.getPackageManager()
            r8 = 128(0x80, float:1.794E-43)
            android.content.pm.ActivityInfo r8 = r10.getActivityInfo(r0, r8)     // Catch:{ NameNotFoundException -> 0x0124 }
            int r5 = r8.getIconResource()
            if (r5 != 0) goto L_0x00ff
        L_0x00fd:
            r0 = 0
            goto L_0x012d
        L_0x00ff:
            java.lang.String r9 = r0.getPackageName()
            android.content.pm.ApplicationInfo r8 = r8.applicationInfo
            android.graphics.drawable.Drawable r8 = r10.getDrawable(r9, r5, r8)
            if (r8 != 0) goto L_0x0122
            java.lang.String r8 = "Invalid icon resource "
            java.lang.String r9 = " for "
            java.lang.StringBuilder r5 = n.C2477s.i(r5, r8, r9)
            java.lang.String r0 = r0.flattenToShortString()
            r5.append(r0)
            java.lang.String r0 = r5.toString()
            android.util.Log.w(r12, r0)
            goto L_0x00fd
        L_0x0122:
            r0 = r8
            goto L_0x012d
        L_0x0124:
            r0 = move-exception
            java.lang.String r0 = r0.toString()
            android.util.Log.w(r12, r0)
            goto L_0x00fd
        L_0x012d:
            if (r0 != 0) goto L_0x0131
            r5 = 0
            goto L_0x0135
        L_0x0131:
            android.graphics.drawable.Drawable$ConstantState r5 = r0.getConstantState()
        L_0x0135:
            r15.put(r14, r5)
        L_0x0138:
            if (r0 == 0) goto L_0x013b
            goto L_0x0143
        L_0x013b:
            android.content.pm.PackageManager r0 = r11.getPackageManager()
            android.graphics.drawable.Drawable r0 = r0.getDefaultActivityIcon()
        L_0x0143:
            r13.setImageDrawable(r0)
            if (r0 != 0) goto L_0x014d
            r0 = 4
            r13.setVisibility(r0)
            goto L_0x0157
        L_0x014d:
            r13.setVisibility(r4)
            r0.setVisible(r4, r4)
            r5 = 1
            r0.setVisible(r5, r4)
        L_0x0157:
            android.widget.ImageView r0 = r3.f20558d
            if (r0 == 0) goto L_0x0180
            int r5 = r1.f20571M
            r8 = -1
            if (r5 != r8) goto L_0x0162
            r12 = 0
            goto L_0x016a
        L_0x0162:
            java.lang.String r2 = r2.getString(r5)
            android.graphics.drawable.Drawable r12 = r1.o(r2)
        L_0x016a:
            r0.setImageDrawable(r12)
            if (r12 != 0) goto L_0x0175
            r2 = 8
            r0.setVisibility(r2)
            goto L_0x0180
        L_0x0175:
            r0.setVisibility(r4)
            r12.setVisible(r4, r4)
            r5 = 1
            r12.setVisible(r5, r4)
            goto L_0x0181
        L_0x0180:
            r5 = 1
        L_0x0181:
            int r0 = r1.f20566G
            android.widget.ImageView r2 = r3.f20559e
            r3 = 2
            if (r0 == r3) goto L_0x0195
            if (r0 != r5) goto L_0x018f
            r0 = r6 & 1
            if (r0 == 0) goto L_0x018f
            goto L_0x0195
        L_0x018f:
            r3 = 8
            r2.setVisibility(r3)
            goto L_0x01a2
        L_0x0195:
            r2.setVisibility(r4)
            java.lang.CharSequence r0 = r7.getText()
            r2.setTag(r0)
            r2.setOnClickListener(r1)
        L_0x01a2:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: n.C2413B0.b(android.view.View, android.database.Cursor):void");
    }

    public final void e(Cursor cursor) {
        try {
            super.e(cursor);
            if (cursor != null) {
                this.I = cursor.getColumnIndex("suggest_text_1");
                this.f20568J = cursor.getColumnIndex("suggest_text_2");
                this.f20569K = cursor.getColumnIndex("suggest_text_2_url");
                this.f20570L = cursor.getColumnIndex("suggest_icon_1");
                this.f20571M = cursor.getColumnIndex("suggest_icon_2");
                this.f20572N = cursor.getColumnIndex("suggest_flags");
            }
        } catch (Exception e4) {
            Log.e("SuggestionsAdapter", "error changing cursor and caching columns", e4);
        }
    }

    public final String f(Cursor cursor) {
        String q6;
        String q7;
        if (cursor == null) {
            return null;
        }
        String q8 = q(cursor, cursor.getColumnIndex("suggest_intent_query"));
        if (q8 != null) {
            return q8;
        }
        SearchableInfo searchableInfo = this.f20563C;
        if (searchableInfo.shouldRewriteQueryFromData() && (q7 = q(cursor, cursor.getColumnIndex("suggest_intent_data"))) != null) {
            return q7;
        }
        if (!searchableInfo.shouldRewriteQueryFromText() || (q6 = q(cursor, cursor.getColumnIndex("suggest_text_1"))) == null) {
            return null;
        }
        return q6;
    }

    public final View getDropDownView(int i6, View view, ViewGroup viewGroup) {
        try {
            return super.getDropDownView(i6, view, viewGroup);
        } catch (RuntimeException e4) {
            Log.w("SuggestionsAdapter", "Search suggestions cursor threw exception.", e4);
            View inflate = this.f20561A.inflate(this.f20574z, viewGroup, false);
            if (inflate != null) {
                ((C2411A0) inflate.getTag()).f20555a.setText(e4.toString());
            }
            return inflate;
        }
    }

    public final View getView(int i6, View view, ViewGroup viewGroup) {
        try {
            return super.getView(i6, view, viewGroup);
        } catch (RuntimeException e4) {
            Log.w("SuggestionsAdapter", "Search suggestions cursor threw exception.", e4);
            View h6 = h(viewGroup);
            ((C2411A0) h6.getTag()).f20555a.setText(e4.toString());
            return h6;
        }
    }

    public final View h(ViewGroup viewGroup) {
        View inflate = this.f20561A.inflate(this.f20573y, viewGroup, false);
        inflate.setTag(new C2411A0(inflate));
        ((ImageView) inflate.findViewById(R.id.edit_query)).setImageResource(this.f20565F);
        return inflate;
    }

    public final boolean hasStableIds() {
        return false;
    }

    public final Drawable j(Uri uri) {
        int i6;
        String authority = uri.getAuthority();
        if (!TextUtils.isEmpty(authority)) {
            try {
                Resources resourcesForApplication = this.f20564D.getPackageManager().getResourcesForApplication(authority);
                List<String> pathSegments = uri.getPathSegments();
                if (pathSegments != null) {
                    int size = pathSegments.size();
                    if (size == 1) {
                        try {
                            i6 = Integer.parseInt(pathSegments.get(0));
                        } catch (NumberFormatException unused) {
                            throw new FileNotFoundException("Single path segment is not a resource ID: " + uri);
                        }
                    } else if (size == 2) {
                        i6 = resourcesForApplication.getIdentifier(pathSegments.get(1), pathSegments.get(0), authority);
                    } else {
                        throw new FileNotFoundException("More than two path segments: " + uri);
                    }
                    if (i6 != 0) {
                        return resourcesForApplication.getDrawable(i6);
                    }
                    throw new FileNotFoundException("No resource found for: " + uri);
                }
                throw new FileNotFoundException("No path: " + uri);
            } catch (PackageManager.NameNotFoundException unused2) {
                throw new FileNotFoundException("No package found for authority: " + uri);
            }
        } else {
            throw new FileNotFoundException("No authority: " + uri);
        }
    }

    public final void notifyDataSetChanged() {
        Bundle bundle;
        super.notifyDataSetChanged();
        Cursor cursor = this.f5370t;
        if (cursor != null) {
            bundle = cursor.getExtras();
        } else {
            bundle = null;
        }
        if (bundle != null) {
            bundle.getBoolean("in_progress");
        }
    }

    public final void notifyDataSetInvalidated() {
        Bundle bundle;
        super.notifyDataSetInvalidated();
        Cursor cursor = this.f5370t;
        if (cursor != null) {
            bundle = cursor.getExtras();
        } else {
            bundle = null;
        }
        if (bundle != null) {
            bundle.getBoolean("in_progress");
        }
    }

    /* JADX WARNING: Can't wrap try/catch for region: R(3:34|35|36) */
    /* JADX WARNING: Code restructure failed: missing block: B:36:0x00a0, code lost:
        throw new java.io.FileNotFoundException("Resource does not exist: " + r3);
     */
    /* JADX WARNING: Missing exception handler attribute for start block: B:34:0x008f */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final android.graphics.drawable.Drawable o(java.lang.String r11) {
        /*
            r10 = this;
            java.util.WeakHashMap r0 = r10.E
            java.lang.String r1 = "SuggestionsAdapter"
            android.content.Context r2 = r10.f20564D
            java.lang.String r3 = "android.resource://"
            r4 = 0
            if (r11 == 0) goto L_0x0113
            boolean r5 = r11.isEmpty()
            if (r5 != 0) goto L_0x0113
            java.lang.String r5 = "0"
            boolean r5 = r5.equals(r11)
            if (r5 == 0) goto L_0x001b
            goto L_0x0113
        L_0x001b:
            int r5 = java.lang.Integer.parseInt(r11)     // Catch:{ NumberFormatException -> 0x0060, NotFoundException -> 0x0056 }
            java.lang.StringBuilder r6 = new java.lang.StringBuilder     // Catch:{ NumberFormatException -> 0x0060, NotFoundException -> 0x0056 }
            r6.<init>(r3)     // Catch:{ NumberFormatException -> 0x0060, NotFoundException -> 0x0056 }
            java.lang.String r3 = r2.getPackageName()     // Catch:{ NumberFormatException -> 0x0060, NotFoundException -> 0x0056 }
            r6.append(r3)     // Catch:{ NumberFormatException -> 0x0060, NotFoundException -> 0x0056 }
            java.lang.String r3 = "/"
            r6.append(r3)     // Catch:{ NumberFormatException -> 0x0060, NotFoundException -> 0x0056 }
            r6.append(r5)     // Catch:{ NumberFormatException -> 0x0060, NotFoundException -> 0x0056 }
            java.lang.String r3 = r6.toString()     // Catch:{ NumberFormatException -> 0x0060, NotFoundException -> 0x0056 }
            java.lang.Object r6 = r0.get(r3)     // Catch:{ NumberFormatException -> 0x0060, NotFoundException -> 0x0056 }
            android.graphics.drawable.Drawable$ConstantState r6 = (android.graphics.drawable.Drawable.ConstantState) r6     // Catch:{ NumberFormatException -> 0x0060, NotFoundException -> 0x0056 }
            if (r6 != 0) goto L_0x0041
            r6 = r4
            goto L_0x0045
        L_0x0041:
            android.graphics.drawable.Drawable r6 = r6.newDrawable()     // Catch:{ NumberFormatException -> 0x0060, NotFoundException -> 0x0056 }
        L_0x0045:
            if (r6 == 0) goto L_0x0048
            return r6
        L_0x0048:
            android.graphics.drawable.Drawable r5 = r2.getDrawable(r5)     // Catch:{ NumberFormatException -> 0x0060, NotFoundException -> 0x0056 }
            if (r5 == 0) goto L_0x0055
            android.graphics.drawable.Drawable$ConstantState r6 = r5.getConstantState()     // Catch:{ NumberFormatException -> 0x0060, NotFoundException -> 0x0056 }
            r0.put(r3, r6)     // Catch:{ NumberFormatException -> 0x0060, NotFoundException -> 0x0056 }
        L_0x0055:
            return r5
        L_0x0056:
            java.lang.String r0 = "Icon resource not found: "
            java.lang.String r11 = r0.concat(r11)
            android.util.Log.w(r1, r11)
            return r4
        L_0x0060:
            java.lang.Object r3 = r0.get(r11)
            android.graphics.drawable.Drawable$ConstantState r3 = (android.graphics.drawable.Drawable.ConstantState) r3
            if (r3 != 0) goto L_0x006a
            r3 = r4
            goto L_0x006e
        L_0x006a:
            android.graphics.drawable.Drawable r3 = r3.newDrawable()
        L_0x006e:
            if (r3 == 0) goto L_0x0071
            return r3
        L_0x0071:
            android.net.Uri r3 = android.net.Uri.parse(r11)
            java.lang.String r5 = "Error closing icon stream for "
            java.lang.String r6 = "Failed to open "
            java.lang.String r7 = "Resource does not exist: "
            java.lang.String r8 = r3.getScheme()     // Catch:{ FileNotFoundException -> 0x008d }
            java.lang.String r9 = "android.resource"
            boolean r8 = r9.equals(r8)     // Catch:{ FileNotFoundException -> 0x008d }
            if (r8 == 0) goto L_0x00a1
            android.graphics.drawable.Drawable r4 = r10.j(r3)     // Catch:{ NotFoundException -> 0x008f }
            goto L_0x010a
        L_0x008d:
            r2 = move-exception
            goto L_0x00ed
        L_0x008f:
            java.io.FileNotFoundException r2 = new java.io.FileNotFoundException     // Catch:{ FileNotFoundException -> 0x008d }
            java.lang.StringBuilder r5 = new java.lang.StringBuilder     // Catch:{ FileNotFoundException -> 0x008d }
            r5.<init>(r7)     // Catch:{ FileNotFoundException -> 0x008d }
            r5.append(r3)     // Catch:{ FileNotFoundException -> 0x008d }
            java.lang.String r5 = r5.toString()     // Catch:{ FileNotFoundException -> 0x008d }
            r2.<init>(r5)     // Catch:{ FileNotFoundException -> 0x008d }
            throw r2     // Catch:{ FileNotFoundException -> 0x008d }
        L_0x00a1:
            android.content.ContentResolver r2 = r2.getContentResolver()     // Catch:{ FileNotFoundException -> 0x008d }
            java.io.InputStream r2 = r2.openInputStream(r3)     // Catch:{ FileNotFoundException -> 0x008d }
            if (r2 == 0) goto L_0x00db
            android.graphics.drawable.Drawable r6 = android.graphics.drawable.Drawable.createFromStream(r2, r4)     // Catch:{ all -> 0x00c5 }
            r2.close()     // Catch:{ IOException -> 0x00b4 }
        L_0x00b2:
            r4 = r6
            goto L_0x010a
        L_0x00b4:
            r2 = move-exception
            java.lang.StringBuilder r7 = new java.lang.StringBuilder     // Catch:{ FileNotFoundException -> 0x008d }
            r7.<init>(r5)     // Catch:{ FileNotFoundException -> 0x008d }
            r7.append(r3)     // Catch:{ FileNotFoundException -> 0x008d }
            java.lang.String r5 = r7.toString()     // Catch:{ FileNotFoundException -> 0x008d }
            android.util.Log.e(r1, r5, r2)     // Catch:{ FileNotFoundException -> 0x008d }
            goto L_0x00b2
        L_0x00c5:
            r6 = move-exception
            r2.close()     // Catch:{ IOException -> 0x00ca }
            goto L_0x00da
        L_0x00ca:
            r2 = move-exception
            java.lang.StringBuilder r7 = new java.lang.StringBuilder     // Catch:{ FileNotFoundException -> 0x008d }
            r7.<init>(r5)     // Catch:{ FileNotFoundException -> 0x008d }
            r7.append(r3)     // Catch:{ FileNotFoundException -> 0x008d }
            java.lang.String r5 = r7.toString()     // Catch:{ FileNotFoundException -> 0x008d }
            android.util.Log.e(r1, r5, r2)     // Catch:{ FileNotFoundException -> 0x008d }
        L_0x00da:
            throw r6     // Catch:{ FileNotFoundException -> 0x008d }
        L_0x00db:
            java.io.FileNotFoundException r2 = new java.io.FileNotFoundException     // Catch:{ FileNotFoundException -> 0x008d }
            java.lang.StringBuilder r5 = new java.lang.StringBuilder     // Catch:{ FileNotFoundException -> 0x008d }
            r5.<init>(r6)     // Catch:{ FileNotFoundException -> 0x008d }
            r5.append(r3)     // Catch:{ FileNotFoundException -> 0x008d }
            java.lang.String r5 = r5.toString()     // Catch:{ FileNotFoundException -> 0x008d }
            r2.<init>(r5)     // Catch:{ FileNotFoundException -> 0x008d }
            throw r2     // Catch:{ FileNotFoundException -> 0x008d }
        L_0x00ed:
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            java.lang.String r6 = "Icon not found: "
            r5.<init>(r6)
            r5.append(r3)
            java.lang.String r3 = ", "
            r5.append(r3)
            java.lang.String r2 = r2.getMessage()
            r5.append(r2)
            java.lang.String r2 = r5.toString()
            android.util.Log.w(r1, r2)
        L_0x010a:
            if (r4 == 0) goto L_0x0113
            android.graphics.drawable.Drawable$ConstantState r1 = r4.getConstantState()
            r0.put(r11, r1)
        L_0x0113:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: n.C2413B0.o(java.lang.String):android.graphics.drawable.Drawable");
    }

    public final void onClick(View view) {
        Object tag = view.getTag();
        if (tag instanceof CharSequence) {
            this.f20562B.n((CharSequence) tag);
        }
    }

    public final Cursor p(SearchableInfo searchableInfo, String str) {
        String suggestAuthority;
        String[] strArr = null;
        if (searchableInfo == null || (suggestAuthority = searchableInfo.getSuggestAuthority()) == null) {
            return null;
        }
        Uri.Builder fragment = new Uri.Builder().scheme("content").authority(suggestAuthority).query("").fragment("");
        String suggestPath = searchableInfo.getSuggestPath();
        if (suggestPath != null) {
            fragment.appendEncodedPath(suggestPath);
        }
        fragment.appendPath("search_suggest_query");
        String suggestSelection = searchableInfo.getSuggestSelection();
        if (suggestSelection != null) {
            strArr = new String[]{str};
        } else {
            fragment.appendPath(str);
        }
        String[] strArr2 = strArr;
        fragment.appendQueryParameter("limit", String.valueOf(50));
        return this.f20564D.getContentResolver().query(fragment.build(), (String[]) null, suggestSelection, strArr2, (String) null);
    }
}
