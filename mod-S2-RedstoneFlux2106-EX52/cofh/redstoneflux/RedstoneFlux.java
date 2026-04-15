// 
// Decompiled by Procyon v0.6.0
// 

package cofh.redstoneflux;

import cofh.redstoneflux.internal.OldAPIChecker;
import net.minecraftforge.fml.common.event.FMLPreInitializationEvent;
import net.minecraftforge.fml.common.Mod;

@Mod(modid = "redstoneflux", name = "Redstone Flux", version = "2.1.0", certificateFingerprint = "8a6abf2cb9e141b866580d369ba6548732eff25f", acceptedMinecraftVersions = "[1.12]")
public class RedstoneFlux
{
    @Mod.EventHandler
    public void preInit(final FMLPreInitializationEvent event) {
        OldAPIChecker.check();
    }
}
