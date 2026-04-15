// 
// Decompiled by Procyon v0.6.0
// 

package forestry.apiculture.tiles;

import net.minecraft.inventory.Container;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import forestry.apiculture.gui.IGuiBeeHousingDelegate;
import forestry.apiculture.gui.GuiBeeHousing;
import forestry.apiculture.gui.ContainerBeeHousing;
import net.minecraft.client.gui.inventory.GuiContainer;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraftforge.fml.common.Optional;
import forestry.apiculture.trigger.ApicultureTriggers;
import net.minecraft.tileentity.TileEntity;
import javax.annotation.Nonnull;
import net.minecraft.util.EnumFacing;
import buildcraft.api.statements.ITriggerExternal;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import net.minecraft.item.ItemStack;
import forestry.api.apiculture.IHiveFrame;
import net.minecraft.util.Tuple;
import java.util.ArrayList;
import java.util.Collection;
import forestry.apiculture.inventory.IApiaryInventory;
import forestry.api.apiculture.IBeeHousingInventory;
import forestry.core.inventory.IInventoryAdapter;
import forestry.apiculture.ApiaryBeeListener;
import forestry.apiculture.ApiaryBeeModifier;
import forestry.apiculture.inventory.InventoryApiary;
import forestry.api.apiculture.IBeeListener;
import forestry.api.apiculture.IBeeModifier;
import forestry.apiculture.IApiary;

public class TileApiary extends TileBeeHousingBase implements IApiary
{
    private final IBeeModifier beeModifier;
    private final IBeeListener beeListener;
    private final InventoryApiary inventory;
    
    public TileApiary() {
        super("apiary");
        this.beeModifier = new ApiaryBeeModifier();
        this.beeListener = new ApiaryBeeListener(this);
        this.setInternalInventory(this.inventory = new InventoryApiary());
    }
    
    @Override
    public IBeeHousingInventory getBeeInventory() {
        return this.inventory;
    }
    
    @Override
    public IApiaryInventory getApiaryInventory() {
        return this.inventory;
    }
    
    @Override
    public Collection<IBeeModifier> getBeeModifiers() {
        final List<IBeeModifier> beeModifiers = new ArrayList<IBeeModifier>();
        beeModifiers.add(this.beeModifier);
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
    
    @Optional.Method(modid = "buildcraftlib")
    @Override
    public void addExternalTriggers(final Collection<ITriggerExternal> triggers, @Nonnull final EnumFacing side, final TileEntity tile) {
        super.addExternalTriggers(triggers, side, tile);
        triggers.add((ITriggerExternal)ApicultureTriggers.missingQueen);
        triggers.add((ITriggerExternal)ApicultureTriggers.missingDrone);
        triggers.add((ITriggerExternal)ApicultureTriggers.noFrames);
    }
    
    @SideOnly(Side.CLIENT)
    public GuiContainer getGui(final EntityPlayer player, final int data) {
        final ContainerBeeHousing container = new ContainerBeeHousing(player.field_71071_by, this, true);
        return new GuiBeeHousing<Object>(this, container, GuiBeeHousing.Icon.APIARY);
    }
    
    public Container getContainer(final EntityPlayer player, final int data) {
        return new ContainerBeeHousing(player.field_71071_by, this, true);
    }
}
