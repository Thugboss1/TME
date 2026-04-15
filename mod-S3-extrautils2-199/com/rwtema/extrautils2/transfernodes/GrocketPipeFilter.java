// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.transfernodes;

import com.rwtema.extrautils2.gui.backend.WidgetClickMCButtonChoices;
import com.rwtema.extrautils2.gui.backend.IWidget;
import net.minecraft.tileentity.TileEntity;
import com.rwtema.extrautils2.gui.backend.DynamicContainerTile;
import com.google.common.collect.Lists;
import com.rwtema.extrautils2.compatibility.StackHelper;
import net.minecraft.item.ItemStack;
import java.util.List;
import com.rwtema.extrautils2.gui.backend.DynamicContainer;
import net.minecraft.world.World;
import net.minecraft.entity.player.EntityPlayer;
import com.rwtema.extrautils2.utils.datastructures.NBTSerializable;
import com.rwtema.extrautils2.itemhandler.SingleStackHandlerFilter;
import com.rwtema.extrautils2.gui.backend.IDynamicHandler;

public class GrocketPipeFilter extends Grocket implements IDynamicHandler
{
    public SingleStackHandlerFilter.EitherFilter filter;
    public NBTSerializable.NBTEnum<Priority> priority;
    
    public GrocketPipeFilter() {
        this.filter = this.registerNBT("filter", new SingleStackHandlerFilter.EitherFilter());
        this.priority = this.registerNBT("priority", new NBTSerializable.NBTEnum<Priority>(Priority.HIGH));
    }
    
    @Override
    public DynamicContainer getDynamicContainer(final int ID, final EntityPlayer player, final World world, final int x, final int y, final int z) {
        return new TransferPipeContainer(player);
    }
    
    @Override
    public List<ItemStack> getDrops() {
        if (StackHelper.isNonNull(this.filter.getStack())) {
            final List<ItemStack> drops = Lists.newArrayList((Iterable)super.getDrops());
            drops.add(this.filter.getStack());
            return drops;
        }
        return super.getDrops();
    }
    
    @Override
    public GrocketType getType() {
        return GrocketType.FILTER_PIPE;
    }
    
    @Override
    public float getPower() {
        return 0.0f;
    }
    
    @Override
    public boolean shouldBlock(final IBuffer buffer) {
        return !this.filter.matches(buffer);
    }
    
    @Override
    public boolean blockPipeConnection() {
        return false;
    }
    
    @Override
    public boolean blockTileConnection() {
        return true;
    }
    
    @Override
    public Priority getPriority() {
        return this.priority.value;
    }
    
    enum Priority
    {
        HIGH, 
        NORMAL, 
        LOW;
    }
    
    public class TransferPipeContainer extends DynamicContainerTile
    {
        public TransferPipeContainer(final EntityPlayer player) {
            super(GrocketPipeFilter.this.holder);
            this.addTitle("Transfer Filter");
            this.crop();
            this.addWidget(GrocketPipeFilter.this.filter.newSlot(4, this.height + 4));
            this.addWidget(new WidgetClickMCButtonChoices<Priority>(26, this.height + 4) {
                @Override
                protected void onSelectedServer(final Priority marker) {
                    GrocketPipeFilter.this.priority.value = marker;
                    GrocketPipeFilter.this.markDirty();
                }
                
                @Override
                public Priority getSelectedValue() {
                    return GrocketPipeFilter.this.priority.value;
                }
            }.addChoice(Priority.HIGH, "High Priority", null).addChoice(Priority.NORMAL, "Neutral Priority", null).addChoice(Priority.LOW, "Low Priority", null));
            this.cropAndAddPlayerSlots(player.field_71071_by);
            this.validate();
        }
    }
}
