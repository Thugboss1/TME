// 
// Decompiled by Procyon v0.6.0
// 

package thaumicenergistics.tile;

import net.minecraft.block.state.IBlockState;
import net.minecraft.network.NetworkManager;
import javax.annotation.Nullable;
import net.minecraft.network.play.server.SPacketUpdateTileEntity;
import net.minecraft.nbt.NBTTagCompound;
import appeng.api.storage.IMEMonitor;
import appeng.api.networking.security.IActionSource;
import appeng.api.storage.data.IAEStack;
import appeng.api.config.Actionable;
import thaumicenergistics.util.AEUtil;
import thaumcraft.api.aspects.Aspect;
import java.util.Iterator;
import thaumicenergistics.util.ForgeUtil;
import appeng.api.networking.storage.IStorageGrid;
import thaumicenergistics.api.storage.IEssentiaStorageChannel;
import appeng.me.GridAccessException;
import appeng.api.storage.IStorageChannel;
import appeng.api.networking.IGridHost;
import thaumicenergistics.integration.appeng.grid.GridUtil;
import thaumicenergistics.api.storage.IAEEssentiaStack;
import appeng.api.storage.data.IItemList;
import thaumcraft.api.aspects.AspectList;
import thaumcraft.api.aspects.IAspectSource;

public class TileInfusionProvider extends TileNetwork implements IAspectSource
{
    private AspectList clientAspects;
    
    public TileInfusionProvider() {
        this.clientAspects = new AspectList();
    }
    
    public IItemList<IAEEssentiaStack> getStoredAspects() {
        final IEssentiaStorageChannel channel = this.getChannel();
        IItemList<IAEEssentiaStack> list;
        try {
            final IStorageGrid storage = GridUtil.getStorageGrid((IGridHost)this);
            list = (IItemList<IAEEssentiaStack>)storage.getInventory((IStorageChannel)channel).getStorageList();
        }
        catch (final GridAccessException e) {
            list = (IItemList<IAEEssentiaStack>)channel.createList();
        }
        return list;
    }
    
    public AspectList getAspects() {
        if (ForgeUtil.isClient()) {
            return this.clientAspects;
        }
        final AspectList list = new AspectList();
        final IItemList<IAEEssentiaStack> stored = this.getStoredAspects();
        for (final IAEEssentiaStack stack : stored) {
            list.add(stack.getAspect(), (stack.getStackSize() >= 2147483647L) ? Integer.MAX_VALUE : ((int)stack.getStackSize()));
        }
        return list;
    }
    
    public boolean takeFromContainer(final Aspect aspect, final int i) {
        try {
            final IStorageGrid storage = GridUtil.getStorageGrid((IGridHost)this);
            final IMEMonitor<IAEEssentiaStack> monitor = (IMEMonitor<IAEEssentiaStack>)storage.getInventory((IStorageChannel)this.getChannel());
            final IAEEssentiaStack canExtract = (IAEEssentiaStack)monitor.extractItems((IAEStack)AEUtil.getAEStackFromAspect(aspect, i), Actionable.SIMULATE, (IActionSource)this.src);
            if (canExtract == null || canExtract.getStackSize() != i) {
                return false;
            }
            monitor.extractItems((IAEStack)canExtract, Actionable.MODULATE, (IActionSource)this.src);
            this.func_70296_d();
        }
        catch (final GridAccessException e) {
            e.printStackTrace();
        }
        return true;
    }
    
    public NBTTagCompound func_189517_E_() {
        return this.func_189515_b(new NBTTagCompound());
    }
    
    @Nullable
    public SPacketUpdateTileEntity func_189518_D_() {
        final NBTTagCompound tag = new NBTTagCompound();
        this.func_189515_b(tag);
        return new SPacketUpdateTileEntity(this.func_174877_v(), 1, tag);
    }
    
    public void onDataPacket(final NetworkManager net, final SPacketUpdateTileEntity packet) {
        this.func_145839_a(packet.func_148857_g());
    }
    
    public NBTTagCompound func_189515_b(final NBTTagCompound tag) {
        if (ForgeUtil.isClient()) {
            return super.func_189515_b(tag);
        }
        super.func_189515_b(tag);
        this.getAspects().writeToNBT(tag, "storedAspects");
        return tag;
    }
    
    public void func_145839_a(final NBTTagCompound tag) {
        super.func_145839_a(tag);
        if (tag.func_74764_b("storedAspects")) {
            (this.clientAspects = new AspectList()).readFromNBT(tag, "storedAspects");
        }
    }
    
    public void func_70296_d() {
        super.func_70296_d();
        if (this.field_145850_b != null) {
            final IBlockState state = this.field_145850_b.func_180495_p(this.func_174877_v());
            this.field_145850_b.func_184138_a(this.func_174877_v(), state, state, 3);
        }
    }
    
    public boolean isBlocked() {
        return false;
    }
    
    public boolean doesContainerContainAmount(final Aspect aspect, final int i) {
        return this.containerContains(aspect) >= i;
    }
    
    public int containerContains(final Aspect aspect) {
        return this.getAspects().getAmount(aspect);
    }
    
    public boolean doesContainerAccept(final Aspect aspect) {
        return false;
    }
    
    public void setAspects(final AspectList aspectList) {
    }
    
    public int addToContainer(final Aspect aspect, final int i) {
        return i;
    }
    
    @Deprecated
    public boolean takeFromContainer(final AspectList aspectList) {
        return false;
    }
    
    @Deprecated
    public boolean doesContainerContain(final AspectList aspectList) {
        return false;
    }
}
