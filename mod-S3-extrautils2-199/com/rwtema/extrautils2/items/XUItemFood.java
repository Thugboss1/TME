// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.items;

import net.minecraft.entity.EntityLivingBase;
import com.rwtema.extrautils2.backend.model.PassthruModelItem;
import net.minecraft.client.renderer.block.model.IBakedModel;
import com.rwtema.extrautils2.backend.model.Textures;
import javax.annotation.OverridingMethodsMustInvokeSuper;
import javax.annotation.Nonnull;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.world.World;
import net.minecraft.item.ItemStack;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import com.rwtema.extrautils2.backend.IXUItem;
import net.minecraft.item.ItemFood;

public abstract class XUItemFood extends ItemFood implements IXUItem
{
    final String texture;
    @SideOnly(Side.CLIENT)
    TextureAtlasSprite sprite;
    
    public XUItemFood(final int amount, final float saturation, final boolean isWolfFood, final String texture) {
        super(amount, saturation, isWolfFood);
        this.texture = texture;
    }
    
    @OverridingMethodsMustInvokeSuper
    protected void func_77849_c(final ItemStack stack, final World worldIn, @Nonnull final EntityPlayer player) {
        super.func_77849_c(stack, worldIn, player);
    }
    
    @SideOnly(Side.CLIENT)
    public void registerTextures() {
        Textures.register(this.texture);
    }
    
    @SideOnly(Side.CLIENT)
    public IBakedModel createModel(final int metadata) {
        return (IBakedModel)new PassthruModelItem(this);
    }
    
    public TextureAtlasSprite getBaseTexture() {
        return this.sprite;
    }
    
    public void addQuads(final PassthruModelItem.ModelLayer model, final ItemStack stack, final World world, final EntityLivingBase entity) {
        model.addTintedSprite(this.sprite, true, -1);
    }
    
    public void postTextureRegister() {
        this.sprite = Textures.getSprite(this.texture);
    }
    
    public boolean renderAsTool() {
        return false;
    }
    
    public void clearCaches() {
        this.sprite = null;
    }
    
    public boolean allowOverride() {
        return true;
    }
    
    public int getMaxMetadata() {
        return 0;
    }
}
