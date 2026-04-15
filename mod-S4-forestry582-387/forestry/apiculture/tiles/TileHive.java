// 
// Decompiled by Procyon v0.6.0
// 

package forestry.apiculture.tiles;

import net.minecraft.entity.monster.EntityPigZombie;
import net.minecraft.entity.monster.EntityEnderman;
import net.minecraft.entity.monster.IMob;
import net.minecraft.util.EntitySelectors;
import forestry.core.utils.DamageSourceForestry;
import net.minecraft.util.math.Vec3d;
import com.mojang.authlib.GameProfile;
import net.minecraft.world.biome.Biome;
import forestry.api.core.EnumHumidity;
import forestry.api.core.EnumTemperature;
import forestry.api.apiculture.IBeekeepingLogic;
import forestry.api.apiculture.IBeeHousingInventory;
import forestry.api.apiculture.IBeeListener;
import forestry.api.apiculture.IBeeModifier;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.network.NetworkManager;
import net.minecraft.network.play.server.SPacketUpdateTileEntity;
import forestry.core.utils.NetworkUtil;
import forestry.core.network.packets.PacketActiveUpdate;
import forestry.core.utils.ItemStackUtil;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.nbt.NBTTagCompound;
import java.util.Iterator;
import net.minecraft.inventory.IInventory;
import forestry.core.utils.InventoryUtil;
import forestry.api.genetics.IAllele;
import forestry.api.apiculture.hives.IHiveRegistry;
import net.minecraft.block.Block;
import net.minecraft.block.state.IBlockState;
import forestry.apiculture.blocks.BlockBeeHives;
import net.minecraft.item.ItemStack;
import forestry.api.apiculture.IBeeGenome;
import forestry.apiculture.genetics.BeeDefinition;
import forestry.api.apiculture.BeeManager;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.block.material.Material;
import net.minecraft.entity.player.EntityPlayer;
import java.util.List;
import java.util.Collections;
import forestry.apiculture.genetics.alleles.AlleleEffect;
import net.minecraft.world.EnumDifficulty;
import forestry.apiculture.ModuleApiculture;
import net.minecraft.world.EnumSkyBlock;
import forestry.core.config.Config;
import forestry.api.core.ForestryAPI;
import javax.annotation.Nullable;
import forestry.api.apiculture.IBee;
import forestry.core.utils.TickHelper;
import net.minecraft.entity.EntityLivingBase;
import com.google.common.base.Predicate;
import forestry.api.core.IErrorLogic;
import forestry.apiculture.WorldgenBeekeepingLogic;
import forestry.core.inventory.InventoryAdapter;
import net.minecraft.util.DamageSource;
import forestry.api.apiculture.IBeeHousing;
import forestry.core.tiles.IActivatable;
import forestry.api.apiculture.IHiveTile;
import net.minecraft.util.ITickable;
import net.minecraft.tileentity.TileEntity;

public class TileHive extends TileEntity implements ITickable, IHiveTile, IActivatable, IBeeHousing
{
    private static final DamageSource damageSourceBeeHive;
    private final InventoryAdapter contained;
    private final HiveBeeHousingInventory inventory;
    private final WorldgenBeekeepingLogic beeLogic;
    private final IErrorLogic errorLogic;
    private final Predicate<EntityLivingBase> beeTargetPredicate;
    private final TickHelper tickHelper;
    @Nullable
    private IBee containedBee;
    private boolean active;
    private boolean angry;
    private int calmTime;
    private boolean updatedLight;
    
    public TileHive() {
        this.contained = new InventoryAdapter(2, "Contained");
        this.tickHelper = new TickHelper();
        this.containedBee = null;
        this.active = false;
        this.angry = false;
        this.inventory = new HiveBeeHousingInventory(this);
        this.beeLogic = new WorldgenBeekeepingLogic(this);
        this.errorLogic = ForestryAPI.errorStateRegistry.createErrorLogic();
        this.beeTargetPredicate = (Predicate<EntityLivingBase>)new BeeTargetPredicate(this);
    }
    
    public void func_73660_a() {
        if (Config.generateBeehivesDebug) {
            return;
        }
        this.tickHelper.onTick();
        if (this.field_145850_b.field_72995_K) {
            if (!this.updatedLight && this.tickHelper.updateOnInterval(100)) {
                this.updatedLight = this.field_145850_b.func_180500_c(EnumSkyBlock.BLOCK, this.func_174877_v());
            }
            if (this.active && this.tickHelper.updateOnInterval(4) && this.beeLogic.canDoBeeFX()) {
                this.beeLogic.doBeeFX();
            }
        }
        else {
            final boolean canWork = this.beeLogic.canWork();
            if (this.tickHelper.updateOnInterval(this.angry ? 10 : 200)) {
                if (this.calmTime == 0) {
                    if (canWork) {
                        if (this.angry && ModuleApiculture.hiveDamageOnAttack && (this.field_145850_b.func_72912_H().func_176130_y() != EnumDifficulty.PEACEFUL || ModuleApiculture.hivesDamageOnPeaceful)) {
                            final AxisAlignedBB boundingBox = AlleleEffect.getBounding(this.getContainedBee().getGenome(), this);
                            final List<EntityLivingBase> entities = this.field_145850_b.func_175647_a((Class)EntityLivingBase.class, boundingBox, (Predicate)this.beeTargetPredicate);
                            if (!entities.isEmpty()) {
                                Collections.shuffle(entities);
                                final EntityLivingBase entity = entities.get(0);
                                if ((entity instanceof EntityPlayer || !ModuleApiculture.hivesDamageOnlyPlayers) && (!entity.func_70055_a(Material.field_151586_h) || ModuleApiculture.hivesDamageUnderwater)) {
                                    attack(entity, 2);
                                }
                            }
                        }
                        this.beeLogic.doWork();
                    }
                }
                else {
                    --this.calmTime;
                }
            }
            this.setActive(this.calmTime == 0);
        }
    }
    
    public IBee getContainedBee() {
        if (this.containedBee == null) {
            IBeeGenome beeGenome = null;
            final ItemStack containedBee = this.contained.func_70301_a(0);
            if (!containedBee.func_190926_b()) {
                final IBee bee = BeeManager.beeRoot.getMember(containedBee);
                if (bee != null) {
                    beeGenome = bee.getGenome();
                }
            }
            if (beeGenome == null) {
                beeGenome = this.getGenomeFromBlock();
            }
            if (beeGenome == null) {
                beeGenome = BeeDefinition.FOREST.getGenome();
            }
            this.containedBee = BeeManager.beeRoot.getBee(beeGenome);
        }
        return this.containedBee;
    }
    
    @Nullable
    private IBeeGenome getGenomeFromBlock() {
        if (this.field_145850_b.func_175667_e(this.field_174879_c)) {
            final IBlockState blockState = this.field_145850_b.func_180495_p(this.field_174879_c);
            final Block block = blockState.func_177230_c();
            if (block instanceof BlockBeeHives) {
                final IHiveRegistry.HiveType hiveType = BlockBeeHives.getHiveType(blockState);
                final String speciesUid = hiveType.getSpeciesUid();
                final IAllele[] template = BeeManager.beeRoot.getTemplate(speciesUid);
                if (template != null) {
                    return BeeManager.beeRoot.templateAsGenome(template);
                }
            }
        }
        return null;
    }
    
    public void setContained(final List<ItemStack> bees) {
        for (final ItemStack itemstack : bees) {
            InventoryUtil.addStack((IInventory)this.contained, itemstack, true);
        }
    }
    
    public void func_145839_a(final NBTTagCompound nbttagcompound) {
        super.func_145839_a(nbttagcompound);
        this.contained.readFromNBT(nbttagcompound);
        this.beeLogic.readFromNBT(nbttagcompound);
    }
    
    public NBTTagCompound func_189515_b(NBTTagCompound nbttagcompound) {
        nbttagcompound = super.func_189515_b(nbttagcompound);
        this.contained.writeToNBT(nbttagcompound);
        this.beeLogic.writeToNBT(nbttagcompound);
        return nbttagcompound;
    }
    
    public void calmBees() {
        this.calmTime = 5;
        this.setActive(this.angry = false);
    }
    
    public boolean isAngry() {
        return this.angry;
    }
    
    public void onAttack(final World world, final BlockPos pos, final EntityPlayer player) {
        if (this.calmTime == 0) {
            this.angry = true;
        }
    }
    
    public void onBroken(final World world, final BlockPos pos, final EntityPlayer player, final boolean canHarvest) {
        if (this.calmTime == 0) {
            attack((EntityLivingBase)player, 10);
        }
        if (canHarvest) {
            for (final ItemStack beeStack : InventoryUtil.getStacks((IInventory)this.contained)) {
                if (beeStack != null) {
                    ItemStackUtil.dropItemStackAsEntity(beeStack, world, pos);
                }
            }
        }
    }
    
    private static void attack(final EntityLivingBase entity, final int maxDamage) {
        final double attackAmount = entity.field_70170_p.field_73012_v.nextDouble() / 2.0 + 0.5;
        final int damage = (int)(attackAmount * maxDamage);
        if (damage > 0) {
            final int count = BeeManager.armorApiaristHelper.wearsItems(entity, TileHive.damageSourceBeeHive.field_76373_n, true);
            if (entity.field_70170_p.field_73012_v.nextInt(4) >= count) {
                entity.func_70097_a(TileHive.damageSourceBeeHive, (float)damage);
            }
        }
    }
    
    public boolean isActive() {
        return this.active;
    }
    
    public void setActive(final boolean active) {
        if (this.active == active) {
            return;
        }
        this.active = active;
        if (!this.field_145850_b.field_72995_K) {
            NetworkUtil.sendNetworkPacket(new PacketActiveUpdate(this), this.field_174879_c, this.field_145850_b);
        }
    }
    
    @Nullable
    public SPacketUpdateTileEntity func_189518_D_() {
        return new SPacketUpdateTileEntity(this.field_174879_c, 0, this.func_189517_E_());
    }
    
    public NBTTagCompound func_189517_E_() {
        final NBTTagCompound nbt = super.func_189517_E_();
        nbt.func_74757_a("active", this.calmTime == 0);
        this.beeLogic.writeToNBT(nbt);
        return nbt;
    }
    
    public void handleUpdateTag(final NBTTagCompound tag) {
        super.handleUpdateTag(tag);
        this.setActive(tag.func_74767_n("active"));
        this.beeLogic.readFromNBT(tag);
    }
    
    @SideOnly(Side.CLIENT)
    public void onDataPacket(final NetworkManager net, final SPacketUpdateTileEntity pkt) {
        super.onDataPacket(net, pkt);
        final NBTTagCompound nbt = pkt.func_148857_g();
        this.handleUpdateTag(nbt);
    }
    
    public Iterable<IBeeModifier> getBeeModifiers() {
        return (Iterable<IBeeModifier>)Collections.emptyList();
    }
    
    public Iterable<IBeeListener> getBeeListeners() {
        return (Iterable<IBeeListener>)Collections.emptyList();
    }
    
    public IBeeHousingInventory getBeeInventory() {
        return this.inventory;
    }
    
    public IBeekeepingLogic getBeekeepingLogic() {
        return this.beeLogic;
    }
    
    public EnumTemperature getTemperature() {
        return EnumTemperature.getFromBiome(this.getBiome(), this.func_174877_v());
    }
    
    public EnumHumidity getHumidity() {
        final float humidity = this.getBiome().func_76727_i();
        return EnumHumidity.getFromValue(humidity);
    }
    
    public int getBlockLightValue() {
        return this.func_145831_w().func_72935_r() ? 15 : 0;
    }
    
    public boolean canBlockSeeTheSky() {
        return true;
    }
    
    public boolean isRaining() {
        return this.field_145850_b.func_175727_C(this.func_174877_v().func_177984_a());
    }
    
    public World getWorldObj() {
        return this.field_145850_b;
    }
    
    public Biome getBiome() {
        return this.func_145831_w().func_180494_b(this.func_174877_v());
    }
    
    @Nullable
    public GameProfile getOwner() {
        return null;
    }
    
    public Vec3d getBeeFXCoordinates() {
        final BlockPos pos = this.func_174877_v();
        return new Vec3d(pos.func_177958_n() + 0.5, pos.func_177956_o() + 0.25, pos.func_177952_p() + 0.5);
    }
    
    public IErrorLogic getErrorLogic() {
        return this.errorLogic;
    }
    
    public BlockPos getCoordinates() {
        return this.func_174877_v();
    }
    
    static {
        damageSourceBeeHive = new DamageSourceForestry("bee.hive");
    }
    
    private static class BeeTargetPredicate implements Predicate<EntityLivingBase>
    {
        private final IHiveTile hive;
        
        public BeeTargetPredicate(final IHiveTile hive) {
            this.hive = hive;
        }
        
        public boolean apply(@Nullable final EntityLivingBase input) {
            if (input != null && input.func_70089_S() && !input.func_82150_aj()) {
                if (input instanceof EntityPlayer) {
                    return EntitySelectors.field_188444_d.apply((Object)input);
                }
                if (this.hive.isAngry()) {
                    return true;
                }
                if (input instanceof IMob) {
                    return !(input instanceof EntityEnderman) && !(input instanceof EntityPigZombie);
                }
            }
            return false;
        }
    }
}
