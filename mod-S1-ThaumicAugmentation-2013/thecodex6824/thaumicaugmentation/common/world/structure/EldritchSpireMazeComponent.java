// 
// Decompiled by Procyon v0.6.0
// 

package thecodex6824.thaumicaugmentation.common.world.structure;

import javax.annotation.Nullable;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.block.properties.IProperty;
import thecodex6824.thaumicaugmentation.api.block.property.ITAStoneType;
import thecodex6824.thaumicaugmentation.api.TABlocks;
import thaumcraft.api.blocks.BlocksTC;
import net.minecraft.world.gen.structure.template.PlacementSettings;
import java.util.Iterator;
import java.util.Map;
import net.minecraft.world.gen.structure.StructureBoundingBox;
import java.util.Random;
import net.minecraft.world.World;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.fml.common.FMLCommonHandler;
import java.util.UUID;
import net.minecraft.util.Mirror;
import net.minecraft.util.Rotation;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.gen.structure.template.Template;
import net.minecraft.world.gen.structure.template.TemplateManager;

public class EldritchSpireMazeComponent extends EldritchSpireComponent
{
    public EldritchSpireMazeComponent() {
    }
    
    public EldritchSpireMazeComponent(final TemplateManager templateManager, final Template template, final String templateName, final boolean fillBelow, final BlockPos position, final Rotation rot, final Mirror mi, final UUID wardOwner) {
        super(templateManager, template, templateName, fillBelow, position, rot, mi, wardOwner);
    }
    
    public EldritchSpireMazeComponent(final TemplateManager templateManager, final String templateName, final boolean fillBelow, final BlockPos position, final Rotation rot, final Mirror mi, final UUID wardOwner) {
        super(templateManager, templateManager.func_189942_b(FMLCommonHandler.instance().getMinecraftServerInstance(), new ResourceLocation("thaumicaugmentation", templateName)), templateName, fillBelow, position, rot, mi, wardOwner);
    }
    
    @Override
    public boolean func_74875_a(final World world, final Random random, final StructureBoundingBox bb) {
        this.field_186177_b.func_186223_a(bb);
        ((EldritchSpireTemplate)this.field_186176_a).addBlocksToWorld(world, this.field_186178_c, new MazeTemplateProcessor(this.field_186178_c, this.field_186177_b), this.field_186177_b, 18, this.ward);
        final Map<BlockPos, String> map = this.field_186176_a.func_186258_a(this.field_186178_c, this.field_186177_b);
        for (final Map.Entry<BlockPos, String> entry : map.entrySet()) {
            final String s = entry.getValue();
            this.func_186175_a(s, entry.getKey(), world, random, bb);
        }
        return true;
    }
    
    public static class MazeTemplateProcessor extends TemplateProcessor
    {
        public MazeTemplateProcessor(final BlockPos pos, final PlacementSettings settings) {
            super(pos, settings);
        }
        
        @Nullable
        @Override
        public Template.BlockInfo func_189943_a(final World world, final BlockPos pos, final Template.BlockInfo blockInfo) {
            Template.BlockInfo info = super.func_189943_a(world, pos, blockInfo);
            if (info != null && info.field_186244_c == null && info.field_186243_b.func_177230_c() == BlocksTC.stoneAncient && this.rand.nextInt(4) == 0) {
                info = new Template.BlockInfo(info.field_186242_a, TABlocks.STONE.func_176223_P().func_177226_a((IProperty)ITAStoneType.STONE_TYPE, (Comparable)ITAStoneType.StoneType.ANCIENT_RUNES), (NBTTagCompound)null);
            }
            return info;
        }
    }
}
