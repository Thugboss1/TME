// 
// Decompiled by Procyon v0.6.0
// 

package appeng.client.gui;

import net.minecraft.inventory.Slot;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.util.ResourceLocation;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import javax.annotation.Nullable;
import net.minecraft.inventory.IInventory;
import javax.annotation.Nonnull;
import net.minecraft.item.ItemStack;
import net.minecraftforge.items.SlotItemHandler;

class Size1Slot extends SlotItemHandler
{
    private final SlotItemHandler delegate;
    
    public Size1Slot(final SlotItemHandler delegate) {
        super(delegate.getItemHandler(), delegate.getSlotIndex(), delegate.field_75223_e, delegate.field_75221_f);
        this.delegate = delegate;
    }
    
    @Nonnull
    public ItemStack func_75211_c() {
        final ItemStack orgStack = this.delegate.func_75211_c();
        if (!orgStack.func_190926_b()) {
            final ItemStack modifiedStack = orgStack.func_77946_l();
            modifiedStack.func_190920_e(1);
            return modifiedStack;
        }
        return ItemStack.field_190927_a;
    }
    
    public boolean func_75216_d() {
        return this.delegate.func_75216_d();
    }
    
    public boolean func_75217_a(final IInventory inv, final int slotIn) {
        return this.delegate.func_75217_a(inv, slotIn);
    }
    
    public int func_75219_a() {
        return this.delegate.func_75219_a();
    }
    
    public int func_178170_b(final ItemStack stack) {
        return this.delegate.func_178170_b(stack);
    }
    
    @Nullable
    @SideOnly(Side.CLIENT)
    public String func_178171_c() {
        return this.delegate.func_178171_c();
    }
    
    public boolean func_82869_a(final EntityPlayer playerIn) {
        return this.delegate.func_82869_a(playerIn);
    }
    
    @SideOnly(Side.CLIENT)
    public boolean func_111238_b() {
        return this.delegate.func_111238_b();
    }
    
    @SideOnly(Side.CLIENT)
    public ResourceLocation getBackgroundLocation() {
        return this.delegate.getBackgroundLocation();
    }
    
    @SideOnly(Side.CLIENT)
    public TextureAtlasSprite getBackgroundSprite() {
        return this.delegate.getBackgroundSprite();
    }
    
    public int getSlotIndex() {
        return this.delegate.getSlotIndex();
    }
    
    public boolean isSameInventory(final Slot other) {
        return this.delegate.isSameInventory(other);
    }
}
