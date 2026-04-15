// 
// Decompiled by Procyon v0.6.0
// 

package appeng.parts.reporting;

import appeng.util.ReadableNumberConverter;
import appeng.api.parts.IPartModel;
import net.minecraft.util.math.RayTraceResult;
import appeng.api.networking.security.IActionSource;
import appeng.api.storage.data.IItemList;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.util.EnumFacing;
import appeng.client.render.TesrRenderHelper;
import net.minecraft.client.renderer.GlStateManager;
import appeng.api.storage.IMEMonitor;
import appeng.me.GridAccessException;
import appeng.api.storage.IStorageChannel;
import appeng.api.storage.channels.IItemStorageChannel;
import appeng.api.AEApi;
import appeng.api.storage.data.IAEStack;
import appeng.core.localization.PlayerMessages;
import appeng.util.Platform;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.EnumHand;
import net.minecraft.entity.player.EntityPlayer;
import java.io.IOException;
import io.netty.buffer.ByteBuf;
import net.minecraft.nbt.NBTBase;
import appeng.util.item.AEItemStack;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.item.ItemStack;
import appeng.api.networking.storage.IStackWatcher;
import appeng.api.storage.data.IAEItemStack;
import appeng.util.IWideReadableNumberConverter;
import appeng.api.networking.storage.IStackWatcherHost;
import appeng.api.implementations.parts.IPartStorageMonitor;

public abstract class AbstractPartMonitor extends AbstractPartDisplay implements IPartStorageMonitor, IStackWatcherHost
{
    private static final IWideReadableNumberConverter NUMBER_CONVERTER;
    private IAEItemStack configuredItem;
    private String lastHumanReadableText;
    private boolean isLocked;
    private IStackWatcher myWatcher;
    
    public AbstractPartMonitor(final ItemStack is) {
        super(is);
    }
    
    @Override
    public void readFromNBT(final NBTTagCompound data) {
        super.readFromNBT(data);
        this.isLocked = data.func_74767_n("isLocked");
        final NBTTagCompound myItem = data.func_74775_l("configuredItem");
        this.configuredItem = AEItemStack.fromNBT(myItem);
    }
    
    @Override
    public void writeToNBT(final NBTTagCompound data) {
        super.writeToNBT(data);
        data.func_74757_a("isLocked", this.isLocked);
        final NBTTagCompound myItem = new NBTTagCompound();
        if (this.configuredItem != null) {
            this.configuredItem.writeToNBT(myItem);
        }
        data.func_74782_a("configuredItem", (NBTBase)myItem);
    }
    
    @Override
    public void writeToStream(final ByteBuf data) throws IOException {
        super.writeToStream(data);
        data.writeBoolean(this.isLocked);
        data.writeBoolean(this.configuredItem != null);
        if (this.configuredItem != null) {
            this.configuredItem.writeToPacket(data);
        }
    }
    
    @Override
    public boolean readFromStream(final ByteBuf data) throws IOException {
        boolean needRedraw = super.readFromStream(data);
        final boolean isLocked = data.readBoolean();
        needRedraw = (this.isLocked != isLocked);
        this.isLocked = isLocked;
        final boolean val = data.readBoolean();
        if (val) {
            this.configuredItem = AEItemStack.fromPacket(data);
        }
        else {
            this.configuredItem = null;
        }
        return needRedraw;
    }
    
    @Override
    public boolean onPartActivate(final EntityPlayer player, final EnumHand hand, final Vec3d pos) {
        if (Platform.isClient()) {
            return true;
        }
        if (!this.getProxy().isActive()) {
            return false;
        }
        if (!Platform.hasPermissions(this.getLocation(), player)) {
            return false;
        }
        if (!this.isLocked) {
            final ItemStack eq = player.func_184586_b(hand);
            this.configuredItem = AEItemStack.fromItemStack(eq);
            this.configureWatchers();
            this.getHost().markForSave();
            this.getHost().markForUpdate();
            return true;
        }
        return super.onPartActivate(player, hand, pos);
    }
    
    @Override
    public boolean onPartShiftActivate(final EntityPlayer player, final EnumHand hand, final Vec3d pos) {
        if (Platform.isClient()) {
            return true;
        }
        if (!this.getProxy().isActive()) {
            return false;
        }
        if (!Platform.hasPermissions(this.getLocation(), player)) {
            return false;
        }
        if (player.func_184586_b(hand).func_190926_b()) {
            this.isLocked = !this.isLocked;
            player.func_145747_a((this.isLocked ? PlayerMessages.isNowLocked : PlayerMessages.isNowUnlocked).get());
            this.getHost().markForSave();
            this.getHost().markForUpdate();
        }
        return true;
    }
    
    private void configureWatchers() {
        if (this.myWatcher != null) {
            this.myWatcher.reset();
        }
        try {
            if (this.configuredItem != null) {
                if (this.myWatcher != null) {
                    this.myWatcher.add(this.configuredItem);
                }
                this.updateReportingValue(this.getProxy().getStorage().getInventory((IStorageChannel<IAEItemStack>)AEApi.instance().storage().getStorageChannel((Class<IStorageChannel<T>>)IItemStorageChannel.class)));
            }
        }
        catch (final GridAccessException ex) {}
    }
    
    private void updateReportingValue(final IMEMonitor<IAEItemStack> itemInventory) {
        if (this.configuredItem != null) {
            final IAEItemStack result = itemInventory.getStorageList().findPrecise(this.configuredItem);
            if (result == null) {
                this.configuredItem.setStackSize(0L);
            }
            else {
                this.configuredItem.setStackSize(result.getStackSize());
            }
        }
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void renderDynamic(final double x, final double y, final double z, final float partialTicks, final int destroyStage) {
        if ((this.getClientFlags() & 0x14) != 0x14) {
            return;
        }
        final IAEItemStack ais = this.getDisplayed();
        if (ais == null) {
            return;
        }
        GlStateManager.func_179094_E();
        GlStateManager.func_179137_b(x + 0.5, y + 0.5, z + 0.5);
        final EnumFacing facing = this.getSide().getFacing();
        TesrRenderHelper.moveToFace(facing);
        TesrRenderHelper.rotateToFace(facing, this.getSpin());
        TesrRenderHelper.renderItem2dWithAmount(ais, 0.8f, 0.17f);
        GlStateManager.func_179121_F();
    }
    
    @Override
    public boolean requireDynamicRender() {
        return true;
    }
    
    @Override
    public IAEItemStack getDisplayed() {
        return this.configuredItem;
    }
    
    @Override
    public boolean isLocked() {
        return this.isLocked;
    }
    
    @Override
    public void updateWatcher(final IStackWatcher newWatcher) {
        this.myWatcher = newWatcher;
        this.configureWatchers();
    }
    
    @Override
    public void onStackChange(final IItemList o, final IAEStack fullStack, final IAEStack diffStack, final IActionSource src, final IStorageChannel chan) {
        if (this.configuredItem != null) {
            if (fullStack == null) {
                this.configuredItem.setStackSize(0L);
            }
            else {
                this.configuredItem.setStackSize(fullStack.getStackSize());
            }
            final long stackSize = this.configuredItem.getStackSize();
            final String humanReadableText = AbstractPartMonitor.NUMBER_CONVERTER.toWideReadableForm(stackSize);
            if (!humanReadableText.equals(this.lastHumanReadableText)) {
                this.lastHumanReadableText = humanReadableText;
                this.getHost().markForUpdate();
            }
        }
    }
    
    @Override
    public boolean showNetworkInfo(final RayTraceResult where) {
        return false;
    }
    
    protected IPartModel selectModel(final IPartModel off, final IPartModel on, final IPartModel hasChannel, final IPartModel lockedOff, final IPartModel lockedOn, final IPartModel lockedHasChannel) {
        if (this.isActive()) {
            if (this.isLocked()) {
                return lockedHasChannel;
            }
            return hasChannel;
        }
        else if (this.isPowered()) {
            if (this.isLocked()) {
                return lockedOn;
            }
            return on;
        }
        else {
            if (this.isLocked()) {
                return lockedOff;
            }
            return off;
        }
    }
    
    static {
        NUMBER_CONVERTER = ReadableNumberConverter.INSTANCE;
    }
}
