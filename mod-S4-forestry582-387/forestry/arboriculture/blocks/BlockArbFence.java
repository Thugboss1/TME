// 
// Decompiled by Procyon v0.6.0
// 

package forestry.arboriculture.blocks;

import forestry.api.arboriculture.IWoodType;
import java.util.ArrayList;
import java.util.List;
import forestry.api.core.IStateMapperRegister;
import forestry.api.core.IItemModelRegister;
import forestry.arboriculture.IWoodTyped;
import forestry.api.arboriculture.EnumForestryWoodType;

public abstract class BlockArbFence extends BlockForestryFence<EnumForestryWoodType> implements IWoodTyped, IItemModelRegister, IStateMapperRegister
{
    public static List<BlockArbFence> create(final boolean fireproof) {
        final List<BlockArbFence> blocks = new ArrayList<BlockArbFence>();
        final PropertyForestryWoodType[] variants = PropertyForestryWoodType.create("variant", 16);
        for (int i = 0; i < variants.length; ++i) {
            final PropertyForestryWoodType variant = variants[i];
            final BlockArbFence block = new BlockArbFence(fireproof, i) {
                @Override
                public PropertyForestryWoodType getVariant() {
                    return variant;
                }
            };
            blocks.add(block);
        }
        return blocks;
    }
    
    private BlockArbFence(final boolean fireproof, final int blockNumber) {
        super(fireproof, blockNumber);
    }
    
    @Override
    public EnumForestryWoodType getWoodType(final int meta) {
        final int variantCount = this.getVariant().func_177700_c().size();
        final int variantMeta = meta % variantCount + this.getBlockNumber() * 16;
        return EnumForestryWoodType.byMetadata(variantMeta);
    }
}
