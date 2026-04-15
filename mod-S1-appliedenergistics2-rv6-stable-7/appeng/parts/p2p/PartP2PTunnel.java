// 
// Decompiled by Procyon v0.6.0
// 

package appeng.parts.p2p;

import appeng.api.config.PowerMultiplier;
import appeng.api.config.Actionable;
import appeng.api.config.PowerUnits;
import appeng.api.util.AEColor;
import appeng.api.definitions.IParts;
import appeng.me.cache.P2PCache;
import appeng.api.util.AEPartLocation;
import appeng.api.parts.IPart;
import appeng.api.config.TunnelType;
import appeng.api.implementations.items.MemoryCardMessages;
import appeng.api.parts.IPartItem;
import appeng.api.implementations.items.IMemoryCard;
import appeng.util.Platform;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.EnumHand;
import net.minecraft.entity.player.EntityPlayer;
import appeng.api.util.AECableType;
import java.io.IOException;
import io.netty.buffer.ByteBuf;
import net.minecraft.nbt.NBTTagCompound;
import java.util.Optional;
import appeng.api.AEApi;
import appeng.api.parts.PartItemStack;
import appeng.api.parts.IPartCollisionHelper;
import java.util.ArrayList;
import appeng.me.GridAccessException;
import java.util.Collection;
import net.minecraft.item.ItemStack;
import appeng.me.cache.helpers.TunnelCollection;
import appeng.parts.PartBasicState;

public abstract class PartP2PTunnel<T extends PartP2PTunnel> extends PartBasicState
{
    private final TunnelCollection type;
    private boolean output;
    private short freq;
    
    public PartP2PTunnel(final ItemStack is) {
        super(is);
        this.type = new TunnelCollection(null, this.getClass());
    }
    
    public TunnelCollection<T> getCollection(final Collection<PartP2PTunnel> collection, final Class<? extends PartP2PTunnel> c) {
        if (this.type.matches(c)) {
            this.type.setSource(collection);
            return this.type;
        }
        return null;
    }
    
    public T getInput() {
        if (this.getFrequency() == 0) {
            return null;
        }
        try {
            final PartP2PTunnel tunnel = this.getProxy().getP2P().getInput(this.getFrequency());
            if (this.getClass().isInstance(tunnel)) {
                return (T)tunnel;
            }
        }
        catch (final GridAccessException ex) {}
        return null;
    }
    
    public TunnelCollection<T> getOutputs() throws GridAccessException {
        if (this.getProxy().isActive()) {
            return (TunnelCollection<T>)this.getProxy().getP2P().getOutputs(this.getFrequency(), this.getClass());
        }
        return new TunnelCollection<T>(new ArrayList<T>(), this.getClass());
    }
    
    @Override
    public void getBoxes(final IPartCollisionHelper bch) {
        bch.addBox(5.0, 5.0, 12.0, 11.0, 11.0, 13.0);
        bch.addBox(3.0, 3.0, 13.0, 13.0, 13.0, 14.0);
        bch.addBox(2.0, 2.0, 14.0, 14.0, 14.0, 16.0);
    }
    
    @Override
    public ItemStack getItemStack(final PartItemStack type) {
        if (type == PartItemStack.WORLD || type == PartItemStack.NETWORK || type == PartItemStack.WRENCH || type == PartItemStack.PICK) {
            return super.getItemStack(type);
        }
        final Optional<ItemStack> maybeMEStack = AEApi.instance().definitions().parts().p2PTunnelME().maybeStack(1);
        if (maybeMEStack.isPresent()) {
            return maybeMEStack.get();
        }
        return super.getItemStack(type);
    }
    
    @Override
    public void readFromNBT(final NBTTagCompound data) {
        super.readFromNBT(data);
        this.setOutput(data.func_74767_n("output"));
        this.freq = data.func_74765_d("freq");
    }
    
    @Override
    public void writeToNBT(final NBTTagCompound data) {
        super.writeToNBT(data);
        data.func_74757_a("output", this.isOutput());
        data.func_74777_a("freq", this.getFrequency());
    }
    
    @Override
    public boolean readFromStream(final ByteBuf data) throws IOException {
        final boolean c = super.readFromStream(data);
        final short oldf = this.freq;
        this.freq = data.readShort();
        return c || oldf != this.freq;
    }
    
    @Override
    public void writeToStream(final ByteBuf data) throws IOException {
        super.writeToStream(data);
        data.writeShort((int)this.getFrequency());
    }
    
    @Override
    public float getCableConnectionLength(final AECableType cable) {
        return 1.0f;
    }
    
    @Override
    public boolean useStandardMemoryCard() {
        return false;
    }
    
    @Override
    public boolean onPartActivate(final EntityPlayer player, final EnumHand hand, final Vec3d pos) {
        if (Platform.isClient()) {
            return true;
        }
        if (hand == EnumHand.OFF_HAND) {
            return false;
        }
        final ItemStack is = player.func_184586_b(hand);
        final TunnelType tt = AEApi.instance().registries().p2pTunnel().getTunnelTypeByItem(is);
        if (!is.func_190926_b() && is.func_77973_b() instanceof IMemoryCard) {
            final IMemoryCard mc = (IMemoryCard)is.func_77973_b();
            final NBTTagCompound data = mc.getData(is);
            final ItemStack newType = new ItemStack(data);
            final short freq = data.func_74765_d("freq");
            if (!newType.func_190926_b() && newType.func_77973_b() instanceof IPartItem) {
                final IPart testPart = ((IPartItem)newType.func_77973_b()).createPartFromItemStack(newType);
                if (testPart instanceof PartP2PTunnel) {
                    this.getHost().removePart(this.getSide(), true);
                    final AEPartLocation dir = this.getHost().addPart(newType, this.getSide(), player, hand);
                    final IPart newBus = this.getHost().getPart(dir);
                    if (newBus instanceof PartP2PTunnel) {
                        final PartP2PTunnel newTunnel = (PartP2PTunnel)newBus;
                        newTunnel.setOutput(true);
                        try {
                            final P2PCache p2p = newTunnel.getProxy().getP2P();
                            p2p.updateFreq(newTunnel, freq);
                        }
                        catch (final GridAccessException ex) {}
                        newTunnel.onTunnelNetworkChange();
                    }
                    mc.notifyUser(player, MemoryCardMessages.SETTINGS_LOADED);
                    return true;
                }
            }
            mc.notifyUser(player, MemoryCardMessages.INVALID_MACHINE);
        }
        else if (tt != null) {
            final IParts parts = AEApi.instance().definitions().parts();
            ItemStack newType2 = null;
            switch (tt) {
                case LIGHT: {
                    newType2 = parts.p2PTunnelLight().maybeStack(1).orElse(ItemStack.field_190927_a);
                    break;
                }
                case FE_POWER: {
                    newType2 = parts.p2PTunnelFE().maybeStack(1).orElse(ItemStack.field_190927_a);
                    break;
                }
                case FLUID: {
                    newType2 = parts.p2PTunnelFluids().maybeStack(1).orElse(ItemStack.field_190927_a);
                    break;
                }
                case IC2_POWER: {
                    newType2 = parts.p2PTunnelEU().maybeStack(1).orElse(ItemStack.field_190927_a);
                    break;
                }
                case ITEM: {
                    newType2 = parts.p2PTunnelItems().maybeStack(1).orElse(ItemStack.field_190927_a);
                    break;
                }
                case ME: {
                    newType2 = parts.p2PTunnelME().maybeStack(1).orElse(ItemStack.field_190927_a);
                    break;
                }
                case REDSTONE: {
                    newType2 = parts.p2PTunnelRedstone().maybeStack(1).orElse(ItemStack.field_190927_a);
                    break;
                }
                default: {
                    newType2 = ItemStack.field_190927_a;
                    break;
                }
            }
            if (!newType2.func_190926_b() && !ItemStack.func_179545_c(newType2, this.getItemStack())) {
                final boolean oldOutput = this.isOutput();
                final short myFreq = this.getFrequency();
                this.getHost().removePart(this.getSide(), false);
                final AEPartLocation dir2 = this.getHost().addPart(newType2, this.getSide(), player, hand);
                final IPart newBus2 = this.getHost().getPart(dir2);
                if (newBus2 instanceof PartP2PTunnel) {
                    final PartP2PTunnel newTunnel2 = (PartP2PTunnel)newBus2;
                    newTunnel2.setOutput(oldOutput);
                    newTunnel2.onTunnelNetworkChange();
                    try {
                        final P2PCache p2p2 = newTunnel2.getProxy().getP2P();
                        p2p2.updateFreq(newTunnel2, myFreq);
                    }
                    catch (final GridAccessException ex2) {}
                }
                Platform.notifyBlocksOfNeighbors(this.getTile().func_145831_w(), this.getTile().func_174877_v());
                return true;
            }
        }
        return false;
    }
    
    @Override
    public boolean onPartShiftActivate(final EntityPlayer player, final EnumHand hand, final Vec3d pos) {
        final ItemStack is = player.field_71071_by.func_70448_g();
        if (is.func_190926_b() || !(is.func_77973_b() instanceof IMemoryCard)) {
            return false;
        }
        if (Platform.isClient()) {
            return true;
        }
        final IMemoryCard mc = (IMemoryCard)is.func_77973_b();
        final NBTTagCompound data = mc.getData(is);
        final short storedFrequency = data.func_74765_d("freq");
        short newFreq = this.getFrequency();
        final boolean wasOutput = this.isOutput();
        this.setOutput(false);
        final boolean needsNewFrequency = wasOutput || this.getFrequency() == 0 || storedFrequency == newFreq;
        try {
            if (needsNewFrequency) {
                newFreq = this.getProxy().getP2P().newFrequency();
            }
            this.getProxy().getP2P().updateFreq(this, newFreq);
        }
        catch (final GridAccessException ex) {}
        this.onTunnelConfigChange();
        final ItemStack p2pItem = this.getItemStack(PartItemStack.WRENCH);
        final String type = p2pItem.func_77977_a();
        p2pItem.func_77955_b(data);
        data.func_74777_a("freq", this.getFrequency());
        final AEColor[] colors = Platform.p2p().toColors(this.getFrequency());
        final int[] colorCode = { colors[0].ordinal(), colors[0].ordinal(), colors[1].ordinal(), colors[1].ordinal(), colors[2].ordinal(), colors[2].ordinal(), colors[3].ordinal(), colors[3].ordinal() };
        data.func_74783_a("colorCode", colorCode);
        mc.setMemoryCardContents(is, type + ".name", data);
        if (needsNewFrequency) {
            mc.notifyUser(player, MemoryCardMessages.SETTINGS_RESET);
        }
        else {
            mc.notifyUser(player, MemoryCardMessages.SETTINGS_SAVED);
        }
        return true;
    }
    
    public void onTunnelConfigChange() {
    }
    
    public void onTunnelNetworkChange() {
    }
    
    protected void queueTunnelDrain(final PowerUnits unit, final double f) {
        final double ae_to_tax = unit.convertTo(PowerUnits.AE, f * 0.05);
        try {
            this.getProxy().getEnergy().extractAEPower(ae_to_tax, Actionable.MODULATE, PowerMultiplier.ONE);
        }
        catch (final GridAccessException ex) {}
    }
    
    public short getFrequency() {
        return this.freq;
    }
    
    public void setFrequency(final short freq) {
        final short oldf = this.freq;
        this.freq = freq;
        if (oldf != this.freq) {
            this.getHost().markForUpdate();
        }
    }
    
    public boolean isOutput() {
        return this.output;
    }
    
    void setOutput(final boolean output) {
        this.output = output;
    }
    
    @Override
    public Long getRenderFlag() {
        long ret = Short.toUnsignedLong(this.getFrequency());
        if (this.isActive() && this.isPowered()) {
            ret |= 0x10000L;
        }
        return ret;
    }
}
