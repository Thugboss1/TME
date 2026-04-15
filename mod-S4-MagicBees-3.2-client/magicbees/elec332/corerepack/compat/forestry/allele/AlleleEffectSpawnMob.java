// 
// Decompiled by Procyon v0.6.0
// 

package magicbees.elec332.corerepack.compat.forestry.allele;

import javax.annotation.Nullable;
import java.util.Iterator;
import java.util.List;
import forestry.api.apiculture.BeeManager;
import java.util.Comparator;
import net.minecraft.util.math.AxisAlignedBB;
import java.util.Random;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.EntityLiving;
import net.minecraft.entity.EntityList;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.world.World;
import forestry.api.apiculture.IBeeHousing;
import forestry.api.apiculture.IBeeGenome;
import magicbees.elec332.corerepack.compat.forestry.EffectData;
import forestry.api.genetics.IEffectData;
import net.minecraft.util.ResourceLocation;

public class AlleleEffectSpawnMob extends AlleleEffectThrottled
{
    private final ResourceLocation mobType;
    private ResourceLocation mobTypePlayerNear;
    private int chance;
    private int maxMobs;
    private boolean angryOnPlayer;
    private boolean playerMustBeNear;
    
    public AlleleEffectSpawnMob(final ResourceLocation rl, final ResourceLocation mobType) {
        super(rl);
        this.chance = 100;
        this.maxMobs = 5;
        this.angryOnPlayer = false;
        this.playerMustBeNear = false;
        this.requiresWorkingQueen = true;
        this.mobType = mobType;
    }
    
    public AlleleEffectSpawnMob(final String s, final ResourceLocation mobType) {
        super(s);
        this.chance = 100;
        this.maxMobs = 5;
        this.angryOnPlayer = false;
        this.playerMustBeNear = false;
        this.requiresWorkingQueen = true;
        this.mobType = mobType;
    }
    
    public AlleleEffectSpawnMob(final String uid, final String unlocalizedName, final ResourceLocation mobType) {
        super(uid, unlocalizedName);
        this.chance = 100;
        this.maxMobs = 5;
        this.angryOnPlayer = false;
        this.playerMustBeNear = false;
        this.requiresWorkingQueen = true;
        this.mobType = mobType;
    }
    
    public AlleleEffectSpawnMob setSpawnChance(final int chance) {
        this.chance = chance;
        return this;
    }
    
    public AlleleEffectSpawnMob setMaxMobsInArea(final int maxMobs) {
        this.maxMobs = maxMobs;
        return this;
    }
    
    public AlleleEffectSpawnMob setOnlySpawnsWhenPlayersNear() {
        this.playerMustBeNear = true;
        return this;
    }
    
    public AlleleEffectSpawnMob setMobTypeWhenPlayerNear(final ResourceLocation mobType) {
        this.mobTypePlayerNear = mobType;
        return this;
    }
    
    public AlleleEffectSpawnMob setAngryOnPlayers() {
        this.angryOnPlayer = true;
        return this;
    }
    
    @Override
    public AlleleEffectSpawnMob setThrottle(final int throttle) {
        return (AlleleEffectSpawnMob)super.setThrottle(Math.max(6000, throttle));
    }
    
    @Override
    public IEffectData validateStorage(final IEffectData storedData) {
        if (storedData == null) {
            return (IEffectData)new EffectData(1, 0, 0);
        }
        return storedData;
    }
    
    @Override
    public IEffectData doEffectThrottled(final IBeeGenome genome, final IEffectData storedData, final IBeeHousing housing) {
        final World world = housing.getWorldObj();
        if (world.field_73012_v.nextInt(100) <= this.chance) {
            final EntityPlayer player = this.getClosestPlayer(genome, housing);
            if (player == null && this.playerMustBeNear) {
                return storedData;
            }
            this.spawn(player, this.angryOnPlayer, genome, housing);
        }
        return storedData;
    }
    
    protected boolean spawn(final EntityPlayer player, final boolean angry, final IBeeGenome genome, final IBeeHousing housing) {
        Entity entity = null;
        if (this.mobTypePlayerNear != null && player != null) {
            entity = EntityList.func_188429_b(this.mobTypePlayerNear, housing.getWorldObj());
        }
        if (entity == null) {
            entity = EntityList.func_188429_b(this.mobType, housing.getWorldObj());
        }
        if (entity == null) {
            return false;
        }
        if (AlleleEffect.getEntitiesInRange(genome, housing, entity.getClass()).size() > this.maxMobs) {
            return false;
        }
        final Random random = housing.getWorldObj().field_73012_v;
        final AxisAlignedBB aabb = AlleleEffect.getBounding(genome, housing);
        entity.func_70012_b(aabb.field_72340_a + random.nextDouble() * (aabb.field_72336_d - aabb.field_72340_a), aabb.field_72338_b + random.nextDouble() * (aabb.field_72337_e - aabb.field_72338_b), aabb.field_72339_c + random.nextDouble() * (aabb.field_72334_f - aabb.field_72339_c), random.nextFloat() * 360.0f, 0.0f);
        if (housing.getWorldObj().func_72838_d(entity)) {
            if (entity instanceof EntityLiving && angry && player != null) {
                ((EntityLiving)entity).func_70624_b((EntityLivingBase)player);
            }
            return true;
        }
        return false;
    }
    
    @Nullable
    protected EntityPlayer getClosestPlayer(final IBeeGenome genome, final IBeeHousing housing) {
        final List<EntityPlayer> players = AlleleEffect.getEntitiesInRange(genome, housing, EntityPlayer.class);
        EntityPlayer player = null;
        players.sort(Comparator.comparingDouble(player -> player.func_174818_b(housing.getCoordinates())));
        final Iterator<EntityPlayer> iterator = players.iterator();
        while (iterator.hasNext()) {
            player = iterator.next();
            if (BeeManager.armorApiaristHelper.wearsItems((EntityLivingBase)player, this.getUID(), true) >= 4) {
                return player;
            }
        }
        return null;
    }
}
