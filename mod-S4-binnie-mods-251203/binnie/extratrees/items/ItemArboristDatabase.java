// 
// Decompiled by Procyon v0.6.0
// 

package binnie.extratrees.items;

import binnie.core.gui.IBinnieGUID;
import binnie.extratrees.ExtraTrees;
import binnie.extratrees.gui.ExtraTreesGUID;
import net.minecraft.util.EnumActionResult;
import net.minecraft.util.ActionResult;
import net.minecraft.util.EnumHand;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.NonNullList;
import net.minecraft.creativetab.CreativeTabs;
import binnie.core.util.I18N;
import net.minecraft.util.text.TextFormatting;
import net.minecraft.client.util.ITooltipFlag;
import java.util.List;
import javax.annotation.Nullable;
import net.minecraft.world.World;
import net.minecraft.item.ItemStack;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import forestry.api.core.IModelManager;
import forestry.api.core.Tabs;
import binnie.core.api.gui.IGuiItem;
import forestry.api.core.IItemModelRegister;
import net.minecraft.item.Item;

public class ItemArboristDatabase extends Item implements IItemModelRegister, IGuiItem
{
    public ItemArboristDatabase() {
        this.func_77637_a(Tabs.tabArboriculture);
        this.func_77655_b("databaseTree");
        this.setRegistryName("databaseTree");
        this.func_77625_d(1);
    }
    
    @SideOnly(Side.CLIENT)
    public void registerModel(final Item item, final IModelManager manager) {
        manager.registerItemModel(item, 0, "arborist_database");
        manager.registerItemModel(item, 1, "master_arborist_database");
    }
    
    @SideOnly(Side.CLIENT)
    public void func_77624_a(final ItemStack stack, @Nullable final World worldIn, final List<String> tooltip, final ITooltipFlag flagIn) {
        if (this.isMaster(stack)) {
            tooltip.add(TextFormatting.DARK_PURPLE + I18N.localise("extratrees.item.database.arborist.master.tooltip"));
        }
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
    
    public void openGuiOnRightClick(final ItemStack itemStack, final World world, final EntityPlayer player) {
        ExtraTreesGUID id;
        if (this.isMaster(itemStack)) {
            id = ExtraTreesGUID.DATABASE_MASTER;
        }
        else {
            id = ExtraTreesGUID.DATABASE;
        }
        ExtraTrees.proxy.openGui(id, player, player.func_180425_c());
    }
    
    public String func_77653_i(final ItemStack itemStack) {
        return I18N.localise("extratrees.item.database.arborist." + (this.isMaster(itemStack) ? "master.name" : "name"));
    }
    
    protected boolean isMaster(final ItemStack itemStack) {
        return itemStack.func_77960_j() > 0;
    }
}
