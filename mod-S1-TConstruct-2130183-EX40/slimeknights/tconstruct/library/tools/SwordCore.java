// 
// Decompiled by Procyon v0.6.0
// 

package slimeknights.tconstruct.library.tools;

import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.init.Blocks;
import net.minecraft.item.ItemStack;
import net.minecraft.block.state.IBlockState;
import slimeknights.tconstruct.library.tinkering.PartMaterialType;
import net.minecraft.block.material.Material;
import com.google.common.collect.ImmutableSet;

public abstract class SwordCore extends TinkerToolCore
{
    public static final ImmutableSet<Material> effective_materials;
    
    public SwordCore(final PartMaterialType... requiredComponents) {
        super(requiredComponents);
        this.setHarvestLevel("sword", 0);
    }
    
    @Override
    public boolean isEffective(final IBlockState state) {
        return SwordCore.effective_materials.contains((Object)state.func_185904_a());
    }
    
    @Override
    public float func_150893_a(final ItemStack stack, final IBlockState state) {
        if (state.func_177230_c() == Blocks.field_150321_G) {
            return super.func_150893_a(stack, state) * 7.5f;
        }
        return super.func_150893_a(stack, state);
    }
    
    @Override
    public float miningSpeedModifier() {
        return 0.5f;
    }
    
    public boolean canDestroyBlockInCreative(final World world, final BlockPos pos, final ItemStack stack, final EntityPlayer player) {
        return false;
    }
    
    static {
        effective_materials = ImmutableSet.of((Object)Material.field_151569_G, (Object)Material.field_151582_l, (Object)Material.field_151589_v, (Object)Material.field_151572_C, (Object)Material.field_151584_j);
    }
}
