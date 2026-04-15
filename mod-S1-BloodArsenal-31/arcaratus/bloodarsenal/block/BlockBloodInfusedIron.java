// 
// Decompiled by Procyon v0.6.0
// 

package arcaratus.bloodarsenal.block;

import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;
import net.minecraft.block.SoundType;
import arcaratus.bloodarsenal.BloodArsenal;
import net.minecraft.block.material.Material;
import WayofTime.bloodmagic.client.IVariantProvider;
import net.minecraft.block.Block;

public class BlockBloodInfusedIron extends Block implements IVariantProvider, IBABlock
{
    public BlockBloodInfusedIron(final String name) {
        super(Material.field_151573_f);
        this.func_149663_c("bloodarsenal." + name);
        this.setRegistryName(name);
        this.func_149647_a(BloodArsenal.TAB_BLOOD_ARSENAL);
        this.func_149711_c(7.5f);
        this.func_149752_b(10.0f);
        this.func_149672_a(SoundType.field_185852_e);
        this.setHarvestLevel("pickaxe", 1);
    }
    
    public boolean isBeaconBase(final IBlockAccess worldObj, final BlockPos pos, final BlockPos beacon) {
        return true;
    }
}
