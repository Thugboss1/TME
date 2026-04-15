// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.backend;

import com.google.common.collect.Lists;
import net.minecraft.creativetab.CreativeTabs;
import com.rwtema.extrautils2.utils.Lang;
import com.rwtema.extrautils2.utils.helpers.StringHelper;
import net.minecraft.item.Item;
import net.minecraft.util.ResourceLocation;
import javax.annotation.Nonnull;
import com.rwtema.extrautils2.achievements.AchievementHelper;
import net.minecraft.world.World;
import net.minecraft.item.ItemStack;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import com.rwtema.extrautils2.backend.model.PassthruModelItem;
import net.minecraft.client.renderer.block.model.IBakedModel;
import com.rwtema.extrautils2.ExtraUtils2;
import com.rwtema.extrautils2.backend.entries.ItemEntry;
import java.util.List;
import com.rwtema.extrautils2.compatibility.ItemCompat;

public abstract class XUItem extends ItemCompat implements IXUItem
{
    public static final List<IXUItem> items;
    public ItemEntry<?> entry;
    
    public XUItem() {
        this.func_77637_a(ExtraUtils2.creativeTabExtraUtils);
        XUItem.items.add(this);
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public IBakedModel createModel(final int metadata) {
        return (IBakedModel)new PassthruModelItem(this);
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void postTextureRegister() {
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public boolean renderAsTool() {
        return false;
    }
    
    @Override
    public void clearCaches() {
    }
    
    public final void register(final String... textures) {
        ExtraUtils2.proxy.registerTexture(textures);
    }
    
    @Override
    public boolean allowOverride() {
        return true;
    }
    
    public void openItemGui(final EntityPlayer playerIn) {
        playerIn.openGui((Object)ExtraUtils2.instance, -1, playerIn.field_70170_p, 0, 0, 0);
    }
    
    public void openItemGui(final EntityPlayer playerIn, final int x, final int y, final int z) {
        playerIn.openGui((Object)ExtraUtils2.instance, -1, playerIn.field_70170_p, x, y, z);
    }
    
    public void func_77622_d(final ItemStack stack, final World worldIn, final EntityPlayer playerIn) {
        AchievementHelper.checkForPotentialAwards(playerIn, stack);
    }
    
    @Nonnull
    public String func_77653_i(@Nonnull final ItemStack stack) {
        if (!ExtraUtils2.deobf_folder) {
            return super.func_77653_i(stack);
        }
        final String key = this.func_77657_g(stack) + ".name";
        final String item = StringHelper.sepWords(((ResourceLocation)Item.field_150901_e.func_177774_c((Object)this)).func_110623_a().replace("Item", ""));
        if (!this.field_77787_bX || this.func_77658_a().equals(this.func_77667_c(stack))) {
            return Lang.translate(key, item);
        }
        return Lang.translate(key, item + " " + stack.func_77952_i());
    }
    
    public final String func_77657_g(@Nonnull final ItemStack stack) {
        return super.func_77657_g(stack);
    }
    
    @Override
    public void getSubItemsBase(final Item itemIn, final CreativeTabs tab, final List<ItemStack> subItems) {
        super.getSubItemsBase(itemIn, tab, subItems);
    }
    
    static {
        items = Lists.newArrayList();
    }
}
