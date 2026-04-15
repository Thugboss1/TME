// 
// Decompiled by Procyon v0.6.0
// 

package forestry.apiculture.gui;

import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.inventory.IInventory;
import forestry.core.gui.slots.SlotLockable;
import javax.annotation.Nullable;
import net.minecraft.inventory.Slot;
import forestry.core.network.IForestryPacketClient;
import forestry.core.network.packets.PacketGuiUpdateEntity;
import forestry.core.network.IStreamableGui;
import forestry.core.gui.ContainerForestry;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.InventoryPlayer;
import forestry.core.gui.ContainerAnalyzerProviderHelper;
import forestry.apiculture.entities.EntityMinecartBeeHousingBase;
import forestry.core.gui.ContainerEntity;

public class ContainerMinecartBeehouse extends ContainerEntity<EntityMinecartBeeHousingBase> implements IContainerBeeHousing
{
    private final ContainerAnalyzerProviderHelper providerHelper;
    private int beeProgress;
    
    public ContainerMinecartBeehouse(final InventoryPlayer player, final EntityMinecartBeeHousingBase entity, final boolean hasFrames) {
        super((Entity)entity, player, 8, 108);
        this.beeProgress = -1;
        this.providerHelper = new ContainerAnalyzerProviderHelper(this, player);
        ContainerBeeHelper.addSlots(this, entity, hasFrames);
        entity.getBeekeepingLogic().clearCachedValues();
    }
    
    @Override
    public void func_75142_b() {
        super.func_75142_b();
        final int beeProgress = ((EntityMinecartBeeHousingBase)this.entity).getBeekeepingLogic().getBeeProgressPercent();
        if (this.beeProgress != beeProgress) {
            this.beeProgress = beeProgress;
            final IForestryPacketClient packet = new PacketGuiUpdateEntity((IStreamableGui)this.entity, this.entity);
            this.sendPacketToListeners(packet);
        }
    }
    
    @Nullable
    @Override
    public Slot getAnalyzerSlot() {
        return this.providerHelper.getAnalyzerSlot();
    }
    
    @Override
    protected void addSlot(final InventoryPlayer playerInventory, final int slot, final int x, final int y) {
        this.func_75146_a(new SlotLockable((IInventory)playerInventory, slot, x, y));
    }
    
    @Override
    protected void addHotbarSlot(final InventoryPlayer playerInventory, final int slot, final int x, final int y) {
        this.func_75146_a(new SlotLockable((IInventory)playerInventory, slot, x, y));
    }
    
    public void handleSelectionRequest(final EntityPlayerMP player, final int primary, final int secondary) {
        this.providerHelper.analyzeSpecimen(secondary);
    }
}
