// 
// Decompiled by Procyon v0.6.0
// 

package biomesoplenty.api.generation;

import com.google.common.collect.Maps;
import java.util.EnumMap;
import net.minecraftforge.event.terraingen.DecorateBiomeEvent;
import com.google.gson.annotations.SerializedName;

public enum GeneratorStage
{
    @SerializedName("pre")
    PRE((DecorateBiomeEvent.Decorate.EventType)null), 
    @SerializedName("big_shroom")
    BIG_SHROOM(DecorateBiomeEvent.Decorate.EventType.BIG_SHROOM), 
    @SerializedName("cactus")
    CACTUS(DecorateBiomeEvent.Decorate.EventType.CACTUS), 
    @SerializedName("clay")
    CLAY(DecorateBiomeEvent.Decorate.EventType.CLAY), 
    @SerializedName("dead_bush")
    DEAD_BUSH(DecorateBiomeEvent.Decorate.EventType.DEAD_BUSH), 
    @SerializedName("desert_well")
    DESERT_WELL(DecorateBiomeEvent.Decorate.EventType.DESERT_WELL), 
    @SerializedName("lilypad")
    LILYPAD(DecorateBiomeEvent.Decorate.EventType.LILYPAD), 
    @SerializedName("flowers")
    FLOWERS(DecorateBiomeEvent.Decorate.EventType.FLOWERS), 
    @SerializedName("fossil")
    FOSSIL(DecorateBiomeEvent.Decorate.EventType.FOSSIL), 
    @SerializedName("grass")
    GRASS(DecorateBiomeEvent.Decorate.EventType.GRASS), 
    @SerializedName("ice")
    ICE(DecorateBiomeEvent.Decorate.EventType.ICE), 
    @SerializedName("lake_water")
    LAKE_WATER(DecorateBiomeEvent.Decorate.EventType.LAKE_WATER), 
    @SerializedName("lake_lava")
    LAKE_LAVA(DecorateBiomeEvent.Decorate.EventType.LAKE_LAVA), 
    @SerializedName("pumpkin")
    PUMPKIN(DecorateBiomeEvent.Decorate.EventType.PUMPKIN), 
    @SerializedName("reed")
    REED(DecorateBiomeEvent.Decorate.EventType.REED), 
    @SerializedName("rock")
    ROCK(DecorateBiomeEvent.Decorate.EventType.ROCK), 
    @SerializedName("sand")
    SAND(DecorateBiomeEvent.Decorate.EventType.SAND), 
    @SerializedName("sand_pass_2")
    SAND_PASS2(DecorateBiomeEvent.Decorate.EventType.SAND_PASS2), 
    @SerializedName("shroom")
    SHROOM(DecorateBiomeEvent.Decorate.EventType.SHROOM), 
    @SerializedName("tree")
    TREE(DecorateBiomeEvent.Decorate.EventType.TREE), 
    @SerializedName("post")
    POST((DecorateBiomeEvent.Decorate.EventType)null), 
    @SerializedName("parent")
    PARENT((DecorateBiomeEvent.Decorate.EventType)null), 
    @SerializedName("ore_pre")
    ORE_PRE((DecorateBiomeEvent.Decorate.EventType)null), 
    @SerializedName("ore_post")
    ORE_POST((DecorateBiomeEvent.Decorate.EventType)null);
    
    private DecorateBiomeEvent.Decorate.EventType decorateType;
    private static final EnumMap<DecorateBiomeEvent.Decorate.EventType, GeneratorStage> decorateTypeMapper;
    
    private GeneratorStage(final DecorateBiomeEvent.Decorate.EventType decorateType) {
        this.decorateType = decorateType;
    }
    
    public DecorateBiomeEvent.Decorate.EventType getDecorateType() {
        return this.decorateType;
    }
    
    public static GeneratorStage mapDecorateType(final DecorateBiomeEvent.Decorate.EventType decorateType) {
        return (decorateType != DecorateBiomeEvent.Decorate.EventType.CUSTOM) ? GeneratorStage.decorateTypeMapper.get(decorateType) : null;
    }
    
    static {
        (decorateTypeMapper = Maps.newEnumMap((Class)DecorateBiomeEvent.Decorate.EventType.class)).put(DecorateBiomeEvent.Decorate.EventType.BIG_SHROOM, GeneratorStage.BIG_SHROOM);
        GeneratorStage.decorateTypeMapper.put(DecorateBiomeEvent.Decorate.EventType.CACTUS, GeneratorStage.CACTUS);
        GeneratorStage.decorateTypeMapper.put(DecorateBiomeEvent.Decorate.EventType.CLAY, GeneratorStage.CLAY);
        GeneratorStage.decorateTypeMapper.put(DecorateBiomeEvent.Decorate.EventType.DEAD_BUSH, GeneratorStage.DEAD_BUSH);
        GeneratorStage.decorateTypeMapper.put(DecorateBiomeEvent.Decorate.EventType.DESERT_WELL, GeneratorStage.DESERT_WELL);
        GeneratorStage.decorateTypeMapper.put(DecorateBiomeEvent.Decorate.EventType.LILYPAD, GeneratorStage.LILYPAD);
        GeneratorStage.decorateTypeMapper.put(DecorateBiomeEvent.Decorate.EventType.FLOWERS, GeneratorStage.FLOWERS);
        GeneratorStage.decorateTypeMapper.put(DecorateBiomeEvent.Decorate.EventType.FOSSIL, GeneratorStage.FOSSIL);
        GeneratorStage.decorateTypeMapper.put(DecorateBiomeEvent.Decorate.EventType.GRASS, GeneratorStage.GRASS);
        GeneratorStage.decorateTypeMapper.put(DecorateBiomeEvent.Decorate.EventType.ICE, GeneratorStage.ICE);
        GeneratorStage.decorateTypeMapper.put(DecorateBiomeEvent.Decorate.EventType.LAKE_WATER, GeneratorStage.LAKE_WATER);
        GeneratorStage.decorateTypeMapper.put(DecorateBiomeEvent.Decorate.EventType.LAKE_LAVA, GeneratorStage.LAKE_LAVA);
        GeneratorStage.decorateTypeMapper.put(DecorateBiomeEvent.Decorate.EventType.PUMPKIN, GeneratorStage.PUMPKIN);
        GeneratorStage.decorateTypeMapper.put(DecorateBiomeEvent.Decorate.EventType.REED, GeneratorStage.REED);
        GeneratorStage.decorateTypeMapper.put(DecorateBiomeEvent.Decorate.EventType.ROCK, GeneratorStage.ROCK);
        GeneratorStage.decorateTypeMapper.put(DecorateBiomeEvent.Decorate.EventType.SAND, GeneratorStage.SAND);
        GeneratorStage.decorateTypeMapper.put(DecorateBiomeEvent.Decorate.EventType.SAND_PASS2, GeneratorStage.SAND_PASS2);
        GeneratorStage.decorateTypeMapper.put(DecorateBiomeEvent.Decorate.EventType.SHROOM, GeneratorStage.SHROOM);
        GeneratorStage.decorateTypeMapper.put(DecorateBiomeEvent.Decorate.EventType.TREE, GeneratorStage.TREE);
    }
}
