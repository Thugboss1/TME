// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.common.item.equipment.bauble;

import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import vazkii.botania.common.Botania;
import net.minecraft.util.SoundCategory;
import vazkii.botania.common.core.handler.ModSounds;
import net.minecraft.entity.Entity;
import net.minecraft.util.DamageSource;
import net.minecraft.item.ItemStack;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraftforge.event.entity.living.LivingHurtEvent;
import net.minecraft.util.ResourceLocation;

public class ItemBalanceCloak extends ItemHolyCloak
{
    private static final ResourceLocation texture;
    private static final ResourceLocation textureGlow;
    
    public ItemBalanceCloak() {
        super("balanceCloak");
    }
    
    @Override
    public boolean effectOnDamage(final LivingHurtEvent event, final EntityPlayer player, final ItemStack stack) {
        if (!event.getSource().func_82725_o()) {
            event.setAmount(event.getAmount() / 2.0f);
            if (event.getSource().func_76346_g() != null) {
                event.getSource().func_76346_g().func_70097_a(DamageSource.func_76354_b((Entity)player, (Entity)player), event.getAmount());
            }
            if (event.getAmount() > player.func_110143_aJ()) {
                event.setAmount(player.func_110143_aJ() - 1.0f);
            }
            player.field_70170_p.func_184148_a((EntityPlayer)null, player.field_70165_t, player.field_70163_u, player.field_70161_v, ModSounds.holyCloak, SoundCategory.PLAYERS, 1.0f, 1.0f);
            for (int i = 0; i < 30; ++i) {
                final double x = player.field_70165_t + Math.random() * player.field_70130_N * 2.0 - player.field_70130_N;
                final double y = player.field_70163_u + Math.random() * player.field_70131_O;
                final double z = player.field_70161_v + Math.random() * player.field_70130_N * 2.0 - player.field_70130_N;
                final boolean green = Math.random() > 0.5;
                Botania.proxy.sparkleFX(x, y, z, 0.3f, green ? 1.0f : 0.3f, green ? 0.3f : 1.0f, 0.8f + (float)Math.random() * 0.4f, 3);
            }
            return true;
        }
        return false;
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    ResourceLocation getCloakTexture() {
        return ItemBalanceCloak.texture;
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    ResourceLocation getCloakGlowTexture() {
        return ItemBalanceCloak.textureGlow;
    }
    
    static {
        texture = new ResourceLocation("botania:textures/model/cloak_balance.png");
        textureGlow = new ResourceLocation("botania:textures/model/cloak_balance_glow.png");
    }
}
