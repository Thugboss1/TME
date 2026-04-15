// 
// Decompiled by Procyon v0.6.0
// 

package crafttweaker.mc1120.mods;

import java.util.List;
import stanhebben.zenscript.util.MappingIterator;
import java.util.Iterator;
import net.minecraftforge.fml.common.ModContainer;
import crafttweaker.api.mods.IMod;
import net.minecraftforge.fml.common.Loader;
import crafttweaker.api.mods.ILoadedMods;

public class MCLoadedMods implements ILoadedMods
{
    @Override
    public boolean contains(final String name) {
        return Loader.isModLoaded(name);
    }
    
    @Override
    public IMod get(final String name) {
        for (final ModContainer mod : Loader.instance().getActiveModList()) {
            if (mod.getModId().equals(name)) {
                return new MCMod(mod);
            }
        }
        return null;
    }
    
    @Override
    public Iterator<IMod> iterator() {
        final List<ModContainer> mods = Loader.instance().getActiveModList();
        return new MappingIterator<ModContainer, IMod>(mods.iterator()) {
            @Override
            public IMod map(final ModContainer value) {
                return new MCMod(value);
            }
        };
    }
}
