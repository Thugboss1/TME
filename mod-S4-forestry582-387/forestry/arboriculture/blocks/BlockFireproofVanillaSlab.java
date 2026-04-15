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
import forestry.api.arboriculture.EnumVanillaWoodType;

public abstract class BlockFireproofVanillaSlab extends BlockForestrySlab<EnumVanillaWoodType> implements IWoodTyped, IItemModelRegister, IStateMapperRegister
{
    public static List<BlockFireproofVanillaSlab> create(final boolean doubleSlab) {
        final List<BlockFireproofVanillaSlab> blocks = new ArrayList<BlockFireproofVanillaSlab>();
        final PropertyVanillaWoodType[] variants = PropertyVanillaWoodType.create("variant", 8);
        for (int i = 0; i < variants.length; ++i) {
            final PropertyVanillaWoodType variant = variants[i];
            final BlockFireproofVanillaSlab block = new BlockFireproofVanillaSlab(i) {
                @Override
                public PropertyVanillaWoodType getVariant() {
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
    
    private BlockFireproofVanillaSlab(final int blockNumber) {
        super(true, blockNumber);
    }
    
    @Override
    public EnumVanillaWoodType getWoodType(int meta) {
        meta &= 0xFFFFFFF7;
        final int variantCount = this.getVariant().func_177700_c().size();
        final int variantMeta = meta % variantCount + this.getBlockNumber() * 8;
        return EnumVanillaWoodType.byMetadata(variantMeta);
    }
}
