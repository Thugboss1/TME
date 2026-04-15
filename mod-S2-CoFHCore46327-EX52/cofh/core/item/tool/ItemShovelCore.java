// 
// Decompiled by Procyon v0.6.0
// 

package cofh.core.item.tool;

import net.minecraft.block.Block;
import net.minecraft.block.state.IBlockState;
import net.minecraft.item.ItemStack;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.util.SoundCategory;
import net.minecraft.init.SoundEvents;
import net.minecraft.init.Blocks;
import net.minecraft.util.EnumActionResult;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumHand;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.block.material.Material;
import java.util.Collection;
import net.minecraft.item.ItemSpade;
import net.minecraft.item.Item;

public class ItemShovelCore extends ItemToolCore
{
    public ItemShovelCore(final Item.ToolMaterial toolMaterial) {
        super(1.0f, -3.0f, toolMaterial);
        this.addToolClass("shovel");
        this.field_150914_c.addAll((Collection)ItemSpade.field_150916_c);
        this.effectiveMaterials.add((Object)Material.field_151578_c);
        this.effectiveMaterials.add((Object)Material.field_151577_b);
        this.effectiveMaterials.add((Object)Material.field_151595_p);
        this.effectiveMaterials.add((Object)Material.field_151597_y);
        this.effectiveMaterials.add((Object)Material.field_151596_z);
        this.effectiveMaterials.add((Object)Material.field_151571_B);
    }
    
    public EnumActionResult func_180614_a(final EntityPlayer player, final World worldIn, final BlockPos pos, final EnumHand hand, final EnumFacing facing, final float hitX, final float hitY, final float hitZ) {
        final ItemStack stack = player.func_184586_b(hand);
        if (!player.func_175151_a(pos.func_177972_a(facing), facing, stack)) {
            return EnumActionResult.FAIL;
        }
        final IBlockState state = worldIn.func_180495_p(pos);
        final Block block = state.func_177230_c();
        if (facing != EnumFacing.DOWN && worldIn.func_180495_p(pos.func_177984_a()).func_185904_a() == Material.field_151579_a && block == Blocks.field_150349_c) {
            worldIn.func_184133_a(player, pos, SoundEvents.field_187771_eN, SoundCategory.BLOCKS, 1.0f, 1.0f);
            if (!worldIn.field_72995_K) {
                worldIn.func_180501_a(pos, Blocks.field_185774_da.func_176223_P(), 11);
                stack.func_77972_a(1, (EntityLivingBase)player);
            }
            return EnumActionResult.SUCCESS;
        }
        return EnumActionResult.PASS;
    }
}
