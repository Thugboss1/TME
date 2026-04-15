// 
// Decompiled by Procyon v0.6.0
// 

package ink.ikx.modularassembly.utils.assembly;

import com.google.common.collect.Sets;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import net.minecraft.entity.player.EntityPlayer;
import java.util.Set;

public class MachineAssemblyManager
{
    private static final Set<MachineAssembly> MACHINE_ASSEMBLY_LIST;
    
    public static void addMachineAssembly(final MachineAssembly machineAssembly) {
        MachineAssemblyManager.MACHINE_ASSEMBLY_LIST.add(machineAssembly);
    }
    
    public static boolean checkMachineExist(final MachineAssembly machineAssembly) {
        return MachineAssemblyManager.MACHINE_ASSEMBLY_LIST.contains(machineAssembly);
    }
    
    public static Set<MachineAssembly> getMachineAssemblyListFromPlayer(final EntityPlayer player) {
        return MachineAssemblyManager.MACHINE_ASSEMBLY_LIST.stream().filter(a -> a.getPlayer().equals((Object)player)).collect((Collector<? super Object, ?, Set<MachineAssembly>>)Collectors.toSet());
    }
    
    public static void removeMachineAssembly(final MachineAssembly machineAssembly) {
        MachineAssemblyManager.MACHINE_ASSEMBLY_LIST.remove(machineAssembly);
    }
    
    static {
        MACHINE_ASSEMBLY_LIST = Sets.newHashSet();
    }
}
