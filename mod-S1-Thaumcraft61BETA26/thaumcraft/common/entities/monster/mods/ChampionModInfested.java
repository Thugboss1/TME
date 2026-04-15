// 
// Decompiled by Procyon v0.6.0
// 

package thaumcraft.common.entities.monster.mods;

import net.minecraft.client.renderer.entity.RenderLivingBase;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import thaumcraft.client.fx.FXDispatcher;
import thaumcraft.common.lib.SoundsTC;
import net.minecraft.entity.Entity;
import thaumcraft.common.entities.monster.tainted.EntityTaintCrawler;
import net.minecraft.util.DamageSource;
import net.minecraft.entity.EntityLivingBase;

public class ChampionModInfested implements IChampionModifierEffect
{
    @Override
    public float performEffect(final EntityLivingBase boss, final EntityLivingBase target, final DamageSource source, final float amount) {
        if (boss.field_70170_p.field_73012_v.nextFloat() < 0.4f && !boss.field_70170_p.field_72995_K) {
            final EntityTaintCrawler spiderling = new EntityTaintCrawler(boss.field_70170_p);
            spiderling.func_70012_b(boss.field_70165_t, boss.field_70163_u + boss.field_70131_O / 2.0f, boss.field_70161_v, boss.field_70170_p.field_73012_v.nextFloat() * 360.0f, 0.0f);
            boss.field_70170_p.func_72838_d((Entity)spiderling);
            boss.func_184185_a(SoundsTC.gore, 0.5f, 1.0f);
        }
        return amount;
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void showFX(final EntityLivingBase boss) {
        if (boss.field_70170_p.field_73012_v.nextBoolean()) {
            FXDispatcher.INSTANCE.slimeJumpFX((Entity)boss, 0);
        }
    }
    
    @Override
    public void preRender(final EntityLivingBase boss, final RenderLivingBase renderLivingBase) {
    }
}
