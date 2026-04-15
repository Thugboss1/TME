// 
// Decompiled by Procyon v0.6.0
// 

package forestry.arboriculture.blocks;

import forestry.api.arboriculture.IWoodType;
import java.util.ArrayList;
import java.util.List;
import forestry.api.arboriculture.EnumVanillaWoodType;

public abstract class BlockFireproofVanillaPlanks extends BlockForestryPlanks<EnumVanillaWoodType>
{
    public static List<BlockFireproofVanillaPlanks> create() {
        final List<BlockFireproofVanillaPlanks> blocks = new ArrayList<BlockFireproofVanillaPlanks>();
        final PropertyVanillaWoodType[] variants = PropertyVanillaWoodType.create("variant", 16);
        for (int i = 0; i < variants.length; ++i) {
            final PropertyVanillaWoodType variant = variants[i];
            final BlockFireproofVanillaPlanks block = new BlockFireproofVanillaPlanks(i) {
                @Override
                public PropertyVanillaWoodType getVariant() {
                    return variant;
                }
            };
            blocks.add(block);
        }
        return blocks;
    }
    
    private BlockFireproofVanillaPlanks(final int blockNumber) {
        super(true, blockNumber);
    }
    
    @Override
    public EnumVanillaWoodType getWoodType(final int meta) {
        final int variantCount = this.getVariant().func_177700_c().size();
        final int variantMeta = meta % variantCount + this.getBlockNumber() * 16;
        return EnumVanillaWoodType.byMetadata(variantMeta);
    }
}
