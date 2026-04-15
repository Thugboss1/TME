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
import forestry.arboriculture.blocks.BlockForestryLog;

public abstract class BlockETLog extends BlockForestryLog<EnumETLog>
{
    private BlockETLog(final boolean fireproof, final int blockNumber) {
        super(fireproof, blockNumber);
        String name = "logs.";
        if (fireproof) {
            name += "fireproof.";
        }
        name += blockNumber;
        this.setRegistryName(new ResourceLocation("extratrees", name));
        this.func_149663_c(name);
    }
    
    public static List<BlockETLog> create(final boolean fireproof) {
        final List<BlockETLog> blocks = new ArrayList<BlockETLog>();
        final PropertyETWoodType[] variants = PropertyETWoodType.create("variant", 4, true);
        for (int i = 0; i < variants.length; ++i) {
            final PropertyETWoodType variant = variants[i];
            final BlockETLog block = new BlockETLog(fireproof, i) {
                public PropertyWoodType<EnumETLog> getVariant() {
                    return variant;
                }
            };
            blocks.add(block);
        }
        return blocks;
    }
    
    public EnumETLog getWoodType(final int meta) {
        final int variantCount = this.getVariant().func_177700_c().size();
        final int variantMeta = meta % variantCount + this.getBlockNumber() * 4;
        return EnumETLog.byMetadata(variantMeta);
    }
}
