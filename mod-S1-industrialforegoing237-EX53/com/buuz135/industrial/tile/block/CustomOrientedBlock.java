// 
// Decompiled by Procyon v0.6.0
// 

package com.buuz135.industrial.tile.block;

import net.minecraft.item.ItemStack;
import com.buuz135.industrial.api.book.page.PageRecipe;
import net.minecraftforge.fml.common.registry.ForgeRegistries;
import java.util.Collection;
import com.buuz135.industrial.api.book.page.PageText;
import java.util.ArrayList;
import com.buuz135.industrial.api.book.IPage;
import com.buuz135.industrial.config.CustomConfiguration;
import net.minecraft.block.material.Material;
import com.buuz135.industrial.IndustrialForegoing;
import java.util.List;
import com.buuz135.industrial.book.IHasBookDescription;
import net.ndrei.teslacorelib.blocks.OrientedBlock;
import net.ndrei.teslacorelib.tileentities.SidedTileEntity;

public abstract class CustomOrientedBlock<T extends SidedTileEntity> extends OrientedBlock implements IHasBookDescription, IHasAdvancedTooltip
{
    public static List<CustomOrientedBlock> blockList;
    private boolean workDisabled;
    private boolean enabled;
    private int energyForWork;
    private int energyRate;
    private long energyBuffer;
    
    protected CustomOrientedBlock(final String registryName, final Class<T> teClass) {
        super("industrialforegoing", IndustrialForegoing.creativeTab, registryName, (Class)teClass);
        CustomOrientedBlock.blockList.add(this);
    }
    
    protected CustomOrientedBlock(final String registryName, final Class teClass, final Material material, final int energyForWork, final int energyRate) {
        super("industrialforegoing", IndustrialForegoing.creativeTab, registryName, teClass, material);
        this.energyForWork = energyForWork;
        this.energyRate = energyRate;
        CustomOrientedBlock.blockList.add(this);
    }
    
    public void getMachineConfig() {
        this.enabled = CustomConfiguration.config.getBoolean("enabled", "machines." + this.getRegistryName().func_110623_a().toString(), true, "If disabled it will be removed from the game.");
        this.workDisabled = CustomConfiguration.config.getBoolean("workDisabled", "machines." + this.getRegistryName().func_110623_a().toString(), false, "Machine can perform a work action");
        if (this.energyForWork != 0 && this.energyRate != 0) {
            this.energyForWork = CustomConfiguration.config.getInt("energyForWork", "machines." + this.getRegistryName().func_110623_a().toString(), this.energyForWork, 1, Integer.MAX_VALUE, "How much energy needs a machine to work");
            this.energyRate = CustomConfiguration.config.getInt("energyRate", "machines." + this.getRegistryName().func_110623_a().toString(), this.energyRate, 1, Integer.MAX_VALUE, "Energy input rate of a machine");
            this.energyBuffer = CustomConfiguration.config.getInt("energyBuffer", "machines." + this.getRegistryName().func_110623_a().toString(), 50000, 1, Integer.MAX_VALUE, "Energy buffer of a machine");
        }
    }
    
    public boolean isWorkDisabled() {
        return this.workDisabled;
    }
    
    public int getEnergyForWork() {
        return this.energyForWork;
    }
    
    public int getEnergyRate() {
        return this.energyRate;
    }
    
    public long getEnergyBuffer() {
        return this.energyBuffer;
    }
    
    public boolean isEnabled() {
        return this.enabled;
    }
    
    public abstract void createRecipe();
    
    public List<IPage> getBookDescriptionPages() {
        final List<IPage> pages = new ArrayList<IPage>();
        pages.addAll(PageText.createTranslatedPages("text.industrialforegoing.book." + this.getRegistryName().func_110623_a(), new String[0]));
        if (ForgeRegistries.RECIPES.getValue(this.getRegistryName()) != null) {
            pages.add(new PageRecipe(this.getRegistryName()));
        }
        return pages;
    }
    
    public List<String> getTooltip(final ItemStack stack) {
        final List<String> tooltips = new ArrayList<String>();
        return tooltips;
    }
    
    static {
        CustomOrientedBlock.blockList = new ArrayList<CustomOrientedBlock>();
    }
}
