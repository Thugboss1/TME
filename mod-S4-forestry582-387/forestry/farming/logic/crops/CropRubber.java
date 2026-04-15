// 
// Decompiled by Procyon v0.6.0
// 

package forestry.farming.logic.crops;

import forestry.core.utils.NetworkUtil;
import forestry.core.network.packets.PacketFXSignal;
import net.minecraft.item.ItemStack;
import net.minecraft.util.NonNullList;
import javax.annotation.Nullable;
import com.google.common.base.Optional;
import com.google.common.collect.ImmutableCollection;
import net.minecraft.block.Block;
import forestry.plugins.PluginTechReborn;
import forestry.core.utils.ItemStackUtil;
import forestry.plugins.PluginIC2;
import com.google.common.collect.UnmodifiableIterator;
import net.minecraft.block.properties.PropertyBool;
import net.minecraft.block.properties.IProperty;
import java.util.Map;
import net.minecraft.util.math.BlockPos;
import net.minecraft.block.state.IBlockState;
import net.minecraft.world.World;

public class CropRubber extends CropDestroy
{
    public CropRubber(final World world, final IBlockState blockState, final BlockPos position) {
        super(world, blockState, position, getReplantState(blockState));
    }
    
    private static <T extends Comparable<T>> IBlockState getReplantState(final IBlockState sappyState) {
        if (hasRubberToHarvest(sappyState)) {
            for (final Map.Entry<IProperty<?>, Comparable<?>> wetPropertyEntry : sappyState.func_177228_b().entrySet()) {
                final String valueWetString = wetPropertyEntry.getValue().toString();
                final String valueDryString = valueWetString.replace("wet", "dry");
                final IProperty<?> property = wetPropertyEntry.getKey();
                if (property instanceof PropertyBool && property.func_177701_a().equals("hassap")) {
                    return sappyState.func_177226_a((IProperty)PropertyBool.func_177716_a("hassap"), (Comparable)false);
                }
                final IBlockState baseState = sappyState.func_177230_c().func_176194_O().func_177621_b();
                final IBlockState dryState = getStateWithValue(baseState, property, valueDryString);
                if (dryState != null) {
                    return dryState;
                }
            }
        }
        return sappyState.func_177230_c().func_176223_P();
    }
    
    public static boolean hasRubberToHarvest(final IBlockState blockState) {
        final Block block = blockState.func_177230_c();
        if (PluginIC2.rubberWood != null && ItemStackUtil.equals(block, PluginIC2.rubberWood)) {
            final ImmutableCollection<Comparable<?>> propertyValues = (ImmutableCollection<Comparable<?>>)blockState.func_177228_b().values();
            for (final Comparable<?> propertyValue : propertyValues) {
                if (propertyValue.toString().contains("wet")) {
                    return true;
                }
            }
        }
        else if (PluginTechReborn.RUBBER_WOOD != null && ItemStackUtil.equals(block, PluginTechReborn.RUBBER_WOOD)) {
            return (boolean)blockState.func_177229_b((IProperty)PropertyBool.func_177716_a("hassap"));
        }
        return false;
    }
    
    @Nullable
    private static <T extends Comparable<T>> IBlockState getStateWithValue(final IBlockState baseState, final IProperty<T> property, final String valueString) {
        final Optional<T> value = (Optional<T>)property.func_185929_b(valueString);
        if (value.isPresent()) {
            return baseState.func_177226_a((IProperty)property, (Comparable)value.get());
        }
        return null;
    }
    
    @Override
    protected NonNullList<ItemStack> harvestBlock(final World world, final BlockPos pos) {
        final NonNullList<ItemStack> harvested = (NonNullList<ItemStack>)NonNullList.func_191196_a();
        final Block harvestBlock = world.func_180495_p(pos).func_177230_c();
        if (PluginIC2.rubberWood != null && ItemStackUtil.equals(harvestBlock, PluginIC2.rubberWood)) {
            harvested.add((Object)PluginIC2.resin.func_77946_l());
        }
        else if (PluginTechReborn.RUBBER_WOOD != null && ItemStackUtil.equals(harvestBlock, PluginTechReborn.RUBBER_WOOD)) {
            harvested.add((Object)PluginTechReborn.sap.func_77946_l());
        }
        final PacketFXSignal packet = new PacketFXSignal(PacketFXSignal.VisualFXType.BLOCK_BREAK, PacketFXSignal.SoundFXType.BLOCK_BREAK, pos, this.blockState);
        NetworkUtil.sendNetworkPacket(packet, pos, world);
        world.func_180501_a(pos, this.replantState, 2);
        return harvested;
    }
}
