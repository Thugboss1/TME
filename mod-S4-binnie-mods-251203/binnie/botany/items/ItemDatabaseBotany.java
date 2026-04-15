// 
// Decompiled by Procyon v0.6.0
// 

package binnie.botany.items;

import binnie.core.util.I18N;
import binnie.core.gui.IBinnieGUID;
import binnie.botany.gui.BotanyGUI;
import binnie.botany.Botany;
import net.minecraft.util.ActionResult;
import net.minecraft.util.EnumHand;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.world.World;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import forestry.api.core.IModelManager;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.util.NonNullList;
import net.minecraft.creativetab.CreativeTabs;
import binnie.core.api.gui.IGuiItem;
import forestry.api.core.IItemModelRegister;

public class ItemDatabaseBotany extends ItemBotany implements IItemModelRegister, IGuiItem
{
    public ItemDatabaseBotany() {
        super("database");
        this.func_77625_d(1);
        this.func_77627_a(true);
    }
    
    public void func_150895_a(final CreativeTabs tab, final NonNullList<ItemStack> items) {
        if (this.func_194125_a(tab)) {
            for (int i = 0; i < 2; ++i) {
                items.add((Object)new ItemStack((Item)this, 1, i));
            }
        }
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void registerModel(final Item item, final IModelManager manager) {
        manager.registerItemModel(item, 0, "botanist_database");
        manager.registerItemModel(item, 1, "botanist_database_master");
    }
    
    public ActionResult<ItemStack> func_77659_a(final World worldIn, final EntityPlayer playerIn, final EnumHand handIn) {
        final ItemStack itemStack = playerIn.func_184586_b(handIn);
        this.openGuiOnRightClick(itemStack, worldIn, playerIn);
        return (ActionResult<ItemStack>)super.func_77659_a(worldIn, playerIn, handIn);
    }
    
    public void openGuiOnRightClick(final ItemStack itemStack, final World world, final EntityPlayer player) {
        if (itemStack.func_77960_j() == 0) {
            Botany.proxy.openGui(BotanyGUI.DATABASE, player, player.func_180425_c());
        }
        else {
            Botany.proxy.openGui(BotanyGUI.DATABASE_MASTER, player, player.func_180425_c());
        }
    }
    
    public String func_77653_i(final ItemStack i) {
        return I18N.localise("item.botany.database." + ((i.func_77952_i() == 0) ? "name" : "master.name"));
    }
}
