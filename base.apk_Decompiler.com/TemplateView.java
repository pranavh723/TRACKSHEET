package com.google.android.ads.nativetemplates;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Typeface;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RatingBar;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.google.android.gms.ads.nativead.MediaView;
import com.google.android.gms.ads.nativead.NativeAd;
import com.google.android.gms.ads.nativead.NativeAdView;
import com.google.android.gms.internal.ads.Xi;
import io.flutter.plugins.googlemobileads.R;
import q1.C2595a;

public final class TemplateView extends FrameLayout {

    /* renamed from: A  reason: collision with root package name */
    public MediaView f8615A;

    /* renamed from: B  reason: collision with root package name */
    public Button f8616B;

    /* renamed from: C  reason: collision with root package name */
    public ConstraintLayout f8617C;

    /* renamed from: r  reason: collision with root package name */
    public final int f8618r;

    /* renamed from: s  reason: collision with root package name */
    public C2595a f8619s;

    /* renamed from: t  reason: collision with root package name */
    public NativeAd f8620t;

    /* renamed from: u  reason: collision with root package name */
    public NativeAdView f8621u;

    /* renamed from: v  reason: collision with root package name */
    public TextView f8622v;

    /* renamed from: w  reason: collision with root package name */
    public TextView f8623w;

    /* renamed from: x  reason: collision with root package name */
    public RatingBar f8624x;

    /* renamed from: y  reason: collision with root package name */
    public TextView f8625y;

    /* renamed from: z  reason: collision with root package name */
    public ImageView f8626z;

    /* JADX INFO: finally extract failed */
    public TemplateView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        TypedArray obtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, R.styleable.TemplateView, 0, 0);
        try {
            this.f8618r = obtainStyledAttributes.getResourceId(R.styleable.TemplateView_gnt_template_type, R.layout.gnt_medium_template_view);
            obtainStyledAttributes.recycle();
            ((LayoutInflater) context.getSystemService("layout_inflater")).inflate(this.f8618r, this);
        } catch (Throwable th) {
            obtainStyledAttributes.recycle();
            throw th;
        }
    }

    public NativeAdView getNativeAdView() {
        return this.f8621u;
    }

    public String getTemplateTypeName() {
        int i6 = this.f8618r;
        if (i6 == R.layout.gnt_medium_template_view) {
            return "medium_template";
        }
        if (i6 == R.layout.gnt_small_template_view) {
            return "small_template";
        }
        return "";
    }

    public final void onFinishInflate() {
        super.onFinishInflate();
        this.f8621u = (NativeAdView) findViewById(R.id.native_ad_view);
        this.f8622v = (TextView) findViewById(R.id.primary);
        this.f8623w = (TextView) findViewById(R.id.secondary);
        this.f8625y = (TextView) findViewById(R.id.body);
        RatingBar ratingBar = (RatingBar) findViewById(R.id.rating_bar);
        this.f8624x = ratingBar;
        ratingBar.setEnabled(false);
        this.f8616B = (Button) findViewById(R.id.cta);
        this.f8626z = (ImageView) findViewById(R.id.icon);
        this.f8615A = (MediaView) findViewById(R.id.media_view);
        this.f8617C = (ConstraintLayout) findViewById(R.id.background);
    }

    public void setNativeAd(NativeAd nativeAd) {
        this.f8620t = nativeAd;
        String i6 = nativeAd.i();
        String b6 = nativeAd.b();
        String e4 = nativeAd.e();
        String c2 = nativeAd.c();
        String d6 = nativeAd.d();
        Double h6 = nativeAd.h();
        Xi f6 = nativeAd.f();
        this.f8621u.setCallToActionView(this.f8616B);
        this.f8621u.setHeadlineView(this.f8622v);
        this.f8621u.setMediaView(this.f8615A);
        this.f8623w.setVisibility(0);
        String i7 = nativeAd.i();
        String b7 = nativeAd.b();
        if (!TextUtils.isEmpty(i7) && TextUtils.isEmpty(b7)) {
            this.f8621u.setStoreView(this.f8623w);
        } else if (!TextUtils.isEmpty(b6)) {
            this.f8621u.setAdvertiserView(this.f8623w);
            i6 = b6;
        } else {
            i6 = "";
        }
        this.f8622v.setText(e4);
        this.f8616B.setText(d6);
        if (h6 == null || h6.doubleValue() <= 0.0d) {
            this.f8623w.setText(i6);
            this.f8623w.setVisibility(0);
            this.f8624x.setVisibility(8);
        } else {
            this.f8623w.setVisibility(8);
            this.f8624x.setVisibility(0);
            this.f8624x.setRating(h6.floatValue());
            this.f8621u.setStarRatingView(this.f8624x);
        }
        if (f6 != null) {
            this.f8626z.setVisibility(0);
            this.f8626z.setImageDrawable((Drawable) f6.f12734t);
        } else {
            this.f8626z.setVisibility(8);
        }
        TextView textView = this.f8625y;
        if (textView != null) {
            textView.setText(c2);
            this.f8621u.setBodyView(this.f8625y);
        }
        this.f8621u.setNativeAd(nativeAd);
    }

    public void setStyles(C2595a aVar) {
        TextView textView;
        TextView textView2;
        TextView textView3;
        Button button;
        TextView textView4;
        TextView textView5;
        TextView textView6;
        Button button2;
        Button button3;
        TextView textView7;
        TextView textView8;
        TextView textView9;
        Button button4;
        TextView textView10;
        TextView textView11;
        TextView textView12;
        this.f8619s = aVar;
        ColorDrawable colorDrawable = aVar.f21195q;
        if (colorDrawable != null) {
            this.f8617C.setBackground(colorDrawable);
            TextView textView13 = this.f8622v;
            if (textView13 != null) {
                textView13.setBackground(colorDrawable);
            }
            TextView textView14 = this.f8623w;
            if (textView14 != null) {
                textView14.setBackground(colorDrawable);
            }
            TextView textView15 = this.f8625y;
            if (textView15 != null) {
                textView15.setBackground(colorDrawable);
            }
        }
        Typeface typeface = this.f8619s.f21184e;
        if (!(typeface == null || (textView12 = this.f8622v) == null)) {
            textView12.setTypeface(typeface);
        }
        Typeface typeface2 = this.f8619s.f21188i;
        if (!(typeface2 == null || (textView11 = this.f8623w) == null)) {
            textView11.setTypeface(typeface2);
        }
        Typeface typeface3 = this.f8619s.f21191m;
        if (!(typeface3 == null || (textView10 = this.f8625y) == null)) {
            textView10.setTypeface(typeface3);
        }
        Typeface typeface4 = this.f8619s.f21180a;
        if (!(typeface4 == null || (button4 = this.f8616B) == null)) {
            button4.setTypeface(typeface4);
        }
        Integer num = this.f8619s.f21186g;
        if (!(num == null || (textView9 = this.f8622v) == null)) {
            textView9.setTextColor(num.intValue());
        }
        Integer num2 = this.f8619s.f21189k;
        if (!(num2 == null || (textView8 = this.f8623w) == null)) {
            textView8.setTextColor(num2.intValue());
        }
        Integer num3 = this.f8619s.f21193o;
        if (!(num3 == null || (textView7 = this.f8625y) == null)) {
            textView7.setTextColor(num3.intValue());
        }
        Integer num4 = this.f8619s.f21182c;
        if (!(num4 == null || (button3 = this.f8616B) == null)) {
            button3.setTextColor(num4.intValue());
        }
        float f6 = this.f8619s.f21181b;
        if (f6 > 0.0f && (button2 = this.f8616B) != null) {
            button2.setTextSize(f6);
        }
        float f7 = this.f8619s.f21185f;
        if (f7 > 0.0f && (textView6 = this.f8622v) != null) {
            textView6.setTextSize(f7);
        }
        float f8 = this.f8619s.j;
        if (f8 > 0.0f && (textView5 = this.f8623w) != null) {
            textView5.setTextSize(f8);
        }
        float f9 = this.f8619s.f21192n;
        if (f9 > 0.0f && (textView4 = this.f8625y) != null) {
            textView4.setTextSize(f9);
        }
        ColorDrawable colorDrawable2 = this.f8619s.f21183d;
        if (!(colorDrawable2 == null || (button = this.f8616B) == null)) {
            button.setBackground(colorDrawable2);
        }
        ColorDrawable colorDrawable3 = this.f8619s.f21187h;
        if (!(colorDrawable3 == null || (textView3 = this.f8622v) == null)) {
            textView3.setBackground(colorDrawable3);
        }
        ColorDrawable colorDrawable4 = this.f8619s.f21190l;
        if (!(colorDrawable4 == null || (textView2 = this.f8623w) == null)) {
            textView2.setBackground(colorDrawable4);
        }
        ColorDrawable colorDrawable5 = this.f8619s.f21194p;
        if (!(colorDrawable5 == null || (textView = this.f8625y) == null)) {
            textView.setBackground(colorDrawable5);
        }
        invalidate();
        requestLayout();
    }
}
