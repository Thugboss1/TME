// 
// Decompiled by Procyon v0.6.0
// 

package cofh.core.util;

import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.init.Blocks;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.fml.common.registry.ForgeRegistries;
import net.minecraft.block.Block;
import cofh.core.util.core.IInitializer;

public abstract class PluginCore implements IInitializer
{
    protected final String modId;
    protected final String modName;
    protected boolean enable;
    protected boolean error;
    public static final String NUGGET = "nugget";
    public static final String INGOT = "ingot";
    public static final String ORE = "ore";
    public static final String BLOCK = "block";
    public static final String DUST = "dust";
    public static final String PLATE = "plate";
    
    public PluginCore(final String modId, final String modName) {
        this.modId = modId;
        this.modName = modName;
    }
    
    @Override
    public abstract boolean preInit();
    
    @Override
    public abstract boolean initialize();
    
    protected Block getBlock(final String id, final String name) {
        final Block block = (Block)ForgeRegistries.BLOCKS.getValue(new ResourceLocation(id + ":" + name));
        return (block == null) ? Blocks.field_150350_a : block;
    }
    
    protected Block getBlock(final String name) {
        return this.getBlock(this.modId, name);
    }
    
    protected ItemStack getItemStack(final String id, final String name, final int amount, final int meta) {
        final Item item = (Item)ForgeRegistries.ITEMS.getValue(new ResourceLocation(id + ":" + name));
        return (item != null) ? new ItemStack(item, amount, meta) : ItemStack.field_190927_a;
    }
    
    protected ItemStack getItemStack(final String name, final int amount, final int meta) {
        return this.getItemStack(this.modId, name, amount, meta);
    }
    
    protected ItemStack getItemStack(final String name, final int amount) {
        return this.getItemStack(this.modId, name, amount, 0);
    }
    
    protected ItemStack getItemStack(final String name) {
        return this.getItemStack(this.modId, name, 1, 0);
    }
}
