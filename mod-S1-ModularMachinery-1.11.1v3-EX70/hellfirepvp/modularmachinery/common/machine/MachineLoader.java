// 
// Decompiled by Procyon v0.6.0
// 

package hellfirepvp.modularmachinery.common.machine;

import hellfirepvp.modularmachinery.common.modifier.RecipeModifier;
import hellfirepvp.modularmachinery.common.modifier.ModifierReplacement;
import com.google.gson.GsonBuilder;
import hellfirepvp.modularmachinery.common.util.BlockInformationVariable;
import java.util.Iterator;
import java.io.Reader;
import net.minecraft.util.JsonUtils;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.io.FileInputStream;
import java.util.LinkedList;
import com.google.common.collect.Lists;
import java.util.HashMap;
import java.util.List;
import java.io.File;
import hellfirepvp.modularmachinery.common.util.BlockArray;
import java.util.Map;
import com.google.gson.Gson;

public class MachineLoader
{
    private static final Gson GSON;
    private static Map<String, Exception> failedAttempts;
    public static Map<String, BlockArray.BlockInformation> variableContext;
    
    public static Map<FileType, List<File>> discoverDirectory(final File directory) {
        final Map<FileType, List<File>> candidates = new HashMap<FileType, List<File>>();
        for (final FileType type : FileType.values()) {
            candidates.put(type, Lists.newLinkedList());
        }
        final LinkedList<File> directories = Lists.newLinkedList();
        directories.add(directory);
        while (!directories.isEmpty()) {
            final File dir = directories.remove(0);
            for (final File f : dir.listFiles()) {
                if (f.isDirectory()) {
                    directories.addLast(f);
                }
                else if (FileType.VARIABLES.accepts(f.getName())) {
                    candidates.get(FileType.VARIABLES).add(f);
                }
                else if (FileType.MACHINE.accepts(f.getName())) {
                    candidates.get(FileType.MACHINE).add(f);
                }
            }
        }
        return candidates;
    }
    
    public static List<DynamicMachine> loadMachines(final List<File> machineCandidates) {
        final List<DynamicMachine> loadedMachines = Lists.newArrayList();
        for (final File f : machineCandidates) {
            try (final InputStreamReader isr = new InputStreamReader(new FileInputStream(f), StandardCharsets.UTF_8)) {
                loadedMachines.add((DynamicMachine)JsonUtils.func_193839_a(MachineLoader.GSON, (Reader)isr, (Class)DynamicMachine.class));
            }
            catch (final Exception exc) {
                MachineLoader.failedAttempts.put(f.getPath(), exc);
            }
        }
        return loadedMachines;
    }
    
    public static Map<String, Exception> captureFailedAttempts() {
        final Map<String, Exception> failed = MachineLoader.failedAttempts;
        MachineLoader.failedAttempts = new HashMap<String, Exception>();
        return failed;
    }
    
    public static void prepareContext(final List<File> files) {
        MachineLoader.variableContext.clear();
        for (final File f : files) {
            try (final InputStreamReader isr = new InputStreamReader(new FileInputStream(f))) {
                final Map<String, BlockArray.BlockInformation> variables = ((BlockInformationVariable)JsonUtils.func_193839_a(MachineLoader.GSON, (Reader)isr, (Class)BlockInformationVariable.class)).getDefinedVariables();
                for (final String key : variables.keySet()) {
                    MachineLoader.variableContext.put(key, variables.get(key));
                }
            }
            catch (final Exception exc) {
                MachineLoader.failedAttempts.put(f.getPath(), exc);
            }
        }
    }
    
    static {
        GSON = new GsonBuilder().registerTypeHierarchyAdapter((Class)DynamicMachine.class, (Object)new DynamicMachine.MachineDeserializer()).registerTypeHierarchyAdapter((Class)BlockInformationVariable.class, (Object)new BlockInformationVariable.Deserializer()).registerTypeHierarchyAdapter((Class)ModifierReplacement.class, (Object)new ModifierReplacement.Deserializer()).registerTypeHierarchyAdapter((Class)RecipeModifier.class, (Object)new RecipeModifier.Deserializer()).create();
        MachineLoader.failedAttempts = new HashMap<String, Exception>();
        MachineLoader.variableContext = new HashMap<String, BlockArray.BlockInformation>();
    }
    
    public enum FileType
    {
        VARIABLES, 
        MACHINE;
        
        public boolean accepts(final String fileName) {
            switch (this) {
                case VARIABLES: {
                    return fileName.endsWith(".var.json");
                }
                default: {
                    return fileName.endsWith(".json");
                }
            }
        }
    }
}
