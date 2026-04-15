// 
// Decompiled by Procyon v0.6.0
// 

package hellfirepvp.modularmachinery.common.machine;

import java.util.HashMap;
import com.google.common.collect.ImmutableList;
import hellfirepvp.modularmachinery.ModularMachinery;
import java.io.File;
import java.util.List;
import hellfirepvp.modularmachinery.common.CommonProxy;
import hellfirepvp.modularmachinery.common.data.DataLoadProfiler;
import net.minecraftforge.fml.common.ProgressManager;
import java.util.Collection;
import net.minecraft.entity.player.EntityPlayer;
import javax.annotation.Nullable;
import java.util.Iterator;
import net.minecraft.util.ResourceLocation;
import java.util.Map;

public class MachineRegistry implements Iterable<DynamicMachine>
{
    private static MachineRegistry INSTANCE;
    private static Map<ResourceLocation, DynamicMachine> REGISTRY_MACHINERY;
    
    private MachineRegistry() {
    }
    
    public static MachineRegistry getRegistry() {
        return MachineRegistry.INSTANCE;
    }
    
    @Override
    public Iterator<DynamicMachine> iterator() {
        return MachineRegistry.REGISTRY_MACHINERY.values().iterator();
    }
    
    @Nullable
    public DynamicMachine getMachine(@Nullable final ResourceLocation name) {
        if (name == null) {
            return null;
        }
        return MachineRegistry.REGISTRY_MACHINERY.get(name);
    }
    
    public Collection<DynamicMachine> loadMachines(@Nullable final EntityPlayer player) {
        final ProgressManager.ProgressBar barMachinery = ProgressManager.push("MachineRegistry", 3);
        barMachinery.step("Discovering Files");
        final DataLoadProfiler profiler = new DataLoadProfiler();
        final Map<MachineLoader.FileType, List<File>> candidates = MachineLoader.discoverDirectory(CommonProxy.dataHolder.getMachineryDirectory());
        barMachinery.step("Loading Variables");
        MachineLoader.prepareContext(candidates.get(MachineLoader.FileType.VARIABLES));
        final DataLoadProfiler.StatusLine variables = profiler.createLine("Variables: ");
        DataLoadProfiler.Status success = variables.appendStatus("%s loaded");
        DataLoadProfiler.Status failed = variables.appendStatus("%s failed");
        success.setCounter(MachineLoader.variableContext.size());
        Map<String, Exception> failures = MachineLoader.captureFailedAttempts();
        failed.setCounter(failures.size());
        if (failures.size() > 0) {
            ModularMachinery.log.warn("Encountered " + failures.size() + " problems while loading variables!");
            for (final String fileName : failures.keySet()) {
                ModularMachinery.log.warn("Couldn't load variables of " + fileName);
                failures.get(fileName).printStackTrace();
            }
        }
        barMachinery.step("Loading Machines");
        final DataLoadProfiler.StatusLine machines = profiler.createLine("Machines: ");
        success = machines.appendStatus("%s loaded");
        failed = machines.appendStatus("%s failed");
        final List<DynamicMachine> found = MachineLoader.loadMachines(candidates.get(MachineLoader.FileType.MACHINE));
        success.setCounter(found.size());
        failures = MachineLoader.captureFailedAttempts();
        failed.setCounter(failures.size());
        if (failures.size() > 0) {
            ModularMachinery.log.warn("Encountered " + failures.size() + " problems while loading machinery!");
            for (final String fileName2 : failures.keySet()) {
                ModularMachinery.log.warn("Couldn't load machinery " + fileName2);
                failures.get(fileName2).printStackTrace();
            }
        }
        ProgressManager.pop(barMachinery);
        profiler.printLines(player);
        return (Collection<DynamicMachine>)ImmutableList.copyOf((Collection)found);
    }
    
    public void registerMachines(final Collection<DynamicMachine> machines) {
        for (final DynamicMachine machine : machines) {
            MachineRegistry.REGISTRY_MACHINERY.put(machine.getRegistryName(), machine);
        }
    }
    
    static {
        MachineRegistry.INSTANCE = new MachineRegistry();
        MachineRegistry.REGISTRY_MACHINERY = new HashMap<ResourceLocation, DynamicMachine>();
    }
}
