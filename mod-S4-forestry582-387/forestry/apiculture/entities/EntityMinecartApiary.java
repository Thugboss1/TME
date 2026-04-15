// 
// Decompiled by Procyon v0.6.0
// 

package forestry.apiculture.entities;

import forestry.apiculture.ApiaryBeeModifier;
import net.minecraft.inventory.Container;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import forestry.apiculture.gui.IGuiBeeHousingDelegate;
import forestry.apiculture.gui.GuiBeeHousing;
import forestry.apiculture.gui.ContainerMinecartBeehouse;
import net.minecraft.client.gui.inventory.GuiContainer;
import net.minecraft.entity.player.EntityPlayer;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import forestry.api.apiculture.IHiveFrame;
import net.minecraft.util.Tuple;
import java.util.ArrayList;
import java.util.Collection;
import net.minecraft.item.ItemStack;
import forestry.apiculture.ModuleApiculture;
import net.minecraft.block.state.IBlockState;
import forestry.api.apiculture.IBeeHousingInventory;
import forestry.apiculture.inventory.IApiaryInventory;
import forestry.core.inventory.IInventoryAdapter;
import forestry.apiculture.ApiaryBeeListener;
import net.minecraft.world.World;
import forestry.apiculture.inventory.InventoryApiary;
import forestry.api.apiculture.IBeeListener;
import forestry.api.apiculture.IBeeModifier;
import forestry.apiculture.IApiary;

public class EntityMinecartApiary extends EntityMinecartBeeHousingBase implements IApiary
{
    private static final IBeeModifier beeModifier;
    private final IBeeListener beeListener;
    private final InventoryApiary inventory;
    
    public EntityMinecartApiary(final World world) {
        super(world);
        this.beeListener = new ApiaryBeeListener(this);
        this.inventory = new InventoryApiary();
    }
    
    public EntityMinecartApiary(final World world, final double posX, final double posY, final double posZ) {
        super(world, posX, posY, posZ);
        this.beeListener = new ApiaryBeeListener(this);
        this.inventory = new InventoryApiary();
    }
    
    @Override
    public String getHintKey() {
        return "apiary";
    }
    
    @Override
    protected IInventoryAdapter getInternalInventory() {
        return this.inventory;
    }
    
    @Override
    public IApiaryInventory getApiaryInventory() {
        return this.inventory;
    }
    
    @Override
    public IBeeHousingInventory getBeeInventory() {
        return this.inventory;
    }
    
    @Override
    public IBlockState func_174897_t() {
        return ModuleApiculture.getBlocks().apiary.func_176223_P();
    }
    
    @Override
    public ItemStack getCartItem() {
        return ModuleApiculture.getItems().minecartBeehouse.getApiaryMinecart();
    }
    
    @Override
    public Collection<IBeeModifier> getBeeModifiers() {
        final List<IBeeModifier> beeModifiers = new ArrayList<IBeeModifier>();
        beeModifiers.add(EntityMinecartApiary.beeModifier);
        for (final Tuple<IHiveFrame, ItemStack> frame : this.inventory.getFrames()) {
            final IHiveFrame hiveFrame = (IHiveFrame)frame.func_76341_a();
            final ItemStack stack = (ItemStack)frame.func_76340_b();
            final IBeeModifier beeModifier = hiveFrame.getBeeModifier(stack);
            beeModifiers.add(beeModifier);
        }
        return beeModifiers;
    }
    
    @Override
    public Iterable<IBeeListener> getBeeListeners() {
        return Collections.singleton(this.beeListener);
    }
    
    @SideOnly(Side.CLIENT)
    public GuiContainer getGui(final EntityPlayer player, final int data) {
        final ContainerMinecartBeehouse container = new ContainerMinecartBeehouse(player.field_71071_by, this, true);
        return new GuiBeeHousing<Object>(this, container, GuiBeeHousing.Icon.APIARY);
    }
    
    public Container getContainer(final EntityPlayer player, final int data) {
        return new ContainerMinecartBeehouse(player.field_71071_by, this, true);
    }
    
    static {
        beeModifier = new ApiaryBeeModifier();
    }
}
