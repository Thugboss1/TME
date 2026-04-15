// 
// Decompiled by Procyon v0.6.0
// 

package appeng.parts.networking;

import appeng.parts.PartModel;
import net.minecraft.util.ResourceLocation;
import appeng.api.config.Actionable;
import appeng.api.networking.energy.IEnergyGrid;
import appeng.me.GridAccessException;
import java.util.ArrayList;
import java.util.Collection;
import net.minecraft.util.EnumHand;
import net.minecraft.entity.player.EntityPlayer;
import appeng.api.networking.IGridNode;
import java.util.EnumSet;
import net.minecraft.tileentity.TileEntity;
import appeng.api.parts.IPartHost;
import net.minecraft.nbt.NBTTagCompound;
import appeng.api.parts.IPartCollisionHelper;
import appeng.api.util.AECableType;
import appeng.api.util.AEPartLocation;
import appeng.api.networking.GridFlags;
import appeng.me.helpers.IGridProxyable;
import net.minecraft.item.ItemStack;
import appeng.me.helpers.AENetworkProxy;
import appeng.items.parts.PartModels;
import appeng.api.parts.IPartModel;
import appeng.api.networking.energy.IEnergyGridProvider;
import appeng.parts.AEBasePart;

public class PartQuartzFiber extends AEBasePart implements IEnergyGridProvider
{
    @PartModels
    private static final IPartModel MODELS;
    private final AENetworkProxy outerProxy;
    
    public PartQuartzFiber(final ItemStack is) {
        super(is);
        this.outerProxy = new AENetworkProxy(this, "outer", this.getProxy().getMachineRepresentation(), true);
        this.getProxy().setIdlePowerUsage(0.0);
        this.getProxy().setFlags(GridFlags.CANNOT_CARRY);
        this.outerProxy.setIdlePowerUsage(0.0);
        this.outerProxy.setFlags(GridFlags.CANNOT_CARRY);
    }
    
    @Override
    public AECableType getCableConnectionType(final AEPartLocation dir) {
        return AECableType.GLASS;
    }
    
    @Override
    public void getBoxes(final IPartCollisionHelper bch) {
        bch.addBox(6.0, 6.0, 10.0, 10.0, 10.0, 16.0);
    }
    
    @Override
    public void readFromNBT(final NBTTagCompound extra) {
        super.readFromNBT(extra);
        this.outerProxy.readFromNBT(extra);
    }
    
    @Override
    public void writeToNBT(final NBTTagCompound extra) {
        super.writeToNBT(extra);
        this.outerProxy.writeToNBT(extra);
    }
    
    @Override
    public void removeFromWorld() {
        super.removeFromWorld();
        this.outerProxy.invalidate();
    }
    
    @Override
    public void addToWorld() {
        super.addToWorld();
        this.outerProxy.onReady();
    }
    
    @Override
    public void setPartHostInfo(final AEPartLocation side, final IPartHost host, final TileEntity tile) {
        super.setPartHostInfo(side, host, tile);
        this.outerProxy.setValidSides(EnumSet.of(side.getFacing()));
    }
    
    @Override
    public IGridNode getExternalFacingNode() {
        return this.outerProxy.getNode();
    }
    
    @Override
    public float getCableConnectionLength(final AECableType cable) {
        return 16.0f;
    }
    
    @Override
    public void onPlacement(final EntityPlayer player, final EnumHand hand, final ItemStack held, final AEPartLocation side) {
        super.onPlacement(player, hand, held, side);
        this.outerProxy.setOwner(player);
    }
    
    @Override
    public Collection<IEnergyGridProvider> providers() {
        final Collection<IEnergyGridProvider> providers = new ArrayList<IEnergyGridProvider>();
        try {
            final IEnergyGrid eg = this.getProxy().getEnergy();
            providers.add(eg);
        }
        catch (final GridAccessException ex) {}
        try {
            final IEnergyGrid eg = this.outerProxy.getEnergy();
            providers.add(eg);
        }
        catch (final GridAccessException ex2) {}
        return providers;
    }
    
    @Override
    public double extractProviderPower(final double amt, final Actionable mode) {
        return 0.0;
    }
    
    @Override
    public double injectProviderPower(final double amt, final Actionable mode) {
        return amt;
    }
    
    @Override
    public double getProviderEnergyDemand(final double amt) {
        return 0.0;
    }
    
    @Override
    public double getProviderStoredEnergy() {
        return 0.0;
    }
    
    @Override
    public double getProviderMaxEnergy() {
        return 0.0;
    }
    
    @Override
    public IPartModel getStaticModels() {
        return PartQuartzFiber.MODELS;
    }
    
    static {
        MODELS = new PartModel(new ResourceLocation("appliedenergistics2", "part/quartz_fiber"));
    }
}
