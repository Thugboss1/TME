// 
// Decompiled by Procyon v0.6.0
// 

package binnie.extratrees.blocks.wood;

import forestry.arboriculture.blocks.PropertyWoodType;
import binnie.extratrees.blocks.property.PropertyETWoodType;
import java.util.ArrayList;
import java.util.List;
import forestry.api.arboriculture.IWoodType;
import forestry.arboriculture.IWoodTyped;
import binnie.extratrees.wood.WoodManager;
import net.minecraft.util.ResourceLocation;
import binnie.extratrees.wood.EnumETLog;
import forestry.arboriculture.blocks.BlockForestrySlab;

public abstract class BlockETSlab extends BlockForestrySlab<EnumETLog>
{
    private BlockETSlab(final boolean fireproof, final int blockNumber) {
        super(fireproof, blockNumber);
        String name = "slabs.";
        if (fireproof) {
            name += "fireproof.";
        }
        if (this.func_176552_j()) {
            name += "double.";
        }
        name += blockNumber;
        this.setRegistryName(new ResourceLocation("extratrees", name));
        this.func_149663_c(name);
    }
    
    public String func_150002_b(final int meta) {
        final EnumETLog woodType = this.getWoodType(meta);
        return WoodManager.getDisplayName((IWoodTyped)this, (IWoodType)woodType);
    }
    
    public static List<BlockETSlab> create(final boolean fireproof, final boolean doubleSlab) {
        final List<BlockETSlab> blocks = new ArrayList<BlockETSlab>();
        final PropertyETWoodType[] variants = PropertyETWoodType.create("variant", 8, false);
        for (int i = 0; i < variants.length; ++i) {
            final PropertyETWoodType variant = variants[i];
            final BlockETSlab block = new BlockETSlab(fireproof, i) {
                public PropertyETWoodType getVariant() {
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
    
    public EnumETLog getWoodType(int meta) {
        meta &= 0xFFFFFFF7;
        final int variantCount = this.getVariant().func_177700_c().size();
        final int variantMeta = meta % variantCount + this.getBlockNumber() * 8;
        return EnumETLog.byMetadata(variantMeta);
    }
}
