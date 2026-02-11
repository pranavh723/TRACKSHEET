package io.flutter.plugins.imagepicker;

import A.d;
import M.c;
import a0.h;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.util.Log;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;

class ImageResizer {
    private final Context context;
    private final ExifDataCopier exifDataCopier;

    public ImageResizer(Context context2, ExifDataCopier exifDataCopier2) {
        this.context = context2;
        this.exifDataCopier = exifDataCopier2;
    }

    private int calculateSampleSize(BitmapFactory.Options options, int i6, int i7) {
        int i8 = options.outHeight;
        int i9 = options.outWidth;
        int i10 = 1;
        if (i8 <= i7 && i9 <= i6) {
            return 1;
        }
        int i11 = i8 / 2;
        int i12 = i9 / 2;
        while (i11 / i10 >= i7 && i12 / i10 >= i6) {
            i10 *= 2;
        }
        return i10;
    }

    private c calculateTargetSize(double d6, double d7, Double d8, Double d9) {
        boolean z3;
        boolean z6;
        double d10;
        double d11;
        boolean z7;
        double d12 = d6;
        double d13 = d7;
        double d14 = d12 / d13;
        boolean z8 = false;
        if (d8 != null) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (d9 != null) {
            z6 = true;
        } else {
            z6 = false;
        }
        if (z3) {
            d10 = Math.min(d12, (double) Math.round(d8.doubleValue()));
        } else {
            d10 = d12;
        }
        if (z6) {
            d11 = Math.min(d13, (double) Math.round(d9.doubleValue()));
        } else {
            d11 = d13;
        }
        if (!z3 || d8.doubleValue() >= d12) {
            z7 = false;
        } else {
            z7 = true;
        }
        if (z6 && d9.doubleValue() < d13) {
            z8 = true;
        }
        if (z7 || z8) {
            double d15 = d11 * d14;
            double d16 = d10 / d14;
            if (d16 > d11) {
                d10 = (double) Math.round(d15);
            } else {
                d11 = (double) Math.round(d16);
            }
        }
        return new c((float) d10, (float) d11);
    }

    private void copyExif(String str, String str2) {
        try {
            this.exifDataCopier.copyExif(new h(str), new h(str2));
        } catch (Exception e4) {
            Log.e("ImageResizer", "Error preserving Exif data on selected image: " + e4);
        }
    }

    private File createFile(File file, String str) {
        File file2 = new File(file, str);
        if (!file2.getParentFile().exists()) {
            file2.getParentFile().mkdirs();
        }
        return file2;
    }

    private File createImageOnExternalDirectory(String str, Bitmap bitmap, int i6) {
        Bitmap.CompressFormat compressFormat;
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        boolean hasAlpha = bitmap.hasAlpha();
        if (hasAlpha) {
            Log.d("ImageResizer", "image_picker: compressing is not supported for type PNG. Returning the image with original quality");
        }
        if (hasAlpha) {
            compressFormat = Bitmap.CompressFormat.PNG;
        } else {
            compressFormat = Bitmap.CompressFormat.JPEG;
        }
        bitmap.compress(compressFormat, i6, byteArrayOutputStream);
        File createFile = createFile(this.context.getCacheDir(), str);
        FileOutputStream createOutputStream = createOutputStream(createFile);
        createOutputStream.write(byteArrayOutputStream.toByteArray());
        createOutputStream.close();
        return createFile;
    }

    private FileOutputStream createOutputStream(File file) {
        return new FileOutputStream(file);
    }

    private Bitmap createScaledBitmap(Bitmap bitmap, int i6, int i7, boolean z3) {
        return Bitmap.createScaledBitmap(bitmap, i6, i7, z3);
    }

    private Bitmap decodeFile(String str, BitmapFactory.Options options) {
        return BitmapFactory.decodeFile(str, options);
    }

    private File resizedImage(Bitmap bitmap, Double d6, Double d7, int i6, String str) {
        return createImageOnExternalDirectory(d.j("/scaled_", str), createScaledBitmap(bitmap, d6.intValue(), d7.intValue(), false), i6);
    }

    public c readFileDimensions(String str) {
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inJustDecodeBounds = true;
        decodeFile(str, options);
        return new c((float) options.outWidth, (float) options.outHeight);
    }

    public String resizeImageIfNeeded(String str, Double d6, Double d7, int i6) {
        c readFileDimensions = readFileDimensions(str);
        if (readFileDimensions.f2840a != -1.0f) {
            float f6 = readFileDimensions.f2841b;
            if (f6 != -1.0f) {
                if (d6 == null && d7 == null && i6 >= 100) {
                    return str;
                }
                try {
                    String[] split = str.split("/");
                    String str2 = split[split.length - 1];
                    try {
                        c calculateTargetSize = calculateTargetSize((double) readFileDimensions.f2840a, (double) f6, d6, d7);
                        BitmapFactory.Options options = new BitmapFactory.Options();
                        float f7 = calculateTargetSize.f2840a;
                        float f8 = calculateTargetSize.f2841b;
                        options.inSampleSize = calculateSampleSize(options, (int) f7, (int) f8);
                        Bitmap decodeFile = decodeFile(str, options);
                        if (decodeFile == null) {
                            return str;
                        }
                        try {
                            File resizedImage = resizedImage(decodeFile, Double.valueOf((double) calculateTargetSize.f2840a), Double.valueOf((double) f8), i6, str2);
                            copyExif(str, resizedImage.getPath());
                            return resizedImage.getPath();
                        } catch (IOException e4) {
                            e = e4;
                            throw new RuntimeException(e);
                        }
                    } catch (IOException e6) {
                        e = e6;
                        throw new RuntimeException(e);
                    }
                } catch (IOException e7) {
                    e = e7;
                    throw new RuntimeException(e);
                }
            }
        }
        return str;
    }
}
