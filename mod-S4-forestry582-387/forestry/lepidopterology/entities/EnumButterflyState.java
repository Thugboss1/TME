// 
// Decompiled by Procyon v0.6.0
// 

package forestry.lepidopterology.entities;

public enum EnumButterflyState
{
    FLYING(true), 
    GLIDING(true), 
    RISING(true), 
    RESTING(false), 
    HOVER(false);
    
    public static final EnumButterflyState[] VALUES;
    public final boolean doesMovement;
    
    private EnumButterflyState(final boolean doesMovement) {
        this.doesMovement = doesMovement;
    }
    
    public float getWingFlap(final EntityButterfly entity, final long offset, final float partialTicktime) {
        if (this == EnumButterflyState.RESTING || this == EnumButterflyState.HOVER) {
            final long systemTime = System.currentTimeMillis();
            final long flapping = systemTime + offset;
            final float flap = flapping % 1000L / 1000.0f;
            return getIrregularWingYaw(flapping, flap);
        }
        return entity.field_70173_aa + partialTicktime;
    }
    
    public static float getIrregularWingYaw(final long flapping, float flap) {
        final long irregular = flapping / 1024L;
        float wingYaw;
        if (irregular % 11L == 0L) {
            wingYaw = 0.75f;
        }
        else {
            if (irregular % 7L == 0L) {
                flap *= 4.0f;
                flap %= 1.0f;
            }
            else if (irregular % 19L == 0L) {
                flap *= 6.0f;
                flap %= 1.0f;
            }
            wingYaw = getRegularWingYaw(flap);
        }
        return wingYaw;
    }
    
    private static float getRegularWingYaw(final float flap) {
        return (flap < 0.5) ? (0.75f + flap) : (1.75f - flap);
    }
    
    static {
        VALUES = values();
    }
}
