// 
// Decompiled by Procyon v0.6.0
// 

package hellfirepvp.modularmachinery.common.base;

import net.minecraftforge.fml.common.Loader;

public enum Mods
{
    CRAFTTWEAKER("crafttweaker"), 
    JEI("jei"), 
    GREGTECH("gregtech"), 
    DRACONICEVOLUTION("draconicevolution"), 
    REDSTONEFLUXAPI("redstoneflux"), 
    MEKANISM("mekanism"), 
    IC2("ic2");
    
    public final String modid;
    private final boolean loaded;
    
    private Mods(final String modName) {
        this.modid = modName;
        this.loaded = Loader.isModLoaded(this.modid);
    }
    
    public boolean isPresent() {
        return this.loaded;
    }
}
