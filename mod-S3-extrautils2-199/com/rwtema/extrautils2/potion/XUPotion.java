// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.potion;

import net.minecraft.client.gui.Gui;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.client.renderer.texture.TextureMap;
import com.rwtema.extrautils2.backend.model.Textures;
import net.minecraft.client.Minecraft;
import net.minecraft.potion.PotionEffect;
import com.rwtema.extrautils2.ExtraUtils2;
import com.rwtema.extrautils2.utils.Lang;
import net.minecraft.potion.Potion;

public class XUPotion extends Potion
{
    public final String xuName;
    public final String texture;
    
    public XUPotion(final String xuName, final boolean isBadEffectIn, final int liquidColorIn) {
        super(isBadEffectIn, liquidColorIn);
        this.xuName = xuName;
        final String baseName = Lang.stripText(xuName);
        this.func_76390_b("effect.xu2." + baseName);
        this.texture = "potions/" + baseName;
        ExtraUtils2.proxy.registerTexture(this.texture);
    }
    
    @SideOnly(Side.CLIENT)
    public void renderInventoryEffect(final int x, final int y, final PotionEffect effect, final Minecraft mc) {
        final TextureAtlasSprite sprite = Textures.getSprite(this.texture);
        final GuiScreen screen = Minecraft.func_71410_x().field_71462_r;
        if (screen != null) {
            mc.func_110434_K().func_110577_a(TextureMap.field_110575_b);
            screen.func_175175_a(x + 7, y + 7, sprite, 16, 16);
        }
    }
    
    @SideOnly(Side.CLIENT)
    public void renderHUDEffect(final int x, final int y, final PotionEffect effect, final Minecraft mc, final float alpha) {
        final TextureAtlasSprite sprite = Textures.getSprite(this.texture);
        final Gui screen = (Gui)Minecraft.func_71410_x().field_71456_v;
        if (screen != null) {
            mc.func_110434_K().func_110577_a(TextureMap.field_110575_b);
            screen.func_175175_a(x + 4, y + 4, sprite, 16, 16);
        }
    }
}
