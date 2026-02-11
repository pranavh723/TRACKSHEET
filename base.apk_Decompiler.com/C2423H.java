package n;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.RectF;
import android.os.Build;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.method.TransformationMethod;
import android.util.Log;
import android.util.TypedValue;
import android.widget.TextView;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.concurrent.ConcurrentHashMap;

/* renamed from: n.H  reason: case insensitive filesystem */
public final class C2423H {

    /* renamed from: l  reason: collision with root package name */
    public static final RectF f20585l = new RectF();

    /* renamed from: m  reason: collision with root package name */
    public static final ConcurrentHashMap f20586m = new ConcurrentHashMap();

    /* renamed from: a  reason: collision with root package name */
    public int f20587a = 0;

    /* renamed from: b  reason: collision with root package name */
    public boolean f20588b = false;

    /* renamed from: c  reason: collision with root package name */
    public float f20589c = -1.0f;

    /* renamed from: d  reason: collision with root package name */
    public float f20590d = -1.0f;

    /* renamed from: e  reason: collision with root package name */
    public float f20591e = -1.0f;

    /* renamed from: f  reason: collision with root package name */
    public int[] f20592f = new int[0];

    /* renamed from: g  reason: collision with root package name */
    public boolean f20593g = false;

    /* renamed from: h  reason: collision with root package name */
    public TextPaint f20594h;

    /* renamed from: i  reason: collision with root package name */
    public final TextView f20595i;
    public final Context j;

    /* renamed from: k  reason: collision with root package name */
    public final C2418E f20596k;

    static {
        new ConcurrentHashMap();
    }

    public C2423H(TextView textView) {
        this.f20595i = textView;
        this.j = textView.getContext();
        if (Build.VERSION.SDK_INT >= 29) {
            this.f20596k = new C2420F();
        } else {
            this.f20596k = new C2418E();
        }
    }

    public static int[] b(int[] iArr) {
        if (r0 != 0) {
            Arrays.sort(iArr);
            ArrayList arrayList = new ArrayList();
            for (int i6 : iArr) {
                if (i6 > 0 && Collections.binarySearch(arrayList, Integer.valueOf(i6)) < 0) {
                    arrayList.add(Integer.valueOf(i6));
                }
            }
            if (r0 != arrayList.size()) {
                int size = arrayList.size();
                int[] iArr2 = new int[size];
                for (int i7 = 0; i7 < size; i7++) {
                    iArr2[i7] = ((Integer) arrayList.get(i7)).intValue();
                }
                return iArr2;
            }
        }
        return iArr;
    }

    public static Method d(String str) {
        try {
            ConcurrentHashMap concurrentHashMap = f20586m;
            Method method = (Method) concurrentHashMap.get(str);
            if (method != null || (method = TextView.class.getDeclaredMethod(str, new Class[0])) == null) {
                return method;
            }
            method.setAccessible(true);
            concurrentHashMap.put(str, method);
            return method;
        } catch (Exception e4) {
            Log.w("ACTVAutoSizeHelper", "Failed to retrieve TextView#" + str + "() method", e4);
            return null;
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:3:0x000c, code lost:
        r2 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:6:0x0010, code lost:
        android.util.Log.w("ACTVAutoSizeHelper", "Failed to invoke TextView#" + r4 + "() method", r2);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:7:0x0028, code lost:
        return r3;
     */
    /* JADX WARNING: Exception block dominator not found, dom blocks: [] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static java.lang.Object e(java.lang.Object r2, java.lang.Object r3, java.lang.String r4) {
        /*
            java.lang.reflect.Method r0 = d(r4)     // Catch:{ Exception -> 0x000c, all -> 0x000e }
            r1 = 0
            java.lang.Object[] r1 = new java.lang.Object[r1]     // Catch:{ Exception -> 0x000c, all -> 0x000e }
            java.lang.Object r2 = r0.invoke(r2, r1)     // Catch:{ Exception -> 0x000c, all -> 0x000e }
            return r2
        L_0x000c:
            r2 = move-exception
            goto L_0x0010
        L_0x000e:
            r2 = move-exception
            throw r2
        L_0x0010:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Failed to invoke TextView#"
            r0.<init>(r1)
            r0.append(r4)
            java.lang.String r4 = "() method"
            r0.append(r4)
            java.lang.String r4 = r0.toString()
            java.lang.String r0 = "ACTVAutoSizeHelper"
            android.util.Log.w(r0, r4, r2)
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: n.C2423H.e(java.lang.Object, java.lang.Object, java.lang.String):java.lang.Object");
    }

    public final void a() {
        int i6;
        if (this.f20587a != 0) {
            if (this.f20588b) {
                if (this.f20595i.getMeasuredHeight() > 0 && this.f20595i.getMeasuredWidth() > 0) {
                    if (this.f20596k.b(this.f20595i)) {
                        i6 = 1048576;
                    } else {
                        i6 = (this.f20595i.getMeasuredWidth() - this.f20595i.getTotalPaddingLeft()) - this.f20595i.getTotalPaddingRight();
                    }
                    int height = (this.f20595i.getHeight() - this.f20595i.getCompoundPaddingBottom()) - this.f20595i.getCompoundPaddingTop();
                    if (i6 > 0 && height > 0) {
                        RectF rectF = f20585l;
                        synchronized (rectF) {
                            try {
                                rectF.setEmpty();
                                rectF.right = (float) i6;
                                rectF.bottom = (float) height;
                                float c2 = (float) c(rectF);
                                if (c2 != this.f20595i.getTextSize()) {
                                    f(c2, 0);
                                }
                            } catch (Throwable th) {
                                throw th;
                            }
                        }
                    } else {
                        return;
                    }
                } else {
                    return;
                }
            }
            this.f20588b = true;
        }
    }

    public final int c(RectF rectF) {
        CharSequence transformation;
        int length = this.f20592f.length;
        if (length != 0) {
            int i6 = length - 1;
            int i7 = 0;
            int i8 = 1;
            while (i8 <= i6) {
                int i9 = (i8 + i6) / 2;
                int i10 = this.f20592f[i9];
                TextView textView = this.f20595i;
                CharSequence text = textView.getText();
                TransformationMethod transformationMethod = textView.getTransformationMethod();
                if (!(transformationMethod == null || (transformation = transformationMethod.getTransformation(text, textView)) == null)) {
                    text = transformation;
                }
                int b6 = C2412B.b(textView);
                TextPaint textPaint = this.f20594h;
                if (textPaint == null) {
                    this.f20594h = new TextPaint();
                } else {
                    textPaint.reset();
                }
                this.f20594h.set(textView.getPaint());
                this.f20594h.setTextSize((float) i10);
                StaticLayout a6 = C2416D.a(text, (Layout.Alignment) e(textView, Layout.Alignment.ALIGN_NORMAL, "getLayoutAlignment"), Math.round(rectF.right), b6, textView, this.f20594h, this.f20596k);
                if ((b6 == -1 || (a6.getLineCount() <= b6 && a6.getLineEnd(a6.getLineCount() - 1) == text.length())) && ((float) a6.getHeight()) <= rectF.bottom) {
                    int i11 = i9 + 1;
                    i7 = i8;
                    i8 = i11;
                } else {
                    i7 = i9 - 1;
                    i6 = i7;
                }
            }
            return this.f20592f[i7];
        }
        throw new IllegalStateException("No available text sizes to choose from.");
    }

    public final void f(float f6, int i6) {
        Resources resources;
        Context context = this.j;
        if (context == null) {
            resources = Resources.getSystem();
        } else {
            resources = context.getResources();
        }
        float applyDimension = TypedValue.applyDimension(i6, f6, resources.getDisplayMetrics());
        TextView textView = this.f20595i;
        if (applyDimension != textView.getPaint().getTextSize()) {
            textView.getPaint().setTextSize(applyDimension);
            boolean a6 = C2414C.a(textView);
            if (textView.getLayout() != null) {
                this.f20588b = false;
                try {
                    Method d6 = d("nullLayouts");
                    if (d6 != null) {
                        d6.invoke(textView, new Object[0]);
                    }
                } catch (Exception e4) {
                    Log.w("ACTVAutoSizeHelper", "Failed to invoke TextView#nullLayouts() method", e4);
                }
                if (!a6) {
                    textView.requestLayout();
                } else {
                    textView.forceLayout();
                }
                textView.invalidate();
            }
        }
    }

    public final boolean g() {
        if (this.f20587a == 1) {
            if (!this.f20593g || this.f20592f.length == 0) {
                int floor = ((int) Math.floor((double) ((this.f20591e - this.f20590d) / this.f20589c))) + 1;
                int[] iArr = new int[floor];
                for (int i6 = 0; i6 < floor; i6++) {
                    iArr[i6] = Math.round((((float) i6) * this.f20589c) + this.f20590d);
                }
                this.f20592f = b(iArr);
            }
            this.f20588b = true;
        } else {
            this.f20588b = false;
        }
        return this.f20588b;
    }

    public final boolean h() {
        boolean z3;
        int[] iArr = this.f20592f;
        int length = iArr.length;
        if (length > 0) {
            z3 = true;
        } else {
            z3 = false;
        }
        this.f20593g = z3;
        if (z3) {
            this.f20587a = 1;
            this.f20590d = (float) iArr[0];
            this.f20591e = (float) iArr[length - 1];
            this.f20589c = -1.0f;
        }
        return z3;
    }

    public final void i(float f6, float f7, float f8) {
        if (f6 <= 0.0f) {
            throw new IllegalArgumentException("Minimum auto-size text size (" + f6 + "px) is less or equal to (0px)");
        } else if (f7 <= f6) {
            throw new IllegalArgumentException("Maximum auto-size text size (" + f7 + "px) is less or equal to minimum auto-size text size (" + f6 + "px)");
        } else if (f8 > 0.0f) {
            this.f20587a = 1;
            this.f20590d = f6;
            this.f20591e = f7;
            this.f20589c = f8;
            this.f20593g = false;
        } else {
            throw new IllegalArgumentException("The auto-size step granularity (" + f8 + "px) is less or equal to (0px)");
        }
    }
}
