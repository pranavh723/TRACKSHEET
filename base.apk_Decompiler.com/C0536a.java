package androidx.fragment.app;

import android.util.Log;
import c0.C0639d;
import java.io.PrintWriter;
import java.lang.reflect.Modifier;
import java.util.ArrayList;

/* renamed from: androidx.fragment.app.a  reason: case insensitive filesystem */
public final class C0536a implements C0545e0 {

    /* renamed from: a  reason: collision with root package name */
    public final ArrayList f7860a;

    /* renamed from: b  reason: collision with root package name */
    public int f7861b;

    /* renamed from: c  reason: collision with root package name */
    public int f7862c;

    /* renamed from: d  reason: collision with root package name */
    public int f7863d;

    /* renamed from: e  reason: collision with root package name */
    public int f7864e;

    /* renamed from: f  reason: collision with root package name */
    public int f7865f;

    /* renamed from: g  reason: collision with root package name */
    public boolean f7866g;

    /* renamed from: h  reason: collision with root package name */
    public String f7867h;

    /* renamed from: i  reason: collision with root package name */
    public int f7868i;
    public CharSequence j;

    /* renamed from: k  reason: collision with root package name */
    public int f7869k;

    /* renamed from: l  reason: collision with root package name */
    public CharSequence f7870l;

    /* renamed from: m  reason: collision with root package name */
    public ArrayList f7871m;

    /* renamed from: n  reason: collision with root package name */
    public ArrayList f7872n;

    /* renamed from: o  reason: collision with root package name */
    public boolean f7873o;

    /* renamed from: p  reason: collision with root package name */
    public final h0 f7874p;

    /* renamed from: q  reason: collision with root package name */
    public boolean f7875q;

    /* renamed from: r  reason: collision with root package name */
    public int f7876r;

    public C0536a(h0 h0Var) {
        h0Var.G();
        T t4 = h0Var.f7949v;
        if (t4 != null) {
            t4.f7848s.getClassLoader();
        }
        this.f7860a = new ArrayList();
        this.f7873o = false;
        this.f7876r = -1;
        this.f7874p = h0Var;
    }

    public final boolean a(ArrayList arrayList, ArrayList arrayList2) {
        if (h0.J(2)) {
            Log.v("FragmentManager", "Run: " + this);
        }
        arrayList.add(this);
        arrayList2.add(Boolean.FALSE);
        if (!this.f7866g) {
            return true;
        }
        this.f7874p.f7932d.add(this);
        return true;
    }

    public final void b(r0 r0Var) {
        this.f7860a.add(r0Var);
        r0Var.f8026d = this.f7861b;
        r0Var.f8027e = this.f7862c;
        r0Var.f8028f = this.f7863d;
        r0Var.f8029g = this.f7864e;
    }

    public final void c(int i6) {
        if (this.f7866g) {
            if (h0.J(2)) {
                Log.v("FragmentManager", "Bump nesting in " + this + " by " + i6);
            }
            ArrayList arrayList = this.f7860a;
            int size = arrayList.size();
            for (int i7 = 0; i7 < size; i7++) {
                r0 r0Var = (r0) arrayList.get(i7);
                H h6 = r0Var.f8024b;
                if (h6 != null) {
                    h6.mBackStackNesting += i6;
                    if (h0.J(2)) {
                        Log.v("FragmentManager", "Bump nesting of " + r0Var.f8024b + " to " + r0Var.f8024b.mBackStackNesting);
                    }
                }
            }
        }
    }

    public final int d(boolean z3) {
        if (!this.f7875q) {
            if (h0.J(2)) {
                Log.v("FragmentManager", "Commit: " + this);
                PrintWriter printWriter = new PrintWriter(new B0());
                f("  ", printWriter, true);
                printWriter.close();
            }
            this.f7875q = true;
            boolean z6 = this.f7866g;
            h0 h0Var = this.f7874p;
            if (z6) {
                this.f7876r = h0Var.j.getAndIncrement();
            } else {
                this.f7876r = -1;
            }
            h0Var.x(this, z3);
            return this.f7876r;
        }
        throw new IllegalStateException("commit already called");
    }

    public final void e(int i6, H h6, String str) {
        String str2 = h6.mPreviousWho;
        if (str2 != null) {
            C0639d.c(h6, str2);
        }
        Class<?> cls = h6.getClass();
        int modifiers = cls.getModifiers();
        if (cls.isAnonymousClass() || !Modifier.isPublic(modifiers) || (cls.isMemberClass() && !Modifier.isStatic(modifiers))) {
            throw new IllegalStateException("Fragment " + cls.getCanonicalName() + " must be a public static class to be  properly recreated from instance state.");
        }
        if (str != null) {
            String str3 = h6.mTag;
            if (str3 == null || str.equals(str3)) {
                h6.mTag = str;
            } else {
                throw new IllegalStateException("Can't change tag of fragment " + h6 + ": was " + h6.mTag + " now " + str);
            }
        }
        if (i6 != 0) {
            if (i6 != -1) {
                int i7 = h6.mFragmentId;
                if (i7 == 0 || i7 == i6) {
                    h6.mFragmentId = i6;
                    h6.mContainerId = i6;
                } else {
                    throw new IllegalStateException("Can't change container ID of fragment " + h6 + ": was " + h6.mFragmentId + " now " + i6);
                }
            } else {
                throw new IllegalArgumentException("Can't add fragment " + h6 + " with tag " + str + " to container view with no id");
            }
        }
        b(new r0(h6, 1));
        h6.mFragmentManager = this.f7874p;
    }

    public final void f(String str, PrintWriter printWriter, boolean z3) {
        String str2;
        if (z3) {
            printWriter.print(str);
            printWriter.print("mName=");
            printWriter.print(this.f7867h);
            printWriter.print(" mIndex=");
            printWriter.print(this.f7876r);
            printWriter.print(" mCommitted=");
            printWriter.println(this.f7875q);
            if (this.f7865f != 0) {
                printWriter.print(str);
                printWriter.print("mTransition=#");
                printWriter.print(Integer.toHexString(this.f7865f));
            }
            if (!(this.f7861b == 0 && this.f7862c == 0)) {
                printWriter.print(str);
                printWriter.print("mEnterAnim=#");
                printWriter.print(Integer.toHexString(this.f7861b));
                printWriter.print(" mExitAnim=#");
                printWriter.println(Integer.toHexString(this.f7862c));
            }
            if (!(this.f7863d == 0 && this.f7864e == 0)) {
                printWriter.print(str);
                printWriter.print("mPopEnterAnim=#");
                printWriter.print(Integer.toHexString(this.f7863d));
                printWriter.print(" mPopExitAnim=#");
                printWriter.println(Integer.toHexString(this.f7864e));
            }
            if (!(this.f7868i == 0 && this.j == null)) {
                printWriter.print(str);
                printWriter.print("mBreadCrumbTitleRes=#");
                printWriter.print(Integer.toHexString(this.f7868i));
                printWriter.print(" mBreadCrumbTitleText=");
                printWriter.println(this.j);
            }
            if (!(this.f7869k == 0 && this.f7870l == null)) {
                printWriter.print(str);
                printWriter.print("mBreadCrumbShortTitleRes=#");
                printWriter.print(Integer.toHexString(this.f7869k));
                printWriter.print(" mBreadCrumbShortTitleText=");
                printWriter.println(this.f7870l);
            }
        }
        ArrayList arrayList = this.f7860a;
        if (!arrayList.isEmpty()) {
            printWriter.print(str);
            printWriter.println("Operations:");
            int size = arrayList.size();
            for (int i6 = 0; i6 < size; i6++) {
                r0 r0Var = (r0) arrayList.get(i6);
                switch (r0Var.f8023a) {
                    case 0:
                        str2 = "NULL";
                        break;
                    case 1:
                        str2 = "ADD";
                        break;
                    case 2:
                        str2 = "REPLACE";
                        break;
                    case 3:
                        str2 = "REMOVE";
                        break;
                    case 4:
                        str2 = "HIDE";
                        break;
                    case 5:
                        str2 = "SHOW";
                        break;
                    case 6:
                        str2 = "DETACH";
                        break;
                    case 7:
                        str2 = "ATTACH";
                        break;
                    case 8:
                        str2 = "SET_PRIMARY_NAV";
                        break;
                    case 9:
                        str2 = "UNSET_PRIMARY_NAV";
                        break;
                    case 10:
                        str2 = "OP_SET_MAX_LIFECYCLE";
                        break;
                    default:
                        str2 = "cmd=" + r0Var.f8023a;
                        break;
                }
                printWriter.print(str);
                printWriter.print("  Op #");
                printWriter.print(i6);
                printWriter.print(": ");
                printWriter.print(str2);
                printWriter.print(" ");
                printWriter.println(r0Var.f8024b);
                if (z3) {
                    if (!(r0Var.f8026d == 0 && r0Var.f8027e == 0)) {
                        printWriter.print(str);
                        printWriter.print("enterAnim=#");
                        printWriter.print(Integer.toHexString(r0Var.f8026d));
                        printWriter.print(" exitAnim=#");
                        printWriter.println(Integer.toHexString(r0Var.f8027e));
                    }
                    if (r0Var.f8028f != 0 || r0Var.f8029g != 0) {
                        printWriter.print(str);
                        printWriter.print("popEnterAnim=#");
                        printWriter.print(Integer.toHexString(r0Var.f8028f));
                        printWriter.print(" popExitAnim=#");
                        printWriter.println(Integer.toHexString(r0Var.f8029g));
                    }
                }
            }
        }
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder(128);
        sb.append("BackStackEntry{");
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        if (this.f7876r >= 0) {
            sb.append(" #");
            sb.append(this.f7876r);
        }
        if (this.f7867h != null) {
            sb.append(" ");
            sb.append(this.f7867h);
        }
        sb.append("}");
        return sb.toString();
    }
}
