// 
// Decompiled by Procyon v0.6.0
// 

package binnie.core.item;

import binnie.core.gui.IBinnieGUID;
import binnie.core.gui.BinnieCoreGUI;
import binnie.core.BinnieCore;
import net.minecraft.util.EnumActionResult;
import net.minecraft.item.ItemStack;
import net.minecraft.util.ActionResult;
import net.minecraft.util.EnumHand;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.world.World;
import forestry.api.core.Tabs;
import binnie.core.api.gui.IGuiItem;

public class ItemGenesis extends ItemCore implements IGuiItem
{
    public ItemGenesis() {
        super("genesis");
        this.func_77637_a(Tabs.tabApiculture);
        this.func_77655_b("genesis");
        this.func_77625_d(1);
    }
    
    public ActionResult<ItemStack> func_77659_a(final World worldIn, final EntityPlayer playerIn, final EnumHand handIn) {
        final ItemStack itemStack = playerIn.func_184586_b(handIn);
        this.openGuiOnRightClick(itemStack, worldIn, playerIn);
        return (ActionResult<ItemStack>)new ActionResult(EnumActionResult.SUCCESS, (Object)itemStack);
    }
    
    @Override
    public void openGuiOnRightClick(final ItemStack itemStack, final World world, final EntityPlayer playerIn) {
        BinnieCore.getBinnieProxy().openGui(BinnieCoreGUI.GENESIS, playerIn, playerIn.func_180425_c());
    }
    
    public String func_77653_i(final ItemStack i) {
        return "Genesis";
    }
}
