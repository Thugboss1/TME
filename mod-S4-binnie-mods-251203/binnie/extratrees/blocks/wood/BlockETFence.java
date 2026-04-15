// 
// Decompiled by Procyon v0.6.0
// 

package binnie.extratrees.blocks.wood;

import forestry.arboriculture.blocks.PropertyWoodType;
import forestry.api.arboriculture.IWoodType;
import binnie.extratrees.blocks.property.PropertyETWoodType;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.util.ResourceLocation;
import forestry.api.core.IStateMapperRegister;
import forestry.api.core.IItemModelRegister;
import forestry.arboriculture.IWoodTyped;
import binnie.extratrees.wood.EnumETLog;
import forestry.arboriculture.blocks.BlockForestryFence;

public abstract class BlockETFence extends BlockForestryFence<EnumETLog> implements IWoodTyped, IItemModelRegister, IStateMapperRegister
{
    private BlockETFence(final boolean fireproof, final int blockNumber) {
        super(fireproof, blockNumber);
        String name = "fences.";
        if (fireproof) {
            name += "fireproof.";
        }
        name += blockNumber;
        this.setRegistryName(new ResourceLocation("extratrees", name));
        this.func_149663_c(name);
    }
    
    public static List<BlockETFence> create(final boolean fireproof) {
        final List<BlockETFence> blocks = new ArrayList<BlockETFence>();
        final PropertyETWoodType[] variants = PropertyETWoodType.create("variant", 16);
        for (int i = 0; i < variants.length; ++i) {
            final PropertyETWoodType variant = variants[i];
            final BlockETFence block = new BlockETFence(fireproof, i) {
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
