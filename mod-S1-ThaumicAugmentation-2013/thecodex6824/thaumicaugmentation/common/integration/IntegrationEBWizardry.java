// 
// Decompiled by Procyon v0.6.0
// 

package thecodex6824.thaumicaugmentation.common.integration;

import thaumcraft.api.capabilities.IPlayerKnowledge;
import net.minecraft.util.text.TextFormatting;
import net.minecraft.util.text.Style;
import net.minecraft.util.text.TextComponentTranslation;
import net.minecraft.entity.player.EntityPlayer;
import thaumcraft.api.capabilities.ThaumcraftCapabilities;
import electroblob.wizardry.entity.projectile.EntityMagicFireball;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraftforge.event.entity.living.LivingDamageEvent;

public class IntegrationEBWizardry implements IIntegrationHolder
{
    @Override
    public void preInit() {
    }
    
    @Override
    public void init() {
    }
    
    @Override
    public void postInit() {
    }
    
    public void onDamage(final LivingDamageEvent event) {
        if (event.getEntity() instanceof EntityPlayerMP) {
            final EntityPlayerMP player = (EntityPlayerMP)event.getEntity();
            if (event.getSource().func_76364_f() instanceof EntityMagicFireball && !ThaumcraftCapabilities.knowsResearch((EntityPlayer)player, new String[] { "f_fireball" })) {
                final IPlayerKnowledge knowledge = ThaumcraftCapabilities.getKnowledge((EntityPlayer)player);
                if (knowledge.addResearch("f_fireball")) {
                    knowledge.sync(player);
                    player.func_146105_b(new TextComponentTranslation("got.projectile", new Object[0]).func_150255_a(new Style().func_150238_a(TextFormatting.DARK_PURPLE)), true);
                }
            }
        }
    }
}
