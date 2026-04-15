// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.backend;

import com.google.common.collect.Lists;
import net.minecraft.item.EnumRarity;
import net.minecraft.util.EnumActionResult;
import net.minecraft.client.gui.FontRenderer;
import net.minecraft.world.World;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import com.rwtema.extrautils2.utils.Lang;
import com.rwtema.extrautils2.utils.helpers.StringHelper;
import net.minecraft.util.ResourceLocation;
import com.rwtema.extrautils2.ExtraUtils2;
import javax.annotation.Nonnull;
import net.minecraft.item.ItemStack;
import net.minecraft.block.Block;
import java.util.List;
import com.rwtema.extrautils2.compatibility.ItemBlockCompat;

public class XUItemBlock extends ItemBlockCompat implements IRegisterItemColors
{
    public static final List<XUItemBlock> itemBlocks;
    public XUBlock field_150939_a;
    
    public XUItemBlock(final Block block) {
        super(block);
        this.field_150939_a = (XUBlock)block;
        this.field_150939_a.itemBlock = this;
        XUItemBlock.itemBlocks.add(this);
        this.func_77656_e(0);
        if (this.field_150939_a.getHasSubtypes()) {
            this.func_77627_a(true);
        }
    }
    
    @Nonnull
    public String func_77667_c(final ItemStack stack) {
        if (!this.field_77787_bX) {
            return super.func_77667_c(stack);
        }
        final String suffix = this.field_150939_a.getSuffix(stack);
        if (suffix.length() == 0) {
            return super.func_77667_c(stack);
        }
        return this.field_150939_a.func_149739_a() + "." + suffix;
    }
    
    @Nonnull
    public String func_77653_i(@Nonnull final ItemStack stack) {
        if (!ExtraUtils2.deobf_folder) {
            return super.func_77653_i(stack);
        }
        final String key = this.func_77657_g(stack) + ".name";
        String name;
        if (!this.field_77787_bX) {
            name = Lang.translate(key, StringHelper.sepWords(((ResourceLocation)Block.field_149771_c.func_177774_c((Object)this.field_150939_a)).func_110623_a().replace("Block", "")));
        }
        else {
            name = Lang.translate(key, StringHelper.sepWords(StringHelper.capFirst(this.field_150939_a.xuBlockState.getStateFromItemStack(stack).dropName, false)));
        }
        name = this.field_150939_a.getOverrideStackDisplayName(stack, name);
        return name;
    }
    
    public int func_77647_b(final int damage) {
        return damage;
    }
    
    @SideOnly(Side.CLIENT)
    public void registerTextures() {
    }
    
    public void postTextureRegister() {
    }
    
    public void clearCaches() {
    }
    
    @Override
    public void addInformation(@Nonnull final ItemStack stack, @Nonnull final EntityPlayer playerIn, @Nonnull final List<String> tooltip, final boolean advanced) {
        this.field_150939_a.addInformation(stack, playerIn, tooltip, advanced);
    }
    
    public void func_77622_d(final ItemStack stack, final World worldIn, final EntityPlayer playerIn) {
        this.field_150939_a.onCreated(stack, worldIn, playerIn);
    }
    
    @Nonnull
    @SideOnly(Side.CLIENT)
    public FontRenderer getFontRenderer(final ItemStack stack) {
        return this.field_150939_a.getFontRenderer(stack);
    }
    
    public boolean func_77636_d(final ItemStack stack) {
        final EnumActionResult t = this.field_150939_a.hasEffect(stack);
        if (t != EnumActionResult.PASS) {
            return t == EnumActionResult.SUCCESS;
        }
        return super.func_77636_d(stack);
    }
    
    @Nonnull
    public EnumRarity func_77613_e(final ItemStack stack) {
        final EnumRarity rarity = this.field_150939_a.getRarity(stack);
        if (rarity != null) {
            return rarity;
        }
        return super.func_77613_e(stack);
    }
    
    static {
        itemBlocks = Lists.newArrayList();
    }
}
