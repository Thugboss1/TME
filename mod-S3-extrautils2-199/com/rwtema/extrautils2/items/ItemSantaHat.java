// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.items;

import net.minecraftforge.common.util.EnumHelper;
import net.minecraft.init.SoundEvents;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.world.World;
import com.rwtema.extrautils2.backend.model.PassthruModelItem;
import net.minecraft.client.renderer.block.model.IBakedModel;
import com.rwtema.extrautils2.backend.model.Textures;
import javax.annotation.Nullable;
import net.minecraft.entity.Entity;
import javax.annotation.Nonnull;
import net.minecraft.item.ItemStack;
import net.minecraft.inventory.EntityEquipmentSlot;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import com.rwtema.extrautils2.backend.IXUItem;
import net.minecraft.item.ItemArmor;

public class ItemSantaHat extends ItemArmor implements IXUItem
{
    public static final ItemArmor.ArmorMaterial SANTA;
    @SideOnly(Side.CLIENT)
    TextureAtlasSprite sprite;
    
    public ItemSantaHat() {
        super(ItemSantaHat.SANTA, 0, EntityEquipmentSlot.HEAD);
    }
    
    public boolean hasOverlay(@Nonnull final ItemStack stack) {
        return true;
    }
    
    @Nullable
    public String getArmorTexture(final ItemStack stack, final Entity entity, final EntityEquipmentSlot slot, final String type) {
        return super.getArmorTexture(stack, entity, slot, type);
    }
    
    public void registerTextures() {
        Textures.register("models/armor/santa_hat");
    }
    
    public IBakedModel createModel(final int metadata) {
        return (IBakedModel)new PassthruModelItem(this);
    }
    
    @SideOnly(Side.CLIENT)
    public TextureAtlasSprite getBaseTexture() {
        return this.sprite;
    }
    
    public void addQuads(final PassthruModelItem.ModelLayer model, final ItemStack stack, final World world, final EntityLivingBase entity) {
        model.addSprite(this.sprite);
    }
    
    public void postTextureRegister() {
        this.sprite = Textures.getSprite("models/armor/santa_hat");
    }
    
    public boolean renderAsTool() {
        return false;
    }
    
    public void clearCaches() {
    }
    
    public boolean allowOverride() {
        return true;
    }
    
    public int getMaxMetadata() {
        return 0;
    }
    
    static {
        SANTA = EnumHelper.addArmorMaterial("Santaman", "extrautils2:santa", 200, new int[] { 1, 1, 1, 1 }, 0, SoundEvents.field_187728_s, 1.0f);
    }
}
