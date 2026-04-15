// 
// Decompiled by Procyon v0.6.0
// 

package com.buuz135.industrial.proxy.block.upgrade;

import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import javax.annotation.Nonnull;
import java.util.Collections;
import java.util.Set;
import com.buuz135.industrial.gui.component.TexturedStateButtonGuiComponent;
import com.buuz135.industrial.gui.component.StateButtonInfo;
import net.minecraft.util.ResourceLocation;
import com.buuz135.industrial.proxy.block.filter.IFilter;
import com.buuz135.industrial.gui.component.FilterGuiComponent;
import com.buuz135.industrial.api.conveyor.gui.IGuiComponent;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagCompound;
import java.util.Iterator;
import java.util.List;
import net.minecraft.entity.Entity;
import net.minecraft.util.EnumFacing;
import com.buuz135.industrial.api.conveyor.ConveyorUpgradeFactory;
import com.buuz135.industrial.api.conveyor.IConveyorContainer;
import com.buuz135.industrial.proxy.block.filter.ItemStackFilter;
import com.buuz135.industrial.proxy.block.Cuboid;
import com.buuz135.industrial.api.conveyor.ConveyorUpgrade;

public class ConveyorDetectorUpgrade extends ConveyorUpgrade
{
    public static Cuboid BB;
    private ItemStackFilter filter;
    private boolean hasEntity;
    private boolean whitelist;
    private boolean inverted;
    
    public ConveyorDetectorUpgrade(final IConveyorContainer container, final ConveyorUpgradeFactory factory, final EnumFacing side) {
        super(container, factory, side);
        this.filter = new ItemStackFilter(20, 20, 5, 3);
        this.whitelist = false;
        this.hasEntity = false;
        this.inverted = false;
    }
    
    @Override
    public void update() {
        if (this.getWorld().field_72995_K) {
            return;
        }
        final boolean previous = this.hasEntity;
        this.hasEntity = false;
        final List<Entity> entities = this.getWorld().func_72872_a((Class)Entity.class, this.getBoundingBox().aabb().func_186670_a(this.getPos()).func_186662_g(0.01));
        this.hasEntity = (!entities.isEmpty() && this.whitelist == this.someoneMatchesFilter(entities));
        if (this.inverted) {
            this.hasEntity = !this.hasEntity;
        }
        if (previous != this.hasEntity) {
            this.getWorld().func_175685_c(this.getPos(), this.getWorld().func_180495_p(this.getPos()).func_177230_c(), true);
        }
    }
    
    private boolean someoneMatchesFilter(final List<Entity> entities) {
        for (final Entity entity : entities) {
            if (this.filter.matches(entity)) {
                return true;
            }
        }
        return false;
    }
    
    @Override
    public NBTTagCompound serializeNBT() {
        final NBTTagCompound compound = (super.serializeNBT() == null) ? new NBTTagCompound() : super.serializeNBT();
        compound.func_74782_a("Filter", (NBTBase)this.filter.serializeNBT());
        compound.func_74757_a("Whitelist", this.whitelist);
        compound.func_74757_a("Inverted", this.inverted);
        return compound;
    }
    
    @Override
    public void deserializeNBT(final NBTTagCompound nbt) {
        super.deserializeNBT(nbt);
        if (nbt.func_74764_b("Filter")) {
            this.filter.deserializeNBT(nbt.func_74775_l("Filter"));
        }
        this.whitelist = nbt.func_74767_n("Whitelist");
        this.inverted = nbt.func_74767_n("Inverted");
    }
    
    @Override
    public int getRedstoneOutput() {
        return this.hasEntity ? 15 : 0;
    }
    
    @Override
    public Cuboid getBoundingBox() {
        return ConveyorDetectorUpgrade.BB;
    }
    
    @Override
    public boolean hasGui() {
        return true;
    }
    
    @Override
    public void handleButtonInteraction(final int buttonId, final NBTTagCompound compound) {
        super.handleButtonInteraction(buttonId, compound);
        if (buttonId >= 0 && buttonId < this.filter.getFilter().length) {
            this.filter.setFilter(buttonId, new ItemStack(compound));
            this.getContainer().requestSync();
        }
        if (buttonId == 16) {
            this.whitelist = !this.whitelist;
            this.getContainer().requestSync();
        }
        if (buttonId == 17) {
            this.inverted = !this.inverted;
            this.getContainer().requestSync();
        }
    }
    
    @Override
    public void addComponentsToGui(final List<IGuiComponent> componentList) {
        super.addComponentsToGui(componentList);
        componentList.add(new FilterGuiComponent(this.filter.getLocX(), this.filter.getLocY(), this.filter.getSizeX(), this.filter.getSizeY()) {
            @Override
            public IFilter getFilter() {
                return ConveyorDetectorUpgrade.this.filter;
            }
        });
        final ResourceLocation res = new ResourceLocation("industrialforegoing", "textures/gui/machines.png");
        componentList.add(new TexturedStateButtonGuiComponent(16, 133, 20, 18, 18, new StateButtonInfo[] { new StateButtonInfo(0, res, 1, 214, new String[] { "whitelist" }), new StateButtonInfo(1, res, 20, 214, new String[] { "blacklist" }) }) {
            @Override
            public int getState() {
                return ConveyorDetectorUpgrade.this.whitelist ? 0 : 1;
            }
        });
        componentList.add(new TexturedStateButtonGuiComponent(17, 133, 55, 18, 18, new StateButtonInfo[] { new StateButtonInfo(0, res, 96, 214, new String[] { "redstone_normal" }), new StateButtonInfo(1, res, 77, 214, new String[] { "redstone_inverted" }) }) {
            @Override
            public int getState() {
                return ConveyorDetectorUpgrade.this.inverted ? 1 : 0;
            }
        });
    }
    
    static {
        ConveyorDetectorUpgrade.BB = new Cuboid(0.1875, 0.0625, 0.1875, 0.8125, 0.075, 0.8125, EnumFacing.DOWN.func_176745_a(), false);
    }
    
    public static class Factory extends ConveyorUpgradeFactory
    {
        public Factory() {
            this.setRegistryName("detection");
        }
        
        @Override
        public ConveyorUpgrade create(final IConveyorContainer container, final EnumFacing face) {
            return new ConveyorDetectorUpgrade(container, this, face);
        }
        
        @Override
        public Set<ResourceLocation> getTextures() {
            return Collections.singleton(new ResourceLocation("industrialforegoing", "blocks/conveyor_detection_upgrade"));
        }
        
        @Nonnull
        @Override
        public Set<EnumFacing> getValidFacings() {
            return (Set<EnumFacing>)Factory.DOWN;
        }
        
        @Override
        public EnumFacing getSideForPlacement(final World world, final BlockPos pos, final EntityPlayer player) {
            return EnumFacing.DOWN;
        }
        
        @Nonnull
        @Override
        public ResourceLocation getModel(final EnumFacing upgradeSide, final EnumFacing conveyorFacing) {
            return new ResourceLocation("industrialforegoing", "block/conveyor_upgrade_detection");
        }
        
        @Nonnull
        @Override
        public ResourceLocation getItemModel() {
            return new ResourceLocation("industrialforegoing", "conveyor_detection_upgrade");
        }
    }
}
