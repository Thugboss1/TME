// 
// Decompiled by Procyon v0.6.0
// 

package com.buuz135.industrial.api.conveyor;

import net.minecraft.nbt.NBTBase;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import com.buuz135.industrial.api.conveyor.gui.IGuiComponent;
import java.util.List;
import net.minecraft.entity.Entity;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import java.util.Collections;
import net.minecraft.item.Item;
import net.minecraftforge.registries.IForgeRegistryEntry;
import com.buuz135.industrial.registry.IFRegistries;
import com.buuz135.industrial.proxy.ItemRegistry;
import net.minecraft.item.ItemStack;
import java.util.Collection;
import net.minecraft.util.EnumHand;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.EnumFacing;
import com.buuz135.industrial.proxy.block.Cuboid;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraftforge.common.util.INBTSerializable;

public abstract class ConveyorUpgrade implements INBTSerializable<NBTTagCompound>
{
    public static Cuboid EMPTY_BB;
    private IConveyorContainer container;
    private ConveyorUpgradeFactory factory;
    private EnumFacing side;
    
    public ConveyorUpgrade(final IConveyorContainer container, final ConveyorUpgradeFactory factory, final EnumFacing side) {
        this.container = container;
        this.factory = factory;
        this.side = side;
    }
    
    public NBTTagCompound serializeNBT() {
        return null;
    }
    
    public void deserializeNBT(final NBTTagCompound nbt) {
    }
    
    public boolean onUpgradeActivated(final EntityPlayer player, final EnumHand hand) {
        return false;
    }
    
    public Collection<ItemStack> getDrops() {
        return Collections.singleton(new ItemStack((Item)ItemRegistry.conveyorUpgradeItem, 1, IFRegistries.CONVEYOR_UPGRADE_REGISTRY.getID((IForgeRegistryEntry)this.getFactory()) - 1));
    }
    
    public IConveyorContainer getContainer() {
        return this.container;
    }
    
    public World getWorld() {
        return this.getContainer().getConveyorWorld();
    }
    
    public BlockPos getPos() {
        return this.getContainer().getConveyorPosition();
    }
    
    public ConveyorUpgradeFactory getFactory() {
        return this.factory;
    }
    
    public EnumFacing getSide() {
        return this.side;
    }
    
    public void update() {
    }
    
    public void handleEntity(final Entity entity) {
    }
    
    public void onUpgradeRemoved() {
    }
    
    public int getRedstoneOutput() {
        return 0;
    }
    
    public Cuboid getBoundingBox() {
        return ConveyorUpgrade.EMPTY_BB;
    }
    
    public boolean hasGui() {
        return false;
    }
    
    public void handleButtonInteraction(final int buttonId, final NBTTagCompound compound) {
    }
    
    @SideOnly(Side.CLIENT)
    public void addComponentsToGui(final List<IGuiComponent> componentList) {
    }
    
    static {
        ConveyorUpgrade.EMPTY_BB = new Cuboid(0.0, 0.0, 0.0, 0.0, 0.0, 0.0);
    }
}
