// 
// Decompiled by Procyon v0.6.0
// 

package forestry.core.circuits;

import forestry.api.circuits.ICircuitSocketType;
import forestry.api.circuits.CircuitSocketType;
import net.minecraft.nbt.NBTTagCompound;
import forestry.api.circuits.ICircuitBoard;
import forestry.core.ModuleCore;
import net.minecraft.item.ItemStack;
import javax.annotation.Nullable;
import net.minecraft.world.storage.WorldSavedData;
import forestry.api.circuits.ICircuitLibrary;
import net.minecraft.world.World;
import java.util.LinkedHashMap;
import forestry.api.circuits.ICircuit;
import java.util.Map;
import forestry.api.circuits.ICircuitLayout;
import forestry.api.circuits.ICircuitRegistry;

public class CircuitRegistry implements ICircuitRegistry
{
    public static final ICircuitLayout DUMMY_LAYOUT;
    private static final Map<String, ICircuitLayout> DUMMY_MAP;
    private final Map<String, ICircuit> deprecatedCircuits;
    private final Map<String, ICircuitLayout> layoutMap;
    private final Map<String, ICircuit> circuitMap;
    
    public CircuitRegistry() {
        this.deprecatedCircuits = new LinkedHashMap<String, ICircuit>();
        this.layoutMap = new LinkedHashMap<String, ICircuitLayout>();
        this.circuitMap = new LinkedHashMap<String, ICircuit>();
    }
    
    @Override
    public ICircuitLibrary getCircuitLibrary(final World world, final String playerName) {
        CircuitLibrary library = (CircuitLibrary)world.func_72943_a((Class)CircuitLibrary.class, "CircuitLibrary_" + playerName);
        if (library == null) {
            library = new CircuitLibrary(playerName);
            world.func_72823_a("CircuitLibrary_" + playerName, (WorldSavedData)library);
        }
        return library;
    }
    
    @Override
    public ICircuitLayout getDefaultLayout() {
        if (this.layoutMap.containsKey("forestry.engine.tin")) {
            return this.layoutMap.get("forestry.engine.tin");
        }
        if (!this.layoutMap.isEmpty()) {
            return this.layoutMap.values().iterator().next();
        }
        return CircuitRegistry.DUMMY_LAYOUT;
    }
    
    @Override
    public Map<String, ICircuitLayout> getRegisteredLayouts() {
        if (this.layoutMap.isEmpty()) {
            return CircuitRegistry.DUMMY_MAP;
        }
        return this.layoutMap;
    }
    
    @Override
    public void registerLayout(final ICircuitLayout layout) {
        this.layoutMap.put(layout.getUID(), layout);
    }
    
    @Override
    public void registerDeprecatedCircuitReplacement(final String deprecatedCircuit, final ICircuit replacement) {
        this.deprecatedCircuits.put(deprecatedCircuit, replacement);
    }
    
    @Nullable
    @Override
    public ICircuitLayout getLayout(final String uid) {
        return this.layoutMap.getOrDefault(uid, null);
    }
    
    @Override
    public Map<String, ICircuit> getRegisteredCircuits() {
        return this.circuitMap;
    }
    
    @Override
    public void registerCircuit(final ICircuit circuit) {
        this.circuitMap.put(circuit.getUID(), circuit);
    }
    
    @Nullable
    @Override
    public ICircuit getCircuit(final String uid) {
        if (this.deprecatedCircuits.containsKey(uid)) {
            return this.deprecatedCircuits.get(uid);
        }
        return this.circuitMap.get(uid);
    }
    
    @Override
    public boolean isChipset(final ItemStack itemstack) {
        return itemstack.func_77973_b() == ModuleCore.getItems().circuitboards;
    }
    
    @Override
    public ICircuitBoard getCircuitBoard(final ItemStack itemstack) {
        final NBTTagCompound nbttagcompound = itemstack.func_77978_p();
        if (nbttagcompound == null) {
            return null;
        }
        return new CircuitBoard(nbttagcompound);
    }
    
    static {
        DUMMY_LAYOUT = new CircuitLayout("dummy", CircuitSocketType.NONE);
        (DUMMY_MAP = new LinkedHashMap<String, ICircuitLayout>()).put("dummy", CircuitRegistry.DUMMY_LAYOUT);
    }
}
