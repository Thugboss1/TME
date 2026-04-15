// 
// Decompiled by Procyon v0.6.0
// 

package forestry.farming.logic;

import java.util.List;
import com.google.common.base.Predicate;
import net.minecraft.entity.item.EntityItem;
import net.minecraft.util.NonNullList;
import net.minecraft.util.math.AxisAlignedBB;
import forestry.api.farming.IFarmHousing;
import net.minecraft.util.math.Vec3i;
import forestry.core.utils.VectUtil;
import net.minecraft.block.Block;
import net.minecraft.init.Blocks;
import net.minecraft.item.ItemStack;
import javax.annotation.Nullable;
import java.util.Iterator;
import net.minecraft.block.state.IBlockState;
import java.util.Stack;
import forestry.api.farming.ICrop;
import forestry.api.farming.FarmDirection;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import forestry.core.utils.Translator;
import forestry.api.farming.ISoil;
import forestry.api.farming.IFarmable;
import java.util.Collection;
import forestry.api.farming.IFarmProperties;
import forestry.api.farming.IFarmLogic;

public abstract class FarmLogic implements IFarmLogic
{
    private final EntitySelectorFarm entitySelectorFarm;
    protected final IFarmProperties properties;
    protected final boolean isManual;
    
    public FarmLogic(final IFarmProperties properties, final boolean isManual) {
        this.entitySelectorFarm = new EntitySelectorFarm(this);
        this.properties = properties;
        this.isManual = isManual;
    }
    
    protected Collection<IFarmable> getFarmables() {
        return this.properties.getFarmables();
    }
    
    protected Collection<ISoil> getSoils() {
        return this.properties.getSoils();
    }
    
    @Override
    public String getName() {
        final String unformatted = this.isManual ? "for.farm.grammar.manual" : "for.farm.grammar.managed";
        return Translator.translateToLocalFormatted(unformatted, Translator.translateToLocal(this.getUnlocalizedName()));
    }
    
    @Override
    public FarmLogic setManual(final boolean flag) {
        return this;
    }
    
    @Override
    public IFarmProperties getProperties() {
        return this.properties;
    }
    
    @Override
    public boolean isManual() {
        return this.isManual;
    }
    
    @Override
    public Collection<ICrop> harvest(final World world, final BlockPos pos, final FarmDirection direction, final int extent) {
        final Stack<ICrop> crops = new Stack<ICrop>();
        for (int i = 0; i < extent; ++i) {
            final BlockPos position = this.translateWithOffset(pos.func_177984_a(), direction, i);
            final ICrop crop = this.getCrop(world, position);
            if (crop != null) {
                crops.push(crop);
            }
        }
        return crops;
    }
    
    @Nullable
    protected ICrop getCrop(final World world, final BlockPos position) {
        if (!world.func_175667_e(position) || world.func_175623_d(position)) {
            return null;
        }
        final IBlockState blockState = world.func_180495_p(position);
        for (final IFarmable seed : this.getFarmables()) {
            final ICrop crop = seed.getCropAt(world, position, blockState);
            if (crop != null) {
                return crop;
            }
        }
        return null;
    }
    
    public abstract boolean isAcceptedWindfall(final ItemStack p0);
    
    protected final boolean isWaterSourceBlock(final World world, final BlockPos position) {
        if (!world.func_175667_e(position)) {
            return false;
        }
        final IBlockState blockState = world.func_180495_p(position);
        final Block block = blockState.func_177230_c();
        return block == Blocks.field_150355_j;
    }
    
    protected final BlockPos translateWithOffset(final BlockPos pos, final FarmDirection farmDirection, final int step) {
        return VectUtil.scale(farmDirection.getFacing().func_176730_m(), (float)step).func_177971_a((Vec3i)pos);
    }
    
    private static AxisAlignedBB getHarvestBox(final World world, final IFarmHousing farmHousing, final boolean toWorldHeight) {
        final BlockPos coords = farmHousing.getCoords();
        final Vec3i area = farmHousing.getArea();
        final Vec3i offset = farmHousing.getOffset();
        final BlockPos min = coords.func_177971_a(offset);
        final BlockPos max = min.func_177971_a(area);
        int maxY = max.func_177956_o();
        if (toWorldHeight) {
            maxY = world.func_72800_K();
        }
        return new AxisAlignedBB((double)min.func_177958_n(), (double)min.func_177956_o(), (double)min.func_177952_p(), (double)max.func_177958_n(), (double)maxY, (double)max.func_177952_p());
    }
    
    protected NonNullList<ItemStack> collectEntityItems(final World world, final IFarmHousing farmHousing, final boolean toWorldHeight) {
        final AxisAlignedBB harvestBox = getHarvestBox(world, farmHousing, toWorldHeight);
        final List<EntityItem> entityItems = world.func_175647_a((Class)EntityItem.class, harvestBox, (Predicate)this.entitySelectorFarm);
        final NonNullList<ItemStack> stacks = (NonNullList<ItemStack>)NonNullList.func_191196_a();
        for (final EntityItem entity : entityItems) {
            final ItemStack contained = entity.func_92059_d();
            stacks.add((Object)contained.func_77946_l());
            entity.func_70106_y();
        }
        return stacks;
    }
    
    @Override
    public String toString() {
        return this.getName();
    }
    
    private static class EntitySelectorFarm implements Predicate<EntityItem>
    {
        private final FarmLogic farmLogic;
        
        public EntitySelectorFarm(final FarmLogic farmLogic) {
            this.farmLogic = farmLogic;
        }
        
        public boolean apply(@Nullable final EntityItem entity) {
            if (entity == null || entity.field_70128_L) {
                return false;
            }
            if (entity.getEntityData().func_74767_n("PreventRemoteMovement")) {
                return false;
            }
            final ItemStack contained = entity.func_92059_d();
            return this.farmLogic.isAcceptedGermling(contained) || this.farmLogic.isAcceptedWindfall(contained);
        }
    }
}
