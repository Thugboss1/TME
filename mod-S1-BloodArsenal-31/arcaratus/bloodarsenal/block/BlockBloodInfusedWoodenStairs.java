// 
// Decompiled by Procyon v0.6.0
// 

package arcaratus.bloodarsenal.block;

import net.minecraft.block.SoundType;
import arcaratus.bloodarsenal.BloodArsenal;
import net.minecraft.block.state.IBlockState;
import WayofTime.bloodmagic.client.IVariantProvider;
import net.minecraft.block.BlockStairs;

public class BlockBloodInfusedWoodenStairs extends BlockStairs implements IVariantProvider, IBABlock
{
    public BlockBloodInfusedWoodenStairs(final IBlockState blockState, final String name) {
        super(blockState);
        this.func_149663_c("bloodarsenal." + name);
        this.setRegistryName(name);
        this.func_149647_a(BloodArsenal.TAB_BLOOD_ARSENAL);
        this.func_149711_c(3.0f);
        this.func_149752_b(4.0f);
        this.setHarvestLevel("axe", 0);
        this.func_149672_a(SoundType.field_185848_a);
        this.field_149783_u = true;
    }
}
