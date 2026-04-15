// 
// Decompiled by Procyon v0.6.0
// 

package forestry.apiculture;

import forestry.api.genetics.IFlowerProvider;
import forestry.api.apiculture.FlowerManager;
import forestry.api.core.IBlockPosPredicate;
import net.minecraft.util.math.Vec3i;
import net.minecraft.network.PacketBuffer;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagCompound;
import java.util.Collections;
import forestry.api.apiculture.IBeeGenome;
import java.util.Iterator;
import net.minecraft.world.World;
import forestry.api.apiculture.IBeeHousing;
import forestry.api.apiculture.IBee;
import net.minecraft.block.state.IBlockState;
import java.util.List;
import net.minecraft.util.math.BlockPos;
import java.util.ArrayList;
import javax.annotation.Nullable;
import forestry.core.utils.TickHelper;
import forestry.api.core.INbtReadable;
import forestry.api.core.INbtWritable;

public class HasFlowersCache implements INbtWritable, INbtReadable
{
    private static final String NBT_KEY = "hasFlowerCache";
    private static final String NBT_KEY_FLOWERS = "flowers";
    private int flowerCheckInterval;
    private final TickHelper tickHelper;
    @Nullable
    private FlowerData flowerData;
    private final ArrayList<BlockPos> flowerCoords;
    private final List<IBlockState> flowers;
    private boolean needsSync;
    
    public HasFlowersCache() {
        this.tickHelper = new TickHelper();
        this.flowerCoords = new ArrayList<BlockPos>();
        this.flowers = new ArrayList<IBlockState>();
        this.needsSync = false;
        this.flowerCheckInterval = 200;
    }
    
    public HasFlowersCache(final int checkInterval) {
        this.tickHelper = new TickHelper();
        this.flowerCoords = new ArrayList<BlockPos>();
        this.flowers = new ArrayList<IBlockState>();
        this.needsSync = false;
        this.flowerCheckInterval = checkInterval;
    }
    
    public void update(final IBee queen, final IBeeHousing beeHousing) {
        if (this.flowerData == null) {
            this.flowerData = new FlowerData(queen, beeHousing);
            this.flowerCoords.clear();
            this.flowers.clear();
        }
        final World world = beeHousing.getWorldObj();
        this.tickHelper.onTick();
        if (!this.flowerCoords.isEmpty() && this.tickHelper.updateOnInterval(this.flowerCheckInterval)) {
            final Iterator<BlockPos> iterator = this.flowerCoords.iterator();
            while (iterator.hasNext()) {
                final BlockPos flowerPos = iterator.next();
                if (!this.flowerData.flowerPredicate.test(world, flowerPos) && world.func_175667_e(flowerPos)) {
                    iterator.remove();
                    this.flowers.clear();
                    this.needsSync = true;
                }
            }
        }
        final int flowerCount = this.flowerCoords.size();
        final int ticksPerCheck = 1 + flowerCount * flowerCount;
        if (this.tickHelper.updateOnInterval(ticksPerCheck)) {
            if (this.flowerData.areaIterator.hasNext()) {
                final BlockPos.MutableBlockPos blockPos = this.flowerData.areaIterator.next();
                if (this.flowerData.flowerPredicate.test(world, (BlockPos)blockPos)) {
                    this.addFlowerPos(blockPos.func_185334_h());
                }
            }
            else {
                this.flowerData.resetIterator(queen, beeHousing);
            }
        }
    }
    
    public boolean hasFlowers() {
        return !this.flowerCoords.isEmpty();
    }
    
    public boolean needsSync() {
        final boolean returnVal = this.needsSync;
        this.needsSync = false;
        return returnVal;
    }
    
    public void onNewQueen(final IBee queen, final IBeeHousing housing) {
        if (this.flowerData != null) {
            final IBeeGenome genome = queen.getGenome();
            final String flowerType = genome.getFlowerProvider().getFlowerType();
            if (!this.flowerData.flowerType.equals(flowerType) || !this.flowerData.territory.equals((Object)genome.getTerritory())) {
                this.flowerData = new FlowerData(queen, housing);
                this.flowerCoords.clear();
                this.flowers.clear();
            }
        }
    }
    
    public List<BlockPos> getFlowerCoords() {
        return Collections.unmodifiableList((List<? extends BlockPos>)this.flowerCoords);
    }
    
    public List<IBlockState> getFlowers(final World world) {
        if (this.flowers.isEmpty() && !this.flowerCoords.isEmpty()) {
            this.flowers.clear();
            for (final BlockPos flowerCoord : this.flowerCoords) {
                final IBlockState blockState = world.func_180495_p(flowerCoord);
                this.flowers.add(blockState);
            }
        }
        return Collections.unmodifiableList((List<? extends IBlockState>)this.flowers);
    }
    
    public void addFlowerPos(final BlockPos blockPos) {
        this.flowerCoords.add(blockPos);
        this.flowers.clear();
        this.needsSync = true;
    }
    
    public void forceLookForFlowers(final IBee queen, final IBeeHousing housing) {
        if (this.flowerData != null) {
            this.flowerCoords.clear();
            this.flowers.clear();
            this.flowerData.resetIterator(queen, housing);
            final World world = housing.getWorldObj();
            while (this.flowerData.areaIterator.hasNext()) {
                final BlockPos.MutableBlockPos blockPos = this.flowerData.areaIterator.next();
                if (this.flowerData.flowerPredicate.test(world, (BlockPos)blockPos)) {
                    this.addFlowerPos(blockPos.func_185334_h());
                }
            }
        }
    }
    
    @Override
    public void readFromNBT(final NBTTagCompound nbttagcompound) {
        if (!nbttagcompound.func_74764_b("hasFlowerCache")) {
            return;
        }
        final NBTTagCompound hasFlowerCacheNBT = nbttagcompound.func_74775_l("hasFlowerCache");
        this.flowerCoords.clear();
        if (hasFlowerCacheNBT.func_74764_b("flowers")) {
            final int[] flowersList = hasFlowerCacheNBT.func_74759_k("flowers");
            if (flowersList.length % 3 == 0) {
                final int flowerCount = flowersList.length / 3;
                this.flowerCoords.ensureCapacity(flowerCount);
                for (int i = 0; i < flowerCount; ++i) {
                    final int index = i * 3;
                    final BlockPos flowerPos = new BlockPos(flowersList[index], flowersList[index + 1], flowersList[index + 2]);
                    this.flowerCoords.add(flowerPos);
                }
                this.needsSync = true;
            }
        }
        this.flowers.clear();
    }
    
    @Override
    public NBTTagCompound writeToNBT(final NBTTagCompound nbttagcompound) {
        final NBTTagCompound hasFlowerCacheNBT = new NBTTagCompound();
        if (!this.flowerCoords.isEmpty()) {
            final int[] flowersList = new int[this.flowerCoords.size() * 3];
            int i = 0;
            for (final BlockPos flowerPos : this.flowerCoords) {
                flowersList[i] = flowerPos.func_177958_n();
                flowersList[i + 1] = flowerPos.func_177956_o();
                flowersList[i + 2] = flowerPos.func_177952_p();
                i += 3;
            }
            hasFlowerCacheNBT.func_74783_a("flowers", flowersList);
        }
        nbttagcompound.func_74782_a("hasFlowerCache", (NBTBase)hasFlowerCacheNBT);
        return nbttagcompound;
    }
    
    public void writeData(final PacketBuffer data) {
        final int size = this.flowerCoords.size();
        data.func_150787_b(size);
        if (size > 0) {
            for (final BlockPos pos : this.flowerCoords) {
                data.func_150787_b(pos.func_177958_n());
                data.func_150787_b(pos.func_177956_o());
                data.func_150787_b(pos.func_177952_p());
            }
        }
    }
    
    public void readData(final PacketBuffer data) {
        this.flowerCoords.clear();
        this.flowers.clear();
        for (int size = data.func_150792_a(); size > 0; --size) {
            final BlockPos pos = new BlockPos(data.func_150792_a(), data.func_150792_a(), data.func_150792_a());
            this.flowerCoords.add(pos);
        }
    }
    
    private static class FlowerData
    {
        public final String flowerType;
        public final Vec3i territory;
        public final IBlockPosPredicate flowerPredicate;
        public Iterator<BlockPos.MutableBlockPos> areaIterator;
        
        public FlowerData(final IBee queen, final IBeeHousing beeHousing) {
            final IFlowerProvider flowerProvider = queen.getGenome().getFlowerProvider();
            this.flowerType = flowerProvider.getFlowerType();
            this.territory = queen.getGenome().getTerritory();
            this.flowerPredicate = FlowerManager.flowerRegistry.createAcceptedFlowerPredicate(this.flowerType);
            this.areaIterator = FlowerManager.flowerRegistry.getAreaIterator(beeHousing, queen);
        }
        
        public void resetIterator(final IBee queen, final IBeeHousing beeHousing) {
            this.areaIterator = FlowerManager.flowerRegistry.getAreaIterator(beeHousing, queen);
        }
    }
}
