// 
// Decompiled by Procyon v0.6.0
// 

package thaumcraft.api.aspects;

import thaumcraft.api.ThaumcraftApi;
import java.util.Iterator;
import java.util.List;
import thaumcraft.api.ThaumcraftApiHelper;
import thaumcraft.api.internal.CommonInternals;
import net.minecraft.item.ItemStack;

public class AspectEventProxy
{
    public void registerObjectTag(final ItemStack item, AspectList aspects) {
        if (aspects == null) {
            aspects = new AspectList();
        }
        try {
            CommonInternals.objectTags.put(CommonInternals.generateUniqueItemstackId(item), aspects);
        }
        catch (final Exception ex) {}
    }
    
    public void registerObjectTag(final String oreDict, AspectList aspects) {
        if (aspects == null) {
            aspects = new AspectList();
        }
        final List<ItemStack> ores = ThaumcraftApiHelper.getOresWithWildCards(oreDict);
        if (ores != null && ores.size() > 0) {
            for (final ItemStack ore : ores) {
                try {
                    final ItemStack oc = ore.func_77946_l();
                    oc.func_190920_e(1);
                    this.registerObjectTag(oc, aspects.copy());
                }
                catch (final Exception ex) {}
            }
        }
    }
    
    public void registerComplexObjectTag(final ItemStack item, final AspectList aspects) {
        if (!ThaumcraftApi.exists(item)) {
            final AspectList tmp = AspectHelper.generateTags(item);
            if (tmp != null && tmp.size() > 0) {
                for (final Aspect tag : tmp.getAspects()) {
                    aspects.add(tag, tmp.getAmount(tag));
                }
            }
            this.registerObjectTag(item, aspects);
        }
        else {
            final AspectList tmp = AspectHelper.getObjectAspects(item);
            for (final Aspect tag : aspects.getAspects()) {
                tmp.merge(tag, tmp.getAmount(tag));
            }
            this.registerObjectTag(item, tmp);
        }
    }
    
    public void registerComplexObjectTag(final String oreDict, AspectList aspects) {
        if (aspects == null) {
            aspects = new AspectList();
        }
        final List<ItemStack> ores = ThaumcraftApiHelper.getOresWithWildCards(oreDict);
        if (ores != null && ores.size() > 0) {
            for (final ItemStack ore : ores) {
                try {
                    final ItemStack oc = ore.func_77946_l();
                    oc.func_190920_e(1);
                    this.registerComplexObjectTag(oc, aspects.copy());
                }
                catch (final Exception ex) {}
            }
        }
    }
}
