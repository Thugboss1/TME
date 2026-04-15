// 
// Decompiled by Procyon v0.6.0
// 

package de.teamlapen.vampirism.items;

import net.minecraft.block.properties.IProperty;
import de.teamlapen.vampirism.blocks.BlockAlchemicalFire;
import de.teamlapen.vampirism.core.ModBlocks;
import net.minecraft.util.SoundCategory;
import net.minecraft.init.SoundEvents;
import net.minecraft.util.EnumActionResult;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumHand;
import net.minecraft.util.math.BlockPos;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import de.teamlapen.lib.lib.util.UtilLib;
import net.minecraft.client.util.ITooltipFlag;
import java.util.List;
import javax.annotation.Nullable;
import net.minecraft.world.World;
import net.minecraft.item.ItemStack;

public class ItemAlchemicalFire extends VampirismItem
{
    private static final String regName = "item_alchemical_fire";
    
    public ItemAlchemicalFire() {
        super("item_alchemical_fire");
    }
    
    @SideOnly(Side.CLIENT)
    public void func_77624_a(final ItemStack stack, @Nullable final World worldIn, final List<String> tooltip, final ITooltipFlag flagIn) {
        super.func_77624_a(stack, worldIn, (List)tooltip, flagIn);
        tooltip.add(UtilLib.translate("item.vampirism.item_alchemical_fire.desc1"));
        tooltip.add(UtilLib.translate("item.vampirism.item_alchemical_fire.desc2"));
    }
    
    public EnumActionResult func_180614_a(final EntityPlayer player, final World worldIn, BlockPos pos, final EnumHand hand, final EnumFacing facing, final float hitX, final float hitY, final float hitZ) {
        pos = pos.func_177972_a(facing);
        if (!player.func_175151_a(pos, facing, player.func_184586_b(hand))) {
            return EnumActionResult.FAIL;
        }
        if (worldIn.func_175623_d(pos)) {
            worldIn.func_184133_a(player, pos, SoundEvents.field_187649_bu, SoundCategory.BLOCKS, 1.0f, ItemAlchemicalFire.field_77697_d.nextFloat() * 0.4f + 0.8f);
            worldIn.func_180501_a(pos, ModBlocks.alchemical_fire.func_176223_P().func_177226_a((IProperty)BlockAlchemicalFire.AGE, (Comparable)15), 11);
        }
        return EnumActionResult.SUCCESS;
    }
}
