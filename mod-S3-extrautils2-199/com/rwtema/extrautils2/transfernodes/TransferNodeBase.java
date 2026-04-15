// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.transfernodes;

import com.rwtema.extrautils2.utils.Lang;
import net.minecraft.util.math.Vec3i;
import com.rwtema.extrautils2.network.XUPacketBuffer;
import com.rwtema.extrautils2.gui.backend.WidgetTextData;
import com.rwtema.extrautils2.utils.CapGetter;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.tileentity.TileEntity;
import javax.annotation.Nullable;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.world.IBlockAccess;
import java.util.Iterator;
import com.rwtema.extrautils2.power.IPower;
import com.rwtema.extrautils2.power.PowerManager;
import net.minecraft.item.Item;
import com.rwtema.extrautils2.utils.datastructures.ArrayAccess;
import net.minecraftforge.items.ItemHandlerHelper;
import com.rwtema.extrautils2.compatibility.StackHelper;
import java.util.List;
import com.rwtema.extrautils2.compatibility.CompatHelper;
import net.minecraft.item.ItemStack;
import gnu.trove.procedure.TObjectIntProcedure;
import net.minecraftforge.items.ItemStackHandler;
import gnu.trove.map.hash.TObjectIntHashMap;
import net.minecraft.util.ITickable;

public abstract class TransferNodeBase<T> extends Grocket implements ITickable, IBuffer
{
    protected final Ping ping;
    protected int cooldown;
    protected float power;
    TObjectIntHashMap<Upgrade> upgrades;
    public ItemStackHandler upgradeHandler;
    private byte rareTickOnce;
    
    public TransferNodeBase() {
        this.ping = this.registerNBT("ping", new Ping());
        this.cooldown = 0;
        this.power = Float.NaN;
        this.upgradeHandler = this.registerNBT("upgrades", new ItemStackHandler(6) {
            public final TObjectIntProcedure<Upgrade> loadUpgradePower = (a, b) -> {
                final float powerUse = a.getPowerUse(b);
                if (Float.isNaN(TransferNodeBase.this.power)) {
                    TransferNodeBase.this.power = powerUse;
                }
                else {
                    final TransferNodeBase this$0 = TransferNodeBase.this;
                    this$0.power += powerUse;
                }
                return true;
            };
            
            protected int getStackLimit(final int slot, final ItemStack stack) {
                if (!(stack.func_77973_b() instanceof IUpgradeProvider)) {
                    return 0;
                }
                final Upgrade upgrade = ((IUpgradeProvider)stack.func_77973_b()).getUpgrade(stack);
                if (upgrade == null) {
                    return 0;
                }
                final ArrayAccess<ItemStack> arrayAccess = CompatHelper.getArray10List11((List<ItemStack>)this.stacks);
                for (int i = 0; i < arrayAccess.length(); ++i) {
                    if (i != slot) {
                        final ItemStack otherStack = arrayAccess.get(i);
                        if (StackHelper.isNonNull(otherStack) && otherStack != null) {
                            if (StackHelper.isNonNull(otherStack) && ItemHandlerHelper.canItemStacksStack(stack, otherStack)) {
                                return 0;
                            }
                            final Item item;
                            if ((item = otherStack.func_77973_b()) instanceof IUpgradeProvider && ((IUpgradeProvider)item).getUpgrade(otherStack) == upgrade) {
                                return 0;
                            }
                        }
                    }
                }
                return upgrade.maxLevel;
            }
            
            protected void onContentsChanged(final int slot) {
                TransferNodeBase.this.markDirty();
                final float prevPower = TransferNodeBase.this.power;
                this.loadUpgrades();
                if (Float.floatToIntBits(prevPower) != Float.floatToIntBits(TransferNodeBase.this.power) && TransferNodeBase.this.holder != null) {
                    PowerManager.instance.markDirty(TransferNodeBase.this.holder);
                }
            }
            
            protected void onLoad() {
                this.loadUpgrades();
            }
            
            public void loadUpgrades() {
                final float p = Float.NaN;
                final TObjectIntHashMap<Upgrade> upgradeMap = (TObjectIntHashMap<Upgrade>)new TObjectIntHashMap(10, 0.5f, 0);
                for (final ItemStack stack : this.stacks) {
                    if (StackHelper.isNonNull(stack) && stack.func_77973_b() instanceof IUpgradeProvider) {
                        upgradeMap.adjustOrPutValue((Object)((IUpgradeProvider)stack.func_77973_b()).getUpgrade(stack), StackHelper.getStacksize(stack), StackHelper.getStacksize(stack));
                    }
                }
                TransferNodeBase.this.power = Float.NaN;
                upgradeMap.forEachEntry((TObjectIntProcedure)this.loadUpgradePower);
                TransferNodeBase.this.upgrades = upgradeMap;
            }
        });
    }
    
    public int getUpgradeLevel(final Upgrade upgrade) {
        final TObjectIntHashMap<Upgrade> upgrades = this.upgrades;
        if (upgrades == null) {
            return upgrade.getModifierLevel(0);
        }
        int level = upgrades.get((Object)upgrade);
        if (level < 0) {
            level = 0;
        }
        if (level > upgrade.maxLevel) {
            level = upgrade.maxLevel;
        }
        return upgrade.getModifierLevel(level);
    }
    
    @Override
    public void func_73660_a() {
        if (this.holder == null) {
            return;
        }
        final World world = this.holder.func_145831_w();
        if (world.func_82737_E() % 16L == 0L) {
            if (this.rareTickOnce == 0) {
                this.rareTickOnce = 1;
            }
            else {
                this.rareTickOnce = 2;
            }
        }
        else if (this.rareTickOnce != 0) {
            this.rareTickOnce = 0;
        }
        if (this.ping.needsInit()) {
            this.ping.init((IBlockAccess)world, this.holder.func_174877_v(), this.side.func_176734_d(), this);
            return;
        }
        if (this.cooldown > 0) {
            this.cooldown -= this.stepCooldown();
        }
        if (this.checkRedstone()) {
            this.cooldown = 20;
            return;
        }
        final T attached = this.getAttached();
        while (this.cooldown <= 0) {
            this.cooldown += 20;
            this.processBuffer(attached);
            if (this.shouldAdvance()) {
                final BlockPos pingPos = this.ping.getPos();
                if (pingPos == null) {
                    return;
                }
                if (!world.func_175667_e(pingPos)) {
                    this.ping.resetPosition();
                    return;
                }
                final IPipe pipe = TransferHelper.getPipe((IBlockAccess)world, pingPos);
                if (!this.processPosition(pingPos, attached, pipe)) {
                    continue;
                }
                this.ping.advanceSearch(pipe);
            }
            else {
                this.ping.resetPosition();
            }
        }
    }
    
    protected abstract boolean shouldAdvance();
    
    protected abstract void processBuffer(@Nullable final T p0);
    
    protected abstract boolean processPosition(final BlockPos p0, final T p1, final IPipe p2);
    
    private int stepCooldown() {
        return 1 + this.getUpgradeLevel(Upgrade.SPEED);
    }
    
    public boolean checkRedstone() {
        return this.holder.func_145831_w().func_175640_z(this.holder.func_174877_v());
    }
    
    public T getAttached() {
        final TileEntity tile = this.holder.func_145831_w().func_175625_s(this.holder.func_174877_v().func_177972_a(this.side));
        if (tile == null) {
            return null;
        }
        final T capability1 = this.getHandler(tile);
        if (capability1 != null) {
            return capability1;
        }
        return null;
    }
    
    public abstract T getHandler(final TileEntity p0);
    
    @Override
    public void writeToNBT(final NBTTagCompound tag) {
        super.writeToNBT(tag);
        tag.func_74768_a("Cooldown", this.cooldown);
    }
    
    @Override
    public void readFromNBT(final NBTTagCompound tag) {
        super.readFromNBT(tag);
        this.cooldown = tag.func_74762_e("Cooldown");
    }
    
    @Override
    public <S> boolean hasInterface(final TileEntity tileEntity, final CapGetter<S> capability) {
        return capability == CapGetter.PipeConnect || super.hasInterface(tileEntity, capability);
    }
    
    @Override
    public float getPower() {
        return this.power;
    }
    
    public class WidgetPingPosition extends WidgetTextData
    {
        public WidgetPingPosition(final int x, final int y) {
            super(x, y, 154);
            this.setAlign(0);
        }
        
        @Override
        public void addToDescription(final XUPacketBuffer packet) {
            packet.writeBlockPos(TransferNodeBase.this.ping.getPos());
        }
        
        @Override
        protected String constructText(final XUPacketBuffer packet) {
            BlockPos pos = packet.readBlockPos();
            pos = pos.func_177973_b((Vec3i)TransferNodeBase.this.holder.func_174877_v());
            return Lang.translateArgs("x = %s, y = %s, z = %s", pos.func_177958_n(), pos.func_177956_o(), pos.func_177952_p());
        }
    }
}
