// 
// Decompiled by Procyon v0.6.0
// 

package ic2.core.block.reactor.tileentity;

import ic2.api.reactor.IReactor;
import net.minecraft.tileentity.TileEntity;
import net.minecraftforge.common.capabilities.Capability;
import ic2.api.energy.tile.IEnergyAcceptor;
import net.minecraft.util.text.TextComponentString;
import net.minecraft.util.text.ITextComponent;
import java.util.Iterator;
import ic2.core.util.StackUtil;
import net.minecraft.item.ItemStack;
import net.minecraft.util.math.BlockPos;
import net.minecraft.block.Block;
import net.minecraft.world.World;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumHand;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import java.util.Arrays;
import java.util.Collections;
import java.util.Collection;
import com.google.common.base.Supplier;
import ic2.core.block.comp.Fluids;
import ic2.core.block.comp.Redstone;
import ic2.api.energy.tile.IEnergyEmitter;
import ic2.api.reactor.IReactorChamber;
import net.minecraft.inventory.IInventory;
import ic2.core.block.TileEntityBlock;

public class TileEntityReactorChamberElectric extends TileEntityBlock implements IInventory, IReactorChamber, IEnergyEmitter
{
    public final Redstone redstone;
    protected final Fluids fluids;
    private TileEntityNuclearReactorElectric reactor;
    private long lastReactorUpdate;
    
    public TileEntityReactorChamberElectric() {
        this.redstone = this.addComponent(new Redstone(this));
        (this.fluids = this.addComponent(new Fluids(this))).addUnmanagedTankHook((Supplier<? extends Collection<Fluids.InternalFluidTank>>)new Supplier<Collection<Fluids.InternalFluidTank>>() {
            public Collection<Fluids.InternalFluidTank> get() {
                final TileEntityNuclearReactorElectric reactor = TileEntityReactorChamberElectric.this.getReactor();
                if (reactor == null) {
                    return (Collection<Fluids.InternalFluidTank>)Collections.emptySet();
                }
                return Arrays.asList(reactor.inputTank, reactor.outputTank);
            }
        });
    }
    
    @Override
    protected void onLoaded() {
        super.onLoaded();
        this.updateRedstoneLink();
    }
    
    private void updateRedstoneLink() {
        if (this.func_145831_w().field_72995_K) {
            return;
        }
        final TileEntityNuclearReactorElectric reactor = this.getReactor();
        if (reactor != null) {
            this.redstone.linkTo(reactor.redstone);
        }
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    protected void updateEntityClient() {
        super.updateEntityClient();
        final TileEntityNuclearReactorElectric reactor = this.getReactor();
        if (reactor != null) {
            TileEntityNuclearReactorElectric.showHeatEffects(this.func_145831_w(), this.field_174879_c, reactor.getHeat());
        }
    }
    
    @Override
    protected boolean onActivated(final EntityPlayer player, final EnumHand hand, final EnumFacing side, final float hitX, final float hitY, final float hitZ) {
        final TileEntityNuclearReactorElectric reactor = this.getReactor();
        if (reactor != null) {
            final World world = this.func_145831_w();
            return reactor.getBlockType().func_180639_a(world, reactor.func_174877_v(), world.func_180495_p(reactor.func_174877_v()), player, hand, side, hitX, hitY, hitZ);
        }
        return false;
    }
    
    @Override
    protected void onNeighborChange(final Block neighbor, final BlockPos neighborPos) {
        super.onNeighborChange(neighbor, neighborPos);
        this.lastReactorUpdate = 0L;
        if (this.getReactor() == null) {
            this.destoryChamber(true);
        }
    }
    
    public void destoryChamber(final boolean wrench) {
        final World world = this.func_145831_w();
        world.func_175698_g(this.field_174879_c);
        for (final ItemStack drop : this.getSelfDrops(0, wrench)) {
            StackUtil.dropAsEntity(world, this.field_174879_c, drop);
        }
    }
    
    public String func_70005_c_() {
        final TileEntityNuclearReactorElectric reactor = this.getReactor();
        return (reactor != null) ? reactor.func_70005_c_() : "<null>";
    }
    
    public boolean func_145818_k_() {
        final TileEntityNuclearReactorElectric reactor = this.getReactor();
        return reactor != null && reactor.func_145818_k_();
    }
    
    public ITextComponent func_145748_c_() {
        final TileEntityNuclearReactorElectric reactor = this.getReactor();
        return (ITextComponent)((reactor != null) ? reactor.func_145748_c_() : new TextComponentString("<null>"));
    }
    
    public int func_70302_i_() {
        final TileEntityNuclearReactorElectric reactor = this.getReactor();
        return (reactor != null) ? reactor.func_70302_i_() : 0;
    }
    
    public boolean func_191420_l() {
        final TileEntityNuclearReactorElectric reactor = this.getReactor();
        return reactor == null || reactor.func_191420_l();
    }
    
    public ItemStack func_70301_a(final int index) {
        final TileEntityNuclearReactorElectric reactor = this.getReactor();
        return (reactor != null) ? reactor.func_70301_a(index) : null;
    }
    
    public ItemStack func_70298_a(final int index, final int count) {
        final TileEntityNuclearReactorElectric reactor = this.getReactor();
        return (reactor != null) ? reactor.func_70298_a(index, count) : null;
    }
    
    public ItemStack func_70304_b(final int index) {
        final TileEntityNuclearReactorElectric reactor = this.getReactor();
        return (reactor != null) ? reactor.func_70304_b(index) : null;
    }
    
    public void func_70299_a(final int index, final ItemStack stack) {
        final TileEntityNuclearReactorElectric reactor = this.getReactor();
        if (reactor != null) {
            reactor.func_70299_a(index, stack);
        }
    }
    
    public int func_70297_j_() {
        final TileEntityNuclearReactorElectric reactor = this.getReactor();
        return (reactor != null) ? reactor.func_70297_j_() : 0;
    }
    
    public boolean func_70300_a(final EntityPlayer player) {
        final TileEntityNuclearReactorElectric reactor = this.getReactor();
        return reactor != null && reactor.func_70300_a(player);
    }
    
    public void func_174889_b(final EntityPlayer player) {
        final TileEntityNuclearReactorElectric reactor = this.getReactor();
        if (reactor != null) {
            reactor.func_174889_b(player);
        }
    }
    
    public void func_174886_c(final EntityPlayer player) {
        final TileEntityNuclearReactorElectric reactor = this.getReactor();
        if (reactor != null) {
            reactor.func_174886_c(player);
        }
    }
    
    public boolean func_94041_b(final int index, final ItemStack stack) {
        final TileEntityNuclearReactorElectric reactor = this.getReactor();
        return reactor != null && reactor.func_94041_b(index, stack);
    }
    
    public int func_174887_a_(final int id) {
        final TileEntityNuclearReactorElectric reactor = this.getReactor();
        return (reactor != null) ? reactor.func_174887_a_(id) : 0;
    }
    
    public void func_174885_b(final int id, final int value) {
        final TileEntityNuclearReactorElectric reactor = this.getReactor();
        if (reactor != null) {
            reactor.func_174885_b(id, value);
        }
    }
    
    public int func_174890_g() {
        final TileEntityNuclearReactorElectric reactor = this.getReactor();
        return (reactor != null) ? reactor.func_174890_g() : 0;
    }
    
    public void func_174888_l() {
        final TileEntityNuclearReactorElectric reactor = this.getReactor();
        if (reactor != null) {
            reactor.func_174888_l();
        }
    }
    
    public boolean emitsEnergyTo(final IEnergyAcceptor receiver, final EnumFacing side) {
        return true;
    }
    
    public TileEntityNuclearReactorElectric getReactorInstance() {
        return this.reactor;
    }
    
    public boolean isWall() {
        return false;
    }
    
    @Override
    public <T> T getCapability(final Capability<T> capability, final EnumFacing facing) {
        if (super.hasCapability(capability, facing)) {
            return super.getCapability(capability, facing);
        }
        if (this.reactor != null) {
            return this.reactor.getCapability(capability, facing);
        }
        return null;
    }
    
    @Override
    public boolean hasCapability(final Capability<?> capability, final EnumFacing facing) {
        return super.hasCapability(capability, facing) || (this.reactor != null && this.reactor.hasCapability(capability, facing));
    }
    
    private TileEntityNuclearReactorElectric getReactor() {
        final long time = this.func_145831_w().func_82737_E();
        if (time != this.lastReactorUpdate) {
            this.updateReactor();
            this.lastReactorUpdate = time;
        }
        else if (this.reactor != null && this.reactor.func_145837_r()) {
            this.reactor = null;
        }
        return this.reactor;
    }
    
    private void updateReactor() {
        final World world = this.func_145831_w();
        this.reactor = null;
        for (final EnumFacing facing : EnumFacing.field_82609_l) {
            final TileEntity te = world.func_175625_s(this.field_174879_c.func_177972_a(facing));
            if (te instanceof TileEntityNuclearReactorElectric) {
                this.reactor = (TileEntityNuclearReactorElectric)te;
                break;
            }
        }
    }
}
