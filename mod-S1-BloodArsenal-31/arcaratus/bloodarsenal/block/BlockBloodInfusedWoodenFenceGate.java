// 
// Decompiled by Procyon v0.6.0
// 

package arcaratus.bloodarsenal.block;

import net.minecraft.block.properties.IProperty;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.block.SoundType;
import arcaratus.bloodarsenal.BloodArsenal;
import net.minecraft.block.BlockPlanks;
import arcaratus.bloodarsenal.util.IComplexVariantProvider;
import net.minecraft.block.BlockFenceGate;

public class BlockBloodInfusedWoodenFenceGate extends BlockFenceGate implements IComplexVariantProvider, IBABlock
{
    public BlockBloodInfusedWoodenFenceGate(final String name) {
        super(BlockPlanks.EnumType.DARK_OAK);
        this.func_149663_c("bloodarsenal." + name);
        this.setRegistryName(name);
        this.func_149647_a(BloodArsenal.TAB_BLOOD_ARSENAL);
        this.func_149711_c(3.0f);
        this.func_149752_b(6.0f);
        this.setHarvestLevel("axe", 0);
        this.func_149672_a(SoundType.field_185848_a);
    }
    
    public boolean isFireSource(final World world, final BlockPos pos, final EnumFacing side) {
        return true;
    }
    
    public IProperty[] getIgnoredProperties() {
        return new IProperty[] { (IProperty)BlockBloodInfusedWoodenFenceGate.field_176465_b };
    }
}
