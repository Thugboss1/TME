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

public abstract class BlockArbSlab extends BlockForestrySlab<EnumForestryWoodType> implements IWoodTyped, IItemModelRegister, IStateMapperRegister
{
    public static List<BlockArbSlab> create(final boolean fireproof, final boolean doubleSlab) {
        final List<BlockArbSlab> blocks = new ArrayList<BlockArbSlab>();
        final PropertyForestryWoodType[] variants = PropertyForestryWoodType.create("variant", 8);
        for (int i = 0; i < variants.length; ++i) {
            final PropertyForestryWoodType variant = variants[i];
            final BlockArbSlab block = new BlockArbSlab(fireproof, i) {
                @Override
                public PropertyForestryWoodType getVariant() {
                    return variant;
                }
                
                public boolean func_176552_j() {
                    return doubleSlab;
                }
            };
            blocks.add(block);
        }
        return blocks;
    }
    
    private BlockArbSlab(final boolean fireproof, final int blockNumber) {
        super(fireproof, blockNumber);
    }
    
    @Override
    public EnumForestryWoodType getWoodType(int meta) {
        meta &= 0xFFFFFFF7;
        final int variantCount = this.getVariant().func_177700_c().size();
        final int variantMeta = meta % variantCount + this.getBlockNumber() * 8;
        return EnumForestryWoodType.byMetadata(variantMeta);
    }
}
