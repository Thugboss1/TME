// 
// Decompiled by Procyon v0.6.0
// 

package forestry.farming.logic;

import net.minecraft.block.Block;
import java.util.Iterator;
import net.minecraft.block.state.IBlockState;
import net.minecraft.item.ItemStack;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.stream.Stream;
import java.util.function.Function;
import forestry.farming.FarmRegistry;
import java.util.HashSet;
import java.util.function.BiFunction;
import javax.annotation.Nullable;
import forestry.api.farming.IFarmable;
import java.util.Collection;
import forestry.api.farming.IFarmableInfo;
import forestry.api.farming.IFarmLogic;
import forestry.api.farming.ISoil;
import java.util.Set;
import forestry.api.farming.IFarmProperties;

public final class FarmProperties implements IFarmProperties
{
    private final Set<ISoil> soils;
    private final Set<String> farmablesIdentifiers;
    private final IFarmLogic manualLogic;
    private final IFarmLogic managedLogic;
    private final IFarmableInfo defaultInfo;
    @Nullable
    private Collection<IFarmable> farmables;
    @Nullable
    private Collection<IFarmableInfo> farmableInfo;
    
    public FarmProperties(final BiFunction<IFarmProperties, Boolean, IFarmLogic> logicFactory, final Set<String> farmablesIdentifiers, final String identifier) {
        this.soils = new HashSet<ISoil>();
        this.farmablesIdentifiers = farmablesIdentifiers;
        this.manualLogic = logicFactory.apply(this, true);
        this.managedLogic = logicFactory.apply(this, false);
        this.defaultInfo = FarmRegistry.getInstance().getFarmableInfo(identifier);
    }
    
    @Override
    public void registerFarmables(final String identifier) {
        this.farmablesIdentifiers.add(identifier);
    }
    
    @Override
    public Collection<IFarmable> getFarmables() {
        if (this.farmables == null) {
            this.farmables = this.farmablesIdentifiers.stream().map((Function<? super Object, ?>)FarmRegistry.getInstance()::getFarmables).flatMap((Function<? super Object, ? extends Stream<?>>)Collection::stream).collect((Collector<? super Object, ?, Collection<IFarmable>>)Collectors.toSet());
        }
        return this.farmables;
    }
    
    @Override
    public Collection<IFarmableInfo> getFarmableInfo() {
        if (this.farmableInfo == null) {
            this.farmableInfo = this.farmablesIdentifiers.stream().map((Function<? super Object, ?>)FarmRegistry.getInstance()::getFarmableInfo).collect((Collector<? super Object, ?, Collection<IFarmableInfo>>)Collectors.toSet());
        }
        return this.farmableInfo;
    }
    
    @Override
    public IFarmLogic getLogic(final boolean manuel) {
        return manuel ? this.manualLogic : this.managedLogic;
    }
    
    @Override
    public void registerSoil(final ItemStack resource, final IBlockState soilState, final boolean hasMetaData) {
        this.soils.add(new Soil(resource, soilState, hasMetaData));
    }
    
    @Override
    public void addGermlings(final ItemStack... germlings) {
        this.defaultInfo.addGermlings(germlings);
    }
    
    @Override
    public void addGermlings(final Collection<ItemStack> germlings) {
        this.defaultInfo.addGermlings(germlings);
    }
    
    @Override
    public void addProducts(final ItemStack... products) {
        this.defaultInfo.addProducts(products);
    }
    
    @Override
    public void addProducts(final Collection<ItemStack> products) {
        this.defaultInfo.addProducts(products);
    }
    
    @Override
    public boolean isAcceptedSoil(final IBlockState ground) {
        for (final ISoil soil : this.soils) {
            final IBlockState soilState = soil.getSoilState();
            final Block soilBlock = soilState.func_177230_c();
            final Block block = ground.func_177230_c();
            if (soilState.func_177230_c() == ground.func_177230_c() && (!soil.hasMetaData() || block.func_176201_c(ground) == soilBlock.func_176201_c(soilState))) {
                return true;
            }
        }
        return false;
    }
    
    @Override
    public boolean isAcceptedResource(final ItemStack itemstack) {
        for (final ISoil soil : this.soils) {
            final ItemStack resource = soil.getResource();
            if (resource.func_77969_a(itemstack)) {
                return true;
            }
        }
        return false;
    }
    
    @Override
    public Collection<ISoil> getSoils() {
        return this.soils;
    }
}
