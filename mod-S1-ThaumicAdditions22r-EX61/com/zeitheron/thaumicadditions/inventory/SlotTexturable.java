// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.thaumicadditions.inventory;

import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import com.zeitheron.hammercore.client.utils.texture.TextureAtlasSpriteFull;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import com.google.common.base.Predicates;
import net.minecraft.inventory.IInventory;
import net.minecraft.item.ItemStack;
import java.util.function.Predicate;
import net.minecraft.util.ResourceLocation;
import net.minecraft.inventory.Slot;

public class SlotTexturable extends Slot
{
    protected ResourceLocation tex;
    public Predicate<ItemStack> validator;
    
    public SlotTexturable(final IInventory inventoryIn, final int index, final int xPosition, final int yPosition) {
        super(inventoryIn, index, xPosition, yPosition);
        this.validator = (Predicate<ItemStack>)Predicates.alwaysTrue();
    }
    
    public SlotTexturable setValidator(final Predicate<ItemStack> validator) {
        this.validator = validator;
        return this;
    }
    
    public boolean func_75214_a(final ItemStack stack) {
        return this.validator.test(stack);
    }
    
    @SideOnly(Side.CLIENT)
    public TextureAtlasSprite getBackgroundSprite() {
        return (TextureAtlasSprite)TextureAtlasSpriteFull.sprite;
    }
    
    public SlotTexturable setBackgroundTexture(final ResourceLocation texture) {
        this.tex = texture;
        return this;
    }
    
    @SideOnly(Side.CLIENT)
    public ResourceLocation getBackgroundLocation() {
        return this.tex;
    }
}
