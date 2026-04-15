// 
// Decompiled by Procyon v0.6.0
// 

package blusunrize.immersiveengineering.api.tool;

import net.minecraft.util.DamageSource;
import java.util.function.Function;
import net.minecraft.util.SoundEvent;
import net.minecraft.util.ResourceLocation;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.util.math.RayTraceResult;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.client.util.ITooltipFlag;
import javax.annotation.Nullable;
import net.minecraft.world.World;
import java.util.LinkedHashMap;
import java.util.ArrayList;
import net.minecraft.nbt.NBTTagCompound;
import java.util.Iterator;
import java.util.Map;
import java.util.HashMap;
import java.util.List;
import net.minecraft.item.ItemStack;

public class BulletHandler
{
    public static ItemStack emptyCasing;
    public static ItemStack emptyShell;
    public static ItemStack basicCartridge;
    public static List<String> homingCartridges;
    public static HashMap<String, IBullet> registry;
    
    public static void registerBullet(final String name, final IBullet bullet) {
        BulletHandler.registry.put(name, bullet);
    }
    
    public static IBullet getBullet(String name) {
        name = handleLeagcyNames(name);
        return BulletHandler.registry.get(name);
    }
    
    public static String findRegistryName(final IBullet bullet) {
        if (bullet != null) {
            for (final Map.Entry<String, IBullet> entry : BulletHandler.registry.entrySet()) {
                if (bullet.equals(entry.getValue())) {
                    return entry.getKey();
                }
            }
        }
        return null;
    }
    
    public static ItemStack getBulletStack(String key) {
        key = handleLeagcyNames(key);
        final ItemStack stack = BulletHandler.basicCartridge.func_77946_l();
        stack.func_77982_d(new NBTTagCompound());
        stack.func_77978_p().func_74778_a("bullet", key);
        return stack;
    }
    
    public static String handleLeagcyNames(final String key) {
        if (key.equals("armorPiercing")) {
            return "armor_piercing";
        }
        if (key.equals("HE")) {
            return "he";
        }
        return key;
    }
    
    static {
        BulletHandler.emptyCasing = ItemStack.field_190927_a;
        BulletHandler.emptyShell = ItemStack.field_190927_a;
        BulletHandler.basicCartridge = ItemStack.field_190927_a;
        BulletHandler.homingCartridges = new ArrayList<String>();
        BulletHandler.registry = new LinkedHashMap<String, IBullet>();
    }
    
    public interface IBullet
    {
        default boolean isProperCartridge() {
            return true;
        }
        
        default String getTranslationKey(final ItemStack cartridge, final String baseName) {
            return baseName;
        }
        
        default void addTooltip(final ItemStack stack, @Nullable final World world, final List<String> list, final ITooltipFlag flag) {
        }
        
        default int getProjectileCount(@Nullable final EntityPlayer shooter) {
            return 1;
        }
        
        default Entity getProjectile(@Nullable final EntityPlayer shooter, final ItemStack cartridge, final Entity projectile, final boolean charged) {
            return projectile;
        }
        
        void onHitTarget(final World p0, final RayTraceResult p1, @Nullable final EntityLivingBase p2, final Entity p3, final boolean p4);
        
        ItemStack getCasing(final ItemStack p0);
        
        ResourceLocation[] getTextures();
        
        int getColour(final ItemStack p0, final int p1);
        
        default boolean isValidForTurret() {
            return false;
        }
        
        default SoundEvent getSound() {
            return null;
        }
    }
    
    public static class DamagingBullet implements IBullet
    {
        final Function<Entity[], DamageSource> damageSourceGetter;
        final float damage;
        boolean resetHurt;
        boolean setFire;
        ItemStack casing;
        ResourceLocation[] textures;
        
        public DamagingBullet(final Function<Entity[], DamageSource> damageSourceGetter, final float damage, final ItemStack casing, final ResourceLocation... textures) {
            this(damageSourceGetter, damage, false, false, casing, textures);
        }
        
        public DamagingBullet(final Function<Entity[], DamageSource> damageSourceGetter, final float damage, final boolean resetHurt, final boolean setFire, final ItemStack casing, final ResourceLocation... textures) {
            this.resetHurt = false;
            this.setFire = false;
            this.damageSourceGetter = damageSourceGetter;
            this.damage = damage;
            this.resetHurt = resetHurt;
            this.setFire = setFire;
            this.casing = casing;
            this.textures = textures;
        }
        
        float getDamage(final boolean headshot) {
            return this.damage * (headshot ? 1.5f : 1.0f);
        }
        
        @Override
        public void onHitTarget(final World world, final RayTraceResult target, @Nullable final EntityLivingBase shooter, final Entity projectile, final boolean headshot) {
            if (!world.field_72995_K && target.field_72308_g != null && this.damageSourceGetter != null && target.field_72308_g.func_70097_a((DamageSource)this.damageSourceGetter.apply(new Entity[] { projectile, (Entity)shooter, target.field_72308_g }), this.getDamage(headshot))) {
                if (this.resetHurt) {
                    target.field_72308_g.field_70172_ad = 0;
                }
                if (this.setFire) {
                    target.field_72308_g.func_70015_d(3);
                }
            }
        }
        
        @Override
        public ItemStack getCasing(final ItemStack stack) {
            return this.casing;
        }
        
        @Override
        public ResourceLocation[] getTextures() {
            return this.textures;
        }
        
        @Override
        public int getColour(final ItemStack stack, final int layer) {
            return -1;
        }
        
        @Override
        public boolean isValidForTurret() {
            return true;
        }
    }
}
