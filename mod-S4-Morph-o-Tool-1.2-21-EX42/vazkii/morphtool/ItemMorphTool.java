// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.morphtool;

import java.util.Iterator;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.client.util.ITooltipFlag;
import java.util.List;
import net.minecraft.item.ItemStack;
import net.minecraft.block.Block;
import net.minecraft.util.EnumActionResult;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumHand;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.creativetab.CreativeTabs;
import vazkii.arl.item.ItemMod;

public class ItemMorphTool extends ItemMod
{
    public ItemMorphTool() {
        super("tool", new String[0]);
        this.func_77625_d(1);
        this.func_77637_a(CreativeTabs.field_78040_i);
        new AttachementRecipe();
    }
    
    public EnumActionResult func_180614_a(final EntityPlayer playerIn, final World worldIn, final BlockPos pos, final EnumHand hand, final EnumFacing facing, final float hitX, final float hitY, final float hitZ) {
        final Block block = worldIn.func_180495_p(pos).func_177230_c();
        final boolean rotated = block.rotateBlock(worldIn, pos, facing);
        return rotated ? EnumActionResult.SUCCESS : EnumActionResult.PASS;
    }
    
    public void func_77624_a(final ItemStack stack, final World world, final List<String> tooltip, final ITooltipFlag advanced) {
        if (!stack.func_77942_o() || !stack.func_77978_p().func_74764_b("morphtool:data")) {
            return;
        }
        final NBTTagCompound data = stack.func_77978_p().func_74775_l("morphtool:data");
        if (data.func_150296_c().size() == 0) {
            return;
        }
        tooltipIfShift((List)tooltip, () -> {
            data.func_150296_c().iterator();
            final Iterator iterator;
            while (iterator.hasNext()) {
                final String s = iterator.next();
                final NBTTagCompound cmp = data.func_74775_l(s);
                if (cmp != null) {
                    final ItemStack modStack = new ItemStack(cmp);
                    if (!stack.func_190926_b()) {
                        String name = modStack.func_82833_r();
                        if (modStack.func_77942_o() && modStack.func_77978_p().func_74764_b("morphtool:displayName")) {
                            name = modStack.func_77978_p().func_74779_i("morphtool:displayName");
                        }
                        tooltip.add(" " + MorphingHandler.getModNameForId(s) + " : " + name);
                    }
                    else {
                        continue;
                    }
                }
            }
        });
    }
    
    public String getModNamespace() {
        return "morphtool";
    }
}
