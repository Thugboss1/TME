// 
// Decompiled by Procyon v0.6.0
// 

package pl.asie.foamfix.shared;

import java.util.function.BooleanSupplier;

public class FoamFixShared
{
    public static final String MOD_NAME_IDPATCH = "JustEnoughIDs/NotEnoughIDs";
    public static final String MOD_NAME_SPONGE = "SpongeForge";
    public static final FoamFixConfig config;
    public static boolean isCoremod;
    public static int ramSaved;
    private static Boolean idPatchModPresent;
    private static Boolean spongePresent;
    
    public static boolean emitWarningIfPresent(final String featureName, final BooleanSupplier supplier, final String modName) {
        if (supplier.getAsBoolean()) {
            System.err.println(featureName + " has been force-disabled - " + modName + " detected!");
            return true;
        }
        return false;
    }
    
    public static boolean hasIdPatch() {
        if (FoamFixShared.idPatchModPresent == null) {
            try {
                FoamFixShared.idPatchModPresent = (Class.forName("org.dimdev.jeid.JEIDLoadingPlugin") != null);
            }
            catch (final ClassNotFoundException e) {
                try {
                    FoamFixShared.idPatchModPresent = (Class.forName("ru.fewizz.neid.Neid") != null);
                }
                catch (final ClassNotFoundException ee) {
                    FoamFixShared.idPatchModPresent = false;
                }
            }
        }
        return false;
    }
    
    public static boolean hasSponge() {
        if (FoamFixShared.spongePresent == null) {
            try {
                FoamFixShared.spongePresent = (Class.forName("org.spongepowered.mod.SpongeCoremod") != null);
            }
            catch (final ClassNotFoundException e) {
                FoamFixShared.spongePresent = false;
            }
        }
        return FoamFixShared.spongePresent;
    }
    
    public static boolean hasOptifine() {
        try {
            return Class.forName("optifine.OptiFineTweaker") != null;
        }
        catch (final ClassNotFoundException e) {
            return false;
        }
    }
    
    static {
        config = new FoamFixConfig();
        FoamFixShared.isCoremod = false;
        FoamFixShared.ramSaved = 0;
    }
}
