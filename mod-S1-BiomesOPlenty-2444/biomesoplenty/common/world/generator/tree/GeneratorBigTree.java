// 
// Decompiled by Procyon v0.6.0
// 

package biomesoplenty.common.world.generator.tree;

import net.minecraft.util.math.Vec3i;
import biomesoplenty.api.generation.BOPGeneratorBase;
import biomesoplenty.api.block.BlockQueries;
import biomesoplenty.api.generation.IGenerator;
import org.apache.commons.lang3.tuple.Pair;
import biomesoplenty.api.config.IConfigObj;
import net.minecraftforge.common.IPlantable;
import net.minecraft.world.IBlockAccess;
import net.minecraft.init.Blocks;
import net.minecraft.block.BlockSapling;
import net.minecraft.util.EnumFacing;
import java.util.Iterator;
import net.minecraft.block.BlockLog;
import net.minecraft.util.math.MathHelper;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.BlockLeaves;
import com.google.common.collect.Lists;
import biomesoplenty.common.util.biome.GeneratorUtils;
import net.minecraft.block.state.IBlockState;
import biomesoplenty.api.block.IBlockPosQuery;
import java.util.List;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import java.util.Random;

public class GeneratorBigTree extends GeneratorTreeBase
{
    private Random random;
    private World world;
    private BlockPos origin;
    private int height;
    private int trunkHeight;
    private double trunkHeightScale;
    private double branchSlope;
    private double widthScale;
    private int trunkWidth;
    private boolean updateNeighbours;
    private int foliageHeight;
    private double foliageDensity;
    private List<FoliageCoords> foliageCoords;
    
    public GeneratorBigTree(final float amountPerChunk, final IBlockPosQuery placeOn, final IBlockPosQuery replace, final IBlockState log, final IBlockState leaves, final IBlockState vine, final IBlockState hanging, final IBlockState trunkFruit, final IBlockState altLeaves, final int minHeight, final int maxHeight, final int trunkWidth, final int foliageHeight, final double foliageDensity, final boolean updateNeighbours, final GeneratorUtils.ScatterYMethod scatterYMethod) {
        super(amountPerChunk, placeOn, replace, log, leaves, vine, hanging, trunkFruit, altLeaves, minHeight, maxHeight, scatterYMethod);
        this.trunkHeightScale = 0.618;
        this.branchSlope = 0.381;
        this.widthScale = 1.0;
        this.trunkWidth = 1;
        this.foliageHeight = foliageHeight;
        this.foliageDensity = foliageDensity;
        this.trunkWidth = trunkWidth;
        this.updateNeighbours = updateNeighbours;
    }
    
    protected void prepare() {
        this.trunkHeight = (int)(this.height * this.trunkHeightScale);
        if (this.trunkHeight >= this.height) {
            this.trunkHeight = this.height - 1;
        }
        int clustersPerY = (int)(1.382 + Math.pow(this.foliageDensity * this.height / 13.0, 2.0));
        if (clustersPerY < 1) {
            clustersPerY = 1;
        }
        final int trunkTop = this.origin.func_177956_o() + this.trunkHeight;
        int relativeY = this.height - this.foliageHeight;
        (this.foliageCoords = Lists.newArrayList()).add(new FoliageCoords(this.origin.func_177981_b(relativeY), trunkTop));
        while (relativeY >= 0) {
            final float treeShape = this.treeShape(relativeY);
            if (treeShape >= 0.0f) {
                for (int i = 0; i < clustersPerY; ++i) {
                    final double radius = this.widthScale * treeShape * (this.random.nextFloat() + 0.328);
                    final double angle = this.random.nextFloat() * 2.0f * 3.141592653589793;
                    final double x = radius * Math.sin(angle) + 0.5;
                    final double z = radius * Math.cos(angle) + 0.5;
                    final BlockPos checkStart = this.origin.func_177963_a(x, (double)(relativeY - 1), z);
                    final BlockPos checkEnd = checkStart.func_177981_b(this.foliageHeight);
                    if (this.checkLine(checkStart, checkEnd) == -1) {
                        final int dx = this.origin.func_177958_n() - checkStart.func_177958_n();
                        final int dz = this.origin.func_177952_p() - checkStart.func_177952_p();
                        final double height = checkStart.func_177956_o() - Math.sqrt(dx * dx + dz * dz) * this.branchSlope;
                        final int branchTop = (height > trunkTop) ? trunkTop : ((int)height);
                        final BlockPos checkBranchBase = new BlockPos(this.origin.func_177958_n(), branchTop, this.origin.func_177952_p());
                        if (this.checkLine(checkBranchBase, checkStart) == -1) {
                            this.foliageCoords.add(new FoliageCoords(checkStart, checkBranchBase.func_177956_o()));
                        }
                    }
                }
            }
            --relativeY;
        }
    }
    
    private void crossection(final BlockPos pos, final float radius) {
        for (int r = (int)(radius + 0.618), dx = -r; dx <= r; ++dx) {
            for (int dz = -r; dz <= r; ++dz) {
                if (Math.pow(Math.abs(dx) + 0.5, 2.0) + Math.pow(Math.abs(dz) + 0.5, 2.0) <= radius * radius) {
                    final BlockPos checkedPos = pos.func_177982_a(dx, 0, dz);
                    if (this.replace.matches(this.world, checkedPos)) {
                        if (this.altLeaves != null) {
                            final int rand = new Random().nextInt(4);
                            if (rand == 0) {
                                this.func_175903_a(this.world, checkedPos, this.altLeaves.func_177226_a((IProperty)BlockLeaves.field_176236_b, (Comparable)false));
                            }
                            else {
                                this.func_175903_a(this.world, checkedPos, this.leaves.func_177226_a((IProperty)BlockLeaves.field_176236_b, (Comparable)false));
                            }
                        }
                        else {
                            this.func_175903_a(this.world, checkedPos, this.leaves.func_177226_a((IProperty)BlockLeaves.field_176236_b, (Comparable)false));
                        }
                    }
                }
            }
        }
    }
    
    protected float treeShape(final int y) {
        if (y < this.height * 0.3f) {
            return -1.0f;
        }
        final float radius = this.height / 2.0f;
        final float adjacent = radius - y;
        float distance = MathHelper.func_76129_c(radius * radius - adjacent * adjacent);
        if (adjacent == 0.0f) {
            distance = radius;
        }
        else if (Math.abs(adjacent) >= radius) {
            return 0.0f;
        }
        return distance * 0.5f;
    }
    
    protected float foliageShape(final int y) {
        if (y < 0 || y >= this.foliageHeight) {
            return -1.0f;
        }
        if (y == 0 || y == this.foliageHeight - 1) {
            return 2.0f;
        }
        return 3.0f;
    }
    
    private void foliageCluster(final BlockPos blockPos) {
        for (int y = 0; y < this.foliageHeight; ++y) {
            this.crossection(blockPos.func_177981_b(y), this.foliageShape(y));
        }
    }
    
    private void limb(final BlockPos startPos, final BlockPos endPos, final IBlockState state) {
        final BlockPos delta = endPos.func_177982_a(-startPos.func_177958_n(), -startPos.func_177956_o(), -startPos.func_177952_p());
        final int steps = this.getSteps(delta);
        final float dx = delta.func_177958_n() / (float)steps;
        final float dy = delta.func_177956_o() / (float)steps;
        final float dz = delta.func_177952_p() / (float)steps;
        for (int i = 0; i <= steps; ++i) {
            final BlockPos blockPos = startPos.func_177963_a((double)(0.5f + i * dx), (double)(0.5f + i * dy), (double)(0.5f + i * dz));
            final BlockLog.EnumAxis logAxis = this.getLogAxis(startPos, blockPos);
            this.func_175903_a(this.world, blockPos, state.func_177226_a((IProperty)BlockLog.field_176299_a, (Comparable)logAxis));
        }
    }
    
    private int getSteps(final BlockPos pos) {
        final int absX = MathHelper.func_76130_a(pos.func_177958_n());
        final int absY = MathHelper.func_76130_a(pos.func_177956_o());
        final int absZ = MathHelper.func_76130_a(pos.func_177952_p());
        if (absZ > absX && absZ > absY) {
            return absZ;
        }
        if (absY > absX) {
            return absY;
        }
        return absX;
    }
    
    private int getGreatestDistance(final BlockPos posIn) {
        final int i = MathHelper.func_76130_a(posIn.func_177958_n());
        final int j = MathHelper.func_76130_a(posIn.func_177956_o());
        final int k = MathHelper.func_76130_a(posIn.func_177952_p());
        return (k > i && k > j) ? k : ((j > i) ? j : i);
    }
    
    private BlockLog.EnumAxis getLogAxis(final BlockPos startPos, final BlockPos endPos) {
        BlockLog.EnumAxis axis = BlockLog.EnumAxis.Y;
        final int xDiff = Math.abs(endPos.func_177958_n() - startPos.func_177958_n());
        final int zDiff = Math.abs(endPos.func_177952_p() - startPos.func_177952_p());
        final int maxDiff = Math.max(xDiff, zDiff);
        if (maxDiff > 0) {
            if (xDiff == maxDiff) {
                axis = BlockLog.EnumAxis.X;
            }
            else if (zDiff == maxDiff) {
                axis = BlockLog.EnumAxis.Z;
            }
        }
        return axis;
    }
    
    private void makeFoliage() {
        for (final FoliageCoords foliageCoord : this.foliageCoords) {
            this.foliageCluster(foliageCoord);
        }
    }
    
    protected boolean trimBranches(final int localY) {
        return localY >= this.height * 0.2;
    }
    
    private void makeTrunk() {
        final BlockPos start = this.origin;
        final BlockPos end = this.origin.func_177981_b(this.trunkHeight);
        final IBlockState materialState = this.log;
        this.limb(start, end, materialState);
        if (this.trunkWidth == 2) {
            this.limb(start.func_177974_f(), end.func_177974_f(), materialState);
            this.limb(start.func_177974_f().func_177968_d(), end.func_177974_f().func_177968_d(), materialState);
            this.limb(start.func_177968_d(), end.func_177968_d(), materialState);
        }
    }
    
    private void makeBranches() {
        for (final FoliageCoords endCoord : this.foliageCoords) {
            final int branchBase = endCoord.getBranchBase();
            final BlockPos baseCoord = new BlockPos(this.origin.func_177958_n(), branchBase, this.origin.func_177952_p());
            if (this.trimBranches(branchBase - this.origin.func_177956_o())) {
                this.limb(baseCoord, endCoord, this.log);
            }
        }
    }
    
    private int checkLine(final BlockPos startPos, final BlockPos endPos) {
        final BlockPos delta = endPos.func_177982_a(-startPos.func_177958_n(), -startPos.func_177956_o(), -startPos.func_177952_p());
        final int steps = this.getGreatestDistance(delta);
        final float dx = delta.func_177958_n() / (float)steps;
        final float dy = delta.func_177956_o() / (float)steps;
        final float dz = delta.func_177952_p() / (float)steps;
        if (steps == 0) {
            return -1;
        }
        for (int i = 0; i <= steps; ++i) {
            final BlockPos deltaPos = startPos.func_177963_a((double)(0.5f + i * dx), (double)(0.5f + i * dy), (double)(0.5f + i * dz));
            if (!this.replace.matches(this.world, deltaPos)) {
                return i;
            }
        }
        return -1;
    }
    
    public boolean func_180709_b(final World world, final Random rand, final BlockPos pos) {
        this.world = world;
        this.origin = pos;
        this.random = new Random(rand.nextLong());
        this.height = this.random.nextInt(this.maxHeight - this.minHeight) + this.minHeight;
        if (!this.checkLocation()) {
            this.world = null;
            return false;
        }
        try {
            this.prepare();
            this.makeFoliage();
            this.makeTrunk();
            this.makeBranches();
        }
        catch (final RuntimeException ex) {}
        this.world = null;
        return true;
    }
    
    private boolean checkLocation() {
        final BlockPos down = this.origin.func_177977_b();
        final IBlockState state = this.world.func_180495_p(down);
        final boolean isSoil = state.func_177230_c().canSustainPlant(state, (IBlockAccess)this.world, down, EnumFacing.UP, (IPlantable)Blocks.field_150345_g);
        if (!isSoil && !this.placeOn.matches(this.world, down)) {
            return false;
        }
        int allowedHeight = this.checkLine(this.origin, this.origin.func_177981_b(this.height - 1));
        if (this.trunkWidth == 2) {
            allowedHeight = Math.min(this.checkLine(this.origin.func_177974_f(), this.origin.func_177974_f().func_177981_b(this.height - 1)), allowedHeight);
            allowedHeight = Math.min(this.checkLine(this.origin.func_177974_f().func_177968_d(), this.origin.func_177974_f().func_177968_d().func_177981_b(this.height - 1)), allowedHeight);
            allowedHeight = Math.min(this.checkLine(this.origin.func_177968_d(), this.origin.func_177968_d().func_177981_b(this.height - 1)), allowedHeight);
        }
        if (allowedHeight == -1) {
            return true;
        }
        if (allowedHeight < this.minHeight) {
            return false;
        }
        this.height = allowedHeight;
        return true;
    }
    
    public void func_175903_a(final World world, final BlockPos pos, final IBlockState state) {
        if (this.updateNeighbours) {
            world.func_180501_a(pos, state, 3);
        }
        else {
            world.func_180501_a(pos, state, 2);
        }
    }
    
    public void configure(final IConfigObj conf) {
        this.amountPerChunk = conf.getFloat("amountPerChunk", this.amountPerChunk);
        this.updateNeighbours = conf.getBool("updateNeighbours", this.updateNeighbours);
        final int minHeight = conf.getInt("minHeight", this.minHeight);
        final int maxHeight = conf.getInt("maxHeight", this.maxHeight);
        final Pair<Integer, Integer> heights = GeneratorUtils.validateMinMaxHeight(minHeight, maxHeight);
        this.minHeight = (int)heights.getLeft();
        this.maxHeight = (int)heights.getRight();
        this.placeOn = conf.getBlockPosQuery("placeOn", this.placeOn);
        this.log = conf.getBlockState("logState", this.log);
        this.leaves = conf.getBlockState("leavesState", this.leaves);
        this.foliageHeight = conf.getInt("foliageHeight", this.foliageHeight);
        this.foliageDensity = conf.getFloat("foliageDensity", (float)this.foliageDensity);
    }
    
    public static class Builder extends InnerBuilder<Builder, GeneratorBigTree> implements IGenerator.IGeneratorBuilder<GeneratorBigTree>
    {
        private int trunkWidth;
        private int foliageHeight;
        private double foliageDensity;
        
        public Builder() {
            this.amountPerChunk = 1.0f;
            this.placeOn = BlockQueries.fertile;
            this.replace = BlockQueries.airOrLeaves;
            this.log = Blocks.field_150364_r.func_176223_P();
            this.leaves = Blocks.field_150362_t.func_176223_P().func_177226_a((IProperty)BlockLeaves.field_176236_b, (Comparable)false);
            this.vine = null;
            this.hanging = null;
            this.trunkFruit = null;
            this.altLeaves = null;
            this.minHeight = 5;
            this.maxHeight = 17;
            this.trunkWidth = 1;
            this.foliageHeight = 4;
            this.foliageDensity = 1.0;
            this.scatterYMethod = GeneratorUtils.ScatterYMethod.AT_SURFACE;
        }
        
        public Builder trunkWidth(final int a) {
            this.trunkWidth = a;
            return ((BOPGeneratorBase.InnerBuilder<Builder, G>)this).self();
        }
        
        public Builder foliageHeight(final int a) {
            this.foliageHeight = a;
            return ((BOPGeneratorBase.InnerBuilder<Builder, G>)this).self();
        }
        
        public Builder foliageDensity(final double a) {
            this.foliageDensity = a;
            return ((BOPGeneratorBase.InnerBuilder<Builder, G>)this).self();
        }
        
        @Override
        public GeneratorBigTree create() {
            return new GeneratorBigTree(this.amountPerChunk, this.placeOn, this.replace, this.log, this.leaves, this.vine, this.hanging, this.trunkFruit, this.altLeaves, this.minHeight, this.maxHeight, this.trunkWidth, this.foliageHeight, this.foliageDensity, false, this.scatterYMethod);
        }
    }
    
    private static class FoliageCoords extends BlockPos
    {
        private final int branchBase;
        
        public FoliageCoords(final BlockPos pos, final int branchBase) {
            super(pos.func_177958_n(), pos.func_177956_o(), pos.func_177952_p());
            this.branchBase = branchBase;
        }
        
        public int getBranchBase() {
            return this.branchBase;
        }
    }
}
