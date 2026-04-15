// 
// Decompiled by Procyon v0.6.0
// 

package forestry.sorting;

import forestry.sorting.network.packets.PacketFilterChangeRule;
import forestry.core.network.IForestryPacketServer;
import forestry.core.utils.NetworkUtil;
import forestry.sorting.network.packets.PacketFilterChangeGenome;
import javax.annotation.Nullable;
import forestry.api.genetics.IAllele;
import forestry.api.genetics.IGenome;
import java.util.List;
import forestry.api.genetics.IFilterData;
import forestry.api.genetics.ISpeciesType;
import forestry.api.genetics.IIndividual;
import forestry.api.genetics.ISpeciesRoot;
import java.util.LinkedList;
import java.util.Collection;
import net.minecraft.util.EnumFacing;
import net.minecraft.item.ItemStack;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.network.PacketBuffer;
import net.minecraft.nbt.NBTTagCompound;
import forestry.api.genetics.AlleleManager;
import forestry.api.genetics.IFilterRuleType;
import forestry.api.core.ILocatable;
import forestry.api.genetics.IFilterLogic;

public class FilterLogic implements IFilterLogic
{
    private final ILocatable locatable;
    private final INetworkHandler networkHandler;
    private IFilterRuleType[] filterRules;
    private AlleleFilter[][] genomeFilter;
    
    public FilterLogic(final ILocatable locatable, final INetworkHandler networkHandler) {
        this.filterRules = new IFilterRuleType[6];
        this.genomeFilter = new AlleleFilter[6][3];
        this.locatable = locatable;
        this.networkHandler = networkHandler;
        for (int i = 0; i < this.filterRules.length; ++i) {
            this.filterRules[i] = AlleleManager.filterRegistry.getDefaultRule();
        }
    }
    
    @Override
    public INetworkHandler getNetworkHandler() {
        return this.networkHandler;
    }
    
    @Override
    public NBTTagCompound writeToNBT(final NBTTagCompound data) {
        for (int i = 0; i < this.filterRules.length; ++i) {
            data.func_74778_a("TypeFilter" + i, this.filterRules[i].getUID());
        }
        for (int i = 0; i < 6; ++i) {
            for (int j = 0; j < 3; ++j) {
                final AlleleFilter filter = this.genomeFilter[i][j];
                if (filter != null) {
                    if (filter.activeAllele != null) {
                        data.func_74778_a("GenomeFilterS" + i + "-" + j + "-" + 0, filter.activeAllele.getUID());
                    }
                    if (filter.inactiveAllele != null) {
                        data.func_74778_a("GenomeFilterS" + i + "-" + j + "-" + 1, filter.inactiveAllele.getUID());
                    }
                }
            }
        }
        return data;
    }
    
    @Override
    public void readFromNBT(final NBTTagCompound data) {
        for (int i = 0; i < this.filterRules.length; ++i) {
            this.filterRules[i] = AlleleManager.filterRegistry.getRuleOrDefault(data.func_74779_i("TypeFilter" + i));
        }
        for (int i = 0; i < 6; ++i) {
            for (int j = 0; j < 3; ++j) {
                final AlleleFilter filter = new AlleleFilter();
                if (data.func_74764_b("GenomeFilterS" + i + "-" + j + "-" + 0)) {
                    filter.activeAllele = AlleleManager.alleleRegistry.getAllele(data.func_74779_i("GenomeFilterS" + i + "-" + j + "-" + 0));
                }
                if (data.func_74764_b("GenomeFilterS" + i + "-" + j + "-" + 1)) {
                    filter.inactiveAllele = AlleleManager.alleleRegistry.getAllele(data.func_74779_i("GenomeFilterS" + i + "-" + j + "-" + 1));
                }
                this.genomeFilter[i][j] = filter;
            }
        }
    }
    
    @Override
    public void writeGuiData(final PacketBuffer data) {
        for (final IFilterRuleType filterRule : this.filterRules) {
            data.writeShort(AlleleManager.filterRegistry.getId(filterRule));
        }
        for (int i = 0; i < 6; ++i) {
            for (int j = 0; j < 3; ++j) {
                final AlleleFilter filter = this.genomeFilter[i][j];
                if (filter == null) {
                    data.writeBoolean(false);
                    data.writeBoolean(false);
                }
                else {
                    if (filter.activeAllele != null) {
                        data.writeBoolean(true);
                        data.func_180714_a(filter.activeAllele.getUID());
                    }
                    else {
                        data.writeBoolean(false);
                    }
                    if (filter.inactiveAllele != null) {
                        data.writeBoolean(true);
                        data.func_180714_a(filter.inactiveAllele.getUID());
                    }
                    else {
                        data.writeBoolean(false);
                    }
                }
            }
        }
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void readGuiData(final PacketBuffer data) {
        for (int i = 0; i < this.filterRules.length; ++i) {
            this.filterRules[i] = AlleleManager.filterRegistry.getRule(data.readShort());
        }
        for (int i = 0; i < 6; ++i) {
            for (int j = 0; j < 3; ++j) {
                final AlleleFilter filter = new AlleleFilter();
                if (data.readBoolean()) {
                    filter.activeAllele = AlleleManager.alleleRegistry.getAllele(data.func_150789_c(1024));
                }
                if (data.readBoolean()) {
                    filter.inactiveAllele = AlleleManager.alleleRegistry.getAllele(data.func_150789_c(1024));
                }
                this.genomeFilter[i][j] = filter;
            }
        }
    }
    
    @Override
    public Collection<EnumFacing> getValidDirections(final ItemStack itemStack, final EnumFacing from) {
        final ISpeciesRoot root = AlleleManager.alleleRegistry.getSpeciesRoot(itemStack);
        IIndividual individual = null;
        ISpeciesType type = null;
        if (root != null) {
            individual = root.getMember(itemStack);
            type = root.getType(itemStack);
        }
        final IFilterData filterData = new FilterData(root, individual, type);
        final List<EnumFacing> validFacings = new LinkedList<EnumFacing>();
        for (final EnumFacing facing : EnumFacing.field_82609_l) {
            if (facing != from) {
                if (this.isValid(facing, itemStack, filterData)) {
                    validFacings.add(facing);
                }
            }
        }
        return validFacings;
    }
    
    @Override
    public boolean isValid(final ItemStack itemStack, final EnumFacing facing) {
        final ISpeciesRoot root = AlleleManager.alleleRegistry.getSpeciesRoot(itemStack);
        IIndividual individual = null;
        ISpeciesType type = null;
        if (root != null) {
            individual = root.getMember(itemStack);
            type = root.getType(itemStack);
        }
        return this.isValid(facing, itemStack, new FilterData(root, individual, type));
    }
    
    @Override
    public boolean isValid(final EnumFacing facing, final ItemStack itemStack, final IFilterData filterData) {
        final IFilterRuleType rule = this.getRule(facing);
        if (rule == DefaultFilterRuleType.CLOSED) {
            return false;
        }
        if (rule == DefaultFilterRuleType.ITEM && !filterData.isPresent()) {
            return true;
        }
        final String requiredRoot = rule.getRootUID();
        if (requiredRoot != null && (!filterData.isPresent() || !filterData.getRoot().getUID().equals(requiredRoot))) {
            return false;
        }
        if (rule != DefaultFilterRuleType.ANYTHING && !rule.isValid(itemStack, filterData)) {
            return false;
        }
        if (filterData.isPresent()) {
            final IIndividual ind = filterData.getIndividual();
            final IGenome genome = ind.getGenome();
            final IAllele active = genome.getPrimary();
            final IAllele inactive = genome.getSecondary();
            return this.isValidAllelePair(facing, active.getUID(), inactive.getUID());
        }
        return true;
    }
    
    @Override
    public boolean isValidAllelePair(final EnumFacing orientation, final String activeUID, final String inactiveUID) {
        final AlleleFilter[] directionFilters = this.genomeFilter[orientation.ordinal()];
        if (directionFilters == null) {
            return true;
        }
        boolean foundFilter = false;
        for (int i = 0; i < 3; ++i) {
            final AlleleFilter filter = directionFilters[i];
            if (filter != null && !filter.isEmpty()) {
                foundFilter = true;
                if (!filter.isEmpty() && filter.isValid(activeUID, inactiveUID)) {
                    return true;
                }
            }
        }
        return !foundFilter;
    }
    
    @Override
    public IFilterRuleType getRule(final EnumFacing facing) {
        return this.filterRules[facing.ordinal()];
    }
    
    @Override
    public boolean setRule(final EnumFacing facing, final IFilterRuleType rule) {
        if (this.filterRules[facing.ordinal()] != rule) {
            this.filterRules[facing.ordinal()] = rule;
            return true;
        }
        return false;
    }
    
    @Nullable
    public AlleleFilter getGenomeFilter(final EnumFacing facing, final int index) {
        return this.genomeFilter[facing.ordinal()][index];
    }
    
    @Nullable
    @Override
    public IAllele getGenomeFilter(final EnumFacing facing, final int index, final boolean active) {
        final AlleleFilter filter = this.getGenomeFilter(facing, index);
        if (filter == null) {
            return null;
        }
        return active ? filter.activeAllele : filter.inactiveAllele;
    }
    
    @Override
    public boolean setGenomeFilter(final EnumFacing facing, final int index, final boolean active, @Nullable final IAllele allele) {
        AlleleFilter filter = this.genomeFilter[facing.ordinal()][index];
        if (filter == null) {
            final AlleleFilter[] array = this.genomeFilter[facing.ordinal()];
            final AlleleFilter alleleFilter = new AlleleFilter();
            array[index] = alleleFilter;
            filter = alleleFilter;
        }
        boolean set;
        if (active) {
            set = (filter.activeAllele != allele);
            filter.activeAllele = allele;
        }
        else {
            set = (filter.inactiveAllele != allele);
            filter.inactiveAllele = allele;
        }
        return set;
    }
    
    @Override
    public void sendToServer(final EnumFacing facing, final int index, final boolean active, @Nullable final IAllele allele) {
        NetworkUtil.sendToServer(new PacketFilterChangeGenome(this.locatable.getCoordinates(), facing, (short)index, active, allele));
    }
    
    @Override
    public void sendToServer(final EnumFacing facing, final IFilterRuleType rule) {
        NetworkUtil.sendToServer(new PacketFilterChangeRule(this.locatable.getCoordinates(), facing, rule));
    }
}
