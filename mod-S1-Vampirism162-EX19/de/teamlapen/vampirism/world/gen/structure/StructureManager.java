// 
// Decompiled by Procyon v0.6.0
// 

package de.teamlapen.vampirism.world.gen.structure;

import com.google.common.collect.Maps;
import javax.annotation.Nullable;
import javax.annotation.Nonnull;
import net.minecraft.nbt.NBTTagCompound;
import java.io.InputStream;
import java.io.IOException;
import de.teamlapen.vampirism.world.loot.LootHandler;
import net.minecraft.nbt.CompressedStreamTools;
import de.teamlapen.vampirism.VampirismMod;
import java.util.Map;

public class StructureManager
{
    private static final Map<Structure, VampirismTemplate> templates;
    private static final String TAG = "StructureManager";
    
    public static void init() {
        VampirismMod.log.d("StructureManager", "Loading structures", new Object[0]);
        for (final Structure s : Structure.values()) {
            loadTemplate(s);
        }
        VampirismMod.log.d("StructureManager", "Loaded %s structures", Structure.values().length);
    }
    
    private static void loadTemplate(final Structure structure) {
        final InputStream input = StructureManager.class.getResourceAsStream("/structures/" + structure.name + ".nbt");
        if (input == null) {
            VampirismMod.log.e("StructureManager", "Failed to locate structure file %s", structure.name);
            return;
        }
        try {
            final NBTTagCompound data = CompressedStreamTools.func_74796_a(input);
            final VampirismTemplate template = new VampirismTemplate();
            template.func_186256_b(data);
            StructureManager.templates.put(structure, template);
            if (structure.loot) {
                template.setLootTable(LootHandler.addStructureLootTable(structure.name));
            }
        }
        catch (final IOException e) {
            VampirismMod.log.e("StructureManager", e, "Failed to load structure file %s", structure.name);
        }
    }
    
    @Nullable
    public static VampirismTemplate get(@Nonnull final Structure s) {
        return StructureManager.templates.get(s);
    }
    
    static {
        templates = Maps.newHashMap();
    }
    
    public enum Structure
    {
        HOUSE1("house1", true);
        
        String name;
        boolean loot;
        
        private Structure(final String name, final boolean loot) {
            this.name = name;
            this.loot = loot;
        }
    }
}
