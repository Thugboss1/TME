// 
// Decompiled by Procyon v0.6.0
// 

package cofh.thermaldynamics.multiblock;

import cofh.thermaldynamics.duct.Attachment;
import cofh.thermaldynamics.duct.attachments.relay.Relay;
import java.util.ArrayList;
import cofh.core.util.helpers.ChatHelper;
import net.minecraft.util.text.TextComponentTranslation;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.text.ITextComponent;
import java.util.List;
import java.util.Iterator;
import net.minecraft.util.EnumFacing;
import cofh.thermaldynamics.util.TickHandler;
import net.minecraft.world.World;
import cofh.thermaldynamics.util.WorldGridList;

public abstract class MultiBlockGrid<T extends IGridTile>
{
    public NoComodSet<T> nodeSet;
    public NoComodSet<T> idleSet;
    public WorldGridList worldGrid;
    
    public MultiBlockGrid(final WorldGridList worldGrid) {
        this.nodeSet = new NoComodSet<T>();
        this.idleSet = new NoComodSet<T>();
        this.worldGrid = worldGrid;
        worldGrid.newGrids.add(this);
    }
    
    public MultiBlockGrid(final World worldObj) {
        this(TickHandler.getTickHandler(worldObj));
    }
    
    public void addBlock(final T aBlock) {
        if (aBlock.isNode()) {
            this.addNode(aBlock);
        }
        else {
            this.addIdle(aBlock);
        }
    }
    
    public void addIdle(final T aMultiBlock) {
        this.idleSet.add(aMultiBlock);
        if (this.nodeSet.contains(aMultiBlock)) {
            this.nodeSet.remove(aMultiBlock);
            this.onMajorGridChange();
        }
        else {
            boolean flag = false;
            for (byte s = 0; s < EnumFacing.field_82609_l.length; ++s) {
                if (aMultiBlock.isSideConnected(s)) {
                    if (flag) {
                        this.onMajorGridChange();
                        break;
                    }
                    flag = true;
                }
            }
        }
        this.balanceGrid();
    }
    
    public void addNode(final T aMultiBlock) {
        this.nodeSet.add(aMultiBlock);
        if (this.idleSet.contains(aMultiBlock)) {
            this.idleSet.remove(aMultiBlock);
        }
        this.onMajorGridChange();
        this.balanceGrid();
    }
    
    public void destroy() {
        this.nodeSet.clear();
        this.idleSet.clear();
        this.worldGrid.oldGrids.add(this);
    }
    
    public void destroyAndRecreate() {
        this.worldGrid.gridsToRecreate.add(this);
    }
    
    public void destroyNode(final IGridTile node) {
        node.setGrid(null);
    }
    
    public void mergeGrids(final MultiBlockGrid<T> otherGrid) {
        if (!otherGrid.nodeSet.isEmpty()) {
            for (final T aBlock : otherGrid.nodeSet) {
                aBlock.setGrid(this);
                this.addBlock(aBlock);
            }
            this.onMajorGridChange();
        }
        if (!otherGrid.idleSet.isEmpty()) {
            for (final T aBlock : otherGrid.idleSet) {
                aBlock.setGrid(this);
                this.addBlock(aBlock);
            }
            this.onMajorGridChange();
        }
        this.onMinorGridChange();
        otherGrid.destroy();
    }
    
    public boolean canGridsMerge(final MultiBlockGrid grid) {
        return grid.getClass() == this.getClass();
    }
    
    public void resetMultiBlocks() {
        for (final IGridTile aBlock : this.nodeSet) {
            aBlock.setValidForForming();
        }
        for (final IGridTile aBlock : this.idleSet) {
            aBlock.setValidForForming();
        }
    }
    
    public void tickGrid() {
    }
    
    public void balanceGrid() {
    }
    
    public void removeBlock(final T oldBlock) {
        this.destroyNode(oldBlock);
        if (oldBlock.isNode()) {
            this.nodeSet.remove(oldBlock);
            this.onMajorGridChange();
        }
        else {
            this.idleSet.remove(oldBlock);
        }
        if (this.nodeSet.isEmpty() && this.idleSet.isEmpty()) {
            this.worldGrid.oldGrids.add(this);
            return;
        }
        byte s = 0;
        for (byte i = 0; i < 6; ++i) {
            if (oldBlock.isSideConnected(i)) {
                ++s;
            }
        }
        if (s <= 1) {
            this.balanceGrid();
            this.onMinorGridChange();
            return;
        }
        this.onMajorGridChange();
        this.worldGrid.gridsToRecreate.add(this);
    }
    
    public void onMajorGridChange() {
    }
    
    public void onMinorGridChange() {
    }
    
    public int size() {
        return this.nodeSet.size() + this.idleSet.size();
    }
    
    public void doTickProcessing(final long deadline) {
    }
    
    public boolean isTickProcessing() {
        return false;
    }
    
    public boolean isFirstMultiblock(final T block) {
        return this.nodeSet.isEmpty() ? (!this.idleSet.isEmpty() && this.idleSet.iterator().next() == block) : (this.nodeSet.iterator().next() == block);
    }
    
    public abstract boolean canAddBlock(final IGridTile p0);
    
    public void addInfo(final List<ITextComponent> info, final EntityPlayer player, final boolean debug) {
        if (debug) {
            this.addInfo(info, "Type", this.getClass().getSimpleName());
            this.addInfo(info, "size", this.size());
        }
    }
    
    protected final void addInfo(final List<ITextComponent> info, final String type, final Object value) {
        info.add(new TextComponentTranslation("info.thermaldynamics.info." + type, new Object[0]).func_150258_a(": ").func_150257_a(ChatHelper.getChatComponent(value)));
    }
    
    public static class RedstoneControl
    {
        public int[] nextRedstoneLevel;
        public ArrayList<Relay> relaysIn;
        public ArrayList<Attachment> relaysOut;
        public int[] redstoneLevels;
        
        public RedstoneControl() {
            this.nextRedstoneLevel = new int[] { -128, -128, -128, -128, -128, -128, -128, -128, -128, -128, -128, -128, -128, -128, -128, -128 };
            this.redstoneLevels = new int[] { 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0 };
        }
        
        public void updateLevels() {
            for (int i = 0; i < 16; ++i) {
                if (this.nextRedstoneLevel[i] != -128) {
                    this.redstoneLevels[i] = this.nextRedstoneLevel[i];
                    this.nextRedstoneLevel[i] = -128;
                }
            }
        }
        
        public void setNextLevels(final int power) {
            for (int i = 0; i < 16; ++i) {
                this.nextRedstoneLevel[i] = power;
            }
        }
        
        public boolean shouldEmitLight() {
            for (int i = 0; i < 16; ++i) {
                if (this.redstoneLevels[i] > 0) {
                    return true;
                }
            }
            return false;
        }
    }
}
