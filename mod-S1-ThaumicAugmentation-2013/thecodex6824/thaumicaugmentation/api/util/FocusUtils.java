// 
// Decompiled by Procyon v0.6.0
// 

package thecodex6824.thaumicaugmentation.api.util;

import net.minecraftforge.fml.common.FMLCommonHandler;
import thaumcraft.api.casters.FocusPackage;
import java.lang.reflect.Field;

public final class FocusUtils
{
    private static final Field PACKAGE_POWER;
    
    private FocusUtils() {
    }
    
    public static void setPackagePower(final FocusPackage fPackage, final float newPower) {
        try {
            FocusUtils.PACKAGE_POWER.setFloat(fPackage, newPower);
        }
        catch (final Exception ex) {
            FMLCommonHandler.instance().raiseException((Throwable)ex, "Failed to set Thaumcraft's FocusPackage#power", true);
        }
    }
    
    public static float getPackagePower(final FocusPackage fPackage) {
        return fPackage.getPower();
    }
    
    static {
        Field f = null;
        try {
            f = FocusPackage.class.getDeclaredField("power");
            f.setAccessible(true);
        }
        catch (final Exception ex) {
            FMLCommonHandler.instance().raiseException((Throwable)ex, "Failed to access Thaumcraft's FocusPackage#power", true);
        }
        PACKAGE_POWER = f;
    }
}
