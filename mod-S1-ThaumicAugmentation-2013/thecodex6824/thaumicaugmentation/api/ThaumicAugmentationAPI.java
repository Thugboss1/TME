// 
// Decompiled by Procyon v0.6.0
// 

package thecodex6824.thaumicaugmentation.api;

public final class ThaumicAugmentationAPI
{
    private static boolean coremodReady;
    public static final String MODID = "thaumicaugmentation";
    public static final String NAME = "Thaumic Augmentation";
    public static final String PROVIDES = "thaumicaugmentationapi";
    public static final String API_VERSION = "2.0.13";
    
    private ThaumicAugmentationAPI() {
    }
    
    public static void setCoremodAvailable() {
        ThaumicAugmentationAPI.coremodReady = true;
    }
    
    public static boolean isCoremodAvailable() {
        return ThaumicAugmentationAPI.coremodReady;
    }
}
