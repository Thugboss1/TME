// 
// Decompiled by Procyon v0.6.0
// 

package appeng.util.item;

import java.util.Iterator;
import net.minecraft.init.Items;
import net.minecraft.item.ItemStack;
import java.util.Collection;
import java.util.HashSet;
import java.util.ArrayList;
import appeng.api.storage.data.IAEItemStack;
import java.util.Set;
import java.util.List;

public class OreReference
{
    private final List<String> otherOptions;
    private final Set<Integer> ores;
    private List<IAEItemStack> aeOtherOptions;
    
    public OreReference() {
        this.otherOptions = new ArrayList<String>();
        this.ores = new HashSet<Integer>();
        this.aeOtherOptions = null;
    }
    
    Collection<String> getEquivalents() {
        return this.otherOptions;
    }
    
    List<IAEItemStack> getAEEquivalents() {
        if (this.aeOtherOptions == null) {
            this.aeOtherOptions = new ArrayList<IAEItemStack>(this.otherOptions.size());
            for (final String oreName : this.otherOptions) {
                for (final ItemStack is : OreHelper.INSTANCE.getCachedOres(oreName)) {
                    if (is.func_77973_b() != Items.field_190931_a) {
                        this.aeOtherOptions.add(AEItemStack.fromItemStack(is));
                    }
                }
            }
        }
        return this.aeOtherOptions;
    }
    
    Collection<Integer> getOres() {
        return this.ores;
    }
}
