// 
// Decompiled by Procyon v0.6.0
// 

package forestry.arboriculture.blocks;

import forestry.api.arboriculture.IWoodType;
import java.util.ArrayList;
import java.util.List;
import forestry.api.arboriculture.EnumVanillaWoodType;

public abstract class BlockFireproofVanillaLog extends BlockForestryLog<EnumVanillaWoodType>
{
    public static List<BlockFireproofVanillaLog> create() {
        final List<BlockFireproofVanillaLog> blocks = new ArrayList<BlockFireproofVanillaLog>();
        final PropertyVanillaWoodType[] variants = PropertyVanillaWoodType.create("variant", 4);
        for (int i = 0; i < variants.length; ++i) {
            final PropertyVanillaWoodType variant = variants[i];
            final BlockFireproofVanillaLog block = new BlockFireproofVanillaLog(i) {
                @Override
                public PropertyVanillaWoodType getVariant() {
                    return variant;
                }
            };
            blocks.add(block);
        }
        return blocks;
    }
    
    private BlockFireproofVanillaLog(final int blockNumber) {
        super(true, blockNumber);
    }
    
    @Override
    public EnumVanillaWoodType getWoodType(final int meta) {
        final int variantCount = this.getVariant().func_177700_c().size();
        final int variantMeta = meta % variantCount + this.getBlockNumber() * 4;
        return EnumVanillaWoodType.byMetadata(variantMeta);
    }
}
