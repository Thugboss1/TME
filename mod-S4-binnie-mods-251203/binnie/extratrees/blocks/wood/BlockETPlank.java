// 
// Decompiled by Procyon v0.6.0
// 

package binnie.extratrees.blocks.wood;

import forestry.api.arboriculture.IWoodType;
import forestry.arboriculture.blocks.PropertyWoodType;
import binnie.extratrees.blocks.property.PropertyETWoodType;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.util.ResourceLocation;
import binnie.extratrees.wood.EnumETLog;
import forestry.arboriculture.blocks.BlockForestryPlanks;

public abstract class BlockETPlank extends BlockForestryPlanks<EnumETLog>
{
    private BlockETPlank(final boolean fireproof, final int blockNumber) {
        super(fireproof, blockNumber);
        String name = "planks.";
        if (fireproof) {
            name += "fireproof.";
        }
        name += blockNumber;
        this.setRegistryName(new ResourceLocation("extratrees", name));
        this.func_149663_c(name);
    }
    
    public static List<BlockETPlank> create(final boolean fireproof) {
        final List<BlockETPlank> blocks = new ArrayList<BlockETPlank>();
        final PropertyETWoodType[] variants = PropertyETWoodType.create("variant", 16, false);
        for (int i = 0; i < variants.length; ++i) {
            final PropertyETWoodType variant = variants[i];
            final BlockETPlank block = new BlockETPlank(fireproof, i) {
                public PropertyETWoodType getVariant() {
                    return variant;
                }
            };
            blocks.add(block);
        }
        return blocks;
    }
    
    public EnumETLog getWoodType(final int meta) {
        final int variantCount = this.getVariant().func_177700_c().size();
        final int variantMeta = meta % variantCount + this.getBlockNumber() * 16;
        return EnumETLog.byMetadata(variantMeta);
    }
}
