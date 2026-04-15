// 
// Decompiled by Procyon v0.6.0
// 

package biomesoplenty.common.world;

import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.gui.GuiScreen;
import biomesoplenty.client.gui.GuiBOPConfigureWorld;
import net.minecraft.client.gui.GuiCreateWorld;
import net.minecraft.client.Minecraft;
import net.minecraft.world.gen.IChunkGenerator;
import net.minecraft.world.biome.BiomeProvider;
import net.minecraft.world.World;
import net.minecraft.world.WorldType;

public class WorldTypeBOP extends WorldType
{
    public WorldTypeBOP() {
        super("BIOMESOP");
        this.func_151358_j();
    }
    
    public BiomeProvider getBiomeProvider(final World world) {
        return new BiomeProviderBOP(world);
    }
    
    public IChunkGenerator getChunkGenerator(final World world, final String generatorOptions) {
        return (IChunkGenerator)new ChunkGeneratorOverworldBOP(world, world.func_72905_C(), world.func_72912_H().func_76089_r(), generatorOptions);
    }
    
    public boolean isCustomizable() {
        return true;
    }
    
    @SideOnly(Side.CLIENT)
    public void onCustomizeButton(final Minecraft mc, final GuiCreateWorld guiCreateWorld) {
        mc.func_147108_a((GuiScreen)new GuiBOPConfigureWorld((GuiScreen)guiCreateWorld, guiCreateWorld.field_146334_a));
    }
}
