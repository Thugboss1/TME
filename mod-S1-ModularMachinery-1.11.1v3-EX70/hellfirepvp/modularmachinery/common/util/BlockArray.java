// 
// Decompiled by Procyon v0.6.0
// 

package hellfirepvp.modularmachinery.common.util;

import com.google.common.collect.UnmodifiableIterator;
import hellfirepvp.modularmachinery.common.util.nbt.NBTMatchingHelper;
import net.minecraft.util.Rotation;
import java.util.ArrayList;
import net.minecraft.init.Blocks;
import net.minecraftforge.fml.common.registry.ForgeRegistries;
import com.google.gson.JsonParseException;
import net.minecraft.block.Block;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.Tuple;
import net.minecraft.item.Item;
import net.minecraft.init.Items;
import net.minecraft.block.material.Material;
import net.minecraft.block.BlockLiquid;
import net.minecraftforge.fluids.FluidUtil;
import net.minecraftforge.fluids.FluidStack;
import net.minecraftforge.fluids.BlockFluidBase;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.math.RayTraceResult;
import net.minecraft.client.Minecraft;
import hellfirepvp.modularmachinery.client.ClientScheduler;
import java.util.Collection;
import com.google.common.collect.Lists;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.block.state.IBlockState;
import net.minecraft.nbt.NBTBase;
import hellfirepvp.modularmachinery.common.util.nbt.NBTJsonSerializer;
import javax.annotation.Nullable;
import net.minecraft.world.World;
import java.util.LinkedList;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import java.util.Optional;
import net.minecraft.item.ItemStack;
import java.util.List;
import javax.annotation.Nonnull;
import java.util.Iterator;
import java.util.HashMap;
import net.minecraft.util.math.Vec3i;
import net.minecraft.util.math.BlockPos;
import java.util.Map;
import net.minecraft.util.ResourceLocation;

public class BlockArray
{
    private static final ResourceLocation ic2TileBlock;
    protected Map<BlockPos, BlockInformation> pattern;
    private Vec3i min;
    private Vec3i max;
    private Vec3i size;
    
    public BlockArray() {
        this.pattern = new HashMap<BlockPos, BlockInformation>();
        this.min = new Vec3i(0, 0, 0);
        this.max = new Vec3i(0, 0, 0);
        this.size = new Vec3i(0, 0, 0);
    }
    
    public BlockArray(final BlockArray other) {
        this.pattern = new HashMap<BlockPos, BlockInformation>();
        this.min = new Vec3i(0, 0, 0);
        this.max = new Vec3i(0, 0, 0);
        this.size = new Vec3i(0, 0, 0);
        this.pattern = new HashMap<BlockPos, BlockInformation>(other.pattern);
        this.min = new Vec3i(other.min.func_177958_n(), other.min.func_177956_o(), other.min.func_177952_p());
        this.max = new Vec3i(other.max.func_177958_n(), other.max.func_177956_o(), other.max.func_177952_p());
        this.size = new Vec3i(other.size.func_177958_n(), other.size.func_177956_o(), other.size.func_177952_p());
    }
    
    public BlockArray(final BlockArray other, final Vec3i offset) {
        this.pattern = new HashMap<BlockPos, BlockInformation>();
        this.min = new Vec3i(0, 0, 0);
        this.max = new Vec3i(0, 0, 0);
        this.size = new Vec3i(0, 0, 0);
        for (final Map.Entry<BlockPos, BlockInformation> otherEntry : other.pattern.entrySet()) {
            this.pattern.put(otherEntry.getKey().func_177971_a(offset), otherEntry.getValue());
        }
        this.min = new Vec3i(offset.func_177958_n() + other.min.func_177958_n(), offset.func_177956_o() + other.min.func_177956_o(), offset.func_177952_p() + other.min.func_177952_p());
        this.max = new Vec3i(offset.func_177958_n() + other.max.func_177958_n(), offset.func_177956_o() + other.max.func_177956_o(), offset.func_177952_p() + other.max.func_177952_p());
        this.size = new Vec3i(other.size.func_177958_n(), other.size.func_177956_o(), other.size.func_177952_p());
    }
    
    public void addBlock(final int x, final int y, final int z, @Nonnull final BlockInformation info) {
        this.addBlock(new BlockPos(x, y, z), info);
    }
    
    public void addBlock(final BlockPos offset, @Nonnull final BlockInformation info) {
        this.pattern.put(offset, info);
        this.updateSize(offset);
    }
    
    public boolean hasBlockAt(final BlockPos pos) {
        return this.pattern.containsKey(pos);
    }
    
    public boolean isEmpty() {
        return this.pattern.isEmpty();
    }
    
    public Vec3i getMax() {
        return this.max;
    }
    
    public Vec3i getMin() {
        return this.min;
    }
    
    public Vec3i getSize() {
        return this.size;
    }
    
    private void updateSize(final BlockPos addedPos) {
        if (addedPos.func_177958_n() < this.min.func_177958_n()) {
            this.min = new Vec3i(addedPos.func_177958_n(), this.min.func_177956_o(), this.min.func_177952_p());
        }
        if (addedPos.func_177958_n() > this.max.func_177958_n()) {
            this.max = new Vec3i(addedPos.func_177958_n(), this.max.func_177956_o(), this.max.func_177952_p());
        }
        if (addedPos.func_177956_o() < this.min.func_177956_o()) {
            this.min = new Vec3i(this.min.func_177958_n(), addedPos.func_177956_o(), this.min.func_177952_p());
        }
        if (addedPos.func_177956_o() > this.max.func_177956_o()) {
            this.max = new Vec3i(this.max.func_177958_n(), addedPos.func_177956_o(), this.max.func_177952_p());
        }
        if (addedPos.func_177952_p() < this.min.func_177952_p()) {
            this.min = new Vec3i(this.min.func_177958_n(), this.min.func_177956_o(), addedPos.func_177952_p());
        }
        if (addedPos.func_177952_p() > this.max.func_177952_p()) {
            this.max = new Vec3i(this.max.func_177958_n(), this.max.func_177956_o(), addedPos.func_177952_p());
        }
        this.size = new Vec3i(this.max.func_177958_n() - this.min.func_177958_n() + 1, this.max.func_177956_o() - this.min.func_177956_o() + 1, this.max.func_177952_p() - this.min.func_177952_p() + 1);
    }
    
    public Map<BlockPos, BlockInformation> getPattern() {
        return this.pattern;
    }
    
    public Map<BlockPos, BlockInformation> getPatternSlice(final int slice) {
        final Map<BlockPos, BlockInformation> copy = new HashMap<BlockPos, BlockInformation>();
        for (final BlockPos pos : this.pattern.keySet()) {
            if (pos.func_177956_o() == slice) {
                copy.put(pos, this.pattern.get(pos));
            }
        }
        return copy;
    }
    
    @SideOnly(Side.CLIENT)
    public List<ItemStack> getAsDescriptiveStacks() {
        return this.getAsDescriptiveStacks(Optional.empty());
    }
    
    @SideOnly(Side.CLIENT)
    public List<ItemStack> getAsDescriptiveStacks(final Optional<Long> snapSample) {
        final List<ItemStack> out = new LinkedList<ItemStack>();
        for (final Map.Entry<BlockPos, BlockInformation> infoEntry : this.pattern.entrySet()) {
            final BlockInformation bi = infoEntry.getValue();
            final ItemStack s = bi.getDescriptiveStack(snapSample);
            if (!s.func_190926_b()) {
                boolean found = false;
                for (final ItemStack stack : out) {
                    if (stack.func_77973_b().getRegistryName().equals((Object)s.func_77973_b().getRegistryName()) && stack.func_77952_i() == s.func_77952_i()) {
                        stack.func_190920_e(stack.func_190916_E() + 1);
                        found = true;
                        break;
                    }
                }
                if (found) {
                    continue;
                }
                out.add(s);
            }
        }
        return out;
    }
    
    public boolean matches(final World world, final BlockPos center, final boolean oldState, @Nullable final Map<BlockPos, List<BlockInformation>> modifierReplacementPattern) {
    Label_0016:
        for (final Map.Entry<BlockPos, BlockInformation> entry : this.pattern.entrySet()) {
            final BlockPos at = center.func_177971_a((Vec3i)entry.getKey());
            if (!entry.getValue().matches(world, at, oldState)) {
                if (modifierReplacementPattern != null && modifierReplacementPattern.containsKey(entry.getKey())) {
                    for (final BlockInformation info : modifierReplacementPattern.get(entry.getKey())) {
                        if (info.matches(world, at, oldState)) {
                            continue Label_0016;
                        }
                    }
                }
                return false;
            }
        }
        return true;
    }
    
    public BlockPos getRelativeMismatchPosition(final World world, final BlockPos center, @Nullable final Map<BlockPos, List<BlockInformation>> modifierReplacementPattern) {
        for (final Map.Entry<BlockPos, BlockInformation> entry : this.pattern.entrySet()) {
            final BlockPos at = center.func_177971_a((Vec3i)entry.getKey());
            if (!entry.getValue().matches(world, at, false)) {
                if (modifierReplacementPattern != null && modifierReplacementPattern.containsKey(entry.getKey())) {
                    for (final BlockInformation info : modifierReplacementPattern.get(entry.getKey())) {
                        if (info.matches(world, at, false)) {
                            continue;
                        }
                    }
                }
                return entry.getKey();
            }
        }
        return null;
    }
    
    public BlockArray rotateYCCW() {
        final BlockArray out = new BlockArray();
        for (final BlockPos pos : this.pattern.keySet()) {
            final BlockInformation info = this.pattern.get(pos);
            out.pattern.put(MiscUtils.rotateYCCW(pos), info.copyRotateYCCW());
        }
        return out;
    }
    
    public String serializeAsMachineJson() {
        final String newline = System.getProperty("line.separator");
        final String move = "    ";
        final StringBuilder sb = new StringBuilder();
        sb.append("{").append(newline);
        sb.append(move).append("\"parts\": [").append(newline);
        final Iterator<BlockPos> iterator = this.pattern.keySet().iterator();
        while (iterator.hasNext()) {
            final BlockPos pos = iterator.next();
            sb.append(move).append(move).append("{").append(newline);
            sb.append(move).append(move).append(move).append("\"x\": ").append(pos.func_177958_n()).append(",").append(newline);
            sb.append(move).append(move).append(move).append("\"y\": ").append(pos.func_177956_o()).append(",").append(newline);
            sb.append(move).append(move).append(move).append("\"z\": ").append(pos.func_177952_p()).append(",").append(newline);
            final BlockInformation bi = this.pattern.get(pos);
            if (bi.matchingTag != null) {
                final String strTag = NBTJsonSerializer.serializeNBT((NBTBase)bi.matchingTag);
                sb.append(move).append(move).append(move).append("\"nbt\": ").append(strTag).append(",").append(newline);
            }
            sb.append(move).append(move).append(move).append("\"elements\": [").append(newline);
            final Iterator<IBlockState> iterator2 = bi.samples.iterator();
            while (iterator2.hasNext()) {
                final IBlockState descriptor = iterator2.next();
                final int meta = descriptor.func_177230_c().func_176201_c(descriptor);
                final String str = descriptor.func_177230_c().getRegistryName().toString() + "@" + meta;
                sb.append(move).append(move).append(move).append(move).append("\"").append(str).append("\"");
                if (iterator2.hasNext()) {
                    sb.append(",");
                }
                sb.append(newline);
            }
            sb.append(move).append(move).append(move).append("]").append(newline);
            sb.append(move).append(move).append("}");
            if (iterator.hasNext()) {
                sb.append(",");
            }
            sb.append(newline);
        }
        sb.append(move).append("]");
        sb.append("}");
        return sb.toString();
    }
    
    static {
        ic2TileBlock = new ResourceLocation("ic2", "te");
    }
    
    public static class BlockInformation
    {
        public static final int CYCLE_TICK_SPEED = 30;
        public List<IBlockStateDescriptor> matchingStates;
        private List<IBlockState> samples;
        public NBTTagCompound matchingTag;
        
        public BlockInformation(final List<IBlockStateDescriptor> matching) {
            this.samples = Lists.newLinkedList();
            this.matchingTag = null;
            this.matchingStates = Lists.newLinkedList((Iterable)matching);
            for (final IBlockStateDescriptor desc : this.matchingStates) {
                this.samples.addAll(desc.applicable);
            }
        }
        
        public void setMatchingTag(@Nullable final NBTTagCompound matchingTag) {
            this.matchingTag = matchingTag;
        }
        
        public IBlockState getSampleState() {
            return this.getSampleState(Optional.empty());
        }
        
        public IBlockState getSampleState(final Optional<Long> snapTick) {
            int tickSpeed = 30;
            if (this.samples.size() > 10) {
                tickSpeed *= (int)0.6;
            }
            final int p = (int)(snapTick.orElse(ClientScheduler.getClientTick()) / tickSpeed);
            final int part = p % this.samples.size();
            return this.samples.get(part);
        }
        
        @SideOnly(Side.CLIENT)
        public ItemStack getDescriptiveStack(final Optional<Long> snapTick) {
            IBlockState state = this.getSampleState(snapTick);
            final Tuple<IBlockState, TileEntity> recovered = BlockCompatHelper.transformState(state, this.matchingTag, new TileInstantiateContext((World)Minecraft.func_71410_x().field_71441_e, BlockPos.field_177992_a));
            state = (IBlockState)recovered.func_76341_a();
            final Block type = state.func_177230_c();
            final int meta = type.func_176201_c(state);
            ItemStack s = ItemStack.field_190927_a;
            try {
                if (BlockArray.ic2TileBlock.equals((Object)type.getRegistryName())) {
                    s = BlockCompatHelper.tryGetIC2MachineStack(state, recovered.func_76340_b());
                }
                else {
                    s = state.func_177230_c().getPickBlock(state, (RayTraceResult)null, (World)null, BlockPos.field_177992_a, (EntityPlayer)null);
                }
            }
            catch (final Exception ex) {}
            if (s.func_190926_b()) {
                if (type instanceof BlockFluidBase) {
                    s = FluidUtil.getFilledBucket(new FluidStack(((BlockFluidBase)type).getFluid(), 1000));
                }
                else if (type instanceof BlockLiquid) {
                    final Material m = state.func_185904_a();
                    if (m == Material.field_151587_i) {
                        s = new ItemStack(Items.field_151129_at);
                    }
                    else if (m == Material.field_151586_h) {
                        s = new ItemStack(Items.field_151131_as);
                    }
                    else {
                        s = ItemStack.field_190927_a;
                    }
                }
                else {
                    final Item i = Item.func_150898_a(type);
                    if (i != Items.field_190931_a) {
                        s = new ItemStack(i, 1, meta);
                    }
                }
            }
            return s;
        }
        
        public static IBlockStateDescriptor getDescriptor(String strElement) throws JsonParseException {
            int meta = -1;
            final int indexMeta = strElement.indexOf(64);
            if (indexMeta != -1 && indexMeta != strElement.length() - 1) {
                try {
                    meta = Integer.parseInt(strElement.substring(indexMeta + 1));
                }
                catch (final NumberFormatException exc) {
                    throw new JsonParseException("Expected a metadata number, got " + strElement.substring(indexMeta + 1), (Throwable)exc);
                }
                strElement = strElement.substring(0, indexMeta);
            }
            final ResourceLocation res = new ResourceLocation(strElement);
            final Block b = (Block)ForgeRegistries.BLOCKS.getValue(res);
            if (b == null || b == Blocks.field_150350_a) {
                throw new JsonParseException("Couldn't find block with registryName '" + res.toString() + "' !");
            }
            if (meta == -1) {
                return new IBlockStateDescriptor(b);
            }
            return new IBlockStateDescriptor(b.func_176203_a(meta));
        }
        
        public BlockInformation copyRotateYCCW() {
            final List<IBlockStateDescriptor> newDescriptors = new ArrayList<IBlockStateDescriptor>(this.matchingStates.size());
            for (final IBlockStateDescriptor desc : this.matchingStates) {
                final IBlockStateDescriptor copy = new IBlockStateDescriptor();
                for (final IBlockState applicableState : desc.applicable) {
                    copy.applicable.add(applicableState.func_185907_a(Rotation.COUNTERCLOCKWISE_90));
                }
                newDescriptors.add(copy);
            }
            final BlockInformation bi = new BlockInformation(newDescriptors);
            if (this.matchingTag != null) {
                bi.matchingTag = this.matchingTag;
            }
            return bi;
        }
        
        public BlockInformation copy() {
            final List<IBlockStateDescriptor> descr = new ArrayList<IBlockStateDescriptor>(this.matchingStates.size());
            for (final IBlockStateDescriptor desc : this.matchingStates) {
                final IBlockStateDescriptor copy = new IBlockStateDescriptor();
                copy.applicable.addAll(desc.applicable);
                descr.add(copy);
            }
            final BlockInformation bi = new BlockInformation(descr);
            if (this.matchingTag != null) {
                bi.matchingTag = this.matchingTag;
            }
            return bi;
        }
        
        public boolean matchesState(final IBlockState state) {
            final Block atBlock = state.func_177230_c();
            final int atMeta = atBlock.func_176201_c(state);
            for (final IBlockStateDescriptor descriptor : this.matchingStates) {
                for (final IBlockState applicable : descriptor.applicable) {
                    final Block type = applicable.func_177230_c();
                    final int meta = type.func_176201_c(applicable);
                    if (type.equals(state.func_177230_c()) && meta == atMeta) {
                        return true;
                    }
                }
            }
            return false;
        }
        
        public boolean matches(final World world, final BlockPos at, final boolean default_) {
            if (!world.func_175667_e(at)) {
                return default_;
            }
            if (this.matchingTag != null) {
                final TileEntity te = world.func_175625_s(at);
                if (te != null && this.matchingTag.func_186856_d() > 0) {
                    final NBTTagCompound cmp = new NBTTagCompound();
                    te.func_189515_b(cmp);
                    if (!NBTMatchingHelper.matchNBTCompound(this.matchingTag, cmp)) {
                        return false;
                    }
                }
            }
            final IBlockState state = world.func_180495_p(at);
            final Block atBlock = state.func_177230_c();
            final int atMeta = atBlock.func_176201_c(state);
            for (final IBlockStateDescriptor descriptor : this.matchingStates) {
                for (final IBlockState applicable : descriptor.applicable) {
                    final Block type = applicable.func_177230_c();
                    final int meta = type.func_176201_c(applicable);
                    if (type.equals(state.func_177230_c()) && meta == atMeta) {
                        return true;
                    }
                }
            }
            return false;
        }
    }
    
    public static class IBlockStateDescriptor
    {
        public final List<IBlockState> applicable;
        
        private IBlockStateDescriptor() {
            this.applicable = Lists.newArrayList();
        }
        
        private IBlockStateDescriptor(final Block block) {
            this.applicable = Lists.newArrayList();
            final List<Integer> usedMetas = Lists.newArrayList();
            if (!(block instanceof BlockLiquid) && !(block instanceof BlockFluidBase)) {
                for (final IBlockState state : block.func_176194_O().func_177619_a()) {
                    final int meta = block.func_176201_c(state);
                    if (!usedMetas.contains(meta)) {
                        usedMetas.add(meta);
                        this.applicable.add(state);
                    }
                }
            }
            if (this.applicable.isEmpty()) {
                this.applicable.add(block.func_176223_P());
            }
        }
        
        public IBlockStateDescriptor(final IBlockState state) {
            (this.applicable = Lists.newArrayList()).add(state);
        }
    }
    
    public static class TileInstantiateContext
    {
        private final World world;
        private final BlockPos pos;
        
        public TileInstantiateContext(final World world, final BlockPos pos) {
            this.world = world;
            this.pos = pos;
        }
        
        public World getWorld() {
            return this.world;
        }
        
        public BlockPos getPos() {
            return this.pos;
        }
        
        public void apply(final TileEntity te) {
            if (te != null) {
                te.func_145834_a(this.world);
                te.func_174878_a(this.pos);
            }
        }
    }
}
