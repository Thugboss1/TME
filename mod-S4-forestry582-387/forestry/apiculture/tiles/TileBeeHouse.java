// 
// Decompiled by Procyon v0.6.0
// 

package forestry.apiculture.tiles;

import forestry.apiculture.BeehouseBeeModifier;
import net.minecraft.inventory.Container;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import forestry.apiculture.gui.IGuiBeeHousingDelegate;
import forestry.apiculture.gui.GuiBeeHousing;
import forestry.apiculture.gui.ContainerBeeHousing;
import net.minecraft.client.gui.inventory.GuiContainer;
import net.minecraft.entity.player.EntityPlayer;
import java.util.Collections;
import forestry.api.apiculture.IBeeHousingInventory;
import forestry.core.inventory.IInventoryAdapter;
import forestry.api.apiculture.DefaultBeeListener;
import forestry.apiculture.InventoryBeeHousing;
import forestry.api.apiculture.IBeeListener;
import forestry.api.apiculture.IBeeModifier;

public class TileBeeHouse extends TileBeeHousingBase
{
    private static final IBeeModifier beeModifier;
    private final IBeeListener beeListener;
    private final InventoryBeeHousing beeInventory;
    
    public TileBeeHouse() {
        super("bee.house");
        this.beeListener = new DefaultBeeListener();
        (this.beeInventory = new InventoryBeeHousing(12)).disableAutomation();
        this.setInternalInventory(this.beeInventory);
    }
    
    @Override
    public IBeeHousingInventory getBeeInventory() {
        return this.beeInventory;
    }
    
    @Override
    public Iterable<IBeeModifier> getBeeModifiers() {
        return Collections.singleton(TileBeeHouse.beeModifier);
    }
    
    @Override
    public Iterable<IBeeListener> getBeeListeners() {
        return Collections.singleton(this.beeListener);
    }
    
    @SideOnly(Side.CLIENT)
    public GuiContainer getGui(final EntityPlayer player, final int data) {
        final ContainerBeeHousing container = new ContainerBeeHousing(player.field_71071_by, this, false);
        return new GuiBeeHousing<Object>(this, container, GuiBeeHousing.Icon.BEE_HOUSE);
    }
    
    public Container getContainer(final EntityPlayer player, final int data) {
        return new ContainerBeeHousing(player.field_71071_by, this, false);
    }
    
    static {
        beeModifier = new BeehouseBeeModifier();
    }
}
