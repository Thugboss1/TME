// 
// Decompiled by Procyon v0.6.0
// 

package ic2.core.block.wiring;

import java.util.Arrays;
import java.util.EnumMap;
import net.minecraft.world.EnumSkyBlock;
import net.minecraft.entity.EnumCreatureAttribute;
import net.minecraft.entity.monster.EntityMob;
import net.minecraft.entity.Entity;
import ic2.api.energy.tile.IEnergyTile;
import ic2.api.energy.tile.IEnergyEmitter;
import ic2.api.energy.EnergyNet;
import net.minecraft.block.state.BlockFaceShape;
import net.minecraft.world.IBlockAccess;
import ic2.core.Ic2Player;
import net.minecraft.util.math.BlockPos;
import net.minecraft.block.Block;
import net.minecraft.item.ItemStack;
import net.minecraft.tileentity.TileEntity;
import ic2.core.network.NetworkManager;
import ic2.api.item.ElectricItem;
import ic2.core.util.StackUtil;
import net.minecraft.util.EnumHand;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.world.World;
import ic2.core.IWorldTickCallback;
import ic2.core.IC2;
import java.util.Collections;
import net.minecraft.nbt.NBTTagCompound;
import ic2.core.block.comp.ComparatorEmitter;
import ic2.core.block.comp.Redstone;
import ic2.core.block.comp.Energy;
import net.minecraft.util.math.AxisAlignedBB;
import java.util.List;
import net.minecraft.util.EnumFacing;
import java.util.Map;
import ic2.core.block.TileEntityBlock;

public class TileEntityLuminator extends TileEntityBlock
{
    private static final int manualChargeCapacity = 10000;
    private static final Map<EnumFacing, List<AxisAlignedBB>> aabbMap;
    private final Energy energy;
    private final Redstone redstone;
    private final ComparatorEmitter comparator;
    private boolean invertRedstone;
    public static boolean ignoreBlockStay;
    
    public TileEntityLuminator() {
        this.energy = this.addComponent(Energy.asBasicSink(this, 5.0));
        this.redstone = this.addComponent(new Redstone(this));
        (this.comparator = this.addComponent(new ComparatorEmitter(this))).setUpdate(this.energy::getComparatorValue);
    }
    
    @Override
    public void func_145839_a(final NBTTagCompound nbt) {
        super.func_145839_a(nbt);
        this.invertRedstone = nbt.func_74767_n("invert");
    }
    
    @Override
    public NBTTagCompound func_189515_b(final NBTTagCompound nbt) {
        super.func_189515_b(nbt);
        nbt.func_74757_a("invert", this.invertRedstone);
        return nbt;
    }
    
    public void onLoaded() {
        this.energy.setDirections(Collections.singleton(this.getFacing().func_176734_d()), Collections.emptySet());
        super.onLoaded();
        IC2.tickHandler.requestSingleWorldTick(this.func_145831_w(), new IWorldTickCallback() {
            @Override
            public void onTick(final World world) {
                TileEntityLuminator.this.checkPlacement();
            }
        });
    }
    
    @Override
    protected EnumFacing getPlacementFacing(final EntityLivingBase placer, final EnumFacing facing) {
        return facing;
    }
    
    @Override
    protected void updateEntityServer() {
        super.updateEntityServer();
        final boolean lit = this.isLit() && this.energy.useEnergy(0.25);
        if (this.getActive() != lit) {
            this.setActive(lit);
            this.updateLight();
        }
    }
    
    private boolean isLit() {
        return this.redstone.hasRedstoneInput() != this.invertRedstone;
    }
    
    @Override
    protected boolean onActivated(final EntityPlayer player, final EnumHand hand, final EnumFacing side, final float hitX, final float hitY, final float hitZ) {
        if (!this.func_145831_w().field_72995_K) {
            final ItemStack stack = StackUtil.get(player, hand);
            double amount = 10000.0 - this.energy.getEnergy();
            if (stack != null && amount > 0.0 && (amount = ElectricItem.manager.discharge(stack, amount, this.energy.getSinkTier(), true, true, false)) > 0.0) {
                this.energy.forceAddEnergy(amount);
            }
            else {
                this.invertRedstone = !this.invertRedstone;
                IC2.network.get(true).updateTileEntityField(this, "invertRedstone");
            }
        }
        return true;
    }
    
    @Override
    protected void onNeighborChange(final Block neighbor, final BlockPos neighborPos) {
        super.onNeighborChange(neighbor, neighborPos);
        this.checkPlacement();
    }
    
    private void checkPlacement() {
        final World world = this.func_145831_w();
        if (!isValidPosition(world, this.field_174879_c.func_177972_a(this.getFacing().func_176734_d()), this.getFacing())) {
            this.getBlockType().func_180657_a(world, Ic2Player.get(world), this.field_174879_c, world.func_180495_p(this.field_174879_c), (TileEntity)this, StackUtil.emptyStack);
            world.func_175698_g(this.field_174879_c);
        }
    }
    
    public static boolean isValidPosition(final World world, final BlockPos pos, final EnumFacing side) {
        if (world.field_72995_K || TileEntityLuminator.ignoreBlockStay) {
            return true;
        }
        if (world.func_180495_p(pos).func_193401_d((IBlockAccess)world, pos, side) == BlockFaceShape.SOLID) {
            return true;
        }
        final IEnergyTile tile = EnergyNet.instance.getSubTile(world, pos);
        return tile instanceof IEnergyEmitter;
    }
    
    @Override
    protected List<AxisAlignedBB> getAabbs(final boolean forCollision) {
        return TileEntityLuminator.aabbMap.get(this.getFacing());
    }
    
    public int getLightValue() {
        return this.getActive() ? 15 : 0;
    }
    
    @Override
    protected void onEntityCollision(final Entity entity) {
        super.onEntityCollision(entity);
        if (this.getActive() && entity instanceof EntityMob) {
            final boolean isUndead = entity instanceof EntityLivingBase && ((EntityLivingBase)entity).func_70668_bt() == EnumCreatureAttribute.UNDEAD;
            entity.func_70015_d(isUndead ? 20 : 10);
        }
    }
    
    @Override
    protected boolean canSetFacingWrench(final EnumFacing facing, final EntityPlayer player) {
        return true;
    }
    
    @Override
    protected boolean setFacingWrench(final EnumFacing facing, final EntityPlayer player) {
        this.invertRedstone = !this.invertRedstone;
        return true;
    }
    
    public boolean wrenchCanRemove(final EntityPlayer player) {
        return false;
    }
    
    @Override
    public void onNetworkUpdate(final String field) {
        super.onNetworkUpdate(field);
        if (field.equals("active")) {
            this.updateLight();
        }
    }
    
    private void updateLight() {
        this.func_145831_w().func_180500_c(EnumSkyBlock.BLOCK, this.field_174879_c);
    }
    
    private static Map<EnumFacing, List<AxisAlignedBB>> getAabbMap() {
        final Map<EnumFacing, List<AxisAlignedBB>> ret = new EnumMap<EnumFacing, List<AxisAlignedBB>>(EnumFacing.class);
        final double height = 0.0625;
        final double remHeight = 0.9375;
        for (final EnumFacing side : EnumFacing.field_82609_l) {
            final int dx = side.func_82601_c();
            final int dy = side.func_96559_d();
            final int dz = side.func_82599_e();
            final double xS = (dx + 1) / 2 * 0.9375;
            final double yS = (dy + 1) / 2 * 0.9375;
            final double zS = (dz + 1) / 2 * 0.9375;
            final double xE = 0.0625 + (dx + 2) / 2 * 0.9375;
            final double yE = 0.0625 + (dy + 2) / 2 * 0.9375;
            final double zE = 0.0625 + (dz + 2) / 2 * 0.9375;
            ret.put(side.func_176734_d(), Arrays.asList(new AxisAlignedBB(xS, yS, zS, xE, yE, zE)));
        }
        return ret;
    }
    
    static {
        aabbMap = getAabbMap();
        TileEntityLuminator.ignoreBlockStay = false;
    }
}
