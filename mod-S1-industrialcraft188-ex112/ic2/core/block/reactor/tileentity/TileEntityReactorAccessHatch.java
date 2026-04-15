// 
// Decompiled by Procyon v0.6.0
// 

package ic2.core.block.reactor.tileentity;

import net.minecraftforge.items.wrapper.InvWrapper;
import net.minecraftforge.items.CapabilityItemHandler;
import net.minecraftforge.common.capabilities.Capability;
import net.minecraft.item.ItemStack;
import net.minecraft.util.text.TextComponentString;
import net.minecraft.util.text.ITextComponent;
import net.minecraft.world.World;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumHand;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraftforge.items.IItemHandler;
import ic2.core.profile.NotClassic;
import net.minecraft.inventory.IInventory;

@NotClassic
public class TileEntityReactorAccessHatch extends TileEntityReactorVessel implements IInventory
{
    private IItemHandler itemHandler;
    
    protected boolean onActivated(final EntityPlayer player, final EnumHand hand, final EnumFacing side, final float hitX, final float hitY, final float hitZ) {
        final TileEntityNuclearReactorElectric reactor = this.getReactorInstance();
        if (reactor != null) {
            final World world = this.func_145831_w();
            return reactor.getBlockType().func_180639_a(world, reactor.func_174877_v(), world.func_180495_p(reactor.func_174877_v()), player, hand, side, hitX, hitY, hitZ);
        }
        return false;
    }
    
    public String func_70005_c_() {
        final TileEntityNuclearReactorElectric reactor = this.getReactorInstance();
        return (reactor != null) ? reactor.func_70005_c_() : "<null>";
    }
    
    public boolean func_145818_k_() {
        final TileEntityNuclearReactorElectric reactor = this.getReactorInstance();
        return reactor != null && reactor.func_145818_k_();
    }
    
    public ITextComponent func_145748_c_() {
        final TileEntityNuclearReactorElectric reactor = this.getReactorInstance();
        return (ITextComponent)((reactor != null) ? reactor.func_145748_c_() : new TextComponentString("<null>"));
    }
    
    public int func_70302_i_() {
        final TileEntityNuclearReactorElectric reactor = this.getReactorInstance();
        return (reactor != null) ? reactor.func_70302_i_() : 0;
    }
    
    public boolean func_191420_l() {
        final TileEntityNuclearReactorElectric reactor = this.getReactorInstance();
        return reactor == null || reactor.func_191420_l();
    }
    
    public ItemStack func_70301_a(final int index) {
        final TileEntityNuclearReactorElectric reactor = this.getReactorInstance();
        return (reactor != null) ? reactor.func_70301_a(index) : null;
    }
    
    public ItemStack func_70298_a(final int index, final int count) {
        final TileEntityNuclearReactorElectric reactor = this.getReactorInstance();
        return (reactor != null) ? reactor.func_70298_a(index, count) : null;
    }
    
    public ItemStack func_70304_b(final int index) {
        final TileEntityNuclearReactorElectric reactor = this.getReactorInstance();
        return (reactor != null) ? reactor.func_70304_b(index) : null;
    }
    
    public void func_70299_a(final int index, final ItemStack stack) {
        final TileEntityNuclearReactorElectric reactor = this.getReactorInstance();
        if (reactor != null) {
            reactor.func_70299_a(index, stack);
        }
    }
    
    public int func_70297_j_() {
        final TileEntityNuclearReactorElectric reactor = this.getReactorInstance();
        return (reactor != null) ? reactor.func_70297_j_() : 0;
    }
    
    public boolean func_70300_a(final EntityPlayer player) {
        final TileEntityNuclearReactorElectric reactor = this.getReactorInstance();
        return reactor != null && reactor.func_70300_a(player);
    }
    
    public void func_174889_b(final EntityPlayer player) {
        final TileEntityNuclearReactorElectric reactor = this.getReactorInstance();
        if (reactor != null) {
            reactor.func_174889_b(player);
        }
    }
    
    public void func_174886_c(final EntityPlayer player) {
        final TileEntityNuclearReactorElectric reactor = this.getReactorInstance();
        if (reactor != null) {
            reactor.func_174886_c(player);
        }
    }
    
    public boolean func_94041_b(final int index, final ItemStack stack) {
        final TileEntityNuclearReactorElectric reactor = this.getReactorInstance();
        return reactor != null && reactor.func_94041_b(index, stack);
    }
    
    public int func_174887_a_(final int id) {
        final TileEntityNuclearReactorElectric reactor = this.getReactorInstance();
        return (reactor != null) ? reactor.func_174887_a_(id) : 0;
    }
    
    public void func_174885_b(final int id, final int value) {
        final TileEntityNuclearReactorElectric reactor = this.getReactorInstance();
        if (reactor != null) {
            reactor.func_174885_b(id, value);
        }
    }
    
    public int func_174890_g() {
        final TileEntityNuclearReactorElectric reactor = this.getReactorInstance();
        return (reactor != null) ? reactor.func_174890_g() : 0;
    }
    
    public void func_174888_l() {
        final TileEntityNuclearReactorElectric reactor = this.getReactorInstance();
        if (reactor != null) {
            reactor.func_174888_l();
        }
    }
    
    public boolean hasCapability(final Capability<?> capability, final EnumFacing facing) {
        return capability == CapabilityItemHandler.ITEM_HANDLER_CAPABILITY || super.hasCapability(capability, facing);
    }
    
    public <T> T getCapability(final Capability<T> capability, final EnumFacing facing) {
        if (capability == CapabilityItemHandler.ITEM_HANDLER_CAPABILITY) {
            if (this.itemHandler == null) {
                this.itemHandler = (IItemHandler)new InvWrapper((IInventory)this);
            }
            return (T)CapabilityItemHandler.ITEM_HANDLER_CAPABILITY.cast((Object)this.itemHandler);
        }
        return super.getCapability(capability, facing);
    }
}
