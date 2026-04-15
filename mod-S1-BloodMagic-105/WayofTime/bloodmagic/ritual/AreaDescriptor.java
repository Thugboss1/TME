// 
// Decompiled by Procyon v0.6.0
// 

package WayofTime.bloodmagic.ritual;

import net.minecraft.world.gen.structure.template.Template;
import net.minecraft.util.math.Vec3i;
import java.util.Collections;
import net.minecraft.world.gen.structure.template.PlacementSettings;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.math.AxisAlignedBB;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.util.math.BlockPos;
import java.util.Iterator;

public abstract class AreaDescriptor implements Iterator<BlockPos>
{
    public List<BlockPos> getContainedPositions(final BlockPos pos) {
        return new ArrayList<BlockPos>();
    }
    
    public AxisAlignedBB getAABB(final BlockPos pos) {
        return null;
    }
    
    public abstract void resetCache();
    
    public abstract boolean isWithinArea(final BlockPos p0);
    
    public abstract void resetIterator();
    
    public void readFromNBT(final NBTTagCompound tag) {
    }
    
    public void writeToNBT(final NBTTagCompound tag) {
    }
    
    public abstract AreaDescriptor copy();
    
    public abstract int getVolumeForOffsets(final BlockPos p0, final BlockPos p1);
    
    public abstract boolean isWithinRange(final BlockPos p0, final BlockPos p1, final int p2, final int p3);
    
    public abstract int getVolume();
    
    public abstract int getHeight();
    
    public abstract boolean isWithinRange(final int p0, final int p1);
    
    public abstract void modifyAreaByBlockPositions(final BlockPos p0, final BlockPos p1);
    
    public abstract boolean intersects(final AreaDescriptor p0);
    
    public abstract AreaDescriptor offset(final BlockPos p0);
    
    public abstract AreaDescriptor rotateDescriptor(final PlacementSettings p0);
    
    public static class Rectangle extends AreaDescriptor
    {
        protected BlockPos minimumOffset;
        protected BlockPos maximumOffset;
        private BlockPos currentPosition;
        private ArrayList<BlockPos> blockPosCache;
        private BlockPos cachedPosition;
        private boolean cache;
        
        public Rectangle(final BlockPos minimumOffset, final BlockPos maximumOffset) {
            this.cache = true;
            this.setOffsets(minimumOffset, maximumOffset);
        }
        
        public Rectangle(final BlockPos minimumOffset, final int sizeX, final int sizeY, final int sizeZ) {
            this(minimumOffset, minimumOffset.func_177982_a(sizeX, sizeY, sizeZ));
        }
        
        public Rectangle(final BlockPos minimumOffset, final int size) {
            this(minimumOffset, size, size, size);
        }
        
        public Rectangle(final Rectangle rectangle) {
            this(rectangle.minimumOffset, rectangle.maximumOffset);
        }
        
        @Override
        public Rectangle copy() {
            return new Rectangle(this);
        }
        
        @Override
        public List<BlockPos> getContainedPositions(final BlockPos pos) {
            if (!this.cache || !pos.equals((Object)this.cachedPosition) || this.blockPosCache.isEmpty()) {
                final ArrayList<BlockPos> posList = new ArrayList<BlockPos>();
                for (int j = this.minimumOffset.func_177956_o(); j < this.maximumOffset.func_177956_o(); ++j) {
                    for (int i = this.minimumOffset.func_177958_n(); i < this.maximumOffset.func_177958_n(); ++i) {
                        for (int k = this.minimumOffset.func_177952_p(); k < this.maximumOffset.func_177952_p(); ++k) {
                            posList.add(pos.func_177982_a(i, j, k));
                        }
                    }
                }
                this.blockPosCache = posList;
                this.cachedPosition = pos;
            }
            return Collections.unmodifiableList((List<? extends BlockPos>)this.blockPosCache);
        }
        
        @Override
        public AxisAlignedBB getAABB(final BlockPos pos) {
            final AxisAlignedBB tempAABB = new AxisAlignedBB(this.minimumOffset, this.maximumOffset);
            return tempAABB.func_72317_d((double)pos.func_177958_n(), (double)pos.func_177956_o(), (double)pos.func_177952_p());
        }
        
        @Override
        public int getHeight() {
            return this.maximumOffset.func_177956_o() - this.minimumOffset.func_177956_o();
        }
        
        public BlockPos getMinimumOffset() {
            return this.minimumOffset;
        }
        
        public BlockPos getMaximumOffset() {
            return this.maximumOffset;
        }
        
        public void setOffsets(final BlockPos offset1, final BlockPos offset2) {
            this.minimumOffset = new BlockPos(Math.min(offset1.func_177958_n(), offset2.func_177958_n()), Math.min(offset1.func_177956_o(), offset2.func_177956_o()), Math.min(offset1.func_177952_p(), offset2.func_177952_p()));
            this.maximumOffset = new BlockPos(Math.max(offset1.func_177958_n(), offset2.func_177958_n()), Math.max(offset1.func_177956_o(), offset2.func_177956_o()), Math.max(offset1.func_177952_p(), offset2.func_177952_p()));
            this.blockPosCache = new ArrayList<BlockPos>();
        }
        
        @Override
        public void resetCache() {
            this.blockPosCache = new ArrayList<BlockPos>();
        }
        
        @Override
        public boolean isWithinArea(final BlockPos pos) {
            final int x = pos.func_177958_n();
            final int y = pos.func_177956_o();
            final int z = pos.func_177952_p();
            return x >= this.minimumOffset.func_177958_n() && x < this.maximumOffset.func_177958_n() && y >= this.minimumOffset.func_177956_o() && y < this.maximumOffset.func_177956_o() && z >= this.minimumOffset.func_177952_p() && z < this.maximumOffset.func_177952_p();
        }
        
        @Override
        public boolean hasNext() {
            return this.currentPosition == null || this.currentPosition.func_177958_n() + 1 != this.maximumOffset.func_177958_n() || this.currentPosition.func_177956_o() + 1 != this.maximumOffset.func_177956_o() || this.currentPosition.func_177952_p() + 1 != this.maximumOffset.func_177952_p();
        }
        
        @Override
        public BlockPos next() {
            if (this.currentPosition != null) {
                final int nextX = (this.currentPosition.func_177958_n() + 1 >= this.maximumOffset.func_177958_n()) ? this.minimumOffset.func_177958_n() : (this.currentPosition.func_177958_n() + 1);
                final int nextZ = (nextX != this.minimumOffset.func_177958_n()) ? this.currentPosition.func_177952_p() : ((this.currentPosition.func_177952_p() + 1 >= this.maximumOffset.func_177952_p()) ? this.minimumOffset.func_177952_p() : (this.currentPosition.func_177952_p() + 1));
                final int nextY = (nextZ != this.minimumOffset.func_177952_p() || nextX != this.minimumOffset.func_177958_n()) ? this.currentPosition.func_177956_o() : (this.currentPosition.func_177956_o() + 1);
                this.currentPosition = new BlockPos(nextX, nextY, nextZ);
            }
            else {
                this.currentPosition = this.minimumOffset;
            }
            return this.currentPosition;
        }
        
        @Override
        public void remove() {
        }
        
        @Override
        public void resetIterator() {
            this.currentPosition = null;
        }
        
        @Override
        public void modifyAreaByBlockPositions(final BlockPos pos1, final BlockPos pos2) {
            this.setOffsets(pos1, pos2);
            this.maximumOffset = this.maximumOffset.func_177982_a(1, 1, 1);
            this.resetIterator();
            this.resetCache();
        }
        
        @Override
        public void readFromNBT(final NBTTagCompound tag) {
            this.minimumOffset = new BlockPos(tag.func_74762_e("xCoordmin"), tag.func_74762_e("yCoordmin"), tag.func_74762_e("zCoordmin"));
            this.maximumOffset = new BlockPos(tag.func_74762_e("xCoordmax"), tag.func_74762_e("yCoordmax"), tag.func_74762_e("zCoordmax"));
        }
        
        @Override
        public void writeToNBT(final NBTTagCompound tag) {
            tag.func_74768_a("xCoordmin", this.minimumOffset.func_177958_n());
            tag.func_74768_a("yCoordmin", this.minimumOffset.func_177956_o());
            tag.func_74768_a("zCoordmin", this.minimumOffset.func_177952_p());
            tag.func_74768_a("xCoordmax", this.maximumOffset.func_177958_n());
            tag.func_74768_a("yCoordmax", this.maximumOffset.func_177956_o());
            tag.func_74768_a("zCoordmax", this.maximumOffset.func_177952_p());
        }
        
        @Override
        public int getVolumeForOffsets(final BlockPos offset1, final BlockPos offset2) {
            final BlockPos minPos = new BlockPos(Math.min(offset1.func_177958_n(), offset2.func_177958_n()), Math.min(offset1.func_177956_o(), offset2.func_177956_o()), Math.min(offset1.func_177952_p(), offset2.func_177952_p()));
            BlockPos maxPos = new BlockPos(Math.max(offset1.func_177958_n(), offset2.func_177958_n()), Math.max(offset1.func_177956_o(), offset2.func_177956_o()), Math.max(offset1.func_177952_p(), offset2.func_177952_p()));
            maxPos = maxPos.func_177982_a(1, 1, 1);
            return (maxPos.func_177958_n() - minPos.func_177958_n()) * (maxPos.func_177956_o() - minPos.func_177956_o()) * (maxPos.func_177952_p() - minPos.func_177952_p());
        }
        
        @Override
        public boolean isWithinRange(final BlockPos offset1, final BlockPos offset2, final int verticalLimit, final int horizontalLimit) {
            final BlockPos minPos = new BlockPos(Math.min(offset1.func_177958_n(), offset2.func_177958_n()), Math.min(offset1.func_177956_o(), offset2.func_177956_o()), Math.min(offset1.func_177952_p(), offset2.func_177952_p()));
            final BlockPos maxPos = new BlockPos(Math.max(offset1.func_177958_n(), offset2.func_177958_n()), Math.max(offset1.func_177956_o(), offset2.func_177956_o()), Math.max(offset1.func_177952_p(), offset2.func_177952_p()));
            return minPos.func_177956_o() >= -verticalLimit && maxPos.func_177956_o() <= verticalLimit && minPos.func_177958_n() >= -horizontalLimit && maxPos.func_177958_n() <= horizontalLimit && minPos.func_177952_p() >= -horizontalLimit && maxPos.func_177952_p() <= horizontalLimit;
        }
        
        @Override
        public int getVolume() {
            return (this.maximumOffset.func_177958_n() - this.minimumOffset.func_177958_n()) * (this.maximumOffset.func_177956_o() - this.minimumOffset.func_177956_o()) * (this.maximumOffset.func_177952_p() - this.minimumOffset.func_177952_p());
        }
        
        @Override
        public boolean isWithinRange(final int verticalLimit, final int horizontalLimit) {
            return this.minimumOffset.func_177956_o() >= -verticalLimit && this.maximumOffset.func_177956_o() <= verticalLimit + 1 && this.minimumOffset.func_177958_n() >= -horizontalLimit && this.maximumOffset.func_177958_n() <= horizontalLimit + 1 && this.minimumOffset.func_177952_p() >= -horizontalLimit && this.maximumOffset.func_177952_p() <= horizontalLimit + 1;
        }
        
        @Override
        public boolean intersects(final AreaDescriptor descriptor) {
            if (descriptor instanceof Rectangle) {
                final Rectangle rectangle = (Rectangle)descriptor;
                return this.minimumOffset.func_177958_n() < rectangle.maximumOffset.func_177958_n() && this.minimumOffset.func_177956_o() < rectangle.maximumOffset.func_177956_o() && this.minimumOffset.func_177952_p() < rectangle.maximumOffset.func_177952_p() && rectangle.minimumOffset.func_177958_n() < this.maximumOffset.func_177958_n() && rectangle.minimumOffset.func_177956_o() < this.maximumOffset.func_177956_o() && rectangle.minimumOffset.func_177952_p() < this.maximumOffset.func_177952_p();
            }
            return false;
        }
        
        @Override
        public AreaDescriptor offset(final BlockPos offset) {
            return new Rectangle(this.minimumOffset.func_177971_a((Vec3i)offset), this.maximumOffset.func_177971_a((Vec3i)offset));
        }
        
        @Override
        public AreaDescriptor rotateDescriptor(final PlacementSettings settings) {
            final BlockPos rotatePos1 = Template.func_186266_a(settings, this.minimumOffset);
            final BlockPos rotatePos2 = Template.func_186266_a(settings, this.maximumOffset.func_177982_a(-1, -1, -1));
            final Rectangle rectangle = new Rectangle(this.minimumOffset, 1);
            rectangle.modifyAreaByBlockPositions(rotatePos1, rotatePos2);
            return rectangle;
        }
    }
    
    public static class HemiSphere extends AreaDescriptor
    {
        private BlockPos minimumOffset;
        private int radius;
        private ArrayList<BlockPos> blockPosCache;
        private BlockPos cachedPosition;
        private boolean cache;
        
        public HemiSphere(final BlockPos minimumOffset, final int radius) {
            this.cache = true;
            this.setRadius(minimumOffset, radius);
        }
        
        public HemiSphere(final HemiSphere hemiSphere) {
            this(hemiSphere.minimumOffset, hemiSphere.radius);
        }
        
        @Override
        public HemiSphere copy() {
            return new HemiSphere(this);
        }
        
        public void setRadius(final BlockPos minimumOffset, final int radius) {
            this.minimumOffset = new BlockPos(Math.min(minimumOffset.func_177958_n(), minimumOffset.func_177958_n()), Math.min(minimumOffset.func_177956_o(), minimumOffset.func_177956_o()), Math.min(minimumOffset.func_177952_p(), minimumOffset.func_177952_p()));
            this.radius = radius;
            this.blockPosCache = new ArrayList<BlockPos>();
        }
        
        @Override
        public int getHeight() {
            return this.radius * 2;
        }
        
        @Override
        public List<BlockPos> getContainedPositions(final BlockPos pos) {
            if (!this.cache || !pos.equals((Object)this.cachedPosition) || this.blockPosCache.isEmpty()) {
                final ArrayList<BlockPos> posList = new ArrayList<BlockPos>();
                int i = -this.radius;
                int j = this.minimumOffset.func_177956_o();
                int k = -this.radius;
                while (i <= this.radius) {
                    while (j <= this.radius) {
                        while (k <= this.radius) {
                            if (i * i + j * j + k * k >= (this.radius + 0.5f) * (this.radius + 0.5f)) {
                                ++k;
                            }
                            else {
                                posList.add(pos.func_177982_a(i, j, k));
                                ++k;
                            }
                        }
                        k = -this.radius;
                        ++j;
                    }
                    j = this.minimumOffset.func_177956_o();
                    ++i;
                }
                this.blockPosCache = posList;
                this.cachedPosition = pos;
            }
            return Collections.unmodifiableList((List<? extends BlockPos>)this.blockPosCache);
        }
        
        @Override
        public AxisAlignedBB getAABB(final BlockPos pos) {
            return null;
        }
        
        @Override
        public void resetCache() {
            this.blockPosCache = new ArrayList<BlockPos>();
        }
        
        @Override
        public boolean isWithinArea(final BlockPos pos) {
            return this.blockPosCache.contains(pos);
        }
        
        @Override
        public boolean hasNext() {
            return false;
        }
        
        @Override
        public BlockPos next() {
            return null;
        }
        
        @Override
        public void remove() {
        }
        
        @Override
        public void resetIterator() {
        }
        
        @Override
        public void modifyAreaByBlockPositions(final BlockPos pos1, final BlockPos pos2) {
        }
        
        @Override
        public int getVolumeForOffsets(final BlockPos pos1, final BlockPos pos2) {
            return 0;
        }
        
        @Override
        public boolean isWithinRange(final BlockPos offset1, final BlockPos offset2, final int verticalLimit, final int horizontalLimit) {
            return false;
        }
        
        @Override
        public int getVolume() {
            return 0;
        }
        
        @Override
        public boolean isWithinRange(final int verticalLimit, final int horizontalLimit) {
            return false;
        }
        
        @Override
        public boolean intersects(final AreaDescriptor descriptor) {
            return false;
        }
        
        @Override
        public AreaDescriptor offset(final BlockPos offset) {
            return new HemiSphere(this.minimumOffset.func_177971_a((Vec3i)offset), this.radius);
        }
        
        @Override
        public AreaDescriptor rotateDescriptor(final PlacementSettings settings) {
            return this;
        }
    }
    
    public static class Cross extends AreaDescriptor
    {
        private ArrayList<BlockPos> blockPosCache;
        private BlockPos cachedPosition;
        private BlockPos centerPos;
        private int size;
        private boolean cache;
        
        public Cross(final BlockPos center, final int size) {
            this.cache = true;
            this.centerPos = center;
            this.size = size;
            this.blockPosCache = new ArrayList<BlockPos>();
        }
        
        public Cross(final Cross cross) {
            this(cross.centerPos, cross.size);
        }
        
        @Override
        public Cross copy() {
            return new Cross(this);
        }
        
        @Override
        public int getHeight() {
            return this.size * 2 + 1;
        }
        
        @Override
        public List<BlockPos> getContainedPositions(final BlockPos pos) {
            if (!this.cache || !pos.equals((Object)this.cachedPosition) || this.blockPosCache.isEmpty()) {
                this.resetCache();
                this.blockPosCache.add(this.centerPos.func_177971_a((Vec3i)pos));
                for (int i = 1; i <= this.size; ++i) {
                    this.blockPosCache.add(this.centerPos.func_177971_a((Vec3i)pos).func_177982_a(i, 0, 0));
                    this.blockPosCache.add(this.centerPos.func_177971_a((Vec3i)pos).func_177982_a(0, 0, i));
                    this.blockPosCache.add(this.centerPos.func_177971_a((Vec3i)pos).func_177982_a(-i, 0, 0));
                    this.blockPosCache.add(this.centerPos.func_177971_a((Vec3i)pos).func_177982_a(0, 0, -i));
                }
            }
            this.cachedPosition = pos;
            return Collections.unmodifiableList((List<? extends BlockPos>)this.blockPosCache);
        }
        
        @Override
        public void resetCache() {
            this.blockPosCache = new ArrayList<BlockPos>();
        }
        
        @Override
        public boolean isWithinArea(final BlockPos pos) {
            return this.blockPosCache.contains(pos);
        }
        
        @Override
        public boolean hasNext() {
            return false;
        }
        
        @Override
        public BlockPos next() {
            return null;
        }
        
        @Override
        public void remove() {
        }
        
        @Override
        public void resetIterator() {
        }
        
        @Override
        public void modifyAreaByBlockPositions(final BlockPos pos1, final BlockPos pos2) {
        }
        
        @Override
        public int getVolumeForOffsets(final BlockPos pos1, final BlockPos pos2) {
            return 0;
        }
        
        @Override
        public boolean isWithinRange(final BlockPos offset1, final BlockPos offset2, final int verticalLimit, final int horizontalLimit) {
            return false;
        }
        
        @Override
        public int getVolume() {
            return 0;
        }
        
        @Override
        public boolean isWithinRange(final int verticalLimit, final int horizontalLimit) {
            return false;
        }
        
        @Override
        public boolean intersects(final AreaDescriptor descriptor) {
            return false;
        }
        
        @Override
        public AreaDescriptor offset(final BlockPos offset) {
            return new Cross(this.centerPos.func_177971_a((Vec3i)offset), this.size);
        }
        
        @Override
        public AreaDescriptor rotateDescriptor(final PlacementSettings settings) {
            return this;
        }
    }
}
