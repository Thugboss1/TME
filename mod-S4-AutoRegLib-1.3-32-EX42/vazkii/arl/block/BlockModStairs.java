// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.arl.block;

import vazkii.arl.recipe.RecipeHandler;
import net.minecraft.block.properties.IProperty;
import net.minecraft.item.EnumRarity;
import net.minecraft.item.ItemStack;
import net.minecraftforge.registries.IForgeRegistryEntry;
import vazkii.arl.util.ProxyRegistry;
import javax.annotation.Nonnull;
import net.minecraft.block.Block;
import vazkii.arl.item.ItemModBlock;
import net.minecraft.item.ItemBlock;
import net.minecraft.util.ResourceLocation;
import net.minecraft.block.state.IBlockState;
import vazkii.arl.interf.IModBlock;
import net.minecraft.block.BlockStairs;

public abstract class BlockModStairs extends BlockStairs implements IModBlock
{
    private final String[] variants;
    private final String bareName;
    
    public BlockModStairs(final String name, final IBlockState state) {
        super(state);
        this.variants = new String[] { name };
        this.func_149663_c(this.bareName = name);
        this.field_149783_u = true;
    }
    
    public ItemBlock createItemBlock(final ResourceLocation res) {
        return new ItemModBlock((Block)this, res);
    }
    
    @Nonnull
    public Block func_149663_c(@Nonnull final String name) {
        super.func_149663_c(name);
        this.setRegistryName(this.getPrefix() + name);
        ProxyRegistry.register((net.minecraftforge.registries.IForgeRegistryEntry<IForgeRegistryEntry>)this);
        ProxyRegistry.register((net.minecraftforge.registries.IForgeRegistryEntry<IForgeRegistryEntry>)this.createItemBlock(this.getRegistryName()));
        return (Block)this;
    }
    
    public String getBareName() {
        return this.bareName;
    }
    
    public String[] getVariants() {
        return this.variants;
    }
    
    public EnumRarity getBlockRarity(final ItemStack stack) {
        return EnumRarity.COMMON;
    }
    
    public IProperty[] getIgnoredProperties() {
        return new IProperty[0];
    }
    
    public IProperty getVariantProp() {
        return null;
    }
    
    public Class getVariantEnum() {
        return null;
    }
    
    public static void initStairs(final Block base, final int meta, final BlockStairs block) {
        RecipeHandler.addOreDictRecipe(ProxyRegistry.newStack((Block)block, 4), "B  ", "BB ", "BBB", 'B', ProxyRegistry.newStack(base, 1, meta));
    }
}
