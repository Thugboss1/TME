// 
// Decompiled by Procyon v0.6.0
// 

package appeng.parts.reporting;

import appeng.parts.PartModel;
import java.util.List;
import net.minecraft.tileentity.TileEntity;
import java.util.Collections;
import appeng.util.InventoryAdaptor;
import net.minecraftforge.items.IItemHandler;
import appeng.api.storage.IMEMonitor;
import appeng.api.networking.energy.IEnergySource;
import appeng.me.GridAccessException;
import appeng.util.item.AEItemStack;
import appeng.api.networking.security.IActionSource;
import appeng.api.storage.IMEInventory;
import appeng.api.networking.security.IActionHost;
import appeng.me.helpers.PlayerSource;
import net.minecraftforge.items.wrapper.PlayerMainInvWrapper;
import appeng.api.storage.data.IAEItemStack;
import appeng.api.storage.IStorageChannel;
import appeng.api.storage.channels.IItemStorageChannel;
import appeng.api.AEApi;
import appeng.util.Platform;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.EnumHand;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemStack;
import appeng.api.parts.IPartModel;
import appeng.items.parts.PartModels;
import net.minecraft.util.ResourceLocation;

public class PartConversionMonitor extends AbstractPartMonitor
{
    @PartModels
    public static final ResourceLocation MODEL_OFF;
    @PartModels
    public static final ResourceLocation MODEL_ON;
    @PartModels
    public static final ResourceLocation MODEL_LOCKED_OFF;
    @PartModels
    public static final ResourceLocation MODEL_LOCKED_ON;
    public static final IPartModel MODELS_OFF;
    public static final IPartModel MODELS_ON;
    public static final IPartModel MODELS_HAS_CHANNEL;
    public static final IPartModel MODELS_LOCKED_OFF;
    public static final IPartModel MODELS_LOCKED_ON;
    public static final IPartModel MODELS_LOCKED_HAS_CHANNEL;
    
    public PartConversionMonitor(final ItemStack is) {
        super(is);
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
        final ItemStack eq = player.func_184586_b(hand);
        if (this.isLocked()) {
            if (eq.func_190926_b()) {
                this.insertItem(player, hand, true);
            }
            else {
                if (Platform.isWrench(player, eq, this.getLocation().getPos()) && (this.getDisplayed() == null || !this.getDisplayed().equals(eq))) {
                    return super.onPartActivate(player, hand, pos);
                }
                this.insertItem(player, hand, false);
            }
        }
        else {
            if (this.getDisplayed() == null || !this.getDisplayed().equals(eq)) {
                return super.onPartActivate(player, hand, pos);
            }
            this.insertItem(player, hand, false);
        }
        return true;
    }
    
    @Override
    public boolean onClicked(final EntityPlayer player, final EnumHand hand, final Vec3d pos) {
        if (Platform.isClient()) {
            return true;
        }
        if (!this.getProxy().isActive()) {
            return false;
        }
        if (!Platform.hasPermissions(this.getLocation(), player)) {
            return false;
        }
        if (this.getDisplayed() != null) {
            this.extractItem(player, this.getDisplayed().getDefinition().func_77976_d());
        }
        return true;
    }
    
    @Override
    public boolean onShiftClicked(final EntityPlayer player, final EnumHand hand, final Vec3d pos) {
        if (Platform.isClient()) {
            return true;
        }
        if (!this.getProxy().isActive()) {
            return false;
        }
        if (!Platform.hasPermissions(this.getLocation(), player)) {
            return false;
        }
        if (this.getDisplayed() != null) {
            this.extractItem(player, 1);
        }
        return true;
    }
    
    private void insertItem(final EntityPlayer player, final EnumHand hand, final boolean allItems) {
        try {
            final IEnergySource energy = this.getProxy().getEnergy();
            final IMEMonitor<IAEItemStack> cell = this.getProxy().getStorage().getInventory((IStorageChannel<IAEItemStack>)AEApi.instance().storage().getStorageChannel((Class<IStorageChannel<T>>)IItemStorageChannel.class));
            if (allItems) {
                final IAEItemStack input = this.getDisplayed().copy();
                final IItemHandler inv = (IItemHandler)new PlayerMainInvWrapper(player.field_71071_by);
                for (int x = 0; x < inv.getSlots(); ++x) {
                    final ItemStack targetStack = inv.getStackInSlot(x);
                    if (input.equals(targetStack)) {
                        final ItemStack canExtract = inv.extractItem(x, targetStack.func_190916_E(), true);
                        if (!canExtract.func_190926_b()) {
                            input.setStackSize(canExtract.func_190916_E());
                            final IAEItemStack failedToInsert = Platform.poweredInsert(energy, cell, input, new PlayerSource(player, this));
                            inv.extractItem(x, (failedToInsert == null) ? canExtract.func_190916_E() : (canExtract.func_190916_E() - (int)failedToInsert.getStackSize()), false);
                        }
                    }
                }
            }
            else {
                final IAEItemStack input = AEItemStack.fromItemStack(player.func_184586_b(hand));
                final IAEItemStack failedToInsert2 = Platform.poweredInsert(energy, cell, input, new PlayerSource(player, this));
                player.func_184611_a(hand, (failedToInsert2 == null) ? ItemStack.field_190927_a : failedToInsert2.createItemStack());
            }
        }
        catch (final GridAccessException ex) {}
    }
    
    private void extractItem(final EntityPlayer player, final int count) {
        final IAEItemStack input = this.getDisplayed();
        if (input != null) {
            try {
                if (!this.getProxy().isActive()) {
                    return;
                }
                final IEnergySource energy = this.getProxy().getEnergy();
                final IMEMonitor<IAEItemStack> cell = this.getProxy().getStorage().getInventory((IStorageChannel<IAEItemStack>)AEApi.instance().storage().getStorageChannel((Class<IStorageChannel<T>>)IItemStorageChannel.class));
                input.setStackSize(count);
                final IAEItemStack retrieved = Platform.poweredExtraction(energy, cell, input, new PlayerSource(player, this));
                if (retrieved != null) {
                    ItemStack newItems = retrieved.createItemStack();
                    final InventoryAdaptor adaptor = InventoryAdaptor.getAdaptor(player);
                    newItems = adaptor.addItems(newItems);
                    if (!newItems.func_190926_b()) {
                        final TileEntity te = this.getTile();
                        final List<ItemStack> list = Collections.singletonList(newItems);
                        Platform.spawnDrops(player.field_70170_p, te.func_174877_v().func_177972_a(this.getSide().getFacing()), list);
                    }
                    if (player.field_71070_bA != null) {
                        player.field_71070_bA.func_75142_b();
                    }
                }
            }
            catch (final GridAccessException ex) {}
        }
    }
    
    @Override
    public IPartModel getStaticModels() {
        return this.selectModel(PartConversionMonitor.MODELS_OFF, PartConversionMonitor.MODELS_ON, PartConversionMonitor.MODELS_HAS_CHANNEL, PartConversionMonitor.MODELS_LOCKED_OFF, PartConversionMonitor.MODELS_LOCKED_ON, PartConversionMonitor.MODELS_LOCKED_HAS_CHANNEL);
    }
    
    static {
        MODEL_OFF = new ResourceLocation("appliedenergistics2", "part/conversion_monitor_off");
        MODEL_ON = new ResourceLocation("appliedenergistics2", "part/conversion_monitor_on");
        MODEL_LOCKED_OFF = new ResourceLocation("appliedenergistics2", "part/conversion_monitor_locked_off");
        MODEL_LOCKED_ON = new ResourceLocation("appliedenergistics2", "part/conversion_monitor_locked_on");
        MODELS_OFF = new PartModel(new ResourceLocation[] { PartConversionMonitor.MODEL_BASE, PartConversionMonitor.MODEL_OFF, PartConversionMonitor.MODEL_STATUS_OFF });
        MODELS_ON = new PartModel(new ResourceLocation[] { PartConversionMonitor.MODEL_BASE, PartConversionMonitor.MODEL_ON, PartConversionMonitor.MODEL_STATUS_ON });
        MODELS_HAS_CHANNEL = new PartModel(new ResourceLocation[] { PartConversionMonitor.MODEL_BASE, PartConversionMonitor.MODEL_ON, PartConversionMonitor.MODEL_STATUS_HAS_CHANNEL });
        MODELS_LOCKED_OFF = new PartModel(new ResourceLocation[] { PartConversionMonitor.MODEL_BASE, PartConversionMonitor.MODEL_LOCKED_OFF, PartConversionMonitor.MODEL_STATUS_OFF });
        MODELS_LOCKED_ON = new PartModel(new ResourceLocation[] { PartConversionMonitor.MODEL_BASE, PartConversionMonitor.MODEL_LOCKED_ON, PartConversionMonitor.MODEL_STATUS_ON });
        MODELS_LOCKED_HAS_CHANNEL = new PartModel(new ResourceLocation[] { PartConversionMonitor.MODEL_BASE, PartConversionMonitor.MODEL_LOCKED_ON, PartConversionMonitor.MODEL_STATUS_HAS_CHANNEL });
    }
}
