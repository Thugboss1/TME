// 
// Decompiled by Procyon v0.6.0
// 

package forestry.core.gui;

import forestry.core.network.IForestryPacketClient;
import forestry.core.network.packets.PacketErrorUpdateEntity;
import forestry.api.core.IErrorLogicSource;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.player.InventoryPlayer;
import javax.annotation.Nullable;
import forestry.api.core.IErrorState;
import com.google.common.collect.ImmutableSet;
import net.minecraft.inventory.IInventory;
import net.minecraft.entity.Entity;

public class ContainerEntity<T extends Entity & IInventory> extends ContainerForestry
{
    protected final T entity;
    @Nullable
    private ImmutableSet<IErrorState> previousErrorStates;
    
    protected ContainerEntity(final T entity) {
        this.entity = entity;
    }
    
    protected ContainerEntity(final T entity, final InventoryPlayer playerInventory, final int xInv, final int yInv) {
        this(entity);
        this.addPlayerInventory(playerInventory, xInv, yInv);
    }
    
    @Override
    protected final boolean canAccess(final EntityPlayer player) {
        return true;
    }
    
    public final boolean func_75145_c(final EntityPlayer entityplayer) {
        return this.entity.func_70300_a(entityplayer);
    }
    
    public void func_75142_b() {
        super.func_75142_b();
        if (this.entity instanceof IErrorLogicSource) {
            final IErrorLogicSource errorLogicSource = (IErrorLogicSource)this.entity;
            final ImmutableSet<IErrorState> errorStates = errorLogicSource.getErrorLogic().getErrorStates();
            if (this.previousErrorStates == null || !errorStates.equals((Object)this.previousErrorStates)) {
                final PacketErrorUpdateEntity packet = new PacketErrorUpdateEntity(this.entity, errorLogicSource);
                this.sendPacketToListeners(packet);
            }
            this.previousErrorStates = errorStates;
        }
    }
}
