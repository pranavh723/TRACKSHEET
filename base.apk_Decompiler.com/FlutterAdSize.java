package io.flutter.plugins.googlemobileads;

import F1.j;
import Q1.e;
import android.content.Context;

class FlutterAdSize {
    final int height;
    final j size;
    final int width;

    public static class AdSizeFactory {
        public j getCurrentOrientationAnchoredAdaptiveBannerAdSize(Context context, int i6) {
            j jVar = j.f1930i;
            j g6 = e.g(context, i6, 0);
            g6.f1936d = true;
            return g6;
        }

        public j getCurrentOrientationInlineAdaptiveBannerAdSize(Context context, int i6) {
            j jVar = j.f1930i;
            int e4 = e.e(context, 0);
            if (e4 == -1) {
                return j.f1932l;
            }
            j jVar2 = new j(i6, 0);
            jVar2.f1938f = e4;
            jVar2.f1937e = true;
            return jVar2;
        }

        public j getInlineAdaptiveBannerAdSize(int i6, int i7) {
            j jVar = new j(i6, 0);
            jVar.f1938f = i7;
            jVar.f1937e = true;
            if (i7 < 32) {
                Q1.j.i("The maximum height set for the inline adaptive ad size was " + i7 + " dp, which is below the minimum recommended value of 32 dp.");
            }
            return jVar;
        }

        public j getLandscapeAnchoredAdaptiveBannerAdSize(Context context, int i6) {
            j jVar = j.f1930i;
            j g6 = e.g(context, i6, 2);
            g6.f1936d = true;
            return g6;
        }

        public j getLandscapeInlineAdaptiveBannerAdSize(Context context, int i6) {
            j jVar = j.f1930i;
            int e4 = e.e(context, 2);
            j jVar2 = new j(i6, 0);
            if (e4 == -1) {
                return j.f1932l;
            }
            jVar2.f1938f = e4;
            jVar2.f1937e = true;
            return jVar2;
        }

        public j getPortraitAnchoredAdaptiveBannerAdSize(Context context, int i6) {
            j jVar = j.f1930i;
            j g6 = e.g(context, i6, 1);
            g6.f1936d = true;
            return g6;
        }

        public j getPortraitInlineAdaptiveBannerAdSize(Context context, int i6) {
            j jVar = j.f1930i;
            int e4 = e.e(context, 1);
            j jVar2 = new j(i6, 0);
            if (e4 == -1) {
                return j.f1932l;
            }
            jVar2.f1938f = e4;
            jVar2.f1937e = true;
            return jVar2;
        }
    }

    public static class AnchoredAdaptiveBannerAdSize extends FlutterAdSize {
        final String orientation;

        public AnchoredAdaptiveBannerAdSize(Context context, AdSizeFactory adSizeFactory, String str, int i6) {
            super(getAdSize(context, adSizeFactory, str, i6));
            this.orientation = str;
        }

        private static j getAdSize(Context context, AdSizeFactory adSizeFactory, String str, int i6) {
            if (str == null) {
                return adSizeFactory.getCurrentOrientationAnchoredAdaptiveBannerAdSize(context, i6);
            }
            if (str.equals("portrait")) {
                return adSizeFactory.getPortraitAnchoredAdaptiveBannerAdSize(context, i6);
            }
            if (str.equals("landscape")) {
                return adSizeFactory.getLandscapeAnchoredAdaptiveBannerAdSize(context, i6);
            }
            throw new IllegalArgumentException("Unexpected value for orientation: ".concat(str));
        }
    }

    public static class FluidAdSize extends FlutterAdSize {
        public FluidAdSize() {
            super(j.f1931k);
        }
    }

    public static class InlineAdaptiveBannerAdSize extends FlutterAdSize {
        final Integer maxHeight;
        final Integer orientation;

        public InlineAdaptiveBannerAdSize(AdSizeFactory adSizeFactory, Context context, int i6, Integer num, Integer num2) {
            super(getAdSize(adSizeFactory, context, i6, num, num2));
            this.orientation = num;
            this.maxHeight = num2;
        }

        private static j getAdSize(AdSizeFactory adSizeFactory, Context context, int i6, Integer num, Integer num2) {
            if (num != null) {
                if (num.intValue() == 0) {
                    return adSizeFactory.getPortraitInlineAdaptiveBannerAdSize(context, i6);
                }
                return adSizeFactory.getLandscapeInlineAdaptiveBannerAdSize(context, i6);
            } else if (num2 != null) {
                return adSizeFactory.getInlineAdaptiveBannerAdSize(i6, num2.intValue());
            } else {
                return adSizeFactory.getCurrentOrientationInlineAdaptiveBannerAdSize(context, i6);
            }
        }
    }

    public static class SmartBannerAdSize extends FlutterAdSize {
        public SmartBannerAdSize() {
            super(j.j);
        }
    }

    public FlutterAdSize(int i6, int i7) {
        this(new j(i6, i7));
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof FlutterAdSize)) {
            return false;
        }
        FlutterAdSize flutterAdSize = (FlutterAdSize) obj;
        if (this.width == flutterAdSize.width && this.height == flutterAdSize.height) {
            return true;
        }
        return false;
    }

    public j getAdSize() {
        return this.size;
    }

    public int hashCode() {
        return (this.width * 31) + this.height;
    }

    public FlutterAdSize(j jVar) {
        this.size = jVar;
        this.width = jVar.f1933a;
        this.height = jVar.f1934b;
    }
}
