// 
// Decompiled by Procyon v0.6.0
// 

package arcaratus.bloodarsenal.block;

import net.minecraft.util.EnumBlockRenderType;
import net.minecraft.block.state.IBlockState;
import net.minecraft.block.SoundType;
import arcaratus.bloodarsenal.BloodArsenal;
import WayofTime.bloodmagic.client.IVariantProvider;
import net.minecraft.block.BlockTorch;

public class BlockBloodTorch extends BlockTorch implements IVariantProvider, IBABlock
{
    public BlockBloodTorch(final String name) {
        this.func_149663_c("bloodarsenal." + name);
        this.setRegistryName(name);
        this.func_149647_a(BloodArsenal.TAB_BLOOD_ARSENAL);
        this.func_149711_c(0.0f);
        this.func_149715_a(1.0f);
        this.func_149675_a(true);
        this.func_149672_a(SoundType.field_185848_a);
    }
    
    public EnumBlockRenderType func_149645_b(final IBlockState state) {
        return EnumBlockRenderType.MODEL;
    }
}
