// 
// Decompiled by Procyon v0.6.0
// 

package binnie.genetics.item;

import binnie.core.gui.IBinnieGUID;
import binnie.genetics.Genetics;
import binnie.genetics.core.GeneticsGUI;
import binnie.core.util.I18N;
import net.minecraft.util.EnumActionResult;
import net.minecraft.util.ActionResult;
import net.minecraft.util.EnumHand;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.world.World;
import net.minecraft.item.ItemStack;
import net.minecraft.util.NonNullList;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import forestry.api.core.IModelManager;
import net.minecraft.item.Item;
import binnie.genetics.CreativeTabGenetics;
import binnie.core.api.gui.IGuiItem;
import binnie.core.item.ItemCore;

public class ItemDatabase extends ItemCore implements IGuiItem
{
    public ItemDatabase() {
        super("geneticdatabase");
        this.func_77637_a(CreativeTabGenetics.INSTANCE);
        this.func_77625_d(1);
        this.func_77627_a(true);
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void registerModel(final Item item, final IModelManager manager) {
        manager.registerItemModel(item, 0);
        manager.registerItemModel(item, 1, "geneticdatabase_master");
    }
    
    public void func_150895_a(final CreativeTabs tab, final NonNullList<ItemStack> items) {
        super.func_150895_a(tab, (NonNullList)items);
        if (this.func_194125_a(tab)) {
            items.add((Object)new ItemStack((Item)this, 1, 1));
        }
    }
    
    public ActionResult<ItemStack> func_77659_a(final World world, final EntityPlayer player, final EnumHand hand) {
        final ItemStack itemStack = player.func_184586_b(hand);
        this.openGuiOnRightClick(itemStack, world, player);
        return (ActionResult<ItemStack>)new ActionResult(EnumActionResult.PASS, (Object)itemStack);
    }
    
    public String func_77653_i(final ItemStack itemStack) {
        return I18N.localise("genetics." + (this.isMaster(itemStack) ? "item.database.master.name" : "item.database.name"));
    }
    
    protected boolean isMaster(final ItemStack itemStack) {
        return itemStack.func_77952_i() > 0;
    }
    
    @Override
    public void openGuiOnRightClick(final ItemStack itemStack, final World world, final EntityPlayer player) {
        GeneticsGUI id;
        if (this.isMaster(itemStack)) {
            id = GeneticsGUI.DATABASE_MASTER;
        }
        else {
            id = GeneticsGUI.DATABASE;
        }
        Genetics.proxy.openGui(id, player, player.func_180425_c());
    }
}
