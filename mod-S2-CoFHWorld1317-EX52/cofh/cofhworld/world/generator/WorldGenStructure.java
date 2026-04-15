// 
// Decompiled by Procyon v0.6.0
// 

package cofh.cofhworld.world.generator;

import net.minecraft.util.WeightedRandom;
import net.minecraft.util.math.BlockPos;
import java.util.Random;
import net.minecraft.world.World;
import cofh.cofhworld.data.numbers.ConstantProvider;
import cofh.cofhworld.data.numbers.INumberProvider;
import net.minecraft.util.Mirror;
import net.minecraft.util.Rotation;
import cofh.cofhworld.util.random.WeightedEnum;
import cofh.cofhworld.util.random.WeightedBlock;
import cofh.cofhworld.util.random.WeightedNBTTag;
import java.util.List;
import net.minecraft.world.gen.structure.template.Template;
import net.minecraft.world.gen.structure.template.PlacementSettings;

public class WorldGenStructure extends WorldGen
{
    private final PlacementSettings placementSettings;
    private final Template template;
    private final List<WeightedNBTTag> templates;
    private final List<WeightedBlock> ignoredBlocks;
    private List<WeightedEnum<Rotation>> rots;
    private List<WeightedEnum<Mirror>> mirrors;
    private INumberProvider integrity;
    
    public WorldGenStructure(final List<WeightedNBTTag> templates, final List<WeightedBlock> ignoredBlocks, final boolean ignoreEntities) {
        this.placementSettings = new PlacementSettings();
        this.integrity = new ConstantProvider(2.0f);
        if (templates.size() > 1) {
            this.templates = templates;
            this.template = null;
        }
        else {
            this.templates = null;
            (this.template = new Template()).func_186256_b(templates.get(0).getCompoundTag());
        }
        if (ignoredBlocks.size() > 1) {
            this.ignoredBlocks = ignoredBlocks;
        }
        else {
            this.ignoredBlocks = null;
            if (ignoredBlocks.size() > 0) {
                this.placementSettings.func_186225_a(ignoredBlocks.get(0).block);
            }
        }
        this.placementSettings.func_186222_a(ignoreEntities);
    }
    
    public WorldGenStructure setIntegrity(final INumberProvider itg) {
        this.integrity = itg;
        return this;
    }
    
    public WorldGenStructure setDetails(List<WeightedEnum<Rotation>> rot, List<WeightedEnum<Mirror>> mir) {
        switch (rot.size()) {
            case 1: {
                this.placementSettings.func_186220_a((Rotation)rot.get(0).value);
            }
            case 0: {
                rot = null;
                break;
            }
        }
        this.rots = rot;
        switch (mir.size()) {
            case 1: {
                this.placementSettings.func_186214_a((Mirror)mir.get(0).value);
            }
            case 0: {
                mir = null;
                break;
            }
        }
        this.mirrors = mir;
        return this;
    }
    
    @Override
    public boolean func_180709_b(final World world, final Random random, final BlockPos pos) {
        Template template = this.template;
        if (this.templates != null) {
            template = new Template();
            template.func_186256_b(((WeightedNBTTag)WeightedRandom.func_76271_a(random, (List)this.templates)).getCompoundTag());
        }
        final PlacementSettings settings = this.placementSettings.func_186217_a();
        settings.func_189950_a(random);
        if (this.rots != null) {
            settings.func_186220_a((Rotation)((WeightedEnum)WeightedRandom.func_76271_a(random, (List)this.rots)).value);
        }
        if (this.mirrors != null) {
            settings.func_186214_a((Mirror)((WeightedEnum)WeightedRandom.func_76271_a(random, (List)this.mirrors)).value);
        }
        if (this.ignoredBlocks != null) {
            settings.func_186225_a(((WeightedBlock)WeightedRandom.func_76271_a(random, (List)this.ignoredBlocks)).block);
        }
        final BlockPos start = template.func_189961_a(pos, settings.func_186212_b(), settings.func_186215_c());
        settings.func_189946_a(this.integrity.floatValue(world, random, new INumberProvider.DataHolder(pos)));
        template.func_189962_a(world, start, settings, 20);
        return true;
    }
}
