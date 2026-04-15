// 
// Decompiled by Procyon v0.6.0
// 

package cofh.core.block;

import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import cofh.core.render.FontRendererCore;
import net.minecraft.client.gui.FontRenderer;
import net.minecraft.entity.item.EntityItem;
import net.minecraft.entity.Entity;
import net.minecraft.world.World;
import cofh.core.init.CoreProps;
import cofh.core.util.helpers.SecurityHelper;
import cofh.core.util.helpers.StringHelper;
import net.minecraft.item.EnumRarity;
import net.minecraft.item.ItemStack;
import net.minecraft.block.Block;
import net.minecraft.item.ItemBlock;

public class ItemBlockCore extends ItemBlock
{
    protected BlockCore blockCore;
    
    public ItemBlockCore(final Block block) {
        this((BlockCore)block);
    }
    
    public ItemBlockCore(final BlockCore block) {
        super((Block)block);
        this.func_77627_a(true);
        this.func_77656_e(0);
        this.setNoRepair();
        this.blockCore = block;
    }
    
    public String func_77667_c(final ItemStack stack) {
        return this.blockCore.getUnlocalizedName(stack);
    }
    
    public EnumRarity func_77613_e(final ItemStack stack) {
        return this.blockCore.getRarity(stack);
    }
    
    public String func_77653_i(final ItemStack stack) {
        return StringHelper.localize(this.func_77667_c(stack));
    }
    
    public int func_77647_b(final int i) {
        return i;
    }
    
    public boolean hasCustomEntity(final ItemStack stack) {
        return SecurityHelper.isSecure(stack);
    }
    
    public boolean func_77636_d(final ItemStack stack) {
        return CoreProps.enableEnchantEffects && stack.func_77948_v();
    }
    
    public boolean func_77616_k(final ItemStack stack) {
        return false;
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
}
