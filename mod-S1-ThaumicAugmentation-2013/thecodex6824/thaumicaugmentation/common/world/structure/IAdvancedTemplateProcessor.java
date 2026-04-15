// 
// Decompiled by Procyon v0.6.0
// 

package thecodex6824.thaumicaugmentation.common.world.structure;

import net.minecraft.world.gen.structure.template.Template;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.world.gen.structure.template.ITemplateProcessor;

public interface IAdvancedTemplateProcessor extends ITemplateProcessor
{
    boolean shouldBlockBeWarded(final World p0, final BlockPos p1, final Template.BlockInfo p2);
}
