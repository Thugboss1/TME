// 
// Decompiled by Procyon v0.6.0
// 

package slimeknights.mantle.inventory;

import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.util.ResourceLocation;
import net.minecraft.inventory.IInventory;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import javax.annotation.Nonnull;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemStack;
import net.minecraft.inventory.Slot;

public class SlotWrapper extends Slot
{
    public final Slot parent;
    
    public SlotWrapper(final Slot slot) {
        super(slot.field_75224_c, slot.getSlotIndex(), slot.field_75223_e, slot.field_75221_f);
        this.parent = slot;
    }
    
    public void func_75220_a(final ItemStack p_75220_1_, final ItemStack p_75220_2_) {
        this.parent.func_75220_a(p_75220_1_, p_75220_2_);
    }
    
    public void func_75218_e() {
        this.parent.func_75218_e();
    }
    
    public boolean func_75214_a(final ItemStack stack) {
        return this.parent.func_75214_a(stack);
    }
    
    public boolean func_82869_a(final EntityPlayer playerIn) {
        return this.parent.func_82869_a(playerIn);
    }
    
    public void func_75215_d(@Nonnull final ItemStack stack) {
        this.parent.func_75215_d(stack);
    }
    
    @Nonnull
    public ItemStack func_190901_a(final EntityPlayer playerIn, final ItemStack stack) {
        this.parent.func_190901_a(playerIn, stack);
        return stack;
    }
    
    @Nonnull
    public ItemStack func_75211_c() {
        return this.parent.func_75211_c();
    }
    
    public boolean func_75216_d() {
        return this.parent.func_75216_d();
    }
    
    public int func_75219_a() {
        return this.parent.func_75219_a();
    }
    
    public int func_178170_b(final ItemStack stack) {
        return this.parent.func_178170_b(stack);
    }
    
    @SideOnly(Side.CLIENT)
    public String func_178171_c() {
        return this.parent.func_178171_c();
    }
    
    @Nonnull
    public ItemStack func_75209_a(final int amount) {
        return this.parent.func_75209_a(amount);
    }
    
    public boolean func_75217_a(final IInventory inv, final int slotIn) {
        return this.parent.func_75217_a(inv, slotIn);
    }
    
    @Nonnull
    public ResourceLocation getBackgroundLocation() {
        return this.parent.getBackgroundLocation();
    }
    
    public void setBackgroundName(@Nonnull final String name) {
        this.parent.setBackgroundName(name);
    }
    
    @Nonnull
    public TextureAtlasSprite getBackgroundSprite() {
        return this.parent.getBackgroundSprite();
    }
    
    public void setBackgroundLocation(@Nonnull final ResourceLocation texture) {
        this.parent.setBackgroundLocation(texture);
    }
    
    @SideOnly(Side.CLIENT)
    public boolean func_111238_b() {
        return this.parent.func_111238_b();
    }
}
