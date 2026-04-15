// 
// Decompiled by Procyon v0.6.0
// 

package ink.ikx.modularassembly.utils.assembly;

import net.minecraft.world.World;
import java.lang.reflect.Field;
import com.google.common.collect.Lists;
import net.minecraft.util.SoundCategory;
import net.minecraft.init.SoundEvents;
import java.util.Objects;
import net.minecraftforge.fluids.FluidUtil;
import net.minecraftforge.fluids.FluidStack;
import net.minecraft.init.Items;
import ink.ikx.modularassembly.utils.FluidUtils;
import ink.ikx.modularassembly.core.Configuration;
import net.minecraft.block.state.IBlockState;
import org.apache.commons.lang3.tuple.Pair;
import java.util.Iterator;
import ink.ikx.modularassembly.utils.StackUtils;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.function.Function;
import net.minecraft.item.ItemStack;
import java.util.List;
import java.util.Collection;
import net.minecraft.util.math.Vec3i;
import com.google.common.collect.Maps;
import ink.ikx.modularassembly.utils.MiscUtils;
import hellfirepvp.modularmachinery.common.util.BlockArray;
import java.util.Map;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.math.BlockPos;

public class MachineAssembly
{
    private final BlockPos pos;
    private final EntityPlayer player;
    private final Map<BlockPos, BlockArray.BlockInformation> pattern;
    
    public MachineAssembly(final BlockPos pos, final EntityPlayer player, final Map<BlockPos, BlockArray.BlockInformation> pattern) {
        this.pos = pos;
        this.player = player;
        this.pattern = MiscUtils.sortedAndCopy(pattern);
    }
    
    public boolean isAllItemsContains() {
        final Map<BlockPos, List<ItemStack>> needFindStacks = Maps.newHashMap();
        for (final Map.Entry<BlockPos, BlockArray.BlockInformation> entry : this.pattern.entrySet()) {
            if (entry.getValue().matchesState(this.getWorld().func_180495_p(this.pos.func_177971_a((Vec3i)entry.getKey())))) {
                continue;
            }
            final Pair<List<IBlockState>, List<ItemStack>> listSamplesFromInfo = this.getListSamplesFromInfo(entry);
            if (listSamplesFromInfo.getLeft() == null) {
                return false;
            }
            if (!MiscUtils.isNotEmpty((Collection<?>)listSamplesFromInfo.getRight())) {
                continue;
            }
            needFindStacks.put(entry.getKey(), (List<ItemStack>)listSamplesFromInfo.getRight());
        }
        final List<ItemStack> mainInventoryCopy = this.player.field_71071_by.field_70462_a.stream().map(ItemStack::func_77946_l).collect((Collector<? super Object, ?, List<ItemStack>>)Collectors.toList());
        return needFindStacks.values().stream().allMatch(s -> StackUtils.isNotEmpty(StackUtils.hasStacks(mainInventoryCopy, s, true)));
    }
    
    public void assembly() {
        final Iterator<Map.Entry<BlockPos, BlockArray.BlockInformation>> iterator = this.pattern.entrySet().iterator();
        while (iterator.hasNext()) {
            final Map.Entry<BlockPos, BlockArray.BlockInformation> next = iterator.next();
            final BlockPos offsetByFacing = this.pos.func_177971_a((Vec3i)next.getKey());
            if (next.getValue().matchesState(this.getWorld().func_180495_p(offsetByFacing))) {
                iterator.remove();
            }
            else if (next.getValue().matchingTag != null && Configuration.skipBlockContainNBT) {
                iterator.remove();
            }
            else {
                final Pair<List<IBlockState>, List<ItemStack>> listSamplesFromInfo = this.getListSamplesFromInfo(next);
                if (listSamplesFromInfo.getLeft() == null) {
                    return;
                }
                if (!MiscUtils.isNotEmpty((Collection<?>)listSamplesFromInfo.getRight()) && Configuration.needAllBlocks) {
                    continue;
                }
                final ItemStack stack = StackUtils.hasStacks((List<ItemStack>)this.player.field_71071_by.field_70462_a, (List<ItemStack>)listSamplesFromInfo.getRight(), true);
                if (StackUtils.isNotEmpty(stack)) {
                    final int index = StackUtils.getIndex((List<ItemStack>)listSamplesFromInfo.getRight(), stack);
                    if (index == -1) {
                        this.player.func_145747_a(MiscUtils.translate(3));
                        MachineAssemblyManager.removeMachineAssembly(this);
                        return;
                    }
                    IBlockState state = ((List)listSamplesFromInfo.getLeft()).get(index);
                    if (FluidUtils.isFluidHandler(stack)) {
                        this.player.func_191521_c(new ItemStack(Items.field_151133_ar));
                        state = Objects.requireNonNull(FluidUtil.getFluidContained(stack)).getFluid().getBlock().func_176223_P();
                    }
                    this.getWorld().func_175656_a(offsetByFacing, state);
                    this.getWorld().func_184133_a((EntityPlayer)null, this.pos, SoundEvents.field_187845_fY, SoundCategory.BLOCKS, 1.0f, 1.0f);
                    iterator.remove();
                    break;
                }
                else {
                    if (Configuration.needAllBlocks) {
                        this.player.func_145747_a(MiscUtils.translate(4));
                        MachineAssemblyManager.removeMachineAssembly(this);
                        break;
                    }
                    iterator.remove();
                }
            }
        }
        if (this.pattern.isEmpty()) {
            this.player.func_145747_a(MiscUtils.translate(5));
            MachineAssemblyManager.removeMachineAssembly(this);
        }
    }
    
    public void buildWithCreative() {
        this.pattern.entrySet().stream().filter(e -> !e.getValue().matchesState(this.getWorld().func_180495_p(this.pos.func_177971_a((Vec3i)e.getKey())))).forEach(e -> this.getWorld().func_175656_a(this.pos.func_177971_a((Vec3i)e.getKey()), e.getValue().getSampleState()));
        this.getWorld().func_184133_a((EntityPlayer)null, this.pos, SoundEvents.field_187845_fY, SoundCategory.BLOCKS, 1.0f, 1.0f);
        this.player.func_145747_a(MiscUtils.translate(5));
    }
    
    private Pair<List<IBlockState>, List<ItemStack>> getListSamplesFromInfo(final Map.Entry<BlockPos, BlockArray.BlockInformation> entry) {
        final IBlockState state = this.player.field_70170_p.func_180495_p(this.pos.func_177971_a((Vec3i)entry.getKey()));
        final List<ItemStack> toReturn = Lists.newArrayList();
        if (!entry.getValue().matchesState(state) && MiscUtils.isNotAirOrCanReplaced(this.pos.func_177971_a((Vec3i)entry.getKey()), this.getWorld()) && MiscUtils.isNotLiquid(state)) {
            return (Pair<List<IBlockState>, List<ItemStack>>)Pair.of((Object)null, (Object)toReturn);
        }
        try {
            final Field fileSamples = entry.getValue().getClass().getDeclaredField("samples");
            fileSamples.setAccessible(true);
            final List<IBlockState> samples = (List<IBlockState>)fileSamples.get(entry.getValue());
            for (final IBlockState sample : samples) {
                final ItemStack stack = StackUtils.getStackFromBlockState(sample);
                if (StackUtils.isStackFilter(stack)) {
                    toReturn.add(stack);
                }
            }
            return (Pair<List<IBlockState>, List<ItemStack>>)Pair.of((Object)samples, (Object)toReturn);
        }
        catch (final IllegalAccessException | NoSuchFieldException e) {
            e.printStackTrace();
            return (Pair<List<IBlockState>, List<ItemStack>>)Pair.of((Object)null, (Object)toReturn);
        }
    }
    
    public boolean isFilter() {
        final boolean toReturn = this.getWorld().func_175667_e(this.pos) && MiscUtils.isNotAirOrCanReplaced(this.pos, this.getWorld()) && Objects.nonNull(this.player);
        if (!toReturn) {
            MachineAssemblyManager.removeMachineAssembly(this);
        }
        return toReturn;
    }
    
    public EntityPlayer getPlayer() {
        return this.player;
    }
    
    public World getWorld() {
        return this.player.field_70170_p;
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final MachineAssembly that = (MachineAssembly)o;
        return Objects.equals(this.pos, that.pos);
    }
    
    @Override
    public int hashCode() {
        return (this.pos != null) ? this.pos.hashCode() : 0;
    }
}
