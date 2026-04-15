// 
// Decompiled by Procyon v0.6.0
// 

package com.buuz135.industrial.proxy.block.tile;

import com.buuz135.industrial.utils.MovementUtils;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.util.ResourceLocation;
import com.buuz135.industrial.registry.IFRegistries;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.item.EnumDyeColor;
import net.minecraftforge.fluids.FluidStack;
import net.minecraft.block.state.IBlockState;
import net.minecraft.block.properties.IProperty;
import java.util.Collection;
import net.minecraft.entity.Entity;
import net.minecraft.entity.item.EntityItem;
import net.minecraft.item.ItemStack;
import com.buuz135.industrial.api.conveyor.ConveyorUpgradeFactory;
import java.util.Iterator;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import java.util.ArrayList;
import java.util.HashMap;
import net.minecraftforge.fluids.FluidTank;
import java.util.List;
import com.buuz135.industrial.api.conveyor.ConveyorUpgrade;
import java.util.Map;
import com.buuz135.industrial.proxy.block.BlockConveyor;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.ITickable;
import com.buuz135.industrial.api.conveyor.IConveyorContainer;

public class TileEntityConveyor extends TileBase implements IConveyorContainer, ITickable
{
    private EnumFacing facing;
    private BlockConveyor.EnumType type;
    private int color;
    private Map<EnumFacing, ConveyorUpgrade> upgradeMap;
    private List<Integer> filter;
    private boolean sticky;
    private FluidTank tank;
    private boolean needsFluidSync;
    
    public TileEntityConveyor() {
        this.upgradeMap = new HashMap<EnumFacing, ConveyorUpgrade>();
        this.facing = EnumFacing.NORTH;
        this.type = BlockConveyor.EnumType.FLAT;
        this.color = 0;
        this.filter = new ArrayList<Integer>();
        this.sticky = false;
        this.tank = new FluidTank(250);
    }
    
    @Override
    public World getConveyorWorld() {
        return this.func_145831_w();
    }
    
    @Override
    public BlockPos getConveyorPosition() {
        return this.func_174877_v();
    }
    
    @Override
    public void requestSync() {
        this.markForUpdate();
    }
    
    @Override
    public void requestFluidSync() {
        this.needsFluidSync = true;
    }
    
    @Override
    public boolean hasUpgrade(final EnumFacing facing) {
        return this.upgradeMap.containsKey(facing);
    }
    
    public int getPower() {
        int highestPower = 0;
        for (final ConveyorUpgrade upgrade : this.upgradeMap.values()) {
            if (upgrade != null) {
                final int power = upgrade.getRedstoneOutput();
                if (power <= highestPower) {
                    continue;
                }
                highestPower = power;
            }
        }
        return highestPower;
    }
    
    @Override
    public void addUpgrade(final EnumFacing facing, final ConveyorUpgradeFactory upgrade) {
        if (!this.hasUpgrade(facing)) {
            this.upgradeMap.put(facing, upgrade.create(this, facing));
            this.requestSync();
        }
    }
    
    @Override
    public void removeUpgrade(final EnumFacing facing, final boolean drop) {
        if (this.hasUpgrade(facing)) {
            if (!this.field_145850_b.field_72995_K && drop) {
                final ConveyorUpgrade upgrade = this.upgradeMap.get(facing);
                for (final ItemStack stack : upgrade.getDrops()) {
                    final EntityItem item = new EntityItem(this.field_145850_b, this.field_174879_c.func_177958_n() + 0.5, this.field_174879_c.func_177956_o() + 0.5, this.field_174879_c.func_177952_p() + 0.5);
                    item.func_92058_a(stack);
                    this.field_145850_b.func_72838_d((Entity)item);
                }
            }
            this.upgradeMap.get(facing).onUpgradeRemoved();
            this.upgradeMap.remove(facing);
            this.requestSync();
        }
    }
    
    @Override
    public List<Integer> getEntityFilter() {
        return this.filter;
    }
    
    public void func_73660_a() {
        if (this.type.isVertical() && !this.upgradeMap.isEmpty()) {
            new ArrayList(this.upgradeMap.keySet()).forEach(facing1 -> this.removeUpgrade(facing1, true));
        }
        this.upgradeMap.values().forEach(ConveyorUpgrade::update);
        if (!this.field_145850_b.field_72995_K && this.tank.getFluidAmount() > 0 && this.field_145850_b.func_82737_E() % 3L == 0L && this.field_145850_b.func_180495_p(this.field_174879_c.func_177972_a(this.facing)).func_177230_c() instanceof BlockConveyor && this.field_145850_b.func_175625_s(this.field_174879_c.func_177972_a(this.facing)) instanceof TileEntityConveyor) {
            final IBlockState state = this.field_145850_b.func_180495_p(this.field_174879_c.func_177972_a(this.facing));
            if (!((BlockConveyor.EnumType)state.func_177229_b((IProperty)BlockConveyor.TYPE)).isVertical()) {
                final int amount = Math.max(this.tank.getFluidAmount() - 1, 1);
                final TileEntityConveyor tileEntityConveyor = (TileEntityConveyor)this.field_145850_b.func_175625_s(this.field_174879_c.func_177972_a(this.facing));
                final FluidStack drained = this.tank.drain(tileEntityConveyor.getTank().fill(this.tank.drain(amount, false), true), true);
                if (drained != null && drained.amount > 0) {
                    this.requestFluidSync();
                    tileEntityConveyor.requestFluidSync();
                }
            }
        }
        if (!this.field_145850_b.field_72995_K && this.field_145850_b.func_82737_E() % 6L == 0L && this.needsFluidSync) {
            this.markForUpdate();
            this.needsFluidSync = false;
        }
    }
    
    public EnumFacing getFacing() {
        return this.facing;
    }
    
    public void setFacing(final EnumFacing facing) {
        this.facing = facing;
        this.markForUpdate();
    }
    
    public BlockConveyor.EnumType getType() {
        return this.type;
    }
    
    public void setType(final BlockConveyor.EnumType type) {
        this.type = type;
        this.markForUpdate();
    }
    
    public int getColor() {
        return this.color;
    }
    
    public void setColor(final int color) {
        this.color = color;
        this.markForUpdate();
    }
    
    public void setColor(final EnumDyeColor color) {
        this.color = color.func_176767_b();
        this.markForUpdate();
    }
    
    public boolean isSticky() {
        return this.sticky;
    }
    
    public void setSticky(final boolean sticky) {
        this.sticky = sticky;
        this.markForUpdate();
    }
    
    public NBTTagCompound func_189515_b(NBTTagCompound compound) {
        compound = super.func_189515_b(compound);
        compound.func_74778_a("Facing", this.facing.func_176610_l());
        compound.func_74778_a("Type", this.type.func_176610_l());
        compound.func_74768_a("Color", this.color);
        compound.func_74757_a("Sticky", this.sticky);
        final NBTTagCompound upgrades = new NBTTagCompound();
        for (final EnumFacing facing : EnumFacing.field_82609_l) {
            if (this.hasUpgrade(facing)) {
                final NBTTagCompound upgradeTag = new NBTTagCompound();
                final ConveyorUpgrade upgrade = this.upgradeMap.get(facing);
                upgradeTag.func_74778_a("factory", upgrade.getFactory().getRegistryName().toString());
                final NBTTagCompound customNBT = upgrade.serializeNBT();
                if (customNBT != null) {
                    upgradeTag.func_74782_a("customNBT", (NBTBase)customNBT);
                }
                upgrades.func_74782_a(facing.func_176610_l(), (NBTBase)upgradeTag);
            }
        }
        compound.func_74782_a("Upgrades", (NBTBase)upgrades);
        compound.func_74782_a("Tank", (NBTBase)this.tank.writeToNBT(new NBTTagCompound()));
        return compound;
    }
    
    protected void func_190201_b(final World worldIn) {
        super.func_190201_b(worldIn);
        this.field_145850_b = worldIn;
    }
    
    public void func_145839_a(final NBTTagCompound compound) {
        super.func_145839_a(compound);
        this.facing = EnumFacing.func_176739_a(compound.func_74779_i("Facing"));
        this.type = BlockConveyor.EnumType.getFromName(compound.func_74779_i("Type"));
        this.color = compound.func_74762_e("Color");
        this.sticky = compound.func_74767_n("Sticky");
        if (compound.func_150297_b("Upgrades", 10)) {
            final NBTTagCompound upgradesTag = compound.func_74775_l("Upgrades");
            for (final EnumFacing facing : EnumFacing.field_82609_l) {
                if (upgradesTag.func_74764_b(facing.func_176610_l())) {
                    final NBTTagCompound upgradeTag = upgradesTag.func_74775_l(facing.func_176610_l());
                    final ConveyorUpgradeFactory factory = (ConveyorUpgradeFactory)IFRegistries.CONVEYOR_UPGRADE_REGISTRY.getValue(new ResourceLocation(upgradeTag.func_74779_i("factory")));
                    if (factory != null) {
                        final ConveyorUpgrade upgrade = this.upgradeMap.getOrDefault(facing, factory.create(this, facing));
                        if (upgradeTag.func_150297_b("customNBT", 10)) {
                            upgrade.deserializeNBT(upgradeTag.func_74775_l("customNBT"));
                        }
                        this.upgradeMap.put(facing, upgrade);
                    }
                }
            }
        }
        if (compound.func_74764_b("Tank")) {
            this.tank = this.tank.readFromNBT(compound.func_74775_l("Tank"));
        }
    }
    
    public void markForUpdate() {
        this.field_145850_b.func_175656_a(this.field_174879_c, this.field_145850_b.func_180495_p(this.field_174879_c).func_177226_a((IProperty)BlockConveyor.TYPE, (Comparable)this.type).func_177226_a((IProperty)BlockConveyor.FACING, (Comparable)this.facing));
        this.field_145850_b.func_184138_a(this.func_174877_v(), this.func_145831_w().func_180495_p(this.func_174877_v()), this.func_145831_w().func_180495_p(this.func_174877_v()), 3);
        this.func_70296_d();
    }
    
    public List<AxisAlignedBB> getCollisionBoxes() {
        final List<AxisAlignedBB> boxes = new ArrayList<AxisAlignedBB>();
        EnumFacing facing = this.facing;
        if (this.type.isDown()) {
            facing = facing.func_176734_d();
        }
        for (double height = 1.0; height > 0.0; height -= 0.1) {
            if (facing == EnumFacing.NORTH || facing == EnumFacing.SOUTH) {
                boxes.add(new AxisAlignedBB(0.0, 0.0, (facing == EnumFacing.NORTH) ? 0.0 : (1.0 - height), 1.0, 1.0 - height, (facing == EnumFacing.NORTH) ? height : 1.0));
            }
            if (facing == EnumFacing.WEST || facing == EnumFacing.EAST) {
                boxes.add(new AxisAlignedBB((facing == EnumFacing.WEST) ? 0.0 : (1.0 - height), 0.0, 0.0, (facing == EnumFacing.WEST) ? height : 1.0, 1.0 - height, 1.0));
            }
        }
        return boxes;
    }
    
    public void handleEntityMovement(final Entity entity) {
        for (final ConveyorUpgrade upgrade : this.upgradeMap.values()) {
            if (upgrade != null) {
                upgrade.handleEntity(entity);
            }
        }
        if (!entity.field_70128_L) {
            if (!this.getEntityFilter().contains(entity.func_145782_y())) {
                MovementUtils.handleConveyorMovement(entity, this.facing, this.field_174879_c, this.type);
            }
            if (entity instanceof EntityItem && this.sticky) {
                ((EntityItem)entity).func_174867_a(5);
            }
        }
    }
    
    public Map<EnumFacing, ConveyorUpgrade> getUpgradeMap() {
        return this.upgradeMap;
    }
    
    public FluidTank getTank() {
        return this.tank;
    }
}
