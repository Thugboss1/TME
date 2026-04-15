// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.common.item;

import mekanism.common.util.MekanismUtils;
import net.minecraft.util.ActionResult;
import javax.annotation.Nonnull;
import java.util.Iterator;
import java.util.List;
import net.minecraft.block.Block;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.text.ITextComponent;
import net.minecraft.util.text.TextComponentString;
import mekanism.common.util.LangUtils;
import mekanism.api.EnumColor;
import mekanism.common.OreDictCache;
import net.minecraft.item.ItemStack;
import net.minecraft.util.EnumActionResult;
import net.minecraft.util.EnumHand;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.entity.player.EntityPlayer;

public class ItemDictionary extends ItemMekanism
{
    public ItemDictionary() {
        this.func_77625_d(1);
    }
    
    @Nonnull
    public EnumActionResult onItemUseFirst(final EntityPlayer player, final World world, final BlockPos pos, final EnumFacing side, final float hitX, final float hitY, final float hitZ, final EnumHand hand) {
        final ItemStack stack = player.func_184586_b(hand);
        if (!player.func_70093_af()) {
            final IBlockState state = world.func_180495_p(pos);
            final Block block = state.func_177230_c();
            if (world.field_72995_K) {
                final ItemStack testStack = new ItemStack(block, 1, block.func_176201_c(state));
                final List<String> names = OreDictCache.getOreDictName(testStack);
                if (!names.isEmpty()) {
                    player.func_145747_a((ITextComponent)new TextComponentString(EnumColor.DARK_BLUE + "[Mekanism]" + EnumColor.GREY + " " + LangUtils.localize("tooltip.keysFound") + ":"));
                    for (final String name : names) {
                        player.func_145747_a((ITextComponent)new TextComponentString(EnumColor.DARK_GREEN + " - " + name));
                    }
                }
                else {
                    player.func_145747_a((ITextComponent)new TextComponentString(EnumColor.DARK_BLUE + "[Mekanism]" + EnumColor.GREY + " " + LangUtils.localize("tooltip.noKey") + "."));
                }
            }
            return EnumActionResult.SUCCESS;
        }
        return EnumActionResult.PASS;
    }
    
    @Nonnull
    public ActionResult<ItemStack> func_77659_a(final World world, final EntityPlayer entityplayer, @Nonnull final EnumHand hand) {
        final ItemStack itemstack = entityplayer.func_184586_b(hand);
        if (entityplayer.func_70093_af()) {
            MekanismUtils.openItemGui(entityplayer, hand, 0);
            return (ActionResult<ItemStack>)new ActionResult(EnumActionResult.SUCCESS, (Object)itemstack);
        }
        return (ActionResult<ItemStack>)new ActionResult(EnumActionResult.PASS, (Object)itemstack);
    }
}
