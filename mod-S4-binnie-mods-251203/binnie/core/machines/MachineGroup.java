// 
// Decompiled by Procyon v0.6.0
// 

package binnie.core.machines;

import net.minecraft.creativetab.CreativeTabs;
import javax.annotation.Nullable;
import java.util.Collection;
import net.minecraft.client.renderer.block.model.ModelResourceLocation;
import binnie.core.BinnieCore;
import net.minecraft.item.Item;
import net.minecraft.block.Block;
import binnie.core.Binnie;
import java.util.LinkedHashMap;
import java.util.Map;
import binnie.core.AbstractMod;

public class MachineGroup
{
    private final AbstractMod mod;
    private final String uid;
    private final Map<String, MachinePackage> packages;
    private final Map<Integer, MachinePackage> packagesID;
    private final BlockMachine block;
    
    public MachineGroup(final AbstractMod mod, final String uid, final String blockName, final IMachineType[] types) {
        this.packages = new LinkedHashMap<String, MachinePackage>();
        this.packagesID = new LinkedHashMap<Integer, MachinePackage>();
        this.mod = mod;
        this.uid = uid;
        this.createPackages(types);
        Binnie.MACHINE.registerMachineGroup(this);
        this.block = new BlockMachine(this, blockName);
        mod.getProxy().registerBlock(this.block);
        final Item i = mod.getProxy().registerItem((Item)new ItemMachine(this.block));
        for (int j = 0; j < types.length; ++j) {
            BinnieCore.getBinnieProxy().registerModel(i, j, new ModelResourceLocation(i.getRegistryName(), "machine_type=" + j));
        }
    }
    
    private void createPackages(final IMachineType[] types) {
        for (final IMachineType type : types) {
            final MachinePackage pack = type.getSupplier().get();
            if (pack != null) {
                pack.assignMetadata(type.ordinal());
                pack.setActive(true);
                this.addPackage(pack);
            }
        }
    }
    
    private void addPackage(final MachinePackage pack) {
        this.packages.put(pack.getUID(), pack);
        this.packagesID.put(pack.getMetadata(), pack);
        pack.setGroup(this);
    }
    
    public Collection<MachinePackage> getPackages() {
        return this.packages.values();
    }
    
    public BlockMachine getBlock() {
        return this.block;
    }
    
    @Nullable
    public MachinePackage getPackage(final int metadata) {
        return this.packagesID.get(metadata);
    }
    
    public MachinePackage getPackage(final String name) {
        return this.packages.get(name);
    }
    
    public String getUID() {
        return this.mod.getModId() + '.' + this.uid;
    }
    
    public String getShortUID() {
        return this.uid;
    }
    
    public void setCreativeTab(final CreativeTabs tab) {
        this.block.func_149647_a(tab);
    }
    
    public AbstractMod getMod() {
        return this.mod;
    }
}
