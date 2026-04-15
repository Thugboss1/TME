// 
// Decompiled by Procyon v0.6.0
// 

package cofh.thermaldynamics.duct.item;

import cofh.thermaldynamics.multiblock.IGridTile;
import java.util.Iterator;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.text.ITextComponent;
import java.util.List;
import net.minecraft.world.World;
import net.minecraft.util.math.BlockPos;
import java.util.HashMap;
import cofh.thermaldynamics.duct.Attachment;
import java.util.ArrayList;
import cofh.thermaldynamics.multiblock.MultiBlockGridWithRoutes;

public class GridItem extends MultiBlockGridWithRoutes<DuctUnitItem, GridItem>
{
    public int travelingItemsCount;
    public static ArrayList<Attachment> toTick;
    public HashMap<BlockPos, StackMap> travelingItems;
    public boolean shouldRepoll;
    public boolean repoll;
    
    public GridItem(final World world) {
        super(world);
        this.travelingItemsCount = 0;
        this.travelingItems = new HashMap<BlockPos, StackMap>();
        this.shouldRepoll = true;
        this.repoll = false;
    }
    
    @Override
    public void addInfo(final List<ITextComponent> info, final EntityPlayer player, final boolean debug) {
        super.addInfo(info, player, debug);
        this.addInfo(info, "items", this.travelingItemsCount);
    }
    
    @Override
    public void onMajorGridChange() {
        super.onMajorGridChange();
        this.shouldRepoll = true;
    }
    
    @Override
    public void onMinorGridChange() {
        super.onMinorGridChange();
        this.shouldRepoll = true;
    }
    
    @Override
    public void tickGrid() {
        super.tickGrid();
        this.repoll = this.shouldRepoll;
        if (this.shouldRepoll) {
            if (!this.travelingItems.isEmpty()) {
                this.travelingItems.clear();
            }
            this.travelingItemsCount = 0;
        }
        this.shouldRepoll = false;
        for (final IGridTile m : this.nodeSet) {
            if (!m.tickPass(0)) {
                break;
            }
        }
        if (this.repoll || this.travelingItemsCount > 0) {
            for (final IGridTile m : this.idleSet) {
                if (!m.tickPass(0)) {
                    break;
                }
            }
        }
        if (!GridItem.toTick.isEmpty()) {
            for (final Attachment attachment : GridItem.toTick) {
                attachment.tick(1);
            }
            for (final Attachment attachment : GridItem.toTick) {
                attachment.tick(2);
            }
            GridItem.toTick.clear();
        }
        super.tickGrid();
    }
    
    @Override
    public boolean canAddBlock(final IGridTile aBlock) {
        return aBlock instanceof DuctUnitItem;
    }
    
    public void poll(final TravelingItem item) {
        ++this.travelingItemsCount;
        if (item.myPath == null) {
            return;
        }
        final BlockPos dest = item.getDest();
        final StackMap list = this.travelingItems.computeIfAbsent(dest, k -> new StackMap());
        list.addItemEntry(item.getStackEntry(), item.stack.func_190916_E());
    }
    
    static {
        GridItem.toTick = new ArrayList<Attachment>();
    }
}
