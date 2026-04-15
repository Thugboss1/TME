// 
// Decompiled by Procyon v0.6.0
// 

package WayofTime.bloodmagic.potion;

import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.Minecraft;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.potion.PotionEffect;
import net.minecraft.util.ResourceLocation;
import net.minecraft.potion.Potion;

public class PotionBloodMagic extends Potion
{
    public static ResourceLocation texture;
    
    public PotionBloodMagic(final String name, final boolean badEffect, final int potionColor, final int iconIndexX, final int iconIndexY) {
        super(badEffect, potionColor);
        this.func_76390_b(name);
        this.func_76399_b(iconIndexX, iconIndexY);
    }
    
    public boolean shouldRenderInvText(final PotionEffect effect) {
        return true;
    }
    
    public PotionEffect apply(final EntityLivingBase entity, final int duration) {
        return this.apply(entity, duration, 0);
    }
    
    public PotionEffect apply(final EntityLivingBase entity, final int duration, final int level) {
        final PotionEffect effect = new PotionEffect((Potion)this, duration, level, false, false);
        entity.func_70690_d(effect);
        return effect;
    }
    
    public int getLevel(final EntityLivingBase entity) {
        final PotionEffect effect = entity.func_70660_b((Potion)this);
        if (effect != null) {
            return effect.func_76458_c();
        }
        return 0;
    }
    
    public boolean shouldRender(final PotionEffect effect) {
        return true;
    }
    
    @SideOnly(Side.CLIENT)
    public int func_76392_e() {
        Minecraft.func_71410_x().field_71446_o.func_110577_a(PotionBloodMagic.texture);
        return super.func_76392_e();
    }
    
    static {
        PotionBloodMagic.texture = new ResourceLocation("bloodmagic", "textures/misc/potions.png");
    }
}
