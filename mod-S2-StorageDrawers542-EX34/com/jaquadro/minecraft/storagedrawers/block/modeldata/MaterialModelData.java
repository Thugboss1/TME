// 
// Decompiled by Procyon v0.6.0
// 

package com.jaquadro.minecraft.storagedrawers.block.modeldata;

import com.jaquadro.minecraft.storagedrawers.block.tile.TileEntityTrim;
import com.jaquadro.minecraft.storagedrawers.block.tile.TileEntityDrawers;
import javax.annotation.Nonnull;
import net.minecraft.item.ItemStack;
import com.jaquadro.minecraft.chameleon.model.ModelData;

public final class MaterialModelData extends ModelData
{
    @Nonnull
    private final ItemStack matFront;
    @Nonnull
    private final ItemStack matSide;
    @Nonnull
    private final ItemStack matTrim;
    @Nonnull
    private final ItemStack effectiveMatFront;
    @Nonnull
    private final ItemStack effectiveMatSide;
    @Nonnull
    private final ItemStack effectiveMatTrim;
    
    public MaterialModelData(final TileEntityDrawers tile) {
        if (tile == null) {
            this.matFront = ItemStack.field_190927_a;
            this.matSide = ItemStack.field_190927_a;
            this.matTrim = ItemStack.field_190927_a;
            this.effectiveMatFront = ItemStack.field_190927_a;
            this.effectiveMatSide = ItemStack.field_190927_a;
            this.effectiveMatTrim = ItemStack.field_190927_a;
        }
        else {
            this.matFront = tile.material().getFront();
            this.matSide = tile.material().getSide();
            this.matTrim = tile.material().getTrim();
            this.effectiveMatFront = tile.material().getEffectiveFront();
            this.effectiveMatSide = tile.material().getEffectiveSide();
            this.effectiveMatTrim = tile.material().getEffectiveTrim();
        }
    }
    
    public MaterialModelData(final TileEntityTrim tile) {
        this.matFront = ItemStack.field_190927_a;
        this.effectiveMatFront = ItemStack.field_190927_a;
        if (tile == null) {
            this.matSide = ItemStack.field_190927_a;
            this.matTrim = ItemStack.field_190927_a;
            this.effectiveMatSide = ItemStack.field_190927_a;
            this.effectiveMatTrim = ItemStack.field_190927_a;
        }
        else {
            this.matSide = tile.material().getSide();
            this.matTrim = tile.material().getTrim();
            this.effectiveMatSide = tile.material().getEffectiveSide();
            this.effectiveMatTrim = tile.material().getEffectiveTrim();
        }
    }
    
    @Nonnull
    public ItemStack getMaterialFront() {
        return this.matFront;
    }
    
    @Nonnull
    public ItemStack getMaterialSide() {
        return this.matSide;
    }
    
    @Nonnull
    public ItemStack getMaterialTrim() {
        return this.matTrim;
    }
    
    @Nonnull
    public ItemStack getEffectiveMaterialFront() {
        return this.effectiveMatFront;
    }
    
    @Nonnull
    public ItemStack getEffectiveMaterialSide() {
        return this.effectiveMatSide;
    }
    
    @Nonnull
    public ItemStack getEffectiveMaterialTrim() {
        return this.effectiveMatTrim;
    }
    
    public boolean equals(final Object obj) {
        if (obj == null || obj.getClass() != this.getClass()) {
            return false;
        }
        final MaterialModelData other = (MaterialModelData)obj;
        return ItemStack.func_179545_c(this.matFront, other.matFront) && ItemStack.func_179545_c(this.matSide, other.matSide) && ItemStack.func_179545_c(this.matTrim, other.matTrim);
    }
    
    public int hashCode() {
        int c = 0;
        if (this.matFront != null) {
            c = 37 * c + ((this.matFront.func_77973_b() != null) ? this.matFront.func_77973_b().hashCode() : 0);
            c = 37 * c + this.matFront.func_77952_i();
        }
        else {
            c *= 37;
        }
        if (this.matSide != null) {
            c = 37 * c + ((this.matSide.func_77973_b() != null) ? this.matSide.func_77973_b().hashCode() : 0);
            c = 37 * c + this.matSide.func_77952_i();
        }
        else {
            c *= 37;
        }
        if (this.matTrim != null) {
            c = 37 * c + ((this.matTrim.func_77973_b() != null) ? this.matTrim.func_77973_b().hashCode() : 0);
            c = 37 * c + this.matTrim.func_77952_i();
        }
        else {
            c *= 37;
        }
        return c;
    }
}
