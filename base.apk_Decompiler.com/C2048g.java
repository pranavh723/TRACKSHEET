package com.google.android.gms.internal.measurement;

import java.math.BigDecimal;
import java.math.BigInteger;
import java.math.RoundingMode;
import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.Iterator;

/* renamed from: com.google.android.gms.internal.measurement.g  reason: case insensitive filesystem */
public final class C2048g implements C2083n {

    /* renamed from: r  reason: collision with root package name */
    public final Double f18435r;

    public C2048g(Double d6) {
        if (d6 == null) {
            this.f18435r = Double.valueOf(Double.NaN);
        } else {
            this.f18435r = d6;
        }
    }

    public final Boolean b() {
        Double d6 = this.f18435r;
        boolean z3 = false;
        if (!Double.isNaN(d6.doubleValue()) && d6.doubleValue() != 0.0d) {
            z3 = true;
        }
        return Boolean.valueOf(z3);
    }

    public final Iterator c() {
        return null;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C2048g)) {
            return false;
        }
        return this.f18435r.equals(((C2048g) obj).f18435r);
    }

    public final Double h() {
        return this.f18435r;
    }

    public final int hashCode() {
        return this.f18435r.hashCode();
    }

    public final String j() {
        BigDecimal bigDecimal;
        int scale;
        Double d6 = this.f18435r;
        if (Double.isNaN(d6.doubleValue())) {
            return "NaN";
        }
        if (!Double.isInfinite(d6.doubleValue())) {
            BigDecimal valueOf = BigDecimal.valueOf(d6.doubleValue());
            if (valueOf.signum() == 0) {
                bigDecimal = new BigDecimal(BigInteger.ZERO, 0);
            } else {
                bigDecimal = valueOf.stripTrailingZeros();
            }
            DecimalFormat decimalFormat = new DecimalFormat("0E0");
            decimalFormat.setRoundingMode(RoundingMode.HALF_UP);
            if (bigDecimal.scale() > 0) {
                scale = bigDecimal.precision();
            } else {
                scale = bigDecimal.scale();
            }
            decimalFormat.setMinimumFractionDigits(scale - 1);
            String format = decimalFormat.format(bigDecimal);
            int indexOf = format.indexOf("E");
            if (indexOf <= 0) {
                return format;
            }
            int parseInt = Integer.parseInt(format.substring(indexOf + 1));
            if ((parseInt >= 0 || parseInt <= -7) && (parseInt < 0 || parseInt >= 21)) {
                return format.replace("E-", "e-").replace("E", "e+");
            }
            return bigDecimal.toPlainString();
        } else if (d6.doubleValue() > 0.0d) {
            return "Infinity";
        } else {
            return "-Infinity";
        }
    }

    public final C2083n n(String str, D0 d02, ArrayList arrayList) {
        if ("toString".equals(str)) {
            return new C2098q(j());
        }
        String j = j();
        throw new IllegalArgumentException(j + "." + str + " is not a function.");
    }

    public final C2083n t() {
        return new C2048g(this.f18435r);
    }

    public final String toString() {
        return j();
    }
}
