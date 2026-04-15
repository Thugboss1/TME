// 
// Decompiled by Procyon v0.6.0
// 

package binnie.core;

import javax.annotation.Nonnull;
import net.minecraftforge.fml.common.Loader;
import net.minecraft.item.ItemStack;
import net.minecraft.block.Block;
import javax.annotation.Nullable;
import net.minecraftforge.fml.common.registry.ForgeRegistries;
import net.minecraft.util.ResourceLocation;
import net.minecraft.item.Item;

public class Mods
{
    public static final ModNonnull Forestry;
    public static final Mod IC2;
    public static final Mod Botania;
    
    static {
        Forestry = new ModNonnull("forestry");
        IC2 = new Mod("ic2");
        Botania = new Mod("botania");
    }
    
    public static class Mod
    {
        protected final String id;
        
        private Mod(final String id) {
            this.id = id;
        }
        
        @Nullable
        public Item item(final String name) {
            final ResourceLocation key = new ResourceLocation(this.id, name);
            if (!ForgeRegistries.ITEMS.containsKey(key)) {
                return null;
            }
            return (Item)ForgeRegistries.ITEMS.getValue(key);
        }
        
        @Nullable
        public Block block(final String name) {
            final ResourceLocation key = new ResourceLocation(this.id, name);
            if (!ForgeRegistries.BLOCKS.containsKey(key)) {
                throw new RuntimeException("Block not found: " + key);
            }
            return (Block)ForgeRegistries.BLOCKS.getValue(key);
        }
        
        public ItemStack stackWildcard(final String name, final int amount) {
            return this.stack(name, amount, 32767);
        }
        
        public ItemStack stackWildcard(final String name) {
            return this.stack(name, 1, 32767);
        }
        
        public ItemStack stack(final String name) {
            final Item item = this.item(name);
            if (item == null) {
                return ItemStack.field_190927_a;
            }
            return new ItemStack(item);
        }
        
        public ItemStack stack(final String name, final int amount) {
            final Item item = this.item(name);
            if (item == null) {
                return ItemStack.field_190927_a;
            }
            return new ItemStack(item, amount);
        }
        
        public ItemStack stack(final String name, final int amount, final int meta) {
            final Item item = this.item(name);
            if (item == null) {
                return ItemStack.field_190927_a;
            }
            return new ItemStack(item, amount, meta);
        }
        
        public boolean active() {
            return Loader.isModLoaded(this.id);
        }
    }
    
    public static class ModNonnull extends Mod
    {
        private ModNonnull(final String id) {
            super(id);
        }
        
        @Nonnull
        @Override
        public Item item(final String name) {
            final Item item = super.item(name);
            if (item == null) {
                throw new RuntimeException("Item not found: " + this.id + ':' + name);
            }
            return item;
        }
        
        @Nonnull
        @Override
        public Block block(final String name) {
            final Block block = super.block(name);
            if (block == null) {
                throw new RuntimeException("Block not found: " + this.id + ':' + name);
            }
            return block;
        }
        
        @Nonnull
        @Override
        public ItemStack stack(final String name) {
            final Item item = this.item(name);
            return new ItemStack(item);
        }
        
        @Nonnull
        @Override
        public ItemStack stack(final String name, final int amount) {
            final Item item = this.item(name);
            return new ItemStack(item, amount);
        }
        
        @Nonnull
        @Override
        public ItemStack stack(final String name, final int amount, final int meta) {
            final Item item = this.item(name);
            return new ItemStack(item, amount, meta);
        }
    }
}
