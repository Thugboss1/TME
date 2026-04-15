// 
// Decompiled by Procyon v0.6.0
// 

package cofh.cofhworld.parser.generator;

import javax.annotation.Nonnull;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagCompound;
import cofh.cofhworld.parser.variables.EntityData;
import cofh.cofhworld.util.random.WeightedNBTTag;
import java.util.ArrayList;
import net.minecraft.world.gen.feature.WorldGenerator;
import cofh.cofhworld.util.random.WeightedBlock;
import java.util.List;
import org.apache.logging.log4j.Logger;
import cofh.shade.com.typesafe.config.Config;
import cofh.cofhworld.parser.IGeneratorParser;

@Deprecated
public class GenParserDungeon implements IGeneratorParser
{
    private static String[] FIELDS;
    
    @Override
    public String[] getRequiredFields() {
        return GenParserDungeon.FIELDS;
    }
    
    @Nonnull
    @Override
    public WorldGenerator parseGenerator(final String name, final Config genObject, final Logger log, final List<WeightedBlock> resList, final List<WeightedBlock> matList) {
        final ArrayList<WeightedNBTTag> mobList = new ArrayList<WeightedNBTTag>();
        if (genObject.hasPath("spawnEntity")) {
            if (!EntityData.parseEntityList(genObject.getValue("spawnEntity"), mobList)) {
                log.warn("Entry specifies invalid entity list for 'dungeon' generator! Using 'Pig'!");
                mobList.clear();
                final NBTTagCompound tag = new NBTTagCompound();
                tag.func_74778_a("EntityId", "Pig");
                mobList.add(new WeightedNBTTag(100, (NBTBase)tag));
            }
        }
        else {
            log.warn("Entry specifies invalid entity list for 'dungeon' generator! Using 'Pig'!");
            final NBTTagCompound tag = new NBTTagCompound();
            tag.func_74778_a("EntityId", "Pig");
            mobList.add(new WeightedNBTTag(100, (NBTBase)tag));
        }
        throw new UnsupportedOperationException();
    }
    
    static {
        GenParserDungeon.FIELDS = new String[] { "block", "" };
    }
}
