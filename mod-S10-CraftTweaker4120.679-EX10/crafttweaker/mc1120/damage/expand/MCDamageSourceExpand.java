// 
// Decompiled by Procyon v0.6.0
// 

package crafttweaker.mc1120.damage.expand;

import crafttweaker.api.world.IVector3d;
import stanhebben.zenscript.annotations.ZenGetter;
import stanhebben.zenscript.annotations.ZenMethod;
import stanhebben.zenscript.annotations.Optional;
import crafttweaker.api.player.IPlayer;
import crafttweaker.api.entity.IEntityLivingBase;
import net.minecraft.util.EntityDamageSourceIndirect;
import stanhebben.zenscript.annotations.ZenMethodStatic;
import crafttweaker.mc1120.damage.MCDamageSource;
import net.minecraft.util.EntityDamageSource;
import crafttweaker.api.entity.IEntity;
import crafttweaker.api.minecraft.CraftTweakerMC;
import net.minecraft.util.DamageSource;
import crafttweaker.api.damage.IDamageSource;
import crafttweaker.annotations.ZenRegister;
import stanhebben.zenscript.annotations.ZenExpansion;

@ZenExpansion("crafttweaker.damage.IDamageSource")
@ZenRegister
public class MCDamageSourceExpand
{
    private static DamageSource getInternal(final IDamageSource expanded) {
        return CraftTweakerMC.getDamageSource(expanded);
    }
    
    @ZenMethodStatic
    public static IDamageSource createEntityDamage(final String damagetype, final IEntity source) {
        final EntityDamageSource damageSource = new EntityDamageSource(damagetype, CraftTweakerMC.getEntity(source));
        return new MCDamageSource((DamageSource)damageSource);
    }
    
    @ZenMethodStatic
    public static IDamageSource createIndirectDamage(final String damagetype, final IEntity source, final IEntity indirectEntity) {
        final EntityDamageSourceIndirect damageSource = new EntityDamageSourceIndirect(damagetype, CraftTweakerMC.getEntity(source), CraftTweakerMC.getEntity(indirectEntity));
        return new MCDamageSource((DamageSource)damageSource);
    }
    
    @ZenMethodStatic
    public static IDamageSource createMobDamage(final IEntityLivingBase mob) {
        return new MCDamageSource(DamageSource.func_76358_a(CraftTweakerMC.getEntityLivingBase(mob)));
    }
    
    @ZenMethodStatic
    public static IDamageSource createIndirectDamage(final IEntity source, final IEntityLivingBase indirectEntityIn) {
        return new MCDamageSource(DamageSource.func_188403_a(CraftTweakerMC.getEntity(source), CraftTweakerMC.getEntityLivingBase(indirectEntityIn)));
    }
    
    @ZenMethodStatic
    public static IDamageSource createPlayerDamage(final IPlayer player) {
        return new MCDamageSource(DamageSource.func_76365_a(CraftTweakerMC.getPlayer(player)));
    }
    
    @ZenMethodStatic
    public static IDamageSource createThrownDamage(final IEntity source, @Optional final IEntity indirectEntityIn) {
        return new MCDamageSource(DamageSource.func_76356_a(CraftTweakerMC.getEntity(source), CraftTweakerMC.getEntity(indirectEntityIn)));
    }
    
    @ZenMethodStatic
    public static IDamageSource createIndirectMagicDamage(final IEntity source, @Optional final IEntity indirectEntityIn) {
        return new MCDamageSource(DamageSource.func_76354_b(CraftTweakerMC.getEntity(source), CraftTweakerMC.getEntity(indirectEntityIn)));
    }
    
    @ZenMethodStatic
    public static IDamageSource createThornsDamage(final IEntity source) {
        return new MCDamageSource(DamageSource.func_92087_a(CraftTweakerMC.getEntity(source)));
    }
    
    @ZenMethodStatic
    public static IDamageSource createExplosionDamage(@Optional final IEntityLivingBase entityLivingBaseIn) {
        return new MCDamageSource(DamageSource.func_188405_b(CraftTweakerMC.getEntityLivingBase(entityLivingBaseIn)));
    }
    
    @ZenMethodStatic
    public static IDamageSource createOfType(final String type) {
        return new MCDamageSource(new DamageSource(type));
    }
    
    @ZenMethodStatic
    public static IDamageSource IN_FIRE() {
        return new MCDamageSource(DamageSource.field_76372_a);
    }
    
    @ZenMethodStatic
    public static IDamageSource LIGHTNING_BOLT() {
        return new MCDamageSource(DamageSource.field_180137_b);
    }
    
    @ZenMethodStatic
    public static IDamageSource ON_FIRE() {
        return new MCDamageSource(DamageSource.field_76370_b);
    }
    
    @ZenMethodStatic
    public static IDamageSource LAVA() {
        return new MCDamageSource(DamageSource.field_76371_c);
    }
    
    @ZenMethodStatic
    public static IDamageSource HOT_FLOOR() {
        return new MCDamageSource(DamageSource.field_190095_e);
    }
    
    @ZenMethodStatic
    public static IDamageSource IN_WALL() {
        return new MCDamageSource(DamageSource.field_76368_d);
    }
    
    @ZenMethodStatic
    public static IDamageSource CRAMMING() {
        return new MCDamageSource(DamageSource.field_191291_g);
    }
    
    @ZenMethodStatic
    public static IDamageSource DROWN() {
        return new MCDamageSource(DamageSource.field_76369_e);
    }
    
    @ZenMethodStatic
    public static IDamageSource STARVE() {
        return new MCDamageSource(DamageSource.field_76366_f);
    }
    
    @ZenMethodStatic
    public static IDamageSource CACTUS() {
        return new MCDamageSource(DamageSource.field_76367_g);
    }
    
    @ZenMethodStatic
    public static IDamageSource FALL() {
        return new MCDamageSource(DamageSource.field_76379_h);
    }
    
    @ZenMethodStatic
    public static IDamageSource FLY_INTO_WALL() {
        return new MCDamageSource(DamageSource.field_188406_j);
    }
    
    @ZenMethodStatic
    public static IDamageSource OUT_OF_WORLD() {
        return new MCDamageSource(DamageSource.field_76380_i);
    }
    
    @ZenMethodStatic
    public static IDamageSource GENERIC() {
        return new MCDamageSource(DamageSource.field_76377_j);
    }
    
    @ZenMethodStatic
    public static IDamageSource MAGIC() {
        return new MCDamageSource(DamageSource.field_76376_m);
    }
    
    @ZenMethodStatic
    public static IDamageSource WITHER() {
        return new MCDamageSource(DamageSource.field_82727_n);
    }
    
    @ZenMethodStatic
    public static IDamageSource ANVIL() {
        return new MCDamageSource(DamageSource.field_82728_o);
    }
    
    @ZenMethodStatic
    public static IDamageSource FALLING_BLOCK() {
        return new MCDamageSource(DamageSource.field_82729_p);
    }
    
    @ZenMethodStatic
    public static IDamageSource DRAGON_BREATH() {
        return new MCDamageSource(DamageSource.field_188407_q);
    }
    
    @ZenMethodStatic
    public static IDamageSource FIREWORKS() {
        return new MCDamageSource(DamageSource.field_191552_t);
    }
    
    @ZenMethod
    @ZenGetter("damageUnblockable")
    public static boolean isDamageUnblockable(final IDamageSource source) {
        return getInternal(source).func_76363_c();
    }
    
    @ZenMethod
    @ZenGetter("damageLocation")
    public static IVector3d getDamageLocation(final IDamageSource source) {
        return CraftTweakerMC.getIVector3d(getInternal(source).func_188404_v());
    }
}
