package p000;

import android.view.animation.Interpolator;

/* loaded from: classes.dex */
public abstract class g2 implements Interpolator {

    /* renamed from: a */
    public final float[] f1427a;

    /* renamed from: b */
    public final float f1428b;

    public g2(float[] fArr) {
        this.f1427a = fArr;
        this.f1428b = 1.0f / (fArr.length - 1);
    }

    @Override // android.animation.TimeInterpolator
    public float getInterpolation(float f) {
        if (f >= 1.0f) {
            return 1.0f;
        }
        if (f <= 0.0f) {
            return 0.0f;
        }
        float[] fArr = this.f1427a;
        int min = Math.min((int) ((fArr.length - 1) * f), fArr.length - 2);
        float f2 = this.f1428b;
        float f3 = (f - (min * f2)) / f2;
        float[] fArr2 = this.f1427a;
        return fArr2[min] + (f3 * (fArr2[min + 1] - fArr2[min]));
    }
}
