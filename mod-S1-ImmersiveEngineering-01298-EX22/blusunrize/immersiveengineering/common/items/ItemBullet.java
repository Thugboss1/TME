// 
// Decompiled by Procyon v0.6.0
// 

package blusunrize.immersiveengineering.common.items;

import blusunrize.immersiveengineering.common.entities.EntityWolfpackShot;
import blusunrize.immersiveengineering.common.util.chickenbones.Matrix4;
import net.minecraft.util.math.Vec3d;
import blusunrize.immersiveengineering.common.entities.EntityRevolvershotHoming;
import blusunrize.immersiveengineering.common.entities.EntityRevolvershotFlare;
import java.util.Collection;
import net.minecraft.item.ItemPotion;
import net.minecraft.potion.PotionType;
import net.minecraft.util.math.BlockPos;
import net.minecraft.potion.PotionEffect;
import net.minecraft.entity.EntityAreaEffectCloud;
import net.minecraft.potion.PotionUtils;
import net.minecraft.item.ItemSplashPotion;
import net.minecraft.item.ItemLingeringPotion;
import java.util.Arrays;
import net.minecraft.util.text.translation.I18n;
import net.minecraft.client.util.ITooltipFlag;
import java.util.List;
import blusunrize.immersiveengineering.client.ClientProxy;
import net.minecraft.client.gui.FontRenderer;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import java.util.Iterator;
import blusunrize.immersiveengineering.common.util.ItemNBTHelper;
import java.util.Map;
import net.minecraft.util.NonNullList;
import net.minecraft.creativetab.CreativeTabs;
import blusunrize.immersiveengineering.common.util.IESounds;
import net.minecraft.util.SoundEvent;
import javax.annotation.Nullable;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.util.math.RayTraceResult;
import net.minecraft.world.World;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.DamageSource;
import net.minecraft.entity.Entity;
import java.util.function.Function;
import net.minecraft.util.ResourceLocation;
import blusunrize.immersiveengineering.common.Config;
import blusunrize.immersiveengineering.common.util.IEDamageSources;
import blusunrize.immersiveengineering.common.entities.EntityRevolvershot;
import blusunrize.immersiveengineering.api.tool.BulletHandler;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;

public class ItemBullet extends ItemIEBase implements IEItemInterfaces.ITextureOverride
{
    public ItemBullet() {
        super("bullet", 64, new String[] { "empty_casing", "empty_shell", "bullet" });
        BulletHandler.emptyCasing = new ItemStack((Item)this, 1, 0);
        BulletHandler.emptyShell = new ItemStack((Item)this, 1, 1);
        BulletHandler.basicCartridge = new ItemStack((Item)this, 1, 2);
    }
    
    public static void initBullets() {
        BulletHandler.registerBullet("casull", new BulletHandler.DamagingBullet(entities -> IEDamageSources.causeCasullDamage((EntityRevolvershot)entities[0], entities[1]), Config.IEConfig.Tools.bulletDamage_Casull, BulletHandler.emptyCasing, new ResourceLocation[] { new ResourceLocation("immersiveengineering:items/bullet_casull") }));
        BulletHandler.registerBullet("armor_piercing", new BulletHandler.DamagingBullet(entities -> IEDamageSources.causePiercingDamage((EntityRevolvershot)entities[0], entities[1]), Config.IEConfig.Tools.bulletDamage_AP, BulletHandler.emptyCasing, new ResourceLocation[] { new ResourceLocation("immersiveengineering:items/bullet_armor_piercing") }));
        BulletHandler.registerBullet("buckshot", new BulletHandler.DamagingBullet(entities -> IEDamageSources.causeBuckshotDamage((EntityRevolvershot)entities[0], entities[1]), Config.IEConfig.Tools.bulletDamage_Buck, true, false, BulletHandler.emptyShell, new ResourceLocation[] { new ResourceLocation("immersiveengineering:items/bullet_buckshot") }) {
            @Override
            public int getProjectileCount(final EntityPlayer shooter) {
                return 10;
            }
        });
        BulletHandler.registerBullet("he", new BulletHandler.DamagingBullet(null, 0.0f, BulletHandler.emptyCasing, new ResourceLocation[] { new ResourceLocation("immersiveengineering:items/bullet_he") }) {
            @Override
            public void onHitTarget(final World world, final RayTraceResult target, final EntityLivingBase shooter, final Entity projectile, final boolean headshot) {
                world.func_72876_a((Entity)shooter, projectile.field_70165_t, projectile.field_70163_u, projectile.field_70161_v, 2.0f, false);
            }
            
            @Override
            public Entity getProjectile(@Nullable final EntityPlayer shooter, final ItemStack cartridge, final Entity projectile, final boolean charged) {
                if (projectile instanceof EntityRevolvershot) {
                    ((EntityRevolvershot)projectile).setGravity(0.05f);
                    ((EntityRevolvershot)projectile).setMovementDecay(0.9f);
                }
                return projectile;
            }
            
            @Override
            public SoundEvent getSound() {
                return IESounds.revolverFireThump;
            }
        });
        BulletHandler.registerBullet("silver", new BulletHandler.DamagingBullet(entities -> IEDamageSources.causeSilverDamage((EntityRevolvershot)entities[0], entities[1]), Config.IEConfig.Tools.bulletDamage_Silver, BulletHandler.emptyCasing, new ResourceLocation[] { new ResourceLocation("immersiveengineering:items/bullet_silver") }));
        BulletHandler.registerBullet("dragonsbreath", new BulletHandler.DamagingBullet(entities -> IEDamageSources.causeDragonsbreathDamage((EntityRevolvershot)entities[0], entities[1]), Config.IEConfig.Tools.bulletDamage_Dragon, true, true, BulletHandler.emptyShell, new ResourceLocation[] { new ResourceLocation("immersiveengineering:items/bullet_dragonsbreath") }) {
            @Override
            public int getProjectileCount(final EntityPlayer shooter) {
                return 10;
            }
            
            @Override
            public Entity getProjectile(final EntityPlayer shooter, final ItemStack cartridge, final Entity projectile, final boolean electro) {
                ((EntityRevolvershot)projectile).setTickLimit(10);
                projectile.func_70015_d(3);
                return projectile;
            }
        });
        BulletHandler.registerBullet("potion", new PotionBullet());
        BulletHandler.registerBullet("flare", new FlareBullet());
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void func_150895_a(final CreativeTabs tab, final NonNullList<ItemStack> list) {
        if (this.func_194125_a(tab)) {
            list.add((Object)new ItemStack((Item)this, 1, 0));
            list.add((Object)new ItemStack((Item)this, 1, 1));
            for (final Map.Entry<String, BulletHandler.IBullet> entry : BulletHandler.registry.entrySet()) {
                if (entry.getValue().isProperCartridge()) {
                    final ItemStack s = new ItemStack((Item)this, 1, 2);
                    ItemNBTHelper.setString(s, "bullet", entry.getKey());
                    list.add((Object)s);
                }
            }
        }
    }
    
    @SideOnly(Side.CLIENT)
    public FontRenderer getFontRenderer(final ItemStack stack) {
        return ClientProxy.itemFont;
    }
    
    @SideOnly(Side.CLIENT)
    public void func_77624_a(final ItemStack stack, @Nullable final World world, final List<String> list, final ITooltipFlag flag) {
        if (stack.func_77952_i() == 2) {
            final String key = ItemNBTHelper.getString(stack, "bullet");
            final BulletHandler.IBullet bullet = BulletHandler.getBullet(key);
            if (bullet != null) {
                bullet.addTooltip(stack, world, list, flag);
            }
        }
    }
    
    public String func_77653_i(final ItemStack stack) {
        if (stack.func_77952_i() == 2) {
            String s = "item.immersiveengineering.bullet.";
            String key = ItemNBTHelper.getString(stack, "bullet");
            key = BulletHandler.handleLeagcyNames(key);
            s += key;
            final BulletHandler.IBullet bullet = BulletHandler.getBullet(key);
            if (bullet != null) {
                s = bullet.getTranslationKey(stack, s);
            }
            return I18n.func_74838_a(s + ".name").trim();
        }
        return super.func_77653_i(stack);
    }
    
    public boolean hasCustomItemColours() {
        return true;
    }
    
    public int getColourForIEItem(final ItemStack stack, final int pass) {
        if (stack.func_77960_j() == 2 && ItemNBTHelper.hasKey(stack, "bullet")) {
            final BulletHandler.IBullet bullet = BulletHandler.getBullet(ItemNBTHelper.getString(stack, "bullet"));
            if (bullet != null) {
                return bullet.getColour(stack, pass);
            }
        }
        return super.getColourForIEItem(stack, pass);
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public String getModelCacheKey(final ItemStack stack) {
        if (stack.func_77960_j() == 2 && ItemNBTHelper.hasKey(stack, "bullet")) {
            return ItemNBTHelper.getString(stack, "bullet");
        }
        return null;
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public List<ResourceLocation> getTextures(final ItemStack stack, final String key) {
        final BulletHandler.IBullet bullet = BulletHandler.getBullet(key);
        if (bullet != null) {
            return Arrays.asList(bullet.getTextures());
        }
        return Arrays.asList(new ResourceLocation("immersiveengieering:items/bullet_casull"));
    }
    
    public static class PotionBullet extends BulletHandler.DamagingBullet
    {
        public PotionBullet() {
            super(entities -> IEDamageSources.causePotionDamage((EntityRevolvershot)entities[0], entities[1]), Config.IEConfig.Tools.bulletDamage_Potion, BulletHandler.emptyCasing, new ResourceLocation[] { new ResourceLocation("immersiveengineering:items/bullet_potion"), new ResourceLocation("immersiveengineering:items/bullet_potion_layer") });
        }
        
        @Override
        public String getTranslationKey(final ItemStack cartridge, String baseName) {
            final ItemStack pot = ItemNBTHelper.getItemStack(cartridge, "potion");
            if (!pot.func_190926_b()) {
                if (pot.func_77973_b() instanceof ItemLingeringPotion) {
                    baseName += ".linger";
                }
                else if (pot.func_77973_b() instanceof ItemSplashPotion) {
                    baseName += ".splash";
                }
            }
            return baseName;
        }
        
        @Override
        public Entity getProjectile(final EntityPlayer shooter, final ItemStack cartridge, final Entity projectile, final boolean electro) {
            ((EntityRevolvershot)projectile).bulletPotion = ItemNBTHelper.getItemStack(cartridge, "potion");
            return projectile;
        }
        
        @Override
        public void onHitTarget(final World world, final RayTraceResult target, final EntityLivingBase shooter, final Entity projectile, final boolean headshot) {
            super.onHitTarget(world, target, shooter, projectile, headshot);
            final EntityRevolvershot bullet = (EntityRevolvershot)projectile;
            if (!bullet.bulletPotion.func_190926_b() && bullet.bulletPotion.func_77942_o()) {
                final PotionType potionType = PotionUtils.func_185191_c(bullet.bulletPotion);
                final List<PotionEffect> effects = PotionUtils.func_185189_a(bullet.bulletPotion);
                if (effects != null) {
                    if (bullet.bulletPotion.func_77973_b() instanceof ItemLingeringPotion) {
                        final EntityAreaEffectCloud entityareaeffectcloud = new EntityAreaEffectCloud(bullet.field_70170_p, bullet.field_70165_t, bullet.field_70163_u, bullet.field_70161_v);
                        entityareaeffectcloud.func_184481_a(shooter);
                        entityareaeffectcloud.func_184483_a(3.0f);
                        entityareaeffectcloud.func_184495_b(-0.5f);
                        entityareaeffectcloud.func_184485_d(10);
                        entityareaeffectcloud.func_184487_c(-entityareaeffectcloud.func_184490_j() / entityareaeffectcloud.func_184489_o());
                        entityareaeffectcloud.func_184484_a(potionType);
                        for (final PotionEffect potioneffect : effects) {
                            entityareaeffectcloud.func_184496_a(new PotionEffect(potioneffect.func_188419_a(), potioneffect.func_76459_b(), potioneffect.func_76458_c()));
                        }
                        bullet.field_70170_p.func_72838_d((Entity)entityareaeffectcloud);
                    }
                    else if (bullet.bulletPotion.func_77973_b() instanceof ItemSplashPotion) {
                        final List<EntityLivingBase> livingEntities = bullet.field_70170_p.func_72872_a((Class)EntityLivingBase.class, bullet.func_174813_aQ().func_72314_b(4.0, 2.0, 4.0));
                        if (livingEntities != null && !livingEntities.isEmpty()) {
                            for (final EntityLivingBase living : livingEntities) {
                                if (living.func_184603_cC()) {
                                    final double dist = bullet.func_70068_e((Entity)living);
                                    if (dist >= 16.0) {
                                        continue;
                                    }
                                    double dist2 = 1.0 - Math.sqrt(dist) / 4.0;
                                    if (living == target.field_72308_g) {
                                        dist2 = 1.0;
                                    }
                                    for (final PotionEffect p : effects) {
                                        if (p.func_188419_a().func_76403_b()) {
                                            p.func_188419_a().func_180793_a((Entity)bullet, (Entity)shooter, living, p.func_76458_c(), dist2);
                                        }
                                        else {
                                            final int j = (int)(dist2 * p.func_76459_b() + 0.5);
                                            if (j <= 20) {
                                                continue;
                                            }
                                            living.func_70690_d(new PotionEffect(p.func_188419_a(), j, p.func_76458_c()));
                                        }
                                    }
                                }
                            }
                        }
                    }
                    else if (target.field_72308_g instanceof EntityLivingBase) {
                        for (PotionEffect p2 : effects) {
                            if (p2.func_76459_b() < 1) {
                                p2 = new PotionEffect(p2.func_188419_a(), 1);
                            }
                            ((EntityLivingBase)target.field_72308_g).func_70690_d(p2);
                        }
                    }
                }
                world.func_175718_b(2002, new BlockPos((Entity)bullet), PotionUtils.func_185183_a(potionType));
            }
        }
        
        @Override
        public void addTooltip(final ItemStack stack, final World world, final List<String> list, final ITooltipFlag flag) {
            final ItemStack pot = ItemNBTHelper.getItemStack(stack, "potion");
            if (!pot.func_190926_b() && pot.func_77973_b() instanceof ItemPotion) {
                PotionUtils.func_185182_a(pot, (List)list, 1.0f);
            }
        }
        
        @Override
        public int getColour(final ItemStack stack, final int layer) {
            if (layer == 1) {
                final ItemStack pot = ItemNBTHelper.getItemStack(stack, "potion");
                return pot.func_190926_b() ? -13083194 : PotionUtils.func_185181_a((Collection)PotionUtils.func_185189_a(pot));
            }
            return -1;
        }
    }
    
    public static class FlareBullet implements BulletHandler.IBullet
    {
        static ResourceLocation[] textures;
        
        @Override
        public Entity getProjectile(final EntityPlayer shooter, final ItemStack cartridge, final Entity projectile, final boolean electro) {
            final EntityRevolvershotFlare flare = (shooter != null) ? new EntityRevolvershotFlare(projectile.field_70170_p, (EntityLivingBase)shooter, projectile.field_70159_w * 1.5, projectile.field_70181_x * 1.5, projectile.field_70179_y * 1.5, this, cartridge) : new EntityRevolvershotFlare(projectile.field_70170_p, projectile.field_70165_t, projectile.field_70163_u, projectile.field_70161_v, 0.0, 0.0, 0.0, this);
            flare.field_70159_w = projectile.field_70159_w;
            flare.field_70181_x = projectile.field_70181_x;
            flare.field_70179_y = projectile.field_70179_y;
            flare.bulletElectro = electro;
            flare.colour = this.getColour(cartridge, 1);
            flare.setColourSynced();
            return flare;
        }
        
        @Override
        public void onHitTarget(final World world, final RayTraceResult target, final EntityLivingBase shooter, final Entity projectile, final boolean headshot) {
        }
        
        @Override
        public ItemStack getCasing(final ItemStack stack) {
            return BulletHandler.emptyShell;
        }
        
        @Override
        public ResourceLocation[] getTextures() {
            return FlareBullet.textures;
        }
        
        @Override
        public void addTooltip(final ItemStack stack, final World world, final List<String> list, final ITooltipFlag flag) {
            if (stack.func_77973_b() instanceof IEItemInterfaces.IColouredItem) {
                final String hexCol = Integer.toHexString(((IEItemInterfaces.IColouredItem)stack.func_77973_b()).getColourForIEItem(stack, 1));
                list.add(I18n.func_74837_a("desc.immersiveengineering.info.bullet.flareColour", new Object[] { "<hexcol=" + hexCol + ":#" + hexCol + ">" }));
            }
        }
        
        @Override
        public int getColour(final ItemStack stack, final int layer) {
            if (layer != 1) {
                return -1;
            }
            return ItemNBTHelper.hasKey(stack, "flareColour") ? ItemNBTHelper.getInt(stack, "flareColour") : 13381126;
        }
        
        @Override
        public boolean isValidForTurret() {
            return true;
        }
        
        static {
            FlareBullet.textures = new ResourceLocation[] { new ResourceLocation("immersiveengineering:items/bullet_flare"), new ResourceLocation("immersiveengineering:items/bullet_flare_layer") };
        }
    }
    
    public static class HomingBullet extends BulletHandler.DamagingBullet
    {
        public HomingBullet(final float damage, final ResourceLocation... textures) {
            super(new Function<Entity[], DamageSource>() {
                @Override
                public DamageSource apply(final Entity[] entities) {
                    return IEDamageSources.causeHomingDamage((EntityRevolvershot)entities[0], entities[1]);
                }
            }, damage, BulletHandler.emptyCasing, textures);
        }
        
        @Override
        public Entity getProjectile(final EntityPlayer shooter, final ItemStack cartridge, final Entity projectile, final boolean electro) {
            final EntityRevolvershotHoming shot = (shooter != null) ? new EntityRevolvershotHoming(projectile.field_70170_p, (EntityLivingBase)shooter, projectile.field_70159_w * 1.5, projectile.field_70181_x * 1.5, projectile.field_70179_y * 1.5, this, cartridge) : new EntityRevolvershotHoming(projectile.field_70170_p, projectile.field_70165_t, projectile.field_70163_u, projectile.field_70161_v, 0.0, 0.0, 0.0, this);
            shot.field_70159_w = projectile.field_70159_w;
            shot.field_70181_x = projectile.field_70181_x;
            shot.field_70179_y = projectile.field_70179_y;
            shot.bulletElectro = electro;
            return shot;
        }
        
        @Override
        public int getColour(final ItemStack stack, final int layer) {
            return -1;
        }
    }
    
    public static class WolfpackBullet extends BulletHandler.DamagingBullet
    {
        public WolfpackBullet() {
            super(entities -> IEDamageSources.causeWolfpackDamage((EntityRevolvershot)entities[0], entities[1]), Config.IEConfig.Tools.bulletDamage_Wolfpack, BulletHandler.emptyShell, new ResourceLocation[] { new ResourceLocation("immersiveengineering:items/bullet_wolfpack") });
        }
        
        @Override
        public void onHitTarget(final World world, final RayTraceResult target, final EntityLivingBase shooter, final Entity projectile, final boolean headshot) {
            super.onHitTarget(world, target, shooter, projectile, headshot);
            final Vec3d v = new Vec3d(-projectile.field_70159_w, -projectile.field_70181_x, -projectile.field_70179_y);
            for (int split = 6, i = 0; i < split; ++i) {
                final float angle = i * (360.0f / split);
                final Matrix4 matrix = new Matrix4();
                matrix.rotate(angle, v.field_72450_a, v.field_72448_b, v.field_72449_c);
                Vec3d vecDir = new Vec3d(0.0, 1.0, 0.0);
                vecDir = matrix.apply(vecDir);
                final EntityWolfpackShot bullet = (shooter != null) ? new EntityWolfpackShot(world, shooter, vecDir.field_72450_a * 1.5, vecDir.field_72448_b * 1.5, vecDir.field_72449_c * 1.5, this, null) : new EntityWolfpackShot(world, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, this);
                if (target.field_72308_g instanceof EntityLivingBase) {
                    bullet.targetOverride = (EntityLivingBase)target.field_72308_g;
                }
                bullet.func_70107_b(target.field_72307_f.field_72450_a + vecDir.field_72450_a, target.field_72307_f.field_72448_b + vecDir.field_72448_b, target.field_72307_f.field_72449_c + vecDir.field_72449_c);
                bullet.field_70159_w = vecDir.field_72450_a * 0.375;
                bullet.field_70181_x = vecDir.field_72448_b * 0.375;
                bullet.field_70179_y = vecDir.field_72449_c * 0.375;
                world.func_72838_d((Entity)bullet);
            }
        }
        
        @Override
        public int getColour(final ItemStack stack, final int layer) {
            return -1;
        }
    }
    
    public static class WolfpackPartBullet extends BulletHandler.DamagingBullet
    {
        public WolfpackPartBullet() {
            super(entities -> IEDamageSources.causeWolfpackDamage((EntityRevolvershot)entities[0], entities[1]), Config.IEConfig.Tools.bulletDamage_WolfpackPart, BulletHandler.emptyCasing, new ResourceLocation[] { new ResourceLocation("immersiveengineering:items/bullet_wolfpack") });
        }
        
        @Override
        public boolean isProperCartridge() {
            return false;
        }
        
        @Override
        public int getColour(final ItemStack stack, final int layer) {
            return -1;
        }
    }
}
