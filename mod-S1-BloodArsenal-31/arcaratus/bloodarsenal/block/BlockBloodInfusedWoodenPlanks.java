// 
// Decompiled by Procyon v0.6.0
// 

package arcaratus.bloodarsenal.block;

import net.minecraft.util.EnumFacing;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.block.SoundType;
import arcaratus.bloodarsenal.BloodArsenal;
import net.minecraft.block.material.Material;
import WayofTime.bloodmagic.client.IVariantProvider;
import net.minecraft.block.Block;

public class BlockBloodInfusedWoodenPlanks extends Block implements IVariantProvider, IBABlock
{
    public BlockBloodInfusedWoodenPlanks(final String name) {
        super(Material.field_151575_d);
        this.func_149663_c("bloodarsenal." + name);
        this.setRegistryName(name);
        this.func_149647_a(BloodArsenal.TAB_BLOOD_ARSENAL);
        this.func_149711_c(3.0f);
        this.func_149752_b(6.0f);
        this.func_149672_a(SoundType.field_185848_a);
    }
    
    public boolean isFireSource(final World world, final BlockPos pos, final EnumFacing side) {
        return true;
    }
}
