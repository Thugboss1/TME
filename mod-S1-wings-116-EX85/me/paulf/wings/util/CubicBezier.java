// 
// Decompiled by Procyon v0.6.0
// 

package me.paulf.wings.util;

public final class CubicBezier
{
    private static final float NEWTON_ITERATIONS = 4.0f;
    private static final float NEWTON_MIN_SLOPE = 0.001f;
    private static final float SUBDIVISION_PRECISION = 1.0E-7f;
    private static final float SUBDIVISION_MAX_ITERATIONS = 10.0f;
    private static final int SPLINE_TABLE_SIZE = 11;
    private static final float SAMPLE_STEP_SIZE = 0.1f;
    private final float x1;
    private final float y1;
    private final float x2;
    private final float y2;
    private final float[] sampleValues;
    
    public CubicBezier(final float x1, final float y1, final float x2, final float y2) {
        this(x1, y1, x2, y2, createSampleValues(x1, x2));
    }
    
    private CubicBezier(final float x1, final float y1, final float x2, final float y2, final float[] sampleValues) {
        this.x1 = x1;
        this.y1 = y1;
        this.x2 = x2;
        this.y2 = y2;
        this.sampleValues = sampleValues;
    }
    
    public float eval(final float x) {
        if (this.x1 == this.y1 && this.x2 == this.y2) {
            return x;
        }
        if (x == 0.0f) {
            return 0.0f;
        }
        if (x == 1.0f) {
            return 1.0f;
        }
        return calcBezier(this.getTForX(x), this.y1, this.y2);
    }
    
    private float getTForX(final float x) {
        float intervalStart = 0.0f;
        int currentSample = 1;
        final int lastSample = 10;
        while (currentSample != 10 && this.sampleValues[currentSample] <= x) {
            intervalStart += 0.1f;
            ++currentSample;
        }
        --currentSample;
        final float slope = this.sampleValues[currentSample + 1] - this.sampleValues[currentSample];
        final float dist = (x - this.sampleValues[currentSample]) / slope;
        final float guessForT = intervalStart + dist * 0.1f;
        final float initialSlope = getSlope(guessForT, this.x1, this.x2);
        if (initialSlope >= 0.001f) {
            return newtonRaphsonIterate(x, guessForT, this.x1, this.x2);
        }
        if (initialSlope == 0.0f) {
            return guessForT;
        }
        return binarySubdivide(x, intervalStart, intervalStart + 0.1f, this.x1, this.x2);
    }
    
    private static float binarySubdivide(final float x, float a, float b, final float x1, final float x2) {
        int i = 0;
        float currentX;
        float currentT;
        do {
            currentT = a + (b - a) / 2.0f;
            currentX = calcBezier(currentT, x1, x2) - x;
            if (currentX > 0.0f) {
                b = currentT;
            }
            else {
                a = currentT;
            }
        } while (Math.abs(currentX) > 1.0E-7f && ++i < 10.0f);
        return currentT;
    }
    
    private static float newtonRaphsonIterate(final float x, float guessT, final float x1, final float x2) {
        for (int i = 0; i < 4.0f; ++i) {
            final float currentSlope = getSlope(guessT, x1, x2);
            if (currentSlope == 0.0f) {
                return guessT;
            }
            final float currentX = calcBezier(guessT, x1, x2) - x;
            guessT -= currentX / currentSlope;
        }
        return guessT;
    }
    
    private static float calcBezier(final float t, final float a1, final float a2) {
        return ((getA(a1, a2) * t + getB(a1, a2)) * t + getC(a1)) * t;
    }
    
    private static float getSlope(final float t, final float a1, final float a2) {
        return 3.0f * getA(a1, a2) * t * t + 2.0f * getB(a1, a2) * t + getC(a1);
    }
    
    private static float getA(final float a1, final float a2) {
        return 1.0f - 3.0f * a2 + 3.0f * a1;
    }
    
    private static float getB(final float a1, final float a2) {
        return 3.0f * a2 - 6.0f * a1;
    }
    
    private static float getC(final float a1) {
        return 3.0f * a1;
    }
    
    private static float[] createSampleValues(final float x1, final float x2) {
        final float[] sampleValues = new float[11];
        for (int i = 0; i < 11; ++i) {
            sampleValues[i] = calcBezier(i * 0.1f, x1, x2);
        }
        return sampleValues;
    }
}
