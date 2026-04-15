// 
// Decompiled by Procyon v0.6.0
// 

package cofh.core.item;

import net.minecraft.nbt.NBTTagCompound;
import cofh.core.util.helpers.ColorHelper;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import cofh.core.render.FontRendererCore;
import net.minecraft.client.gui.FontRenderer;
import net.minecraft.entity.item.EntityItem;
import net.minecraft.entity.Entity;
import net.minecraft.world.World;
import cofh.core.util.helpers.SecurityHelper;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Item;

public class ItemCore extends Item
{
    protected String name;
    protected String modName;
    
    public ItemCore() {
        this("cofh");
    }
    
    public ItemCore(final String modName) {
        this.modName = modName;
    }
    
    public boolean hasCustomEntity(final ItemStack stack) {
        return SecurityHelper.isSecure(stack);
    }
    
    public boolean func_77616_k(final ItemStack stack) {
        return false;
    }
    
    public String getHighlightTip(final ItemStack stack, final String displayName) {
        if (this.isActive(stack)) {
            return "";
        }
        return displayName;
    }
    
    public Entity createEntity(final World world, final Entity location, final ItemStack stack) {
        if (SecurityHelper.isSecure(stack)) {
            location.field_83001_bt = true;
            location.field_70178_ae = true;
            ((EntityItem)location).lifespan = Integer.MAX_VALUE;
        }
        return null;
    }
    
    @SideOnly(Side.CLIENT)
    public FontRenderer getFontRenderer(final ItemStack stack) {
        return FontRendererCore.loadFontRendererStack(stack);
    }
    
    public boolean isActive(final ItemStack stack) {
        return stack.func_77978_p() != null && stack.func_77978_p().func_74767_n("Active");
    }
    
    protected int getTintIndex(final ItemStack stack) {
        return 2;
    }
    
    public int colorMultiplier(final ItemStack stack, final int tintIndex) {
        if (ColorHelper.hasColor0(stack) && tintIndex == this.getTintIndex(stack)) {
            return ColorHelper.getColor0(stack);
        }
        return 16777215;
    }
    
    public void applyColor(final ItemStack stack, final int color, int colorIndex) {
        if (stack.func_77978_p() == null) {
            stack.func_77982_d(new NBTTagCompound());
        }
        colorIndex = Math.min(colorIndex, this.getMaxColorIndex(stack));
        if (colorIndex == 0) {
            stack.func_77978_p().func_74768_a("Color0", color);
        }
        else {
            stack.func_77978_p().func_74768_a("Color1", color);
        }
    }
    
    public void removeColor(final ItemStack stack) {
        if (stack.func_77978_p() == null) {
            stack.func_77982_d(new NBTTagCompound());
        }
        stack.func_77978_p().func_82580_o("Color0");
        stack.func_77978_p().func_82580_o("Color1");
    }
    
    public int getMaxColorIndex(final ItemStack stack) {
        return 0;
    }
}
