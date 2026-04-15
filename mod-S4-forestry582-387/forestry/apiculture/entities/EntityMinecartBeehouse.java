// 
// Decompiled by Procyon v0.6.0
// 

package forestry.apiculture.entities;

import forestry.api.apiculture.DefaultBeeListener;
import forestry.apiculture.BeehouseBeeModifier;
import net.minecraft.inventory.Container;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import forestry.apiculture.gui.IGuiBeeHousingDelegate;
import forestry.apiculture.gui.GuiBeeHousing;
import forestry.apiculture.gui.ContainerMinecartBeehouse;
import net.minecraft.client.gui.inventory.GuiContainer;
import net.minecraft.entity.player.EntityPlayer;
import forestry.core.inventory.IInventoryAdapter;
import forestry.api.apiculture.IBeeHousingInventory;
import java.util.Collections;
import net.minecraft.item.ItemStack;
import forestry.apiculture.ModuleApiculture;
import net.minecraft.block.state.IBlockState;
import net.minecraft.world.World;
import forestry.apiculture.InventoryBeeHousing;
import forestry.api.apiculture.IBeeListener;
import forestry.api.apiculture.IBeeModifier;

public class EntityMinecartBeehouse extends EntityMinecartBeeHousingBase
{
    private static final IBeeModifier beeModifier;
    private static final IBeeListener beeListener;
    private final InventoryBeeHousing beeInventory;
    
    public EntityMinecartBeehouse(final World world) {
        super(world);
        (this.beeInventory = new InventoryBeeHousing(9)).disableAutomation();
    }
    
    public EntityMinecartBeehouse(final World world, final double posX, final double posY, final double posZ) {
        super(world, posX, posY, posZ);
        (this.beeInventory = new InventoryBeeHousing(9)).disableAutomation();
    }
    
    @Override
    public String getHintKey() {
        return "bee.house";
    }
    
    @Override
    public IBlockState func_174897_t() {
        return ModuleApiculture.getBlocks().beeHouse.func_176223_P();
    }
    
    @Override
    public ItemStack getCartItem() {
        return ModuleApiculture.getItems().minecartBeehouse.getBeeHouseMinecart();
    }
    
    @Override
    public Iterable<IBeeModifier> getBeeModifiers() {
        return Collections.singleton(EntityMinecartBeehouse.beeModifier);
    }
    
    @Override
    public Iterable<IBeeListener> getBeeListeners() {
        return Collections.singleton(EntityMinecartBeehouse.beeListener);
    }
    
    @Override
    public IBeeHousingInventory getBeeInventory() {
        return this.beeInventory;
    }
    
    @Override
    protected IInventoryAdapter getInternalInventory() {
        return this.beeInventory;
    }
    
    @SideOnly(Side.CLIENT)
    public GuiContainer getGui(final EntityPlayer player, final int data) {
        final ContainerMinecartBeehouse container = new ContainerMinecartBeehouse(player.field_71071_by, this, false);
        return new GuiBeeHousing<Object>(this, container, GuiBeeHousing.Icon.BEE_HOUSE);
    }
    
    public Container getContainer(final EntityPlayer player, final int data) {
        return new ContainerMinecartBeehouse(player.field_71071_by, this, false);
    }
    
    static {
        beeModifier = new BeehouseBeeModifier();
        beeListener = new DefaultBeeListener();
    }
}
