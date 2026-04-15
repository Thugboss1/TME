// 
// Decompiled by Procyon v0.6.0
// 

package binnie.extrabees.items;

import net.minecraftforge.client.model.ModelLoader;
import net.minecraft.client.renderer.block.model.ModelResourceLocation;
import forestry.api.core.IModelManager;
import javax.annotation.Nonnull;
import net.minecraft.util.math.BlockPos;
import binnie.extrabees.ExtraBees;
import binnie.extrabees.gui.ExtraBeesGUID;
import net.minecraft.util.ActionResult;
import net.minecraft.util.EnumHand;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.NonNullList;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.util.ITooltipFlag;
import java.util.List;
import javax.annotation.Nullable;
import net.minecraft.world.World;
import net.minecraft.item.ItemStack;
import forestry.api.core.Tabs;
import binnie.core.api.gui.IGuiItem;
import forestry.api.core.IItemModelRegister;
import net.minecraft.item.Item;

public class ItemBeeDictionary extends Item implements IItemModelRegister, IGuiItem
{
    public ItemBeeDictionary() {
        this.func_77637_a(Tabs.tabApiculture);
        this.func_77655_b("dictionary");
        this.func_77625_d(1);
        this.setRegistryName("dictionary");
        this.func_77627_a(true);
    }
    
    @SideOnly(Side.CLIENT)
    public void func_77624_a(final ItemStack stack, @Nullable final World worldIn, final List<String> tooltip, final ITooltipFlag flagIn) {
        super.func_77624_a(stack, worldIn, (List)tooltip, flagIn);
        if (stack.func_77952_i() > 0) {
            tooltip.add("Flora-in-a-box");
        }
    }
    
    public void func_150895_a(final CreativeTabs tab, final NonNullList<ItemStack> items) {
        super.func_150895_a(tab, (NonNullList)items);
        if (this.func_194125_a(tab)) {
            items.add((Object)new ItemStack((Item)this, 1, 1));
        }
    }
    
    public ActionResult<ItemStack> func_77659_a(final World worldIn, final EntityPlayer playerIn, final EnumHand handIn) {
        final ItemStack itemStack = playerIn.func_184586_b(handIn);
        this.openGuiOnRightClick(itemStack, worldIn, playerIn);
        return (ActionResult<ItemStack>)super.func_77659_a(worldIn, playerIn, handIn);
    }
    
    public void openGuiOnRightClick(final ItemStack itemStack, final World world, final EntityPlayer player) {
        final ExtraBeesGUID id = (itemStack.func_77952_i() == 0) ? ExtraBeesGUID.DATABASE : ExtraBeesGUID.DATABASE_MASTER;
        final BlockPos pos = player.func_180425_c();
        player.openGui((Object)ExtraBees.instance, id.ordinal(), world, pos.func_177958_n(), pos.func_177956_o(), pos.func_177952_p());
    }
    
    @Nonnull
    public String func_77653_i(@Nonnull final ItemStack i) {
        return (i.func_77952_i() == 0) ? "Apiarist Database" : "Master Apiarist Database";
    }
    
    @SideOnly(Side.CLIENT)
    public void registerModel(final Item item, final IModelManager manager) {
        ModelLoader.setCustomModelResourceLocation((Item)this, 0, new ModelResourceLocation(this.getRegistryName(), "inventory"));
        ModelLoader.setCustomModelResourceLocation((Item)this, 1, new ModelResourceLocation(this.getRegistryName().toString() + "_master", "inventory"));
    }
}
