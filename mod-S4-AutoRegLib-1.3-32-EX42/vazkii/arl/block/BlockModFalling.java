// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.arl.block;

import net.minecraft.block.properties.IProperty;
import net.minecraft.item.EnumRarity;
import net.minecraft.item.ItemStack;
import vazkii.arl.item.ItemModBlock;
import net.minecraft.item.ItemBlock;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.registries.IForgeRegistryEntry;
import vazkii.arl.util.ProxyRegistry;
import net.minecraft.block.Block;
import javax.annotation.Nonnull;
import vazkii.arl.interf.IModBlock;
import net.minecraft.block.BlockFalling;

public abstract class BlockModFalling extends BlockFalling implements IModBlock
{
    private final String[] variants;
    private final String bareName;
    
    public BlockModFalling(final String name, String... variants) {
        if (variants.length == 0) {
            variants = new String[] { name };
        }
        this.bareName = name;
        this.variants = variants;
        if (this.registerInConstruction()) {
            this.func_149663_c(name);
        }
    }
    
    @Nonnull
    public Block func_149663_c(@Nonnull final String name) {
        super.func_149663_c(name);
        this.setRegistryName(this.getPrefix() + name);
        ProxyRegistry.register((net.minecraftforge.registries.IForgeRegistryEntry<IForgeRegistryEntry>)this);
        ProxyRegistry.register((net.minecraftforge.registries.IForgeRegistryEntry<IForgeRegistryEntry>)this.createItemBlock(new ResourceLocation(this.getPrefix() + name)));
        return (Block)this;
    }
    
    public ItemBlock createItemBlock(final ResourceLocation res) {
        return new ItemModBlock((Block)this, res);
    }
    
    public boolean registerInConstruction() {
        return true;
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
}
