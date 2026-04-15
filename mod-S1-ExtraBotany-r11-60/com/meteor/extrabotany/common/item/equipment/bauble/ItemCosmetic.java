// 
// Decompiled by Procyon v0.6.0
// 

package com.meteor.extrabotany.common.item.equipment.bauble;

import baubles.api.BaubleType;
import net.minecraft.util.NonNullList;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraftforge.client.model.ModelLoader;
import net.minecraft.client.renderer.block.model.ModelResourceLocation;
import javax.annotation.Nonnull;
import com.meteor.extrabotany.common.lib.LibItemsName;
import net.minecraft.client.renderer.block.model.ItemCameraTransforms;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.texture.TextureMap;
import net.minecraft.client.Minecraft;
import vazkii.botania.api.item.IBaubleRender;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.resources.I18n;
import net.minecraft.client.util.ITooltipFlag;
import java.util.List;
import net.minecraft.world.World;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import vazkii.botania.api.item.ICosmeticBauble;

public class ItemCosmetic extends ItemBauble implements ICosmeticBauble
{
    final int types;
    private ItemStack renderStack;
    
    public ItemCosmetic() {
        super("cosmetic");
        this.types = Variants.values().length;
        this.func_77627_a(true);
        this.renderStack = new ItemStack((Item)this);
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void addHiddenTooltip(final ItemStack stack, final World world, final List<String> stacks, final ITooltipFlag flags) {
        this.addStringToTooltip(I18n.func_135052_a((stack.func_77952_i() == 8 || stack.func_77952_i() == 9) ? "Creative Only" : "botaniamisc.cosmeticBauble", new Object[0]), stacks);
        super.addHiddenTooltip(stack, world, stacks, flags);
    }
    
    public void onPlayerBaubleRender(final ItemStack stack, final EntityPlayer player, final IBaubleRender.RenderType type, final float partialTicks) {
        Minecraft.func_71410_x().field_71446_o.func_110577_a(TextureMap.field_110575_b);
        this.renderStack = stack;
        if (stack.func_77952_i() >= this.types || stack.func_77952_i() < 0) {
            return;
        }
        final Variants variant = Variants.values()[stack.func_77952_i()];
        if (type == IBaubleRender.RenderType.HEAD) {
            IBaubleRender.Helper.translateToHeadLevel(player);
            IBaubleRender.Helper.translateToFace();
            IBaubleRender.Helper.defaultTransforms();
            switch (variant) {
                case MASK: {
                    this.scale(1.25f);
                    GlStateManager.func_179109_b(0.0f, 0.025f, 0.01f);
                    this.renderItem();
                    break;
                }
                case PYLON: {
                    this.scale(0.8f);
                    GlStateManager.func_179109_b(0.0f, 1.2f, 0.3f);
                    this.renderItem();
                    break;
                }
                case GOGGLE_JUNGLE: {
                    this.scale(1.15f);
                    GlStateManager.func_179109_b(0.0f, -0.065f, 0.045f);
                    this.renderItem();
                    break;
                }
                case GOGGLE_OCEAN: {
                    this.scale(1.15f);
                    GlStateManager.func_179109_b(0.0f, -0.065f, 0.045f);
                    this.renderItem();
                    break;
                }
                case GOGGLE_SNOWFIELD: {
                    this.scale(1.15f);
                    GlStateManager.func_179109_b(0.0f, -0.065f, 0.045f);
                    this.renderItem();
                    break;
                }
                case GOGGLE_STANDARD: {
                    this.scale(1.15f);
                    GlStateManager.func_179109_b(0.0f, -0.065f, 0.045f);
                    this.renderItem();
                    break;
                }
                case BLACKGLASSES: {
                    this.scale(1.15f);
                    GlStateManager.func_179109_b(0.0f, -0.065f, 0.045f);
                    this.renderItem();
                    break;
                }
                case QUESTION: {
                    this.scale(0.75f);
                    GlStateManager.func_179094_E();
                    GlStateManager.func_179109_b(0.0f, 1.2f, 0.3f);
                    GlStateManager.func_179114_b(180.0f, 0.0f, 1.0f, 0.0f);
                    this.renderItem();
                    GlStateManager.func_179121_F();
                    GlStateManager.func_179094_E();
                    GlStateManager.func_179109_b(0.0f, 1.2f, 0.3f);
                    GlStateManager.func_179114_b(180.0f, 0.0f, 1.0f, 0.0f);
                    GlStateManager.func_179109_b(-0.65f, 0.0f, 0.0f);
                    GlStateManager.func_179114_b(35.0f, 0.0f, 0.0f, 1.0f);
                    this.renderItem();
                    GlStateManager.func_179121_F();
                    GlStateManager.func_179094_E();
                    GlStateManager.func_179109_b(0.0f, 1.2f, 0.3f);
                    GlStateManager.func_179114_b(180.0f, 0.0f, 1.0f, 0.0f);
                    GlStateManager.func_179109_b(0.65f, 0.0f, 0.0f);
                    GlStateManager.func_179114_b(-35.0f, 0.0f, 0.0f, 1.0f);
                    this.renderItem();
                    GlStateManager.func_179121_F();
                    break;
                }
                case LEMON: {
                    this.scale(0.5f);
                    GlStateManager.func_179109_b(-0.4f, -0.1f, 0.0f);
                    this.renderItem();
                    break;
                }
                case THUGLIFE: {
                    this.scale(1.35f);
                    GlStateManager.func_179109_b(0.0f, -0.065f, 0.045f);
                    this.renderItem();
                    break;
                }
            }
        }
    }
    
    public void scale(final float f) {
        GlStateManager.func_179152_a(f, f, f);
    }
    
    public void renderItem() {
        GlStateManager.func_179094_E();
        Minecraft.func_71410_x().func_175599_af().func_181564_a(this.renderStack, ItemCameraTransforms.TransformType.NONE);
        GlStateManager.func_179121_F();
    }
    
    @Nonnull
    public String func_77667_c(final ItemStack par1ItemStack) {
        return "item." + LibItemsName.COSMETIC_NAMES[Math.min(this.types - 1, par1ItemStack.func_77952_i())];
    }
    
    @SideOnly(Side.CLIENT)
    public void registerModels() {
        for (int i = 0; i < LibItemsName.COSMETIC_NAMES.length; ++i) {
            if (!"UNUSED".equals(LibItemsName.COSMETIC_NAMES[i])) {
                ModelLoader.setCustomModelResourceLocation((Item)this, i, new ModelResourceLocation("extrabotany:" + LibItemsName.COSMETIC_NAMES[i], "inventory"));
            }
        }
    }
    
    public void func_150895_a(@Nonnull final CreativeTabs tab, @Nonnull final NonNullList<ItemStack> stacks) {
        if (this.func_194125_a(tab)) {
            for (int i = 0; i < this.types; ++i) {
                stacks.add((Object)new ItemStack((Item)this, 1, i));
            }
        }
    }
    
    public BaubleType getBaubleType(final ItemStack stack) {
        return BaubleType.TRINKET;
    }
    
    public enum Variants
    {
        MASK, 
        PYLON, 
        GOGGLE_JUNGLE, 
        GOGGLE_OCEAN, 
        GOGGLE_SNOWFIELD, 
        GOGGLE_STANDARD, 
        BLACKGLASSES, 
        QUESTION, 
        LEMON, 
        THUGLIFE;
    }
}
