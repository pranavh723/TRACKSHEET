package N;

import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;

/* renamed from: N.l  reason: case insensitive filesystem */
public final class C0214l {

    /* renamed from: a  reason: collision with root package name */
    public ViewParent f3321a;

    /* renamed from: b  reason: collision with root package name */
    public ViewParent f3322b;

    /* renamed from: c  reason: collision with root package name */
    public final ViewGroup f3323c;

    /* renamed from: d  reason: collision with root package name */
    public boolean f3324d;

    /* renamed from: e  reason: collision with root package name */
    public int[] f3325e;

    public C0214l(ViewGroup viewGroup) {
        this.f3323c = viewGroup;
    }

    public final boolean a(float f6, float f7, boolean z3) {
        ViewParent e4;
        if (this.f3324d && (e4 = e(0)) != null) {
            try {
                return e4.onNestedFling(this.f3323c, f6, f7, z3);
            } catch (AbstractMethodError e6) {
                Log.e("ViewParentCompat", "ViewParent " + e4 + " does not implement interface method onNestedFling", e6);
            }
        }
        return false;
    }

    public final boolean b(float f6, float f7) {
        ViewParent e4;
        if (this.f3324d && (e4 = e(0)) != null) {
            try {
                return e4.onNestedPreFling(this.f3323c, f6, f7);
            } catch (AbstractMethodError e6) {
                Log.e("ViewParentCompat", "ViewParent " + e4 + " does not implement interface method onNestedPreFling", e6);
            }
        }
        return false;
    }

    public final boolean c(int i6, int i7, int i8, int[] iArr, int[] iArr2) {
        ViewParent e4;
        int i9;
        int i10;
        if (!this.f3324d || (e4 = e(i8)) == null) {
            return false;
        }
        if (i6 != 0 || i7 != 0) {
            ViewGroup viewGroup = this.f3323c;
            if (iArr2 != null) {
                viewGroup.getLocationInWindow(iArr2);
                i10 = iArr2[0];
                i9 = iArr2[1];
            } else {
                i10 = 0;
                i9 = 0;
            }
            if (iArr == null) {
                if (this.f3325e == null) {
                    this.f3325e = new int[2];
                }
                iArr = this.f3325e;
            }
            iArr[0] = 0;
            iArr[1] = 0;
            if (e4 instanceof C0215m) {
                ((C0215m) e4).d(i6, i7, iArr, i8);
            } else if (i8 == 0) {
                try {
                    e4.onNestedPreScroll(viewGroup, i6, i7, iArr);
                } catch (AbstractMethodError e6) {
                    Log.e("ViewParentCompat", "ViewParent " + e4 + " does not implement interface method onNestedPreScroll", e6);
                }
            }
            if (iArr2 != null) {
                viewGroup.getLocationInWindow(iArr2);
                iArr2[0] = iArr2[0] - i10;
                iArr2[1] = iArr2[1] - i9;
            }
            if (iArr[0] == 0 && iArr[1] == 0) {
                return false;
            }
            return true;
        } else if (iArr2 == null) {
            return false;
        } else {
            iArr2[0] = 0;
            iArr2[1] = 0;
            return false;
        }
    }

    public final boolean d(int i6, int i7, int i8, int i9, int[] iArr, int i10, int[] iArr2) {
        ViewParent e4;
        int i11;
        int i12;
        int[] iArr3;
        int[] iArr4 = iArr;
        int i13 = i10;
        if (this.f3324d && (e4 = e(i13)) != null) {
            if (i6 != 0 || i7 != 0 || i8 != 0 || i9 != 0) {
                ViewGroup viewGroup = this.f3323c;
                if (iArr4 != null) {
                    viewGroup.getLocationInWindow(iArr4);
                    i12 = iArr4[0];
                    i11 = iArr4[1];
                } else {
                    i12 = 0;
                    i11 = 0;
                }
                if (iArr2 == null) {
                    if (this.f3325e == null) {
                        this.f3325e = new int[2];
                    }
                    int[] iArr5 = this.f3325e;
                    iArr5[0] = 0;
                    iArr5[1] = 0;
                    iArr3 = iArr5;
                } else {
                    iArr3 = iArr2;
                }
                if (e4 instanceof C0216n) {
                    ((C0216n) e4).e(viewGroup, i6, i7, i8, i9, i13, iArr3);
                } else {
                    iArr3[0] = iArr3[0] + i8;
                    iArr3[1] = iArr3[1] + i9;
                    if (e4 instanceof C0215m) {
                        ((C0215m) e4).b(viewGroup, i6, i7, i8, i9, i10);
                    } else if (i10 == 0) {
                        try {
                            e4.onNestedScroll(viewGroup, i6, i7, i8, i9);
                        } catch (AbstractMethodError e6) {
                            Log.e("ViewParentCompat", "ViewParent " + e4 + " does not implement interface method onNestedScroll", e6);
                        }
                    }
                }
                if (iArr4 != null) {
                    viewGroup.getLocationInWindow(iArr4);
                    iArr4[0] = iArr4[0] - i12;
                    iArr4[1] = iArr4[1] - i11;
                }
                return true;
            } else if (iArr4 != null) {
                iArr4[0] = 0;
                iArr4[1] = 0;
                return false;
            }
        }
        return false;
    }

    public final ViewParent e(int i6) {
        if (i6 == 0) {
            return this.f3321a;
        }
        if (i6 != 1) {
            return null;
        }
        return this.f3322b;
    }

    public final boolean f(int i6) {
        if (e(i6) != null) {
            return true;
        }
        return false;
    }

    public final boolean g(int i6, int i7) {
        boolean z3;
        if (!f(i7)) {
            if (this.f3324d) {
                View view = this.f3323c;
                ViewParent parent = view.getParent();
                View view2 = view;
                while (parent != null) {
                    boolean z6 = parent instanceof C0215m;
                    if (z6) {
                        z3 = ((C0215m) parent).f(view2, view, i6, i7);
                    } else {
                        if (i7 == 0) {
                            try {
                                z3 = parent.onStartNestedScroll(view2, view, i6);
                            } catch (AbstractMethodError e4) {
                                Log.e("ViewParentCompat", "ViewParent " + parent + " does not implement interface method onStartNestedScroll", e4);
                            }
                        }
                        z3 = false;
                    }
                    if (z3) {
                        if (i7 == 0) {
                            this.f3321a = parent;
                        } else if (i7 == 1) {
                            this.f3322b = parent;
                        }
                        if (z6) {
                            ((C0215m) parent).a(view2, view, i6, i7);
                        } else if (i7 == 0) {
                            try {
                                parent.onNestedScrollAccepted(view2, view, i6);
                            } catch (AbstractMethodError e6) {
                                Log.e("ViewParentCompat", "ViewParent " + parent + " does not implement interface method onNestedScrollAccepted", e6);
                            }
                        }
                    } else {
                        if (parent instanceof View) {
                            view2 = (View) parent;
                        }
                        parent = parent.getParent();
                    }
                }
            }
            return false;
        }
        return true;
    }

    public final void h(int i6) {
        ViewParent e4 = e(i6);
        if (e4 != null) {
            boolean z3 = e4 instanceof C0215m;
            ViewGroup viewGroup = this.f3323c;
            if (z3) {
                ((C0215m) e4).c(viewGroup, i6);
            } else if (i6 == 0) {
                try {
                    e4.onStopNestedScroll(viewGroup);
                } catch (AbstractMethodError e6) {
                    Log.e("ViewParentCompat", "ViewParent " + e4 + " does not implement interface method onStopNestedScroll", e6);
                }
            }
            if (i6 == 0) {
                this.f3321a = null;
            } else if (i6 == 1) {
                this.f3322b = null;
            }
        }
    }
}
