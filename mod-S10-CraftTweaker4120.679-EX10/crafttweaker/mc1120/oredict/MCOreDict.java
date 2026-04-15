// 
// Decompiled by Procyon v0.6.0
// 

package crafttweaker.mc1120.oredict;

import java.util.function.Function;
import java.util.Arrays;
import java.util.Iterator;
import net.minecraftforge.oredict.OreDictionary;
import java.util.ArrayList;
import java.util.List;
import crafttweaker.api.minecraft.CraftTweakerMC;
import crafttweaker.api.oredict.IOreDictEntry;
import crafttweaker.api.oredict.IOreDict;

public class MCOreDict implements IOreDict
{
    @Override
    public IOreDictEntry get(final String name) {
        return CraftTweakerMC.getOreDict(name);
    }
    
    @Override
    public List<IOreDictEntry> getEntries() {
        final List<IOreDictEntry> entries = new ArrayList<IOreDictEntry>();
        for (final String key : OreDictionary.getOreNames()) {
            if (!OreDictionary.getOres(key).isEmpty()) {
                entries.add(CraftTweakerMC.getOreDict(key));
            }
        }
        return entries;
    }
    
    @Override
    public boolean contains(final String name) {
        return OreDictionary.doesOreNameExist(name);
    }
    
    @Override
    public Iterator<IOreDictEntry> iterator() {
        return Arrays.stream(OreDictionary.getOreNames()).map((Function<? super String, ?>)CraftTweakerMC::getOreDict).iterator();
    }
}
