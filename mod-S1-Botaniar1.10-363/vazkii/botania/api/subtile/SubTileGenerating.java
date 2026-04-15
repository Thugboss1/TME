// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.api.subtile;

import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.resources.I18n;
import net.minecraft.client.gui.ScaledResolution;
import net.minecraft.client.Minecraft;
import net.minecraft.util.math.Vec3i;
import net.minecraftforge.fml.common.registry.ForgeRegistries;
import net.minecraft.util.SoundEvent;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.world.World;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.item.ItemStack;
import java.util.List;
import vazkii.botania.api.internal.IManaNetwork;
import vazkii.botania.api.mana.IManaCollector;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.math.Vec3d;
import net.minecraft.init.Blocks;
import net.minecraft.block.Block;
import vazkii.botania.api.BotaniaAPI;
import net.minecraft.world.IBlockAccess;
import java.awt.Color;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.math.BlockPos;
import net.minecraft.tileentity.TileEntity;

public class SubTileGenerating extends SubTileEntity
{
    public static final int LINK_RANGE = 6;
    private static final String TAG_MANA = "mana";
    private static final String TAG_COLLECTOR_X = "collectorX";
    private static final String TAG_COLLECTOR_Y = "collectorY";
    private static final String TAG_COLLECTOR_Z = "collectorZ";
    private static final String TAG_PASSIVE_DECAY_TICKS = "passiveDecayTicks";
    protected int mana;
    public int redstoneSignal;
    int sizeLastCheck;
    protected TileEntity linkedCollector;
    public int knownMana;
    public int passiveDecayTicks;
    BlockPos cachedCollectorCoordinates;
    
    public SubTileGenerating() {
        this.redstoneSignal = 0;
        this.sizeLastCheck = -1;
        this.linkedCollector = null;
        this.knownMana = -1;
        this.cachedCollectorCoordinates = null;
    }
    
    public boolean acceptsRedstone() {
        return false;
    }
    
    @Override
    public void onUpdate() {
        super.onUpdate();
        this.linkCollector();
        if (this.canGeneratePassively()) {
            final int delay = this.getDelayBetweenPassiveGeneration();
            if (delay > 0 && this.ticksExisted % delay == 0 && !this.supertile.func_145831_w().field_72995_K) {
                if (this.shouldSyncPassiveGeneration()) {
                    this.sync();
                }
                this.addMana(this.getValueForPassiveGeneration());
            }
        }
        this.emptyManaIntoCollector();
        if (this.acceptsRedstone()) {
            this.redstoneSignal = 0;
            for (final EnumFacing dir : EnumFacing.field_82609_l) {
                final int redstoneSide = this.supertile.func_145831_w().func_175651_c(this.supertile.func_174877_v().func_177972_a(dir), dir);
                this.redstoneSignal = Math.max(this.redstoneSignal, redstoneSide);
            }
        }
        if (this.supertile.func_145831_w().field_72995_K) {
            final double particleChance = 1.0 - this.mana / (double)this.getMaxMana() / 3.5;
            final Color color = new Color(this.getColor());
            if (Math.random() > particleChance) {
                final Vec3d offset = this.getWorld().func_180495_p(this.getPos()).func_191059_e((IBlockAccess)this.getWorld(), this.getPos());
                final double x = this.getPos().func_177958_n() + offset.field_72450_a;
                final double y = this.getPos().func_177956_o() + offset.field_72448_b;
                final double z = this.getPos().func_177952_p() + offset.field_72449_c;
                BotaniaAPI.internalHandler.sparkleFX(this.supertile.func_145831_w(), x + 0.3 + Math.random() * 0.5, y + 0.5 + Math.random() * 0.5, z + 0.3 + Math.random() * 0.5, color.getRed() / 255.0f, color.getGreen() / 255.0f, color.getBlue() / 255.0f, (float)Math.random(), 5);
            }
        }
        final boolean passive = this.isPassiveFlower();
        if (!this.supertile.func_145831_w().field_72995_K) {
            final int muhBalance = BotaniaAPI.internalHandler.getPassiveFlowerDecay();
            if (passive && muhBalance > 0 && this.passiveDecayTicks > muhBalance) {
                final IBlockState state = this.supertile.func_145831_w().func_180495_p(this.supertile.func_174877_v());
                this.supertile.func_145831_w().func_175718_b(2001, this.supertile.func_174877_v(), Block.func_176210_f(state));
                if (this.supertile.func_145831_w().func_180495_p(this.supertile.func_174877_v().func_177977_b()).isSideSolid((IBlockAccess)this.supertile.func_145831_w(), this.supertile.func_174877_v().func_177977_b(), EnumFacing.UP)) {
                    this.supertile.func_145831_w().func_175656_a(this.supertile.func_174877_v(), Blocks.field_150330_I.func_176223_P());
                }
                else {
                    this.supertile.func_145831_w().func_175698_g(this.supertile.func_174877_v());
                }
            }
        }
        if (passive) {
            ++this.passiveDecayTicks;
        }
    }
    
    public void linkCollector() {
        boolean needsNew = false;
        if (this.linkedCollector == null) {
            needsNew = true;
            if (this.cachedCollectorCoordinates != null) {
                needsNew = false;
                if (this.supertile.func_145831_w().func_175667_e(this.cachedCollectorCoordinates)) {
                    needsNew = true;
                    final TileEntity tileAt = this.supertile.func_145831_w().func_175625_s(this.cachedCollectorCoordinates);
                    if (tileAt != null && tileAt instanceof IManaCollector && !tileAt.func_145837_r()) {
                        this.linkedCollector = tileAt;
                        needsNew = false;
                    }
                    this.cachedCollectorCoordinates = null;
                }
            }
        }
        else {
            final TileEntity tileAt = this.supertile.func_145831_w().func_175625_s(this.linkedCollector.func_174877_v());
            if (tileAt != null && tileAt instanceof IManaCollector) {
                this.linkedCollector = tileAt;
            }
        }
        if (needsNew && this.ticksExisted == 1) {
            final IManaNetwork network = BotaniaAPI.internalHandler.getManaNetworkInstance();
            final int size = network.getAllCollectorsInWorld(this.supertile.func_145831_w()).size();
            if (BotaniaAPI.internalHandler.shouldForceCheck() || size != this.sizeLastCheck) {
                this.linkedCollector = network.getClosestCollector(this.supertile.func_174877_v(), this.supertile.func_145831_w(), 6);
                this.sizeLastCheck = size;
            }
        }
    }
    
    public void linkToForcefully(final TileEntity collector) {
        this.linkedCollector = collector;
    }
    
    public void addMana(final int mana) {
        this.mana = Math.min(this.getMaxMana(), this.mana + mana);
    }
    
    public void emptyManaIntoCollector() {
        if (this.linkedCollector != null && this.isValidBinding()) {
            final IManaCollector collector = (IManaCollector)this.linkedCollector;
            if (!collector.isFull() && this.mana > 0) {
                final int manaval = Math.min(this.mana, collector.getMaxMana() - collector.getCurrentMana());
                this.mana -= manaval;
                collector.recieveMana(manaval);
            }
        }
    }
    
    public boolean isPassiveFlower() {
        return false;
    }
    
    public boolean shouldSyncPassiveGeneration() {
        return false;
    }
    
    public boolean canGeneratePassively() {
        return false;
    }
    
    public int getDelayBetweenPassiveGeneration() {
        return 20;
    }
    
    public int getValueForPassiveGeneration() {
        return 1;
    }
    
    @Override
    public List<ItemStack> getDrops(final List<ItemStack> list) {
        final List<ItemStack> drops = super.getDrops(list);
        this.populateDropStackNBTs(drops);
        return drops;
    }
    
    public void populateDropStackNBTs(final List<ItemStack> drops) {
        if (this.isPassiveFlower() && this.ticksExisted > 0 && BotaniaAPI.internalHandler.getPassiveFlowerDecay() > 0) {
            final ItemStack drop = drops.get(0);
            if (!drop.func_190926_b()) {
                if (!drop.func_77942_o()) {
                    drop.func_77982_d(new NBTTagCompound());
                }
                final NBTTagCompound cmp = drop.func_77978_p();
                cmp.func_74768_a("passiveDecayTicks", this.passiveDecayTicks);
            }
        }
    }
    
    @Override
    public void onBlockPlacedBy(final World world, final BlockPos pos, final IBlockState state, final EntityLivingBase entity, final ItemStack stack) {
        super.onBlockPlacedBy(world, pos, state, entity, stack);
        if (this.isPassiveFlower()) {
            final NBTTagCompound cmp = stack.func_77978_p();
            this.passiveDecayTicks = cmp.func_74762_e("passiveDecayTicks");
        }
    }
    
    @Override
    public boolean onWanded(final EntityPlayer player, final ItemStack wand) {
        if (player == null) {
            return false;
        }
        if (!player.field_70170_p.field_72995_K) {
            this.sync();
        }
        this.knownMana = this.mana;
        final SoundEvent evt = (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(SubTileGenerating.DING_SOUND_EVENT);
        if (evt != null) {
            player.func_184185_a(evt, 0.1f, 1.0f);
        }
        return super.onWanded(player, wand);
    }
    
    public int getMaxMana() {
        return 20;
    }
    
    public int getColor() {
        return 16777215;
    }
    
    @Override
    public void readFromPacketNBT(final NBTTagCompound cmp) {
        this.mana = cmp.func_74762_e("mana");
        this.passiveDecayTicks = cmp.func_74762_e("passiveDecayTicks");
        final int x = cmp.func_74762_e("collectorX");
        final int y = cmp.func_74762_e("collectorY");
        final int z = cmp.func_74762_e("collectorZ");
        this.cachedCollectorCoordinates = ((y < 0) ? null : new BlockPos(x, y, z));
    }
    
    @Override
    public void writeToPacketNBT(final NBTTagCompound cmp) {
        cmp.func_74768_a("mana", this.mana);
        cmp.func_74768_a("ticksExisted", this.ticksExisted);
        cmp.func_74768_a("passiveDecayTicks", this.passiveDecayTicks);
        if (this.cachedCollectorCoordinates != null) {
            cmp.func_74768_a("collectorX", this.cachedCollectorCoordinates.func_177958_n());
            cmp.func_74768_a("collectorY", this.cachedCollectorCoordinates.func_177956_o());
            cmp.func_74768_a("collectorZ", this.cachedCollectorCoordinates.func_177952_p());
        }
        else {
            final int x = (this.linkedCollector == null) ? 0 : this.linkedCollector.func_174877_v().func_177958_n();
            final int y = (this.linkedCollector == null) ? -1 : this.linkedCollector.func_174877_v().func_177956_o();
            final int z = (this.linkedCollector == null) ? 0 : this.linkedCollector.func_174877_v().func_177952_p();
            cmp.func_74768_a("collectorX", x);
            cmp.func_74768_a("collectorY", y);
            cmp.func_74768_a("collectorZ", z);
        }
    }
    
    @Override
    public BlockPos getBinding() {
        if (this.linkedCollector == null) {
            return null;
        }
        return this.linkedCollector.func_174877_v();
    }
    
    @Override
    public boolean canSelect(final EntityPlayer player, final ItemStack wand, final BlockPos pos, final EnumFacing side) {
        return true;
    }
    
    @Override
    public boolean bindTo(final EntityPlayer player, final ItemStack wand, final BlockPos pos, final EnumFacing side) {
        int range = 6;
        range *= range;
        final double dist = pos.func_177951_i((Vec3i)this.supertile.func_174877_v());
        if (range >= dist) {
            final TileEntity tile = player.field_70170_p.func_175625_s(pos);
            if (tile instanceof IManaCollector) {
                this.linkedCollector = tile;
                return true;
            }
        }
        return false;
    }
    
    public boolean isValidBinding() {
        return this.linkedCollector != null && !this.linkedCollector.func_145837_r() && this.supertile.func_145831_w().func_175625_s(this.linkedCollector.func_174877_v()) == this.linkedCollector;
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void renderHUD(final Minecraft mc, final ScaledResolution res) {
        final String name = I18n.func_135052_a("tile.botania:flower." + this.getUnlocalizedName() + ".name", new Object[0]);
        final int color = this.getColor();
        BotaniaAPI.internalHandler.drawComplexManaHUD(color, this.knownMana, this.getMaxMana(), name, res, BotaniaAPI.internalHandler.getBindDisplayForFlowerType(this), this.isValidBinding());
    }
    
    @Override
    public boolean isOvergrowthAffected() {
        return !this.isPassiveFlower();
    }
}
