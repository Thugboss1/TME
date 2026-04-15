// 
// Decompiled by Procyon v0.6.0
// 

package de.teamlapen.vampirism.potion;

import de.teamlapen.lib.lib.util.UtilLib;
import net.minecraft.client.Minecraft;
import net.minecraft.potion.PotionEffect;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.util.ResourceLocation;
import net.minecraft.potion.Potion;

public class VampirismPotion extends Potion
{
    private static final ResourceLocation ICONS;
    @SideOnly(Side.CLIENT)
    private static final int ICON_TEXTURE_WIDTH = 144;
    @SideOnly(Side.CLIENT)
    private static final int ICON_TEXTURE_HEIGHT = 36;
    
    public VampirismPotion(final String name, final boolean badEffect, final int potionColor) {
        super(badEffect, potionColor);
        this.setRegistryName("vampirism", name);
        this.func_76390_b("effect.vampirism." + name);
    }
    
    public boolean func_76400_d() {
        return false;
    }
    
    @SideOnly(Side.CLIENT)
    public void renderHUDEffect(final int k, final int l, final PotionEffect effect, final Minecraft mc, final float alpha) {
        final int index = this.func_76392_e();
        if (index >= 0) {
            mc.func_110434_K().func_110577_a(VampirismPotion.ICONS);
            UtilLib.drawTexturedModalRect(0.0f, k + 3, l + 3, index % 8 * 18, index / 8 * 18, 18, 18, 144, 36);
        }
    }
    
    @SideOnly(Side.CLIENT)
    public void renderInventoryEffect(final int x, final int y, final PotionEffect effect, final Minecraft mc) {
        final int index = this.func_76392_e();
        if (index >= 0) {
            mc.func_110434_K().func_110577_a(VampirismPotion.ICONS);
            UtilLib.drawTexturedModalRect(0.0f, x + 6, y + 7, index % 8 * 18, index / 8 * 18, 18, 18, 144, 36);
        }
    }
    
    public VampirismPotion setIconIndex(final int p_76399_1_, final int p_76399_2_) {
        super.func_76399_b(p_76399_1_, p_76399_2_);
        return this;
    }
    
    static {
        ICONS = new ResourceLocation("vampirism", "textures/gui/potions.png");
    }
}
