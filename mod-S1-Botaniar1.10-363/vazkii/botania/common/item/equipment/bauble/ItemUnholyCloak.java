// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.common.item.equipment.bauble;

import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import java.util.Iterator;
import java.util.List;
import vazkii.botania.common.Botania;
import net.minecraft.util.SoundCategory;
import vazkii.botania.common.core.handler.ModSounds;
import net.minecraft.util.DamageSource;
import net.minecraft.entity.EntityLivingBase;
import com.google.common.base.Predicates;
import net.minecraft.entity.monster.IMob;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.entity.Entity;
import net.minecraft.item.ItemStack;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraftforge.event.entity.living.LivingHurtEvent;
import net.minecraft.util.ResourceLocation;

public class ItemUnholyCloak extends ItemHolyCloak
{
    private static final ResourceLocation texture;
    private static final ResourceLocation textureGlow;
    
    public ItemUnholyCloak() {
        super("unholyCloak");
    }
    
    @Override
    public boolean effectOnDamage(final LivingHurtEvent event, final EntityPlayer player, final ItemStack stack) {
        if (!event.getSource().func_76363_c()) {
            final int range = 6;
            final List mobs = player.field_70170_p.func_175647_a((Class)Entity.class, new AxisAlignedBB(player.field_70165_t - range, player.field_70163_u - range, player.field_70161_v - range, player.field_70165_t + range, player.field_70163_u + range, player.field_70161_v + range), Predicates.instanceOf((Class)IMob.class));
            for (final IMob mob : mobs) {
                if (mob instanceof EntityLivingBase) {
                    final EntityLivingBase entity = (EntityLivingBase)mob;
                    entity.func_70097_a(DamageSource.func_76365_a(player), event.getAmount());
                }
            }
            player.field_70170_p.func_184148_a((EntityPlayer)null, player.field_70165_t, player.field_70163_u, player.field_70161_v, ModSounds.unholyCloak, SoundCategory.PLAYERS, 1.0f, 1.0f);
            for (int i = 0; i < 90; ++i) {
                final float rad = i * 4.0f * 3.1415927f / 180.0f;
                final float xMotion = (float)Math.cos(rad) * 0.2f;
                final float zMotion = (float)Math.sin(rad) * 0.2f;
                Botania.proxy.wispFX(player.field_70165_t, player.field_70163_u + 0.5, player.field_70161_v, 0.4f + (float)Math.random() + 0.25f, 0.0f, 0.0f, 0.6f + (float)Math.random() * 0.2f, xMotion, 0.0f, zMotion);
            }
            return true;
        }
        return false;
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    ResourceLocation getCloakTexture() {
        return ItemUnholyCloak.texture;
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    ResourceLocation getCloakGlowTexture() {
        return ItemUnholyCloak.textureGlow;
    }
    
    static {
        texture = new ResourceLocation("botania:textures/model/cloak_unholy.png");
        textureGlow = new ResourceLocation("botania:textures/model/cloak_unholy_glow.png");
    }
}
