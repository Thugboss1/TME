// 
// Decompiled by Procyon v0.6.0
// 

package de.teamlapen.vampirism_integrations.tan;

import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.resources.I18n;
import net.minecraft.client.Minecraft;
import net.minecraft.potion.PotionEffect;
import net.minecraft.entity.Entity;
import de.teamlapen.vampirism.util.Helper;
import net.minecraft.entity.EntityLivingBase;
import toughasnails.potion.PotionHyperthermia;

public class PotionHyperthermiaVampirism extends PotionHyperthermia
{
    public PotionHyperthermiaVampirism(final int id) {
        super(id);
    }
    
    public void func_76394_a(final EntityLivingBase entity, final int amplifier) {
        if (Helper.isVampire((Entity)entity)) {
            final int hurtResistantTime = entity.field_70172_ad;
            super.func_76394_a(entity, amplifier);
            entity.field_70172_ad = hurtResistantTime;
        }
        super.func_76394_a(entity, amplifier);
    }
    
    @SideOnly(Side.CLIENT)
    public void renderInventoryEffect(final int x, final int y, final PotionEffect effect, final Minecraft mc) {
        super.renderInventoryEffect(x, y, effect, mc);
        if (Helper.isVampire((Entity)mc.field_71439_g)) {
            final String s1 = I18n.func_135052_a(this.func_76393_a(), new Object[0]);
            mc.field_71466_p.func_175063_a(s1, (float)(x + 10 + 18), (float)(y + 6), 16777215);
            final String s2 = "Vampirism";
            mc.field_71466_p.func_175063_a(s2, (float)(x + 10 + 18), (float)(y + 6 + 10), 8355711);
        }
    }
    
    @SideOnly(Side.CLIENT)
    public boolean shouldRenderInvText(final PotionEffect effect) {
        return false;
    }
}
