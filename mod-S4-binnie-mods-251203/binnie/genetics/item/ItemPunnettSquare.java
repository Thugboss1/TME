// 
// Decompiled by Procyon v0.6.0
// 

package binnie.genetics.item;

import net.minecraft.util.EnumActionResult;
import binnie.core.gui.IBinnieGUID;
import binnie.genetics.core.GeneticsGUI;
import binnie.genetics.Genetics;
import net.minecraft.util.ActionResult;
import net.minecraft.util.EnumHand;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.world.World;
import net.minecraft.item.ItemStack;
import net.minecraft.creativetab.CreativeTabs;
import binnie.core.item.ItemCore;

public class ItemPunnettSquare extends ItemCore
{
    public ItemPunnettSquare() {
        super("punnett_square");
        this.func_77637_a(CreativeTabs.field_78040_i);
        this.func_77625_d(1);
    }
    
    public String func_77653_i(final ItemStack itemstack) {
        return "Punnett Square";
    }
    
    public ActionResult<ItemStack> func_77659_a(final World worldIn, final EntityPlayer playerIn, final EnumHand handIn) {
        if (handIn == EnumHand.MAIN_HAND) {
            Genetics.proxy.openGui(GeneticsGUI.PUNNETT_SQUARE, playerIn, playerIn.func_180425_c());
        }
        final ItemStack itemStack = playerIn.func_184586_b(handIn);
        return (ActionResult<ItemStack>)new ActionResult(EnumActionResult.PASS, (Object)itemStack);
    }
}
