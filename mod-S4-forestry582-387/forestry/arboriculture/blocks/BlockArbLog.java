// 
// Decompiled by Procyon v0.6.0
// 

package forestry.arboriculture.blocks;

import forestry.api.arboriculture.IWoodType;
import java.util.ArrayList;
import java.util.List;
import forestry.api.arboriculture.EnumForestryWoodType;

public abstract class BlockArbLog extends BlockForestryLog<EnumForestryWoodType>
{
    public static List<BlockArbLog> create(final boolean fireproof) {
        final List<BlockArbLog> blocks = new ArrayList<BlockArbLog>();
        final PropertyForestryWoodType[] variants = PropertyForestryWoodType.create("variant", 4);
        for (int i = 0; i < variants.length; ++i) {
            final PropertyForestryWoodType variant = variants[i];
            final BlockArbLog block = new BlockArbLog(fireproof, i) {
                @Override
                public PropertyForestryWoodType getVariant() {
                    return variant;
                }
            };
            blocks.add(block);
        }
        return blocks;
    }
    
    private BlockArbLog(final boolean fireproof, final int blockNumber) {
        super(fireproof, blockNumber);
    }
    
    @Override
    public EnumForestryWoodType getWoodType(final int meta) {
        final int variantCount = this.getVariant().func_177700_c().size();
        final int variantMeta = meta % variantCount + this.getBlockNumber() * 4;
        return EnumForestryWoodType.byMetadata(variantMeta);
    }
}
