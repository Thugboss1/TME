// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.arl.item;

import net.minecraft.item.EnumRarity;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.renderer.ItemMeshDefinition;
import net.minecraft.item.Item;
import net.minecraft.util.NonNullList;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.item.ItemStack;
import net.minecraft.item.ItemBlock;
import javax.annotation.Nonnull;
import vazkii.arl.block.BlockModSlab;
import net.minecraft.util.ResourceLocation;
import net.minecraft.block.Block;
import vazkii.arl.interf.IModBlock;
import vazkii.arl.interf.IVariantHolder;
import net.minecraft.item.ItemSlab;

public class ItemModBlockSlab extends ItemSlab implements IVariantHolder
{
    private IModBlock modBlock;
    
    public ItemModBlockSlab(final Block block, final ResourceLocation res) {
        super(block, ((BlockModSlab)block).getSingleBlock(), ((BlockModSlab)block).getFullBlock());
        this.modBlock = (IModBlock)block;
        if (this.getVariants().length > 1) {
            this.func_77627_a(true);
        }
        this.setRegistryName(res);
    }
    
    public int func_77647_b(final int damage) {
        return damage;
    }
    
    @Nonnull
    public ItemBlock setTranslationKey(@Nonnull final String par1Str) {
        return (ItemBlock)super.func_77655_b(par1Str);
    }
    
    @Nonnull
    public String func_77667_c(final ItemStack par1ItemStack) {
        final int dmg = par1ItemStack.func_77952_i();
        final String[] variants = this.getVariants();
        String name;
        if (dmg >= variants.length) {
            name = this.modBlock.getBareName();
        }
        else {
            name = variants[dmg];
        }
        return "tile." + this.getPrefix() + name;
    }
    
    public void func_150895_a(@Nonnull final CreativeTabs tab, @Nonnull final NonNullList<ItemStack> subItems) {
        final String[] variants = this.getVariants();
        if (this.func_194125_a(tab)) {
            for (int i = 0; i < variants.length; ++i) {
                subItems.add((Object)new ItemStack((Item)this, 1, i));
            }
        }
    }
    
    public String[] getVariants() {
        return this.modBlock.getVariants();
    }
    
    @SideOnly(Side.CLIENT)
    public ItemMeshDefinition getCustomMeshDefinition() {
        return this.modBlock.getCustomMeshDefinition();
    }
    
    @Nonnull
    public EnumRarity func_77613_e(final ItemStack stack) {
        return this.modBlock.getBlockRarity(stack);
    }
    
    public String getModNamespace() {
        return this.modBlock.getModNamespace();
    }
}
