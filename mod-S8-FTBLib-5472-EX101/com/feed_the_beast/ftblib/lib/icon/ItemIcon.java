// 
// Decompiled by Procyon v0.6.0
// 

package com.feed_the_beast.ftblib.lib.icon;

import com.feed_the_beast.ftblib.lib.util.InvUtils;
import com.feed_the_beast.ftblib.FTBLibConfig;
import javax.annotation.Nullable;
import java.util.Objects;
import com.feed_the_beast.ftblib.lib.item.ItemStackSerializer;
import net.minecraft.client.renderer.block.model.IBakedModel;
import net.minecraftforge.client.ForgeHooksClient;
import net.minecraft.client.renderer.block.model.ItemCameraTransforms;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.world.World;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.texture.TextureMap;
import net.minecraft.client.Minecraft;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import com.feed_the_beast.ftblib.lib.gui.GuiHelper;
import net.minecraft.block.Block;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;

public class ItemIcon extends Icon
{
    ItemStack stack;
    
    public static Icon getItemIcon(final ItemStack stack) {
        return stack.func_190926_b() ? ItemIcon.EMPTY : new ItemIcon(stack);
    }
    
    public static Icon getItemIcon(final Item item) {
        return getItemIcon(new ItemStack(item));
    }
    
    public static Icon getItemIcon(final Block block) {
        return getItemIcon(new ItemStack(block));
    }
    
    public static Icon getItemIcon(final String lazyStackString) {
        return lazyStackString.isEmpty() ? ItemIcon.EMPTY : new LazyItemIcon(lazyStackString);
    }
    
    private ItemIcon(final ItemStack is) {
        this.stack = is;
    }
    
    public ItemStack getStack() {
        return this.stack;
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void draw(final int x, final int y, final int w, final int h) {
        GuiHelper.drawItem(this.getStack(), x, y, w / 16.0, h / 16.0, true);
        GuiHelper.setupDrawing();
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void drawStatic(final int x, final int y, final int w, final int h) {
        GuiHelper.drawItem(this.getStack(), x, y, w / 16.0, h / 16.0, false);
        GuiHelper.setupDrawing();
    }
    
    @SideOnly(Side.CLIENT)
    public static void drawItem3D(final ItemStack stack) {
        final Minecraft mc = Minecraft.func_71410_x();
        mc.func_110434_K().func_110577_a(TextureMap.field_110575_b);
        mc.func_110434_K().func_110581_b(TextureMap.field_110575_b).func_174936_b(false, false);
        GlStateManager.func_179094_E();
        GlStateManager.func_179152_a(1.0f, -1.0f, -0.02f);
        IBakedModel bakedmodel = mc.func_175599_af().func_184393_a(stack, (World)mc.field_71441_e, (EntityLivingBase)mc.field_71439_g);
        bakedmodel = ForgeHooksClient.handleCameraTransforms(bakedmodel, ItemCameraTransforms.TransformType.GUI, false);
        mc.func_175599_af().func_180454_a(stack, bakedmodel);
        GlStateManager.func_179121_F();
        mc.func_110434_K().func_110577_a(TextureMap.field_110575_b);
        mc.func_110434_K().func_110581_b(TextureMap.field_110575_b).func_174935_a();
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void draw3D() {
        drawItem3D(this.getStack());
    }
    
    @Override
    public String toString() {
        return "item:" + ItemStackSerializer.toString(this.getStack());
    }
    
    @Override
    public int hashCode() {
        final ItemStack stack = this.getStack();
        int h = stack.func_77973_b().hashCode();
        h = h * 31 + stack.func_190916_E();
        h = h * 31 + stack.func_77960_j();
        h = h * 31 + Objects.hashCode(stack.func_77973_b().getNBTShareTag(stack));
        return h;
    }
    
    @Override
    public boolean equals(final Object o) {
        return o == this || (o instanceof ItemIcon && ItemStack.areItemStacksEqualUsingNBTShareTag(this.getStack(), ((ItemIcon)o).getStack()));
    }
    
    @Nullable
    @Override
    public Object getIngredient() {
        return this.getStack();
    }
    
    private static class LazyItemIcon extends ItemIcon
    {
        private String lazyStackString;
        private boolean createdStack;
        
        private LazyItemIcon(final String s) {
            super(ItemStack.field_190927_a, null);
            this.lazyStackString = s;
        }
        
        @Override
        public ItemStack getStack() {
            if (!this.createdStack) {
                this.stack = ItemStackSerializer.parseItem(this.lazyStackString);
                this.createdStack = true;
                if (FTBLibConfig.debugging.print_more_errors && this.stack.func_190926_b()) {
                    this.stack = InvUtils.brokenItem(this.lazyStackString);
                }
            }
            return this.stack;
        }
        
        @Override
        public String toString() {
            return "item:" + this.lazyStackString;
        }
    }
}
