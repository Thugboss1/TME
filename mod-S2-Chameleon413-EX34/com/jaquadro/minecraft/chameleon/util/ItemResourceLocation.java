// 
// Decompiled by Procyon v0.6.0
// 

package com.jaquadro.minecraft.chameleon.util;

import javax.annotation.Nonnull;
import net.minecraft.block.Block;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.util.ResourceLocation;

public class ItemResourceLocation extends ResourceLocation
{
    private final int metadata;
    
    protected ItemResourceLocation(final int unused, final String domain, final String path, final int metadata) {
        super(0, new String[] { domain, path });
        this.metadata = metadata;
    }
    
    public ItemResourceLocation(final String domain, final String path, final int metadata) {
        this(0, domain, path, metadata);
    }
    
    public ItemResourceLocation(final ResourceLocation location, final int metadata) {
        this(0, location.func_110624_b(), location.func_110623_a(), metadata);
    }
    
    public ItemResourceLocation(final String combined) {
        super(0, extractPathParts(combined));
        this.metadata = extractMetadata(combined);
    }
    
    public int getMetadata() {
        return this.metadata;
    }
    
    @Nonnull
    public ItemStack getItemStack() {
        Item item = Item.func_111206_d(super.toString());
        if (item == null) {
            final Block block = Block.func_149684_b(super.toString());
            if (block != null) {
                item = Item.func_150898_a(block);
            }
        }
        if (item == null) {
            return ItemStack.field_190927_a;
        }
        return new ItemStack(item, 1, this.metadata);
    }
    
    public boolean equals(final Object object) {
        return this == object || (object instanceof ItemResourceLocation && super.equals(object) && this.metadata == ((ItemResourceLocation)object).metadata);
    }
    
    public int hashCode() {
        return 31 * super.hashCode() + this.metadata;
    }
    
    public String toString() {
        return super.toString() + ':' + this.metadata;
    }
    
    private static String[] extractPathParts(final String combined) {
        final String[] parts = combined.split(":");
        switch (parts.length) {
            case 1: {
                return new String[] { null, parts[0] };
            }
            case 2: {
                return parts;
            }
            default: {
                final String[] arr2 = new String[2];
                System.arraycopy(parts, 0, arr2, 0, 2);
                return arr2;
            }
        }
    }
    
    private static int extractMetadata(final String combined) {
        final String[] parts = combined.split(":");
        if (parts.length < 3) {
            return 32767;
        }
        try {
            return Integer.parseInt(parts[parts.length - 1]);
        }
        catch (final NumberFormatException e) {
            return 32767;
        }
    }
}
