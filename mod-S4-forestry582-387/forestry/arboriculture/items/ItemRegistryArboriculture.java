// 
// Decompiled by Procyon v0.6.0
// 

package forestry.arboriculture.items;

import net.minecraftforge.oredict.OreDictionary;
import forestry.api.arboriculture.EnumGermlingType;
import forestry.core.items.ItemRegistry;

public class ItemRegistryArboriculture extends ItemRegistry
{
    public final ItemGermlingGE sapling;
    public final ItemGermlingGE pollenFertile;
    public final ItemGrafter grafter;
    public final ItemGrafter grafterProven;
    
    public ItemRegistryArboriculture() {
        this.sapling = ItemRegistry.registerItem(new ItemGermlingGE(EnumGermlingType.SAPLING), "sapling");
        OreDictionary.registerOre("treeSapling", this.sapling.getWildcard());
        this.pollenFertile = ItemRegistry.registerItem(new ItemGermlingGE(EnumGermlingType.POLLEN), "pollen_fertile");
        this.grafter = ItemRegistry.registerItem(new ItemGrafter(9), "grafter");
        this.grafterProven = ItemRegistry.registerItem(new ItemGrafter(149), "grafter_proven");
    }
}
