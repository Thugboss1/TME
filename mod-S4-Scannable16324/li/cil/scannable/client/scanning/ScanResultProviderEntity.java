// 
// Decompiled by Procyon v0.6.0
// 

package li.cil.scannable.client.scanning;

import net.minecraft.entity.monster.EntityGolem;
import net.minecraft.entity.boss.EntityDragon;
import net.minecraft.entity.monster.EntityGhast;
import net.minecraft.entity.monster.EntitySlime;
import net.minecraft.entity.monster.EntityMob;
import net.minecraft.entity.passive.EntitySquid;
import net.minecraft.entity.passive.EntityBat;
import net.minecraft.entity.passive.EntityAnimal;
import java.util.Objects;
import net.minecraft.entity.EntityList;
import net.minecraft.util.ResourceLocation;
import li.cil.scannable.api.Icons;
import java.util.Comparator;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLiving;
import li.cil.scannable.api.scanning.ScanResult;
import java.util.function.Consumer;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import java.util.Iterator;
import net.minecraft.util.math.MathHelper;
import net.minecraft.world.World;
import li.cil.scannable.common.item.ItemScannerModuleEntity;
import net.minecraft.util.math.Vec3d;
import java.util.Collection;
import li.cil.scannable.common.config.Settings;
import li.cil.scannable.common.init.Items;
import net.minecraft.item.ItemStack;
import net.minecraft.entity.player.EntityPlayer;
import java.util.ArrayList;
import net.minecraft.entity.EntityLivingBase;
import java.util.List;
import net.minecraft.util.math.AxisAlignedBB;
import li.cil.scannable.api.prefab.AbstractScanResultProvider;

public final class ScanResultProviderEntity extends AbstractScanResultProvider
{
    public static final ScanResultProviderEntity INSTANCE;
    private boolean scanAnimal;
    private boolean scanMonster;
    private String scanEntity;
    private AxisAlignedBB bounds;
    private int minX;
    private int maxX;
    private int minZ;
    private int maxZ;
    private int chunksPerTick;
    private int x;
    private int z;
    private final List<EntityLivingBase> entities;
    
    private ScanResultProviderEntity() {
        this.entities = new ArrayList<EntityLivingBase>();
    }
    
    @Override
    public int getEnergyCost(final EntityPlayer player, final ItemStack module) {
        if (Items.isModuleAnimal(module)) {
            return Settings.getEnergyCostModuleAnimal();
        }
        if (Items.isModuleMonster(module)) {
            return Settings.getEnergyCostModuleMonster();
        }
        if (Items.isModuleEntity(module)) {
            return Settings.getEnergyCostModuleEntity();
        }
        throw new IllegalArgumentException(String.format("Module not supported by this provider: %s", module));
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void initialize(final EntityPlayer player, final Collection<ItemStack> modules, final Vec3d center, final float radius, final int scanTicks) {
        super.initialize(player, modules, center, radius, scanTicks);
        this.scanAnimal = false;
        this.scanMonster = false;
        this.scanEntity = null;
        for (final ItemStack module : modules) {
            this.scanAnimal |= Items.isModuleAnimal(module);
            this.scanMonster |= Items.isModuleMonster(module);
            if (Items.isModuleEntity(module)) {
                this.scanEntity = ItemScannerModuleEntity.getEntity(module);
            }
        }
        this.bounds = new AxisAlignedBB(center.field_72450_a - radius, center.field_72448_b - radius, center.field_72449_c - radius, center.field_72450_a + radius, center.field_72448_b + radius, center.field_72449_c + radius);
        this.minX = MathHelper.func_76128_c((this.bounds.field_72340_a - World.MAX_ENTITY_RADIUS) / 16.0);
        this.maxX = MathHelper.func_76143_f((this.bounds.field_72336_d + World.MAX_ENTITY_RADIUS) / 16.0);
        this.minZ = MathHelper.func_76128_c((this.bounds.field_72339_c - World.MAX_ENTITY_RADIUS) / 16.0);
        this.maxZ = MathHelper.func_76143_f((this.bounds.field_72334_f + World.MAX_ENTITY_RADIUS) / 16.0);
        this.x = this.minX - 1;
        this.z = this.minZ;
        final int count = (this.maxX - this.minX + 1) * (this.maxZ - this.minZ + 1);
        this.chunksPerTick = MathHelper.func_76123_f(count / (float)scanTicks);
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void computeScanResults(final Consumer<ScanResult> callback) {
        final World world = this.player.func_130014_f_();
        for (int i = 0; i < this.chunksPerTick; ++i) {
            if (!this.moveNext()) {
                return;
            }
            world.func_72964_e(this.x, this.z).func_177430_a((Class)EntityLiving.class, this.bounds, (List)this.entities, this::FilterEntities);
            for (final EntityLivingBase entity : this.entities) {
                if (entity.field_70128_L) {
                    continue;
                }
                final Vec3d position = entity.func_174791_d();
                if (this.center.func_72438_d(position) >= this.radius) {
                    continue;
                }
                callback.accept(new ScanResultEntity((Entity)entity));
            }
            this.entities.clear();
        }
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void render(final Entity entity, final List<ScanResult> results, final float partialTicks) {
        GlStateManager.func_179140_f();
        GlStateManager.func_179097_i();
        GlStateManager.func_179147_l();
        final double posX = entity.field_70142_S + (entity.field_70165_t - entity.field_70142_S) * partialTicks;
        final double posY = entity.field_70137_T + (entity.field_70163_u - entity.field_70137_T) * partialTicks;
        final double posZ = entity.field_70136_U + (entity.field_70161_v - entity.field_70136_U) * partialTicks;
        final float yaw = entity.field_70126_B + (entity.field_70177_z - entity.field_70126_B) * partialTicks;
        final float pitch = entity.field_70127_C + (entity.field_70125_A - entity.field_70127_C) * partialTicks;
        final Vec3d lookVec = entity.func_70676_i(partialTicks).func_72432_b();
        final Vec3d viewerEyes = entity.func_174824_e(partialTicks);
        final boolean showDistance = entity.func_70093_af();
        ScanResult result = null;
        results.sort(Comparator.comparing(result -> {
            final ScanResultEntity resultEntity2 = (ScanResultEntity)result;
            final Vec3d entityEyes = resultEntity2.entity.func_174824_e(partialTicks);
            final Vec3d toResult = entityEyes.func_178788_d(viewerEyes);
            return Double.valueOf(lookVec.func_72430_b(toResult.func_72432_b()));
        }));
        final Iterator<ScanResult> iterator = results.iterator();
        while (iterator.hasNext()) {
            result = iterator.next();
            final ScanResultEntity resultEntity = (ScanResultEntity)result;
            final String name = resultEntity.entity.func_70005_c_();
            final ResourceLocation icon = isMonster(resultEntity.entity) ? Icons.WARNING : Icons.INFO;
            final Vec3d resultPos = resultEntity.entity.func_174824_e(partialTicks);
            final float distance = showDistance ? ((float)resultPos.func_178788_d(viewerEyes).func_72433_c()) : 0.0f;
            AbstractScanResultProvider.renderIconLabel(posX, posY, posZ, yaw, pitch, lookVec, viewerEyes, distance, resultPos, icon, name);
        }
        GlStateManager.func_179084_k();
        GlStateManager.func_179126_j();
        GlStateManager.func_179145_e();
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void reset() {
        super.reset();
        final boolean b = false;
        this.scanMonster = b;
        this.scanAnimal = b;
        this.bounds = null;
        final int n = 0;
        this.maxZ = n;
        this.minZ = n;
        this.maxX = n;
        this.minX = n;
        this.chunksPerTick = 0;
        final int n2 = 0;
        this.z = n2;
        this.x = n2;
        this.entities.clear();
    }
    
    @SideOnly(Side.CLIENT)
    private boolean moveNext() {
        ++this.x;
        if (this.x > this.maxX) {
            this.x = this.minX;
            ++this.z;
            if (this.z > this.maxZ) {
                this.chunksPerTick = 0;
                return false;
            }
        }
        return true;
    }
    
    private <T extends Entity> boolean FilterEntities(final T entity) {
        return (this.scanEntity != null && Objects.equals(this.scanEntity, EntityList.func_75621_b((Entity)entity))) || (this.scanAnimal && isAnimal(entity)) || (this.scanMonster && isMonster(entity));
    }
    
    private static boolean isAnimal(final Entity entity) {
        return entity instanceof EntityAnimal || entity instanceof EntityBat || entity instanceof EntitySquid;
    }
    
    private static boolean isMonster(final Entity entity) {
        return entity instanceof EntityMob || entity instanceof EntitySlime || entity instanceof EntityGhast || entity instanceof EntityDragon || entity instanceof EntityGolem;
    }
    
    static {
        INSTANCE = new ScanResultProviderEntity();
    }
    
    private static final class ScanResultEntity implements ScanResult
    {
        private final Entity entity;
        
        ScanResultEntity(final Entity entity) {
            this.entity = entity;
        }
        
        @Override
        public Vec3d getPosition() {
            return this.entity.func_174791_d();
        }
        
        @Override
        public AxisAlignedBB getRenderBounds() {
            return this.entity.func_184177_bl();
        }
    }
}
