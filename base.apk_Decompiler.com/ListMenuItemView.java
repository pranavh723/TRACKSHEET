package androidx.appcompat.view.menu;

import N.H;
import Y0.V;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AbsListView;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RadioButton;
import android.widget.TextView;
import com.stoopidideas.attendex.R;
import i.a;
import java.lang.reflect.Field;
import m.j;
import m.q;

public class ListMenuItemView extends LinearLayout implements q, AbsListView.SelectionBoundsAdjuster {

    /* renamed from: A  reason: collision with root package name */
    public final Drawable f7336A;

    /* renamed from: B  reason: collision with root package name */
    public final int f7337B;

    /* renamed from: C  reason: collision with root package name */
    public final Context f7338C;

    /* renamed from: D  reason: collision with root package name */
    public boolean f7339D;
    public final Drawable E;

    /* renamed from: F  reason: collision with root package name */
    public final boolean f7340F;

    /* renamed from: G  reason: collision with root package name */
    public LayoutInflater f7341G;

    /* renamed from: H  reason: collision with root package name */
    public boolean f7342H;

    /* renamed from: r  reason: collision with root package name */
    public j f7343r;

    /* renamed from: s  reason: collision with root package name */
    public ImageView f7344s;

    /* renamed from: t  reason: collision with root package name */
    public RadioButton f7345t;

    /* renamed from: u  reason: collision with root package name */
    public TextView f7346u;

    /* renamed from: v  reason: collision with root package name */
    public CheckBox f7347v;

    /* renamed from: w  reason: collision with root package name */
    public TextView f7348w;

    /* renamed from: x  reason: collision with root package name */
    public ImageView f7349x;

    /* renamed from: y  reason: collision with root package name */
    public ImageView f7350y;

    /* renamed from: z  reason: collision with root package name */
    public LinearLayout f7351z;

    public ListMenuItemView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        V x6 = V.x(getContext(), attributeSet, a.f19791n, R.attr.listMenuViewStyle);
        this.f7336A = x6.p(5);
        TypedArray typedArray = (TypedArray) x6.f6798t;
        this.f7337B = typedArray.getResourceId(1, -1);
        this.f7339D = typedArray.getBoolean(7, false);
        this.f7338C = context;
        this.E = x6.p(8);
        TypedArray obtainStyledAttributes = context.getTheme().obtainStyledAttributes((AttributeSet) null, new int[]{16843049}, R.attr.dropDownListViewStyle, 0);
        this.f7340F = obtainStyledAttributes.hasValue(0);
        x6.z();
        obtainStyledAttributes.recycle();
    }

    private LayoutInflater getInflater() {
        if (this.f7341G == null) {
            this.f7341G = LayoutInflater.from(getContext());
        }
        return this.f7341G;
    }

    private void setSubMenuArrowVisible(boolean z3) {
        int i6;
        ImageView imageView = this.f7349x;
        if (imageView != null) {
            if (z3) {
                i6 = 0;
            } else {
                i6 = 8;
            }
            imageView.setVisibility(i6);
        }
    }

    public final void adjustListItemSelectionBounds(Rect rect) {
        ImageView imageView = this.f7350y;
        if (imageView != null && imageView.getVisibility() == 0) {
            LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) this.f7350y.getLayoutParams();
            rect.top = this.f7350y.getHeight() + layoutParams.topMargin + layoutParams.bottomMargin + rect.top;
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:24:0x005b, code lost:
        if (r0 == false) goto L_0x005e;
     */
    /* JADX WARNING: Removed duplicated region for block: B:15:0x003f  */
    /* JADX WARNING: Removed duplicated region for block: B:27:0x0061  */
    /* JADX WARNING: Removed duplicated region for block: B:54:0x0125  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void b(m.j r11) {
        /*
            r10 = this;
            r10.f7343r = r11
            boolean r0 = r11.isVisible()
            r1 = 8
            r2 = 0
            if (r0 == 0) goto L_0x000d
            r0 = r2
            goto L_0x000e
        L_0x000d:
            r0 = r1
        L_0x000e:
            r10.setVisibility(r0)
            java.lang.CharSequence r0 = r11.f20480e
            r10.setTitle(r0)
            boolean r0 = r11.isCheckable()
            r10.setCheckable(r0)
            m.i r0 = r11.f20488n
            boolean r0 = r0.n()
            r3 = 1
            if (r0 == 0) goto L_0x0037
            m.i r0 = r11.f20488n
            boolean r0 = r0.m()
            if (r0 == 0) goto L_0x0031
            char r0 = r11.j
            goto L_0x0033
        L_0x0031:
            char r0 = r11.f20483h
        L_0x0033:
            if (r0 == 0) goto L_0x0037
            r0 = r3
            goto L_0x0038
        L_0x0037:
            r0 = r2
        L_0x0038:
            m.i r4 = r11.f20488n
            r4.m()
            if (r0 == 0) goto L_0x005e
            m.j r0 = r10.f7343r
            m.i r4 = r0.f20488n
            boolean r4 = r4.n()
            if (r4 == 0) goto L_0x005a
            m.i r4 = r0.f20488n
            boolean r4 = r4.m()
            if (r4 == 0) goto L_0x0054
            char r0 = r0.j
            goto L_0x0056
        L_0x0054:
            char r0 = r0.f20483h
        L_0x0056:
            if (r0 == 0) goto L_0x005a
            r0 = r3
            goto L_0x005b
        L_0x005a:
            r0 = r2
        L_0x005b:
            if (r0 == 0) goto L_0x005e
            goto L_0x005f
        L_0x005e:
            r2 = r1
        L_0x005f:
            if (r2 != 0) goto L_0x011d
            android.widget.TextView r0 = r10.f7348w
            m.j r4 = r10.f7343r
            m.i r5 = r4.f20488n
            boolean r5 = r5.m()
            if (r5 == 0) goto L_0x0070
            char r5 = r4.j
            goto L_0x0072
        L_0x0070:
            char r5 = r4.f20483h
        L_0x0072:
            if (r5 != 0) goto L_0x0078
            java.lang.String r1 = ""
            goto L_0x011a
        L_0x0078:
            m.i r6 = r4.f20488n
            android.content.Context r7 = r6.f20454a
            android.content.res.Resources r7 = r7.getResources()
            java.lang.StringBuilder r8 = new java.lang.StringBuilder
            r8.<init>()
            android.content.Context r9 = r6.f20454a
            android.view.ViewConfiguration r9 = android.view.ViewConfiguration.get(r9)
            boolean r9 = r9.hasPermanentMenuKey()
            if (r9 == 0) goto L_0x009b
            r9 = 2131623953(0x7f0e0011, float:1.8875072E38)
            java.lang.String r9 = r7.getString(r9)
            r8.append(r9)
        L_0x009b:
            boolean r6 = r6.m()
            if (r6 == 0) goto L_0x00a4
            int r4 = r4.f20485k
            goto L_0x00a6
        L_0x00a4:
            int r4 = r4.f20484i
        L_0x00a6:
            r6 = 2131623949(0x7f0e000d, float:1.8875064E38)
            java.lang.String r6 = r7.getString(r6)
            r9 = 65536(0x10000, float:9.18355E-41)
            m.j.a(r4, r9, r6, r8)
            r6 = 2131623945(0x7f0e0009, float:1.8875056E38)
            java.lang.String r6 = r7.getString(r6)
            r9 = 4096(0x1000, float:5.74E-42)
            m.j.a(r4, r9, r6, r8)
            r6 = 2131623944(0x7f0e0008, float:1.8875054E38)
            java.lang.String r6 = r7.getString(r6)
            r9 = 2
            m.j.a(r4, r9, r6, r8)
            r6 = 2131623950(0x7f0e000e, float:1.8875066E38)
            java.lang.String r6 = r7.getString(r6)
            m.j.a(r4, r3, r6, r8)
            r3 = 2131623952(0x7f0e0010, float:1.887507E38)
            java.lang.String r3 = r7.getString(r3)
            r6 = 4
            m.j.a(r4, r6, r3, r8)
            r3 = 2131623948(0x7f0e000c, float:1.8875062E38)
            java.lang.String r3 = r7.getString(r3)
            m.j.a(r4, r1, r3, r8)
            if (r5 == r1) goto L_0x010c
            r1 = 10
            if (r5 == r1) goto L_0x0101
            r1 = 32
            if (r5 == r1) goto L_0x00f6
            r8.append(r5)
            goto L_0x0116
        L_0x00f6:
            r1 = 2131623951(0x7f0e000f, float:1.8875068E38)
            java.lang.String r1 = r7.getString(r1)
            r8.append(r1)
            goto L_0x0116
        L_0x0101:
            r1 = 2131623947(0x7f0e000b, float:1.887506E38)
            java.lang.String r1 = r7.getString(r1)
            r8.append(r1)
            goto L_0x0116
        L_0x010c:
            r1 = 2131623946(0x7f0e000a, float:1.8875058E38)
            java.lang.String r1 = r7.getString(r1)
            r8.append(r1)
        L_0x0116:
            java.lang.String r1 = r8.toString()
        L_0x011a:
            r0.setText(r1)
        L_0x011d:
            android.widget.TextView r0 = r10.f7348w
            int r0 = r0.getVisibility()
            if (r0 == r2) goto L_0x012a
            android.widget.TextView r0 = r10.f7348w
            r0.setVisibility(r2)
        L_0x012a:
            android.graphics.drawable.Drawable r0 = r11.getIcon()
            r10.setIcon(r0)
            boolean r0 = r11.isEnabled()
            r10.setEnabled(r0)
            boolean r0 = r11.hasSubMenu()
            r10.setSubMenuArrowVisible(r0)
            java.lang.CharSequence r11 = r11.f20491q
            r10.setContentDescription(r11)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.view.menu.ListMenuItemView.b(m.j):void");
    }

    public j getItemData() {
        return this.f7343r;
    }

    public final void onFinishInflate() {
        super.onFinishInflate();
        Field field = H.f3262a;
        setBackground(this.f7336A);
        TextView textView = (TextView) findViewById(R.id.title);
        this.f7346u = textView;
        int i6 = this.f7337B;
        if (i6 != -1) {
            textView.setTextAppearance(this.f7338C, i6);
        }
        this.f7348w = (TextView) findViewById(R.id.shortcut);
        ImageView imageView = (ImageView) findViewById(R.id.submenuarrow);
        this.f7349x = imageView;
        if (imageView != null) {
            imageView.setImageDrawable(this.E);
        }
        this.f7350y = (ImageView) findViewById(R.id.group_divider);
        this.f7351z = (LinearLayout) findViewById(R.id.content);
    }

    public final void onMeasure(int i6, int i7) {
        if (this.f7344s != null && this.f7339D) {
            ViewGroup.LayoutParams layoutParams = getLayoutParams();
            LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) this.f7344s.getLayoutParams();
            int i8 = layoutParams.height;
            if (i8 > 0 && layoutParams2.width <= 0) {
                layoutParams2.width = i8;
            }
        }
        super.onMeasure(i6, i7);
    }

    public void setCheckable(boolean z3) {
        View view;
        CompoundButton compoundButton;
        if (z3 || this.f7345t != null || this.f7347v != null) {
            if ((this.f7343r.f20498x & 4) != 0) {
                if (this.f7345t == null) {
                    RadioButton radioButton = (RadioButton) getInflater().inflate(R.layout.abc_list_menu_item_radio, this, false);
                    this.f7345t = radioButton;
                    LinearLayout linearLayout = this.f7351z;
                    if (linearLayout != null) {
                        linearLayout.addView(radioButton, -1);
                    } else {
                        addView(radioButton, -1);
                    }
                }
                compoundButton = this.f7345t;
                view = this.f7347v;
            } else {
                if (this.f7347v == null) {
                    CheckBox checkBox = (CheckBox) getInflater().inflate(R.layout.abc_list_menu_item_checkbox, this, false);
                    this.f7347v = checkBox;
                    LinearLayout linearLayout2 = this.f7351z;
                    if (linearLayout2 != null) {
                        linearLayout2.addView(checkBox, -1);
                    } else {
                        addView(checkBox, -1);
                    }
                }
                compoundButton = this.f7347v;
                view = this.f7345t;
            }
            if (z3) {
                compoundButton.setChecked(this.f7343r.isChecked());
                if (compoundButton.getVisibility() != 0) {
                    compoundButton.setVisibility(0);
                }
                if (view != null && view.getVisibility() != 8) {
                    view.setVisibility(8);
                    return;
                }
                return;
            }
            CheckBox checkBox2 = this.f7347v;
            if (checkBox2 != null) {
                checkBox2.setVisibility(8);
            }
            RadioButton radioButton2 = this.f7345t;
            if (radioButton2 != null) {
                radioButton2.setVisibility(8);
            }
        }
    }

    public void setChecked(boolean z3) {
        CompoundButton compoundButton;
        if ((this.f7343r.f20498x & 4) != 0) {
            if (this.f7345t == null) {
                RadioButton radioButton = (RadioButton) getInflater().inflate(R.layout.abc_list_menu_item_radio, this, false);
                this.f7345t = radioButton;
                LinearLayout linearLayout = this.f7351z;
                if (linearLayout != null) {
                    linearLayout.addView(radioButton, -1);
                } else {
                    addView(radioButton, -1);
                }
            }
            compoundButton = this.f7345t;
        } else {
            if (this.f7347v == null) {
                CheckBox checkBox = (CheckBox) getInflater().inflate(R.layout.abc_list_menu_item_checkbox, this, false);
                this.f7347v = checkBox;
                LinearLayout linearLayout2 = this.f7351z;
                if (linearLayout2 != null) {
                    linearLayout2.addView(checkBox, -1);
                } else {
                    addView(checkBox, -1);
                }
            }
            compoundButton = this.f7347v;
        }
        compoundButton.setChecked(z3);
    }

    public void setForceShowIcon(boolean z3) {
        this.f7342H = z3;
        this.f7339D = z3;
    }

    public void setGroupDividerEnabled(boolean z3) {
        int i6;
        ImageView imageView = this.f7350y;
        if (imageView != null) {
            if (this.f7340F || !z3) {
                i6 = 8;
            } else {
                i6 = 0;
            }
            imageView.setVisibility(i6);
        }
    }

    public void setIcon(Drawable drawable) {
        this.f7343r.f20488n.getClass();
        boolean z3 = this.f7342H;
        if (z3 || this.f7339D) {
            ImageView imageView = this.f7344s;
            if (imageView != null || drawable != null || this.f7339D) {
                if (imageView == null) {
                    ImageView imageView2 = (ImageView) getInflater().inflate(R.layout.abc_list_menu_item_icon, this, false);
                    this.f7344s = imageView2;
                    LinearLayout linearLayout = this.f7351z;
                    if (linearLayout != null) {
                        linearLayout.addView(imageView2, 0);
                    } else {
                        addView(imageView2, 0);
                    }
                }
                if (drawable != null || this.f7339D) {
                    ImageView imageView3 = this.f7344s;
                    if (!z3) {
                        drawable = null;
                    }
                    imageView3.setImageDrawable(drawable);
                    if (this.f7344s.getVisibility() != 0) {
                        this.f7344s.setVisibility(0);
                        return;
                    }
                    return;
                }
                this.f7344s.setVisibility(8);
            }
        }
    }

    public void setTitle(CharSequence charSequence) {
        if (charSequence != null) {
            this.f7346u.setText(charSequence);
            if (this.f7346u.getVisibility() != 0) {
                this.f7346u.setVisibility(0);
            }
        } else if (this.f7346u.getVisibility() != 8) {
            this.f7346u.setVisibility(8);
        }
    }
}
